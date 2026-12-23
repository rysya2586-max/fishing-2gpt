/*
 * Decompiled with CFR 0.152.
 *
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.ItemFishingRod
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 */
package com.example.chubfishingexp.block;

import com.example.chubfishingexp.entity.EntityFishingSeat;
import com.example.chubfishingexp.entity.EntityRodRest;
import com.example.chubfishingexp.item.ItemCustomFishingRod;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemFishingRod;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockFeederPlatform
extends Block {
    private static final AxisAlignedBB SHAPE = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.35, 1.0);

    public BlockFeederPlatform() {
        super(Material.field_151575_d);
        this.func_149711_c(1.2f);
    }

    public boolean func_149662_c(IBlockState state) {
        return false;
    }

    public boolean func_149686_d(IBlockState state) {
        return false;
    }

    @Nullable
    public AxisAlignedBB func_185496_a(IBlockState state, IBlockAccess source, BlockPos pos) {
        return SHAPE;
    }

    public boolean func_180639_a(World world, BlockPos pos, IBlockState state, EntityPlayer player, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
        if (world.field_72995_K) {
            return true;
        }
        if (player.func_184586_b(hand).func_77973_b() instanceof ItemFishingRod
            || player.func_184586_b(hand).func_77973_b() instanceof ItemCustomFishingRod) {
            EntityRodRest rest = new EntityRodRest(world);
            rest.func_70107_b((float)pos.func_177958_n() + hitX, (double)pos.func_177956_o() + 0.35, (float)pos.func_177952_p() + hitZ);
            rest.setStoredRod(player.func_184586_b(hand));
            world.func_72838_d((Entity)rest);
            player.func_184586_b(hand).func_190918_g(1);
        } else if (!player.func_184218_aH()) {
            EntityFishingSeat seat = new EntityFishingSeat(world);
            seat.func_70107_b((double)pos.func_177958_n() + 0.5, (double)pos.func_177956_o() + 0.25, (double)pos.func_177952_p() + 0.5);
            world.func_72838_d((Entity)seat);
            player.func_184220_m((Entity)seat);
        }
        return true;
    }
}
