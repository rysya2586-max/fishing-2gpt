/*
 * Decompiled with CFR 0.152.
 *
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.item.EntityBoat
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.EnumParticleTypes
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.world.World
 */
package com.example.chubfishingexp.entity;

import com.example.chubfishingexp.client.sound.ChubFishingAllSoundsBundle;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityBoat;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.world.World;

public class EntityIzhPlaneta2
extends EntityBoat {
    private boolean running = true;
    private float fuel = 18.0f;

    public EntityIzhPlaneta2(World world) {
        super(world);
        this.func_70105_a(1.75f, 1.35f);
    }

    public boolean func_184230_a(EntityPlayer player, EnumHand hand) {
        if (!this.field_70170_p.field_72995_K && !this.func_184207_aI()) {
            player.func_184220_m((Entity)this);
            return true;
        }
        return super.func_184230_a(player, hand);
    }

    public boolean isRunning() {
        return this.running && this.fuel > 0.0f;
    }

    public float getFuel() {
        return this.fuel;
    }

    public void setFuel(float fuel) {
        this.fuel = Math.max(0.0f, Math.min(18.0f, fuel));
        this.running = this.fuel > 0.0f;
    }

    public void func_70071_h_() {
        boolean moving;
        super.func_70071_h_();
        boolean bl = moving = Math.abs(this.field_70159_w) + Math.abs(this.field_70179_y) > 0.025;
        if (!this.field_70170_p.field_72995_K) {
            if (this.isRunning() && moving && this.func_184207_aI()) {
                this.fuel = Math.max(0.0f, this.fuel - 0.0025f);
                if (this.fuel <= 0.0f) {
                    this.running = false;
                }
            }
        } else if (this.isRunning() && (moving || this.field_70173_aa % 35 == 0)) {
            double backX = -Math.sin(Math.toRadians(this.field_70177_z));
            double backZ = Math.cos(Math.toRadians(this.field_70177_z));
            this.field_70170_p.func_175688_a(EnumParticleTypes.SMOKE_NORMAL, this.field_70165_t + backX * 0.7, this.field_70163_u + 0.95, this.field_70161_v + backZ * 0.7, backX * 0.015, 0.035, backZ * 0.015, new int[0]);
            if (this.field_70173_aa % 80 == 0) {
                this.field_70170_p.func_184134_a(this.field_70165_t, this.field_70163_u, this.field_70161_v, ChubFishingAllSoundsBundle.ActionSound.MOTO_IDLE.event, SoundCategory.NEUTRAL, 0.42f, 0.92f + this.field_70146_Z.nextFloat() * 0.16f, false);
            }
        }
    }

    protected void func_70014_b(NBTTagCompound compound) {
        super.func_70014_b(compound);
        compound.func_74776_a("IzhFuel", this.fuel);
        compound.func_74757_a("IzhRunning", this.running);
    }

    protected void func_70037_a(NBTTagCompound compound) {
        super.func_70037_a(compound);
        float f = this.fuel = compound.func_74764_b("IzhFuel") ? compound.func_74760_g("IzhFuel") : 18.0f;
        this.running = compound.func_74764_b("IzhRunning") ? compound.func_74767_n("IzhRunning") : this.fuel > 0.0f;
    }
}
