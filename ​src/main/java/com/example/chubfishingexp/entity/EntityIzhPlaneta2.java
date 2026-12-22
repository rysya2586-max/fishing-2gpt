
package com.example.chubfishingexp.entity;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.MoverType;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

import javax.annotation.Nullable;
import java.util.List;

/**
 * Улучшенная сущность мотоцикла Иж Планета 2 с коляской для Minecraft 1.12.2 Forge.
 * Исправлена физика, управление (WASD), заезд на блоки и посадка пассажиров.
 */
public class EntityIzhPlaneta2 extends Entity {

    // Параметры для синхронизации состояния между сервером и клиентом
    private static final DataParameter<Float> FUEL = EntityDataManager.createKey(EntityIzhPlaneta2.class, DataSerializers.FLOAT);
    private static final DataParameter<Boolean> ENGINE_RUNNING = EntityDataManager.createKey(EntityIzhPlaneta2.class, DataSerializers.BOOLEAN);
    private static final DataParameter<Float> CURRENT_SPEED = EntityDataManager.createKey(EntityIzhPlaneta2.class, DataSerializers.FLOAT);

    // Физические константы мотоцикла
    private static final float MAX_FORWARD_SPEED = 0.55F;
    private static final float MAX_REVERSE_SPEED = -0.18F;
    private static final float ACCELERATION = 0.025F;
    private static final float BRAKE_DECELERATION = 0.045F;
    private static final float FRICTION = 0.96F;
    private static final float TURN_SPEED = 4.5F;
    private static final float MAX_FUEL = 100.0F;

    // Поля для плавной интерполяции позиции на клиенте (убирает дергания)
    private int lerpSteps;
    private double lerpX;
    private double lerpY;
    private double lerpZ;
    private double lerpYaw;
    private double lerpPitch;

    public EntityIzhPlaneta2(World worldIn) {
        super(worldIn);
        // Размеры хитбокса (ширина с учетом коляски, высота)
        this.setSize(1.8F, 1.3F);
        // Позволяет плавно заезжать на блоки высотой в 1 блок без прыжков
        this.stepHeight = 1.0F;
        this.preventEntitySpawning = true;
    }

    public EntityIzhPlaneta2(World worldIn, double x, double y, double z) {
        this(worldIn);
        this.setPosition(x, y, z);
        this.motionX = 0.0D;
        this.motionY = 0.0D;
        this.motionZ = 0.0D;
        this.prevPosX = x;
        this.prevPosY = y;
        this.prevPosZ = z;
    }

    @Override
    protected void entityInit() {
        this.dataManager.register(FUEL, MAX_FUEL);
        this.dataManager.register(ENGINE_RUNNING, false);
        this.dataManager.register(CURRENT_SPEED, 0.0F);
    }

    @Override
    public boolean canBeCollidedWith() {
        return !this.isDead;
    }

    @Override
    public boolean canBePushed() {
        return true;
    }

    @Nullable
    @Override
    public AxisAlignedBB getCollisionBoundingBox() {
        return this.getEntityBoundingBox();
    }

    /**
     * Взаимодействие игрока с мотоциклом (ПКМ для посадки).
     */
    @Override
    public boolean processInitialInteract(EntityPlayer player, EnumHand hand) {
        if (player.isSneaking()) {
            return false;
        }
        if (!this.world.isRemote) {
            if (this.getPassengers().size() < 2) {
                player.startRiding(this);
                // Автоматически запускаем двигатель при посадке водителя, если есть топливо
                if (this.getControllingPassenger() == player && this.getFuel() > 0.0F) {
                    this.setEngineRunning(true);
                }
            }
        }
        return true;
    }

