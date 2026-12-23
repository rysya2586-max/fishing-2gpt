/*
 * Decompiled with CFR 0.152.
 *
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.world.World
 */
package com.example.chubfishingexp.entity;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.world.World;

public class EntityRodRest
extends Entity {
    private ItemStack storedRod = ItemStack.field_190927_a;

    public EntityRodRest(World world) {
        super(world);
        this.func_70105_a(0.8f, 1.8f);
    }

    protected void func_70088_a() {
    }

    public AxisAlignedBB func_70046_E() {
        return this.func_174813_aQ();
    }

    protected void func_70037_a(NBTTagCompound compound) {
        if (compound.func_150297_b("StoredRod", 10)) {
            this.storedRod = new ItemStack(compound.func_74775_l("StoredRod"));
        }
    }

    protected void func_70014_b(NBTTagCompound compound) {
        if (!this.storedRod.func_190926_b()) {
            compound.func_74782_a("StoredRod", (NBTBase)this.storedRod.func_77955_b(new NBTTagCompound()));
        }
    }

    public void setStoredRod(ItemStack stack) {
        this.storedRod = stack == null ? ItemStack.field_190927_a : stack.func_77946_l();
    }

    public ItemStack getStoredRod() {
        return this.storedRod;
    }

    public boolean func_184230_a(EntityPlayer player, EnumHand hand) {
        if (!this.field_70170_p.field_72995_K && !this.storedRod.func_190926_b()) {
            if (!player.field_71071_by.func_70441_a(this.storedRod.func_77946_l())) {
                this.func_70099_a(this.storedRod.func_77946_l(), 0.0f);
            }
            this.storedRod = ItemStack.field_190927_a;
            this.func_70106_y();
            return true;
        }
        return false;
    }
}
