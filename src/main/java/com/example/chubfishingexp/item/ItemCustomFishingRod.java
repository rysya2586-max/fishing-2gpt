package com.example.chubfishingexp.item;

import com.example.chubfishingexp.client.sound.ChubFishingAllSoundsBundle;
import com.example.chubfishingexp.system.ChubFishingExpansionSystem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.material.Material;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;

public class ItemCustomFishingRod extends Item {

    public ItemCustomFishingRod() {
        this.func_77625_d(1);
        this.func_77656_e(640);
    }

    @Override
    public ActionResult<ItemStack> func_77659_a(World world, EntityPlayer player, EnumHand hand) {
        ItemStack stack = player.func_184586_b(hand);
        if (!world.field_72995_K) {
            BlockPos waterTarget = getWaterTarget(player);
            if (!ChubFishingExpansionSystem.getFishingCast(player) && waterTarget == null) {
                player.func_146105_b(new TextComponentString(
                    "\u041d\u0430\u0432\u0435\u0434\u0438 \u0443\u0434\u043e\u0447\u043a\u0443 \u043d\u0430 \u0432\u043e\u0434\u0443 \u0438 \u0437\u0430\u0431\u0440\u043e\u0441\u044c \u0441\u043d\u0430\u0441\u0442\u044c."
                ), true);
                return new ActionResult<ItemStack>(EnumActionResult.SUCCESS, stack);
            }
            boolean feeder = this.getRegistryName() != null
                && this.getRegistryName().func_110623_a().contains("feeder");
            boolean cast = ChubFishingExpansionSystem.toggleFishingCast(player, feeder, waterTarget);
            if (cast) {
                ChubFishingAllSoundsBundle.playAction(
                    player,
                    ChubFishingAllSoundsBundle.ActionSound.CAST_ROD,
                    0.9f,
                    1.0f
                );
                player.func_146105_b(new TextComponentString(
                    feeder
                        ? "\u0424\u0438\u0434\u0435\u0440 \u0437\u0430\u0431\u0440\u043e\u0448\u0435\u043d. \u0416\u0434\u0438 \u0441\u0438\u0433\u043d\u0430\u043b\u0430 \u043a\u0432\u0438\u0432\u0435\u0440\u0442\u0438\u043f\u0430."
                        : "\u0421\u043d\u0430\u0441\u0442\u044c \u0437\u0430\u0431\u0440\u043e\u0448\u0435\u043d\u0430. \u0416\u0434\u0438 \u043f\u043e\u043a\u043b\u0451\u0432\u043a\u0438."
                ), true);
            } else {
                ChubFishingAllSoundsBundle.playAction(
                    player,
                    ChubFishingAllSoundsBundle.ActionSound.REEL_TURN,
                    0.7f,
                    0.9f
                );
                stack.func_77972_a(1, player);
            }
        }
        return new ActionResult<ItemStack>(EnumActionResult.SUCCESS, stack);
    }

    private static BlockPos getWaterTarget(EntityPlayer player) {
        RayTraceResult target = player.func_174822_a(32.0D, 1.0F);
        if (target == null
            || target.field_72313_a != RayTraceResult.Type.BLOCK
            || player.field_70170_p.func_180495_p(target.func_178782_a()).func_185904_a() != Material.WATER) {
            return null;
        }
        return target.func_178782_a();
    }
}