    /**
    * Главный цикл обновления сущности (вызывается 20 раз в секунду).
     */
    @Override
    public void onUpdate() {
        super.onUpdate();

        // Плавная интерполяция на стороне клиента, чтобы мотоцикл не "телепортировался"
        if (this.world.isRemote) {
            this.handleClientLerp();
        }

        // Обновление физики и управления
        if (this.canPassengerSteer()) {
            this.updateMotionWithDriver();
        } else {
            this.updateMotionWithoutDriver();
        }

        // Гравитация
        if (!this.hasNoGravity()) {
            this.motionY -= 0.08D;
        }

        // Применяем движение с учетом коллизий и stepHeight
        this.move(MoverType.SELF, this.motionX, this.motionY, this.motionZ);

        // Затухание вертикальной скорости на земле
        if (this.onGround) {
            this.motionY = 0.0D;
        }

        // Расход топлива
        if (!this.world.isRemote && this.isEngineRunning()) {
            float speed = Math.abs(this.getCurrentSpeed());
            if (speed > 0.01F) {
                float fuel = this.getFuel() - (0.002F + speed * 0.01F);
                this.setFuel(Math.max(0.0F, fuel));
                if (this.getFuel() <= 0.0F) {
                    this.setEngineRunning(false);
                }
            }
        }
    }

    /**
     * Обработка управления (WASD) от водителя.
     */
    private void updateMotionWithDriver() {
        EntityLivingBase driver = (EntityLivingBase) this.getControllingPassenger();
        if (driver == null) {
            return;
        }

        float forwardInput = driver.moveForward;   // W / S
        float strafeInput = driver.moveStrafing;   // A / D
        float speed = this.getCurrentSpeed();

        // Плавный поворот в зависимости от скорости
        if (Math.abs(speed) > 0.01F) {
            float turnDirection = speed >= 0 ? 1.0F : -1.0F;
            if (strafeInput > 0.01F) {
                this.rotationYaw -= TURN_SPEED * turnDirection;
            } else if (strafeInput < -0.01F) {
                this.rotationYaw += TURN_SPEED * turnDirection;
            }
        }

        // Разгон и торможение только если заведен двигатель
        if (this.isEngineRunning() && this.getFuel() > 0.0F) {
            if (forwardInput > 0.01F) {
                speed += ACCELERATION;
            } else if (forwardInput < -0.01F) {
                speed -= (speed > 0 ? BRAKE_DECELERATION : ACCELERATION * 0.7F);
            } else {
                speed *= FRICTION;
            }
        } else {
            speed *= FRICTION;
        }

        // Ограничение максимальной скорости
        speed = MathHelper.clamp(speed, MAX_REVERSE_SPEED, MAX_FORWARD_SPEED);
        if (Math.abs(speed) < 0.005F) {
            speed = 0.0F;
        }

        this.setCurrentSpeed(speed);

        // Перевод локальной скорости в вектор движения по осям X и Z
        double yawRad = Math.toRadians(this.rotationYaw);
        this.motionX = -Math.sin(yawRad) * speed;
        this.motionZ = Math.cos(yawRad) * speed;
    }

    /**
     * Плавное торможение, если за рулем никого нет.
     */
    private void updateMotionWithoutDriver() {
        float speed = this.getCurrentSpeed() * 0.88F;
        if (Math.abs(speed) < 0.005F) {
            speed = 0.0F;
        }
        this.setCurrentSpeed(speed);

        double yawRad = Math.toRadians(this.rotationYaw);
        this.motionX = -Math.sin(yawRad) * speed;
        this.motionZ = Math.cos(yawRad) * speed;

        if (!this.world.isRemote && this.isEngineRunning() && this.getPassengers().isEmpty()) {
            this.setEngineRunning(false);
        }
    }

