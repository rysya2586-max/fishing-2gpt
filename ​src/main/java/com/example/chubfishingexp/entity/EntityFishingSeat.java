
package com.example.chubfishingexp.entity;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

/**
 * Исправленная сущность рыболовного кресла для Minecraft 1.12.2 Forge.
 * Игрок не проваливается в блок, корректно встает и может забрать кресло.
 */
public class EntityFishingSeat extends Entity {

    private BlockPos chairPos;

    public EntityFishingSeat(World worldIn) {
        super(worldIn);
        this.setSize(0.5F, 0.4F);
        this.noClip = true;
    }

    public EntityFishingSeat(World worldIn, BlockPos pos) {
        this(worldIn);
        this.chairPos = pos;
        this.setPosition(pos.getX() + 0.5D, pos.getY() + 0.25D, pos.getZ() + 0.5D);
    }

    @Override
    protected void entityInit() {
    }

    @Override
    public void onUpdate() {
        super.onUpdate();
        if (!this.world.isRemote) {
            // Если под креслом сломали блок или нет пассажиров долгое время — удаляем сущность
            if (this.chairPos != null && this.world.isAirBlock(this.chairPos)) {
                this.setDead();
            } else if (this.getPassengers().isEmpty() && this.ticksExisted > 20) {
                this.setDead();
            }
        }
    }

    @Override
    public double getMountedYOffset() {
        return 0.1D;
    }

    @Override
    protected boolean canFitPassenger(Entity passenger) {
        return this.getPassengers().isEmpty();
    }

    @Override
    public boolean processInitialInteract(EntityPlayer player, EnumHand hand) {
        if (!this.world.isRemote && this.getPassengers().isEmpty()) {
            player.startRiding(this);
        }
        return true;
    }

    @Override
    public boolean attackEntityFrom(DamageSource source, float amount) {
        if (!this.world.isRemote) {
            this.setDead();
            return true;
        }
        return false;
    }

    @Override
    protected void readEntityFromNBT(NBTTagCompound compound) {
        if (compound.hasKey("ChairX")) {
            this.chairPos = new BlockPos(
                compound.getInteger("ChairX"),
                compound.getInteger("ChairY"),
                compound.getInteger("ChairZ")
            );
        }
    }

    @Override
    protected void writeEntityToNBT(NBTTagCompound compound) {
        if (this.chairPos != null) {
            compound.setInteger("ChairX", this.chairPos.getX());
            compound.setInteger("ChairY", this.chairPos.getY());
            compound.setInteger("ChairZ", this.chairPos.getZ());
        }
    }
}
```
