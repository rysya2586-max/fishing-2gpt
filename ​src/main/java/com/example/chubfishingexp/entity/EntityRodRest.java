
package com.example.chubfishingexp.entity;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumHand;
import net.minecraft.world.World;

/**
 * Исправленная сущность подставки под удочку для Minecraft 1.12.2 Forge.
 * Позволяет ставить и забирать удочку без багов и потери предметов.
 */
public class EntityRodRest extends Entity {

    private static final DataParameter<ItemStack> STORED_ROD =
            EntityDataManager.createKey(EntityRodRest.class, DataSerializers.ITEM_STACK);

    public EntityRodRest(World worldIn) {
        super(worldIn);
        this.setSize(0.6F, 0.8F);
        this.preventEntitySpawning = true;
    }

    public EntityRodRest(World worldIn, double x, double y, double z) {
        this(worldIn);
        this.setPosition(x, y, z);
    }

    @Override
    protected void entityInit() {
        this.dataManager.register(STORED_ROD, ItemStack.EMPTY);
    }

    @Override
    public boolean canBeCollidedWith() {
        return !this.isDead;
    }

    @Override
    public boolean processInitialInteract(EntityPlayer player, EnumHand hand) {
        if (this.world.isRemote) {
            return true;
        }

        ItemStack held = player.getHeldItem(hand);
        ItemStack stored = this.getStoredRod();

        if (stored.isEmpty() && !held.isEmpty()) {
            // Кладем удочку на подставку
            this.setStoredRod(held.copy());
            held.shrink(1);
            return true;
        } else if (!stored.isEmpty()) {
            // Забираем удочку обратно в инвентарь или выбрасываем рядом
            if (!player.inventory.addItemStackToInventory(stored.copy())) {
                player.dropItem(stored.copy(), false);
            }
            this.setStoredRod(ItemStack.EMPTY);
            return true;
        }

        return false;
    }

    @Override
    public boolean attackEntityFrom(DamageSource source, float amount) {
        if (!this.world.isRemote && !this.isDead) {
            ItemStack stored = this.getStoredRod();
            if (!stored.isEmpty()) {
                this.entityDropItem(stored.copy(), 0.2F);
            }
            this.setDead();
            return true;
        }
        return false;
    }

    public ItemStack getStoredRod() {
        return this.dataManager.get(STORED_ROD);
    }

    public void setStoredRod(ItemStack stack) {
        this.dataManager.set(STORED_ROD, stack == null ? ItemStack.EMPTY : stack);
    }

    @Override
    protected void readEntityFromNBT(NBTTagCompound compound) {
        if (compound.hasKey("StoredRod")) {
            this.setStoredRod(new ItemStack(compound.getCompoundTag("StoredRod")));
        }
    }

    @Override
    protected void writeEntityToNBT(NBTTagCompound compound) {
        ItemStack stored = this.getStoredRod();
        if (!stored.isEmpty()) {
            compound.setTag("StoredRod", stored.writeToNBT(new NBTTagCompound()));
        }
    }
}