    /**
     * Правильное позиционирование водителя (на седле) и пассажира (в коляске справа).
     */
    @Override
    public void updatePassenger(Entity passenger) {
        if (!this.isPassenger(passenger)) {
            return;
        }

        List<Entity> passengers = this.getPassengers();
        int index = passengers.indexOf(passenger);
        double yawRad = Math.toRadians(this.rotationYaw);

        // Смещения по умолчанию для водителя (index == 0)
        double forwardOffset = -0.15D;
        double sideOffset = 0.0D;
        double heightOffset = 0.55D;

        // Смещения для пассажира в коляске (index == 1)
        if (index == 1) {
            forwardOffset = 0.05D;
            sideOffset = -0.95D; // Смещение в сторону коляски (при необходимости поменяйте знак)
            heightOffset = 0.30D;
        }

        // Расчет мировых координат с учетом угла поворота мотоцикла
        double offsetX = -Math.sin(yawRad) * forwardOffset + Math.cos(yawRad) * sideOffset;
        double offsetZ = Math.cos(yawRad) * forwardOffset + Math.sin(yawRad) * sideOffset;

        passenger.setPosition(this.posX + offsetX, this.posY + heightOffset, this.posZ + offsetZ);
    }

    @Nullable
    @Override
    public Entity getControllingPassenger() {
        List<Entity> list = this.getPassengers();
        return list.isEmpty() ? null : list.get(0);
    }

    @Override
    public boolean canPassengerSteer() {
        Entity controlling = this.getControllingPassenger();
        return controlling instanceof EntityLivingBase;
    }

    @Override
    protected boolean canFitPassenger(Entity passenger) {
        return this.getPassengers().size() < 2;
    }

    @Override
    @SideOnly(Side.CLIENT)
    public void setPositionAndRotationDirect(double x, double y, double z, float yaw, float pitch, int posRotationIncrements, boolean teleport) {
        this.lerpX = x;
        this.lerpY = y;
        this.lerpZ = z;
        this.lerpYaw = yaw;
        this.lerpPitch = pitch;
        this.lerpSteps = posRotationIncrements;
    }

    private void handleClientLerp() {
        if (this.lerpSteps > 0) {
            double d0 = this.posX + (this.lerpX - this.posX) / (double) this.lerpSteps;
            double d1 = this.posY + (this.lerpY - this.posY) / (double) this.lerpSteps;
            double d2 = this.posZ + (this.lerpZ - this.posZ) / (double) this.lerpSteps;
            double d3 = MathHelper.wrapDegrees(this.lerpYaw - (double) this.rotationYaw);
            this.rotationYaw = (float) ((double) this.rotationYaw + d3 / (double) this.lerpSteps);
            this.rotationPitch = (float) ((double) this.rotationPitch + (this.lerpPitch - (double) this.rotationPitch) / (double) this.lerpSteps);
            --this.lerpSteps;
            this.setPosition(d0, d1, d2);
            this.setRotation(this.rotationYaw, this.rotationPitch);
        }
    }

    @Override
    public boolean attackEntityFrom(DamageSource source, float amount) {
        if (this.isEntityInvulnerable(source) || this.isDead) {
            return false;
        }
        if (!this.world.isRemote && source.getTrueSource() instanceof EntityPlayer) {
            EntityPlayer player = (EntityPlayer) source.getTrueSource();
            if (player.isSneaking() && this.getPassengers().isEmpty()) {
                this.setDead();
                return true;
            }
        }
        return false;
    }

    // Сохранение и загрузка данных (топливо) в мир
    @Override
    protected void readEntityFromNBT(NBTTagCompound compound) {
        if (compound.hasKey("Fuel")) {
            this.setFuel(compound.getFloat("Fuel"));
        }
    }

    @Override
    protected void writeEntityToNBT(NBTTagCompound compound) {
        compound.setFloat("Fuel", this.getFuel());
    }

    // Геттеры и сеттеры синхронизируемых параметров
    public float getFuel() {
        return this.dataManager.get(FUEL);
    }

    public void setFuel(float fuel) {
        this.dataManager.set(FUEL, MathHelper.clamp(fuel, 0.0F, MAX_FUEL));
    }

    public boolean isEngineRunning() {
        return this.dataManager.get(ENGINE_RUNNING);
    }

    public void setEngineRunning(boolean running) {
        this.dataManager.set(ENGINE_RUNNING, running);
    }

    public float getCurrentSpeed() {
    return this.dataManager.get(CURRENT_SPEED);
    }

    public void setCurrentSpeed(float speed) {
        this.dataManager.set(CURRENT_SPEED, speed);
    }
}
