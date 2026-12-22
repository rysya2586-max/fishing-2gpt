
package com.example.chubfishingexp.item;

import com.example.chubfishingexp.entity.EntityIzhPlaneta2;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

/**
 * Предмет для спавна мотоцикла Иж Планета 2 с коляской.
 */
public class ItemIzhPlaneta2 extends Item {

    public ItemIzhPlaneta2() {
        this.setUnlocalizedName("izh_planeta_2_sidecar");
        this.setRegistryName("izh_planeta_2_sidecar");
        this.setMaxStackSize(1);
        this.setCreativeTab(CreativeTabs.TRANSPORTATION);
    }

    @Override
    public EnumActionResult onItemUse(EntityPlayer player, World worldIn, BlockPos pos, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
        ItemStack stack = player.getHeldItem(hand);

        if (!worldIn.isRemote) {
            BlockPos spawnPos = pos.offset(facing);
            double x = spawnPos.getX() + 0.5D;
            double y = spawnPos.getY() + 0.1D;
            double z = spawnPos.getZ() + 0.5D;

            EntityIzhPlaneta2 moto = new EntityIzhPlaneta2(worldIn, x, y, z);
            // Поворачиваем мотоцикл так же, как смотрит игрок
            moto.rotationYaw = player.rotationYaw;
            moto.prevRotationYaw = player.rotationYaw;

            worldIn.spawnEntity(moto);

            if (!player.capabilities.isCreativeMode) {
                stack.shrink(1);
            }
        }

        return EnumActionResult.SUCCESS;
    }
}
