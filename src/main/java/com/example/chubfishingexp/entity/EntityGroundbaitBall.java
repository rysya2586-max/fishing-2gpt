package com.example.chubfishingexp.entity;

import com.example.chubfishingexp.system.ChubFishingCompleteSystem;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;

public class EntityGroundbaitBall extends EntityThrowable {

    public EntityGroundbaitBall(World world) {
        super(world);
    }

    public EntityGroundbaitBall(World world, EntityLivingBase thrower) {
        super(world, thrower);
    }

    @Override
    protected void func_70184_a(RayTraceResult hit) {
        if (!this.field_70170_p.field_72995_K
            && this.func_85052_h() instanceof EntityPlayer) {
            BlockPos impact = new BlockPos(
                this.field_70165_t,
                this.field_70163_u,
                this.field_70161_v
            );
            ChubFishingCompleteSystem.dropGroundbaitAtSpot(
                this.field_70170_p,
                (EntityPlayer)this.func_85052_h(),
                impact
            );
        }
        this.func_70106_y();
    }
}
