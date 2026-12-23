/*
 * Decompiled with CFR 0.152.
 *
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.entity.EntityPlayerSP
 *  net.minecraft.client.gui.GuiButton
 *  net.minecraft.client.gui.GuiScreen
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.model.ModelRenderer
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.block.model.ModelResourceLocation
 *  net.minecraft.client.renderer.tileentity.TileEntityItemStackRenderer
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Items
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemFishingRod
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.util.ActionResult
 *  net.minecraft.util.EnumActionResult
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.EnumParticleTypes
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.util.text.ITextComponent
 *  net.minecraft.util.text.TextComponentString
 *  net.minecraft.world.World
 *  net.minecraftforge.client.event.ModelRegistryEvent
 *  net.minecraftforge.client.event.RenderGameOverlayEvent$Text
 *  net.minecraftforge.client.model.ModelLoader
 *  net.minecraftforge.event.RegistryEvent$Register
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$Phase
 *  net.minecraftforge.fml.common.gameevent.TickEvent$PlayerTickEvent
 *  net.minecraftforge.fml.common.network.ByteBufUtils
 *  net.minecraftforge.fml.common.network.NetworkRegistry
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler
 *  net.minecraftforge.fml.common.network.simpleimpl.MessageContext
 *  net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper
 *  net.minecraftforge.fml.common.registry.GameRegistry
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 *  net.minecraftforge.registries.IForgeRegistryEntry
 */
package com.example.chubfishingexp.system;

import com.example.chubfishingexp.ChubFishingExpansionMod;
import com.example.chubfishingexp.EntityChub;
import com.example.chubfishingexp.client.ChubFishing3DModelsBundle;
import com.example.chubfishingexp.client.models.ChubFishingHdModelsSuite;
import com.example.chubfishingexp.client.sound.ChubFishingAllSoundsBundle;
import com.example.chubfishingexp.entity.EntityIzhPlaneta2;
import com.example.chubfishingexp.item.ItemCustomFishingRod;
import io.netty.buffer.ByteBuf;
import java.io.IOException;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.tileentity.TileEntityItemStackRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.registries.IForgeRegistryEntry;

@Mod.EventBusSubscriber(modid="chubfishing_exp")
public final class ChubFishingExpansionSystem {
    public static final String MODID = "chubfishing_exp";
    private static final String NBT_FIGHT = "ChubFightState";
    private static final String NBT_MOTO = "ChubIzhPlaneta2Sidecar";
    private static final String NBT_FISHING_CAST = "ChubFishingCast";
    private static final Map<Long, GroundbaitZone> ZONES = new HashMap<Long, GroundbaitZone>();
    private static final List<Item> NEW_ITEMS = new ArrayList<Item>();
    private static final SimpleNetworkWrapper NETWORK = NetworkRegistry.INSTANCE.newSimpleChannel("cfexp_vehicle");
    private static boolean initialized;
    public static final Map<ExpansionItemKind, Item> ITEMS;

    private ChubFishingExpansionSystem() {
    }

    public static FightState getFight(EntityPlayer player) {
        return FightState.fromNbt(player.getEntityData().func_74775_l(NBT_FIGHT));
    }

    public static void saveFight(EntityPlayer player, FightState state) {
        player.getEntityData().func_74782_a(NBT_FIGHT, (NBTBase)state.toNbt());
    }

    public static boolean toggleFishingCast(EntityPlayer player, boolean feeder) {
        return ChubFishingExpansionSystem.toggleFishingCast(player, feeder, player.func_180425_c());
    }

    public static boolean toggleFishingCast(EntityPlayer player, boolean feeder, BlockPos target) {
        NBTTagCompound cast = player.getEntityData().func_74775_l(NBT_FISHING_CAST);
        if (cast.func_74767_n("active")) {
            cast.func_74757_a("active", false);
            player.getEntityData().func_74782_a(NBT_FISHING_CAST, (NBTBase)cast);
            FightState fight = ChubFishingExpansionSystem.getFight(player);
            fight.active = false;
            fight.biteAlert = false;
            ChubFishingExpansionSystem.saveFight(player, fight);
            return false;
        }
        long now = player.field_70170_p.func_82737_E();
        cast.func_74757_a("active", true);
        cast.func_74757_a("feeder", feeder);
        cast.func_74768_a("fishEntityId", 0);
        BlockPos castPosition = target == null ? player.func_180425_c() : target;
        cast.func_74768_a("castX", castPosition.func_177958_n());
        cast.func_74768_a("castY", castPosition.func_177956_o());
        cast.func_74768_a("castZ", castPosition.func_177952_p());
        cast.func_74772_a("nextBite", now + ChubFishingExpansionSystem.nextBiteDelay(player, castPosition));
        cast.func_74772_a("biteDeadline", 0L);
        player.getEntityData().func_74782_a(NBT_FISHING_CAST, (NBTBase)cast);
        return true;
    }

    public static boolean getFishingCast(EntityPlayer player) {
        return player.getEntityData().func_74775_l(NBT_FISHING_CAST).func_74767_n("active");
    }

    private static BlockPos getFishingCastPosition(EntityPlayer player) {
        NBTTagCompound cast = player.getEntityData().func_74775_l(NBT_FISHING_CAST);
        if (cast.func_74764_b("castX") && cast.func_74764_b("castY") && cast.func_74764_b("castZ")) {
            return new BlockPos(
                cast.func_74762_e("castX"),
                cast.func_74762_e("castY"),
                cast.func_74762_e("castZ")
            );
        }
        return player.func_180425_c();
    }

    public static MotoState getMoto(EntityPlayer player) {
        return MotoState.fromNbt(player.getEntityData().func_74775_l(NBT_MOTO));
    }

    public static void saveMoto(EntityPlayer player, MotoState state) {
        player.getEntityData().func_74782_a(NBT_MOTO, (NBTBase)state.toNbt());
    }

    private static long nextBiteDelay(EntityPlayer player) {
        return ChubFishingExpansionSystem.nextBiteDelay(
            player,
            ChubFishingExpansionSystem.getFishingCastPosition(player)
        );
    }

    private static long nextBiteDelay(EntityPlayer player, BlockPos castPosition) {
        float attraction = ChubFishingCompleteSystem.getFeedAttraction(
            player.field_70170_p,
            castPosition
        );
        long baseDelay = 100L + player.field_70146_Z.nextInt(220);
        return Math.max(50L, (long)(baseDelay / attraction));
    }

    public static void startBite(EntityPlayer player, String species, float weightKg, int lengthCm, float distMeters, boolean feeder) {
        FightState state = ChubFishingExpansionSystem.getFight(player);
        state.active = false;
        state.biteAlert = true;
        state.speciesName = species;
        state.weightKg = weightKg;
        state.lengthCm = lengthCm;
        state.distanceMeters = Math.max(4.0f, distMeters);
        state.quiverDip = feeder;
        state.floatSubmerged = !feeder;
        state.fishPull = MathHelper.func_76131_a((float)(weightKg / 6.0f), (float)0.15f, (float)0.95f);
        ChubFishingExpansionSystem.saveFight(player, state);
        ChubFishingAllSoundsBundle.playAction(player, feeder ? ChubFishingAllSoundsBundle.ActionSound.BITE_QUIVERTIP : ChubFishingAllSoundsBundle.ActionSound.BITE_FLOAT, 1.0f, 1.0f);
    }

    public static String strikeAndHook(EntityPlayer player) {
        FightState state = ChubFishingExpansionSystem.getFight(player);
        if (!state.biteAlert) {
            return "\u041f\u043e\u043a\u043b\u0451\u0432\u043a\u0438 \u0435\u0449\u0451 \u043d\u0435\u0442 \u2014 \u0436\u0434\u0438 \u0437\u0430\u0433\u0438\u0431 \u043a\u0432\u0438\u0432\u0435\u0440\u0442\u0438\u043f\u0430 \u0438\u043b\u0438 \u0443\u0445\u043e\u0434 \u043f\u043e\u043f\u043b\u0430\u0432\u043a\u0430.";
        }
        state.biteAlert = false;
        state.quiverDip = false;
        state.floatSubmerged = false;
        state.active = true;
        state.lineTension = 0.35f;
        ChubFishingExpansionSystem.saveFight(player, state);
        return String.format(Locale.ROOT, "\u041f\u043e\u0434\u0441\u0435\u0447\u043a\u0430! \u041d\u0430 \u043a\u0440\u044e\u0447\u043a\u0435 %s (%.2f \u043a\u0433, %d \u0441\u043c) \u2014 \u043a\u0440\u0443\u0442\u0438 \u043a\u0430\u0442\u0443\u0448\u043a\u0443!", state.speciesName, Float.valueOf(state.weightKg), state.lengthCm);
    }

    public static String reelInStep(EntityPlayer player, RodCatalog rod, float dragRelease, boolean autoLandingNet) {
        FightState state = ChubFishingExpansionSystem.getFight(player);
        if (!state.active) {
            return "";
        }
        float surge = 0.04f + player.func_70681_au().nextFloat() * state.fishPull * 0.14f;
        float relief = dragRelease * 0.12f;
        state.lineTension = MathHelper.func_76131_a((float)(state.lineTension + surge - relief), (float)0.05f, (float)1.05f);
        if (state.lineTension >= 1.0f) {
            state.active = false;
            ChubFishingExpansionSystem.saveFight(player, state);
            return "\u041e\u0431\u0440\u044b\u0432! " + state.speciesName + " (" + state.weightKg + " \u043a\u0433, " + state.lengthCm + " \u0441\u043c) \u0443\u0448\u0451\u043b.";
        }
        float reelMeters = (1.8f + rod.sensitivity * 0.9f) * (1.0f - state.lineTension * 0.45f);
        state.distanceMeters = Math.max(0.0f, state.distanceMeters - reelMeters);
        if (state.distanceMeters <= 1.2f) {
            state.active = false;
            ChubFishingExpansionSystem.saveFight(player, state);
            String note = autoLandingNet ? " (\u043f\u0440\u0438\u043d\u044f\u0442 \u0430\u0432\u0442\u043e-\u043f\u043e\u0434\u0441\u0430\u0447\u0435\u043a\u043e\u043c)" : " (\u043f\u0440\u0438\u043d\u044f\u0442 \u0432 \u043f\u043e\u0434\u0441\u0430\u0447\u0435\u043a)";
            return String.format(Locale.ROOT, "\u0422\u0440\u043e\u0444\u0435\u0439 \u043d\u0430 \u0431\u0435\u0440\u0435\u0433\u0443: %s \u2014 %.2f \u043a\u0433, %d \u0441\u043c%s", state.speciesName, Float.valueOf(state.weightKg), state.lengthCm, note);
        }
        ChubFishingExpansionSystem.saveFight(player, state);
        return String.format(Locale.ROOT, "\u041f\u043e\u0434\u043c\u043e\u0442\u043a\u0430: %.1f \u043c | \u041d\u0430\u0433\u0440\u0443\u0437\u043a\u0430 %.0f%%", Float.valueOf(state.distanceMeters), Float.valueOf(state.lineTension * 100.0f));
    }

    public static void addGroundbaitZone(World world, BlockPos pos, float power, long durationTicks) {
        if (world.field_72995_K) {
            return;
        }
        long key = pos.func_177986_g();
        GroundbaitZone zone = ZONES.get(key);
        if (zone == null) {
            ZONES.put(key, new GroundbaitZone(pos, MathHelper.func_76131_a((float)(0.35f * power), (float)0.2f, (float)1.0f), world.func_82737_E() + durationTicks));
        } else {
            zone.density = MathHelper.func_76131_a((float)(zone.density + 0.25f * power), (float)0.2f, (float)1.0f);
            zone.expiresTick = Math.max(zone.expiresTick, world.func_82737_E() + durationTicks);
        }
    }

    public static String readSonarOverlay(World world, BlockPos pos) {
        GroundbaitZone zone = ZONES.get(pos.func_177986_g());
        float density = zone != null && zone.expiresTick > world.func_82737_E() ? zone.density : 0.18f;
        int depth = 2 + Math.abs(pos.func_177958_n() * 31 + pos.func_177952_p() * 17) % 7;
        int marks = Math.max(1, Math.round(density * 8.0f));
        return String.format(Locale.ROOT, "\u042d\u0445\u043e\u043b\u043e\u0442: \u0433\u043b\u0443\u0431\u0438\u043d\u0430 %d \u043c | \u0420\u044b\u0431\u044b \u0432 \u043f\u044f\u0442\u043d\u0435: %d \u0434\u0443\u0433 (%.0f%%)", depth, marks, Float.valueOf(density * 100.0f));
    }

    public static boolean storeRodInSidecar(EntityPlayer player, ItemStack stack) {
        if (stack.func_190926_b()) {
            return false;
        }
        MotoState moto = ChubFishingExpansionSystem.getMoto(player);
        if (moto.sidecarRods.size() >= 6) {
            return false;
        }
        moto.sidecarRods.add(stack.func_77946_l());
        stack.func_190918_g(1);
        ChubFishingExpansionSystem.saveMoto(player, moto);
        return true;
    }

    public static void refuelMoto(EntityPlayer player, float liters) {
        MotoState moto = ChubFishingExpansionSystem.getMoto(player);
        moto.fuelLiters = MathHelper.func_76131_a((float)(moto.fuelLiters + liters), (float)0.0f, (float)moto.maxFuelLiters);
        moto.engineRunning = moto.fuelLiters > 0.0f;
        ChubFishingExpansionSystem.saveMoto(player, moto);
    }

    public static void initialize() {
        if (initialized) {
            return;
        }
        initialized = true;
        NETWORK.registerMessage(ActionHandler.class, ActionMessage.class, 0, Side.SERVER);
        NETWORK.registerMessage(StateHandler.class, StateMessage.class, 1, Side.CLIENT);
        for (ExpansionItemKind kind : ExpansionItemKind.values()) {
            Item item = kind == ExpansionItemKind.ROD_MIKADO_PRINCESS ? ChubFishingExpansionMod.MIKADO_ROD : (kind.name().startsWith("ROD_") ? new ItemCustomFishingRod().func_77656_e(480) : (kind == ExpansionItemKind.SONAR_CLIP_MODULE || kind == ExpansionItemKind.IZH_PLANETA_2_SIDECAR ? (kind == ExpansionItemKind.IZH_PLANETA_2_SIDECAR ? new MotorcycleItem() : new MenuItem()) : new Item()));
            if (kind != ExpansionItemKind.ROD_MIKADO_PRINCESS) {
                item.func_77655_b("chubfishing_exp." + kind.regName());
                item.func_77637_a(ChubFishingExpansionMod.TAB);
                item.setRegistryName(MODID, kind.regName());
                item.func_77625_d(kind == ExpansionItemKind.IZH_PLANETA_2_SIDECAR ? 1 : 16);
                NEW_ITEMS.add(item);
            }
            ITEMS.put(kind, item);
        }
    }

    @SubscribeEvent
    public static void onRegisterItems(RegistryEvent.Register<Item> event) {
        Item moto;
        if (!NEW_ITEMS.isEmpty()) {
            event.getRegistry().registerAll((IForgeRegistryEntry[])NEW_ITEMS.toArray(new Item[0]));
        }
        if ((moto = ITEMS.get((Object)ExpansionItemKind.IZH_PLANETA_2_SIDECAR)) != null) {
            GameRegistry.addShapedRecipe((ResourceLocation)new ResourceLocation(MODID, "izh_planeta_2_sidecar"), null, (ItemStack)new ItemStack(moto), (Object[])new Object[]{"ILI", "WCW", "IRI", Character.valueOf('I'), Items.field_151042_j, Character.valueOf('L'), Items.field_151116_aA, Character.valueOf('W'), Items.field_151133_ar, Character.valueOf('C'), Item.func_150898_a((Block)Blocks.field_150486_ae), Character.valueOf('R'), Items.field_151137_ax});
        }
    }

    @SubscribeEvent
    @SideOnly(value=Side.CLIENT)
    public static void onRegisterModels(ModelRegistryEvent event) {
        ExpansionRenderer renderer = new ExpansionRenderer();
        for (Item item : ITEMS.values()) {
            ModelLoader.setCustomModelResourceLocation((Item)item, (int)0, (ModelResourceLocation)new ModelResourceLocation(item.getRegistryName(), "inventory"));
            if (item == ITEMS.get((Object)ExpansionItemKind.IZH_PLANETA_2_SIDECAR)) {
                item.setTileEntityItemStackRenderer((TileEntityItemStackRenderer)renderer);
                continue;
            }
            ChubFishing3DModelsBundle.register(item, item.getRegistryName().func_110623_a());
        }
    }

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        boolean moving;
        if (event.phase != TickEvent.Phase.END) {
            return;
        }
        EntityPlayer player = event.player;
        World world = player.field_70170_p;
        ChubFishingExpansionSystem.updateFishingCast(player, world);
        MotoState moto = ChubFishingExpansionSystem.getMoto(player);
        boolean bl = moving = player.field_191988_bg != 0.0f || player.field_70702_br != 0.0f;
        if (moto.engineRunning && moto.fuelLiters > 0.0f && moving && !world.field_72995_K) {
            moto.fuelLiters = Math.max(0.0f, moto.fuelLiters - 0.004f);
            if (moto.fuelLiters == 0.0f) {
                moto.engineRunning = false;
            }

            moto.wheelAngle += 0.65f;
            ChubFishingExpansionSystem.saveMoto(player, moto);
        }
        if (world.field_72995_K && moto.engineRunning && moto.fuelLiters > 0.0f && (moving || world.func_82737_E() % 12L == 0L)) {
            double sx = player.field_70165_t - player.func_70040_Z().field_72450_a * 1.1;
            double sy = player.field_70163_u + 0.45;
            double sz = player.field_70161_v - player.func_70040_Z().field_72449_c * 1.1;
            world.func_175688_a(EnumParticleTypes.SMOKE_LARGE, sx, sy, sz, 0.0, 0.03, 0.0, new int[0]);
        }
        if (!world.field_72995_K && world.func_82737_E() % 60L == 0L) {
            long now = world.func_82737_E();
            ZONES.entrySet().removeIf(entry -> ((GroundbaitZone)entry.getValue()).expiresTick <= now);
            for (GroundbaitZone zone : ZONES.values()) {
                zone.density = MathHelper.func_76131_a((float)(zone.density + 0.04f), (float)0.0f, (float)1.0f);
                if (!(world.field_73012_v.nextFloat() < 0.35f)) continue;
                world.func_175688_a(EnumParticleTypes.SUSPENDED, (double)zone.pos.func_177958_n() + 0.5, (double)zone.pos.func_177956_o() + 0.2, (double)zone.pos.func_177952_p() + 0.5, (world.field_73012_v.nextDouble() - 0.5) * 0.15, 0.02, (world.field_73012_v.nextDouble() - 0.5) * 0.15, new int[0]);
            }
        }
        if (!world.field_72995_K && world.func_82737_E() % 10L == 0L && player instanceof EntityPlayerMP) {
            NETWORK.sendTo((IMessage)new StateMessage(ChubFishingExpansionSystem.getFight(player).toNbt(), moto.toNbt()), (EntityPlayerMP)player);
        }
    }

    private static void updateFishingCast(EntityPlayer player, World world) {
        if (world.field_72995_K) {
            return;
        }
        NBTTagCompound cast = player.getEntityData().func_74775_l(NBT_FISHING_CAST);
        if (!cast.func_74767_n("active")) {
            return;
        }
        Item mainHand = player.func_184614_ca().func_77973_b();
        Item offHand = player.func_184592_cb().func_77973_b();
        if (!(mainHand instanceof ItemCustomFishingRod) && !(offHand instanceof ItemCustomFishingRod)) {
            cast.func_74757_a("active", false);
            player.getEntityData().func_74782_a(NBT_FISHING_CAST, (NBTBase)cast);
            FightState stopped = ChubFishingExpansionSystem.getFight(player);
            stopped.active = false;
            stopped.biteAlert = false;
            ChubFishingExpansionSystem.saveFight(player, stopped);
            return;
        }

        FightState fight = ChubFishingExpansionSystem.getFight(player);
        long now = world.func_82737_E();
        if (fight.active) {
            return;
        }
        if (fight.biteAlert) {
            if (now < cast.func_74763_f("biteDeadline")) {
                return;
            }
            fight.biteAlert = false;
            fight.quiverDip = false;
            fight.floatSubmerged = false;
            ChubFishingExpansionSystem.saveFight(player, fight);
            ChubFishingAllSoundsBundle.playAction(
                player,
                ChubFishingAllSoundsBundle.ActionSound.FISH_ESCAPE,
                0.65f,
                1.0f
            );
            cast.func_74768_a("fishEntityId", 0);
            cast.func_74772_a("nextBite", now + ChubFishingExpansionSystem.nextBiteDelay(player));
            player.getEntityData().func_74782_a(NBT_FISHING_CAST, (NBTBase)cast);
            return;
        }
        if (now < cast.func_74763_f("nextBite")) {
            return;
        }

        ChubFishingCompleteSystem.RigConfig rig = ChubFishingCompleteSystem.getRig(player);
        ArrayList<ChubFishingCompleteSystem.FishSpecies> candidates =
            new ArrayList<ChubFishingCompleteSystem.FishSpecies>();
        for (ChubFishingCompleteSystem.FishSpecies species : ChubFishingCompleteSystem.FishSpecies.values()) {
            if (species.baits.contains(rig.bait)) {
                candidates.add(species);
            }
        }
        if (candidates.isEmpty()) {
            cast.func_74772_a("nextBite", now + ChubFishingExpansionSystem.nextBiteDelay(player));
            player.getEntityData().func_74782_a(NBT_FISHING_CAST, (NBTBase)cast);
            return;
        }

        BlockPos castPosition = ChubFishingExpansionSystem.getFishingCastPosition(player);
        double searchRadius = Math.max(12.0, rig.targetFeedMeters + 8.0);
        List<EntityChub> nearbyFish = world.func_72872_a(
            EntityChub.class,
            new net.minecraft.util.math.AxisAlignedBB(
                castPosition.func_177958_n() - searchRadius,
                castPosition.func_177956_o() - 8.0,
                castPosition.func_177952_p() - searchRadius,
                castPosition.func_177958_n() + 1.0 + searchRadius,
                castPosition.func_177956_o() + 8.0,
                castPosition.func_177952_p() + 1.0 + searchRadius
            )
        );
        ArrayList<EntityChub> eligibleFish = new ArrayList<EntityChub>();
        for (EntityChub fish : nearbyFish) {
            if (!fish.func_70090_H()) {
                continue;
            }
            for (ChubFishingCompleteSystem.FishSpecies candidate : candidates) {
                if (candidate.id.equals(fish.getFishSpecies())) {
                    eligibleFish.add(fish);
                    break;
                }
            }
        }
        if (eligibleFish.isEmpty()) {
            cast.func_74772_a("nextBite", now + ChubFishingExpansionSystem.nextBiteDelay(player));
            player.getEntityData().func_74782_a(NBT_FISHING_CAST, (NBTBase)cast);
            return;
        }
        EntityChub hookedFish = eligibleFish.get(player.field_70146_Z.nextInt(eligibleFish.size()));
        ChubFishingCompleteSystem.FishSpecies species = null;
        for (ChubFishingCompleteSystem.FishSpecies candidate : candidates) {
            if (candidate.id.equals(hookedFish.getFishSpecies())) {
                species = candidate;
                break;
            }
        }
        if (species == null) {
            cast.func_74772_a("nextBite", now + ChubFishingExpansionSystem.nextBiteDelay(player));
            player.getEntityData().func_74782_a(NBT_FISHING_CAST, (NBTBase)cast);
            return;
        }
        float weight = hookedFish.getWeightKg();
        int length = hookedFish.getLengthCm();
        cast.func_74768_a("fishEntityId", hookedFish.func_145782_y());
        int distance = Math.max(rig.targetFeedMeters, rig.clipMeters) + 4
            + player.field_70146_Z.nextInt(10);
        boolean feeder = cast.func_74767_n("feeder");
        ChubFishingExpansionSystem.startBite(player, species.title, weight, length, distance, feeder);
        cast.func_74772_a("biteDeadline", now + 100L);
        cast.func_74772_a("nextBite", now + ChubFishingExpansionSystem.nextBiteDelay(player));
        player.getEntityData().func_74782_a(NBT_FISHING_CAST, (NBTBase)cast);
    }

    @SideOnly(value=Side.CLIENT)
    public static void sendAction(int action) {
        NETWORK.sendToServer((IMessage)new ActionMessage(action));
    }

    @SideOnly(value=Side.CLIENT)
    public static void openComfortGui() {
        EntityPlayerSP player = Minecraft.func_71410_x().field_71439_g;
        if (player != null) {
            ChubFishingExpansionSystem.openMenu((EntityPlayer)player);
        }
    }

    @SubscribeEvent
    @SideOnly(value=Side.CLIENT)
    public static void onRenderOverlay(RenderGameOverlayEvent.Text event) {
        EntityPlayerSP player = Minecraft.func_71410_x().field_71439_g;
        if (player == null) {
            return;
        }
        FightState fight = ChubFishingExpansionSystem.getFight((EntityPlayer)player);
        MotoState moto = ChubFishingExpansionSystem.getMoto((EntityPlayer)player);
        if (fight.biteAlert) {
            event.getLeft().add(fight.quiverDip
                ? "\u00a7e[\u041a\u0412\u0418\u0412\u0415\u0420\u0422\u0418\u041f \u0414\u0410\u0401\u0422 \u0421\u0418\u0413\u041d\u0410\u041b!] \u00a7f\u041f\u043e\u0434\u0441\u0435\u043a\u0430\u0439!"
                : "\u00a7e[\u041f\u041e\u041a\u041b\u0401\u0412\u041a\u0410!] \u00a7f\u041f\u043e\u0434\u0441\u0435\u043a\u0430\u0439!");
        } else if (fight.active) {
            event.getLeft().add(String.format(Locale.ROOT, "\u00a7a\u0412\u044b\u0432\u0430\u0436\u0438\u0432\u0430\u043d\u0438\u0435: %s (%.2f \u043a\u0433, %d \u0441\u043c) | %.1f \u043c | \u041d\u0430\u0433\u0440\u0443\u0437\u043a\u0430: %.0f%%", fight.speciesName, Float.valueOf(fight.weightKg), fight.lengthCm, Float.valueOf(fight.distanceMeters), Float.valueOf(fight.lineTension * 100.0f)));
        } else if (ChubFishingExpansionSystem.getFishingCast(player)) {
            event.getLeft().add("\u00a77\u0424\u0438\u0434\u0435\u0440 \u0432 \u0442\u043e\u0447\u043a\u0435 | \u0416\u0434\u0438 \u0438 \u0441\u043b\u0435\u0434\u0438 \u0437\u0430 \u043a\u0432\u0438\u0432\u0435\u0440\u0442\u0438\u043f\u043e\u043c");
        }
        event.getLeft().add(String.format(Locale.ROOT, "\u00a77\u0418\u0416 \u041f\u043b\u0430\u043d\u0435\u0442\u0430-2: \u0431\u0435\u043d\u0437\u0438\u043d %.1f/%.1f \u043b | \u0423\u0434\u043e\u0447\u0435\u043a \u0432 \u043a\u043e\u043b\u044f\u0441\u043a\u0435: %d/6", Float.valueOf(moto.fuelLiters), Float.valueOf(moto.maxFuelLiters), moto.sidecarRods.size()));
    }

    private static void runAction(EntityPlayer player, int action) {
        switch (action) {
            case 1: {
                boolean hadBite = ChubFishingExpansionSystem.getFight((EntityPlayer)player).biteAlert;
                player.func_146105_b(
                    (ITextComponent)new TextComponentString(ChubFishingExpansionSystem.strikeAndHook(player)),
                    true
                );
                if (!hadBite) break;
                ChubFishingAllSoundsBundle.playAction(player, ChubFishingAllSoundsBundle.ActionSound.STRIKE_HOOK, 0.9f, 1.0f);
                break;
            }
            case 2: {
                FightState beforeReel = ChubFishingExpansionSystem.getFight(player);
                boolean wasReeling = beforeReel.active;
                Item rodItem = player.func_184614_ca().func_77973_b();
                RodCatalog rod = rodItem.getRegistryName() != null && rodItem.getRegistryName().func_110623_a().contains("feeder") ? RodCatalog.FEEDER_RIVER_100 : RodCatalog.MIKADO_PRINCESS;
                String result = ChubFishingExpansionSystem.reelInStep(player, rod, 0.45f, true);
                if (wasReeling && !result.isEmpty()) {
                    ChubFishingAllSoundsBundle.ActionSound sound = result.startsWith("\u041e\u0431\u0440\u044b\u0432!") ? ChubFishingAllSoundsBundle.ActionSound.LINE_SNAP : (result.startsWith("\u0422\u0440\u043e\u0444\u0435\u0439") ? ChubFishingAllSoundsBundle.ActionSound.LANDING_NET : ChubFishingAllSoundsBundle.ActionSound.REEL_TURN);
                    ChubFishingAllSoundsBundle.playAction(player, sound, 0.9f, 1.0f);
                    if (result.startsWith("\u041e\u0431\u0440\u044b\u0432!")) {
                        ChubFishingAllSoundsBundle.playAction(
                            player,
                            ChubFishingAllSoundsBundle.ActionSound.FISH_ESCAPE,
                            0.9f,
                            1.0f
                        );
                    }
                }
                if (result.isEmpty()) break;
                if (result.startsWith("\u0422\u0440\u043e\u0444\u0435\u0439")) {
                    String fishId = ChubFishingCompleteSystem.recordCustomCatch(
                        player,
                        beforeReel.speciesName,
                        beforeReel.weightKg,
                        beforeReel.lengthCm
                    );
                    if (fishId != null) {
                        ChubFishingAllSoundsBundle.playFishSearchAndCatch(player, fishId, true);
                    }
                    NBTTagCompound cast = player.getEntityData().func_74775_l(NBT_FISHING_CAST);
                    Entity caughtFish = player.field_70170_p.func_73045_a(cast.func_74762_e("fishEntityId"));
                    if (caughtFish instanceof EntityChub
                        && ((EntityChub)caughtFish).getFishSpecies().equals(fishId)) {
                        caughtFish.func_70106_y();
                    }
                    ChubFishingExpansionSystem.toggleFishingCast(player, false);
                }
                player.func_146105_b((ITextComponent)new TextComponentString(result), true);
                break;
            }
            case 3: {
                ChubFishingAllSoundsBundle.playAction(player, ChubFishingAllSoundsBundle.ActionSound.SONAR_SCAN, 0.9f, 1.0f);
                ChubFishingAllSoundsBundle.playFishSearchAndCatch(player, null, false);
                player.func_145747_a((ITextComponent)new TextComponentString(ChubFishingExpansionSystem.readSonarOverlay(player.field_70170_p, player.func_180425_c())));
                break;
            }
            case 4: {
                ChubFishingExpansionSystem.refuelMoto(player, 5.0f);
                ChubFishingAllSoundsBundle.playAction(player, ChubFishingAllSoundsBundle.ActionSound.MOTO_REFUEL, 0.9f, 1.0f);
                player.func_145747_a((ITextComponent)new TextComponentString("\u0411\u0430\u043a \u0418\u0416 \u041f\u043b\u0430\u043d\u0435\u0442\u0430-2 \u043f\u043e\u043f\u043e\u043b\u043d\u0435\u043d \u043d\u0430 5 \u043b."));
                break;
            }
            case 5: {
                boolean stored = ChubFishingExpansionSystem.storeRodInSidecar(player, player.func_184614_ca());
                if (stored) {
                    ChubFishingAllSoundsBundle.playAction(player, ChubFishingAllSoundsBundle.ActionSound.SIDECAR_STORE, 0.9f, 1.0f);
                }
                player.func_145747_a((ITextComponent)new TextComponentString(stored ? "\u0423\u0434\u043e\u0447\u043a\u0430 \u0443\u043b\u043e\u0436\u0435\u043d\u0430 \u0432 \u043a\u043e\u043b\u044f\u0441\u043a\u0443." : "\u041a\u043e\u043b\u044f\u0441\u043a\u0430 \u043f\u043e\u043b\u043d\u0430 \u0438\u043b\u0438 \u0432 \u0440\u0443\u043a\u0435 \u043f\u0443\u0441\u0442\u043e."));
                break;
            }
            case 6: {
                ChubFishingExpansionSystem.addGroundbaitZone(player.field_70170_p, player.func_180425_c(), 1.35f, 3600L);
                ChubFishingAllSoundsBundle.playAction(player, ChubFishingAllSoundsBundle.ActionSound.GROUNDBAIT_THROW, 0.9f, 1.0f);
                player.func_145747_a((ITextComponent)new TextComponentString("\u0422\u043e\u0447\u043a\u0430 \u0437\u0430\u043a\u043e\u0440\u043c\u043b\u0435\u043d\u0430, \u0440\u044b\u0431\u0430 \u043f\u043e\u0434\u0445\u043e\u0434\u0438\u0442 \u0431\u044b\u0441\u0442\u0440\u0435\u0435."));
                break;
            }
        }
    }

    @SideOnly(value=Side.CLIENT)
    private static void openMenu(EntityPlayer player) {
        Minecraft.func_71410_x().func_147108_a((GuiScreen)new ComfortMenuGui(player));
    }

    static {
        ITEMS = new EnumMap<ExpansionItemKind, Item>(ExpansionItemKind.class);
    }

    @SideOnly(value=Side.CLIENT)
    public static final class FloatAndQuiverModel
    extends ModelBase {
        private final ModelRenderer body;
        private final ModelRenderer tip;

        public FloatAndQuiverModel() {
            this.field_78090_t = 32;
            this.field_78089_u = 32;
            this.body = new ModelRenderer((ModelBase)this, 0, 0);
            this.body.func_78789_a(-1.5f, -4.0f, -1.5f, 3, 8, 3);
            this.tip = new ModelRenderer((ModelBase)this, 12, 0);
            this.tip.func_78789_a(-0.5f, -10.0f, -0.5f, 1, 10, 1);
            this.tip.func_78793_a(0.0f, -4.0f, 0.0f);
            this.body.func_78792_a(this.tip);
        }

        public void render(float scale, float tipBend, float floatBob) {
            this.tip.field_78795_f = tipBend;
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b((float)0.0f, (float)floatBob, (float)0.0f);
            this.body.func_78785_a(scale);
            GlStateManager.func_179121_F();
        }
    }

    @SideOnly(value=Side.CLIENT)
    public static final class IzhPlaneta2SidecarModel
    extends ModelBase {
        private final ModelRenderer frame;
        private final ModelRenderer tank;
        private final ModelRenderer seat;
        private final ModelRenderer exhaust;
        private final ModelRenderer sidecarTub;
        private final ModelRenderer frontWheel;
        private final ModelRenderer rearWheel;
        private final ModelRenderer sidecarWheel;

        public IzhPlaneta2SidecarModel() {
            this.field_78090_t = 64;
            this.field_78089_u = 64;
            this.frame = new ModelRenderer((ModelBase)this, 0, 0);
            this.frame.func_78789_a(-2.0f, -6.0f, -10.0f, 4, 4, 20);
            this.tank = new ModelRenderer((ModelBase)this, 0, 24);
            this.tank.func_78789_a(-3.5f, -10.5f, -5.0f, 7, 5, 10);
            this.seat = new ModelRenderer((ModelBase)this, 34, 24);
            this.seat.func_78789_a(-3.0f, -10.0f, 4.0f, 6, 3, 7);
            this.exhaust = new ModelRenderer((ModelBase)this, 0, 42);
            this.exhaust.func_78789_a(-4.2f, -4.0f, 2.0f, 2, 2, 14);
            this.sidecarTub = new ModelRenderer((ModelBase)this, 28, 0);
            this.sidecarTub.func_78789_a(6.0f, -8.0f, -6.0f, 9, 6, 14);
            this.frontWheel = this.wheel(0.0f, -10.0f);
            this.rearWheel = this.wheel(0.0f, 9.0f);
            this.sidecarWheel = this.wheel(10.5f, 1.0f);
        }

        private ModelRenderer wheel(float x, float z) {
            ModelRenderer wheel = new ModelRenderer((ModelBase)this, 44, 44);
            wheel.func_78789_a(-1.0f, -4.0f, -4.0f, 2, 8, 8);
            wheel.func_78793_a(x, 2.0f, z);
            return wheel;
        }

        public void render(float scale, float wheelRotation, boolean hasRods) {
            this.frontWheel.field_78795_f = wheelRotation;
            this.rearWheel.field_78795_f = wheelRotation;
            this.sidecarWheel.field_78795_f = wheelRotation;
            this.frame.func_78785_a(scale);
            this.tank.func_78785_a(scale);
            this.seat.func_78785_a(scale);
            this.exhaust.func_78785_a(scale);
            this.sidecarTub.func_78785_a(scale);
            this.frontWheel.func_78785_a(scale);
            this.rearWheel.func_78785_a(scale);
            this.sidecarWheel.func_78785_a(scale);
            if (hasRods) {
                GlStateManager.func_179094_E();
                GlStateManager.func_179109_b((float)0.65f, (float)-0.65f, (float)0.0f);
                GlStateManager.func_179114_b((float)12.0f, (float)1.0f, (float)0.0f, (float)0.0f);
                this.exhaust.func_78785_a(scale * 0.55f);
                GlStateManager.func_179121_F();
            }
        }
    }

    @SideOnly(value=Side.CLIENT)
    public static final class ExpansionRenderer
    extends TileEntityItemStackRenderer {
        private final ChubFishingHdModelsSuite.ModelIzhPlaneta2SidecarHd motoModel = new ChubFishingHdModelsSuite.ModelIzhPlaneta2SidecarHd();
        private final ChubFishingHdModelsSuite.ModelFeederRodRigHd feederModel = new ChubFishingHdModelsSuite.ModelFeederRodRigHd();
        private final FloatAndQuiverModel tackleModel = new FloatAndQuiverModel();
        private static final ResourceLocation TEX_MOTO = new ResourceLocation("chubfishing_exp", "textures/items/izh_planeta_2_sidecar_64.png");
        private static final ResourceLocation TEX_TACKLE = new ResourceLocation("chubfishing_exp", "textures/items/tackle_32.png");

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public void func_192838_a(ItemStack stack, float partialTicks) {
            Minecraft mc = Minecraft.func_71410_x();
            EntityPlayerSP player = mc.field_71439_g;
            float time = (player == null ? 0.0f : (float)player.field_70173_aa) + partialTicks;
            String path = stack.func_77973_b().getRegistryName() == null ? "" : stack.func_77973_b().getRegistryName().func_110623_a();
            GlStateManager.func_179094_E();
            GlStateManager.func_179091_B();
            try {
                GlStateManager.func_179109_b((float)0.5f, (float)0.5f, (float)0.5f);
                GlStateManager.func_179114_b((float)180.0f, (float)0.0f, (float)0.0f, (float)1.0f);
                if (path.contains("izh_planeta_2_sidecar")) {
                    mc.func_110434_K().func_110577_a(TEX_MOTO);
                    MotoState moto = player == null ? new MotoState() : ChubFishingExpansionSystem.getMoto((EntityPlayer)player);
                    float speed = player != null && (player.field_191988_bg != 0.0f || player.field_70702_br != 0.0f) ? 0.65f : 0.0f;
                    float vibration = moto.engineRunning ? MathHelper.func_76126_a((float)(time * 1.6f)) * 0.015f : 0.0f;
                    GlStateManager.func_179109_b((float)0.0f, (float)(-0.25f + vibration), (float)0.0f);
                    GlStateManager.func_179152_a((float)0.85f, (float)0.85f, (float)0.85f);
                    this.motoModel.renderAnimated((Entity)player, moto.wheelAngle + time * speed, 0.0f, vibration, !moto.sidecarRods.isEmpty(), 0.0625f);
                } else {
                    float loadBend;
                    mc.func_110434_K().func_110577_a(TEX_TACKLE);
                    FightState fight = player == null ? new FightState() : ChubFishingExpansionSystem.getFight((EntityPlayer)player);
                    float tipBend = fight.quiverDip ? 0.55f + MathHelper.func_76126_a((float)(time * 1.2f)) * 0.14f : MathHelper.func_76126_a((float)(time * 0.08f)) * 0.04f;
                    float floatBob = fight.floatSubmerged ? -0.35f + MathHelper.func_76126_a((float)(time * 0.9f)) * 0.08f : MathHelper.func_76126_a((float)(time * 0.12f)) * 0.05f;
                    float f = loadBend = fight.active ? fight.lineTension * 0.65f : 0.0f;
                    if (path.contains("feeder")) {
                        this.feederModel.renderRig(time, tipBend, loadBend, time * 0.45f, false, 0.0625f);
                    } else {
                        this.tackleModel.render(0.0625f, tipBend + loadBend, floatBob);
                    }
                }
            }
            finally {
                GlStateManager.func_179101_C();
                GlStateManager.func_179121_F();
            }
        }
    }

    public static final class StateHandler
    implements IMessageHandler<StateMessage, IMessage> {
        @Nullable
        @SideOnly(value=Side.CLIENT)
        public IMessage onMessage(StateMessage message, MessageContext context) {
            Minecraft.func_71410_x().func_152344_a(() -> {
                EntityPlayerSP player = Minecraft.func_71410_x().field_71439_g;
                if (player != null) {
                    player.getEntityData().func_74782_a(ChubFishingExpansionSystem.NBT_FIGHT, (NBTBase)message.fight);
                    player.getEntityData().func_74782_a(ChubFishingExpansionSystem.NBT_MOTO, (NBTBase)message.moto);
                }
            });
            return null;
        }
    }

    public static final class StateMessage
    implements IMessage {
        private NBTTagCompound fight;
        private NBTTagCompound moto;

        public StateMessage() {
        }

        public StateMessage(NBTTagCompound fight, NBTTagCompound moto) {
            this.fight = fight;
            this.moto = moto;
        }

        public void fromBytes(ByteBuf buf) {
            this.fight = ByteBufUtils.readTag((ByteBuf)buf);
            this.moto = ByteBufUtils.readTag((ByteBuf)buf);
        }

        public void toBytes(ByteBuf buf) {
            ByteBufUtils.writeTag((ByteBuf)buf, (NBTTagCompound)this.fight);
            ByteBufUtils.writeTag((ByteBuf)buf, (NBTTagCompound)this.moto);
        }
    }

    public static final class ActionHandler
    implements IMessageHandler<ActionMessage, IMessage> {
        @Nullable
        public IMessage onMessage(ActionMessage message, MessageContext context) {
            EntityPlayerMP player = context.getServerHandler().field_147369_b;
            player.func_71121_q().func_152344_a(() -> ChubFishingExpansionSystem.runAction((EntityPlayer)player, message.action));
            return null;
        }
    }

    public static final class ActionMessage
    implements IMessage {
        private int action;

        public ActionMessage() {
        }

        public ActionMessage(int action) {
            this.action = action;
        }

        public void fromBytes(ByteBuf buf) {
            this.action = buf.readInt();
        }

        public void toBytes(ByteBuf buf) {
            buf.writeInt(this.action);
        }
    }

    @SideOnly(value=Side.CLIENT)
    public static final class ComfortMenuGui
    extends GuiScreen {
        private final EntityPlayer player;

        public ComfortMenuGui(EntityPlayer player) {
            this.player = player;
        }

        public void func_73866_w_() {
            this.field_146292_n.clear();
            int x = this.field_146294_l / 2 - 125;
            int y = this.field_146295_m / 2 - 72;
            this.field_146292_n.add(new GuiButton(1, x, y, 250, 20, "\u041f\u043e\u0434\u0441\u0435\u0447\u044c \u043f\u0440\u0438 \u043f\u043e\u043a\u043b\u0451\u0432\u043a\u0435"));
            this.field_146292_n.add(new GuiButton(2, x, y + 24, 250, 20, "\u041a\u0440\u0443\u0442\u0438\u0442\u044c \u043a\u0430\u0442\u0443\u0448\u043a\u0443"));
            this.field_146292_n.add(new GuiButton(3, x, y + 48, 250, 20, "\u042d\u0445\u043e\u043b\u043e\u0442 \u0432 \u0442\u043e\u0447\u043a\u0435 \u0437\u0430\u0431\u0440\u043e\u0441\u0430"));
            this.field_146292_n.add(new GuiButton(4, x, y + 72, 250, 20, "\u0417\u0430\u043b\u0438\u0442\u044c 5 \u043b \u0431\u0435\u043d\u0437\u0438\u043d\u0430"));
            this.field_146292_n.add(new GuiButton(5, x, y + 96, 250, 20, "\u0423\u0431\u0440\u0430\u0442\u044c \u0443\u0434\u043e\u0447\u043a\u0443 \u0432 \u043a\u043e\u043b\u044f\u0441\u043a\u0443"));
            this.field_146292_n.add(new GuiButton(6, x, y + 120, 250, 20, "\u0417\u0430\u043a\u043e\u0440\u043c\u0438\u0442\u044c \u0442\u043e\u0447\u043a\u0443"));
        }

        protected void func_146284_a(GuiButton button) throws IOException {
            NETWORK.sendToServer((IMessage)new ActionMessage(button.field_146127_k));
        }

        public void func_73863_a(int mouseX, int mouseY, float partialTicks) {
            this.func_146276_q_();
            int centerX = this.field_146294_l / 2;
            int top = this.field_146295_m / 2 - 96;
            ComfortMenuGui.func_73734_a((int)(centerX - 180), (int)(top - 18), (int)(centerX + 180), (int)(top - 2), (int)-15261654);
            this.func_73732_a(this.field_146289_q, "\u0420\u0410\u0411\u041e\u0427\u0410\u042f \u041a\u0410\u0411\u0418\u041d\u0410 \u0420\u042b\u0411\u0410\u041a\u0410", centerX, top - 14, -865972);
            ComfortMenuGui.func_73734_a((int)(centerX - 180), (int)(top + 2), (int)(centerX - 18), (int)(top + 142), (int)-1205786063);
            ComfortMenuGui.func_73734_a((int)(centerX - 176), (int)(top + 6), (int)(centerX - 22), (int)(top + 138), (int)-14273731);
            this.func_73732_a(this.field_146289_q, "\u0418\u0416 \u041f\u041b\u0410\u041d\u0415\u0422\u0410-2", centerX - 99, top + 12, -1);
            MotoState moto = ChubFishingExpansionSystem.getMoto(this.player);
            String fuel = String.format(Locale.ROOT, "\u0411\u0435\u043d\u0437\u0438\u043d: %.1f / %.1f \u043b", Float.valueOf(moto.fuelLiters), Float.valueOf(moto.maxFuelLiters));
            String rods = "\u0423\u0434\u043e\u0447\u043a\u0438 \u0432 \u043a\u043e\u043b\u044f\u0441\u043a\u0435: " + moto.sidecarRods.size() + " / 6";
            this.func_73731_b(this.field_146289_q, fuel, centerX - 168, top + 34, -4201473);
            this.func_73731_b(this.field_146289_q, rods, centerX - 168, top + 48, -4201473);
            ComfortMenuGui.func_73734_a((int)(centerX - 168), (int)(top + 64), (int)(centerX - 28), (int)(top + 68), (int)-15657189);
            int fuelWidth = Math.round(moto.fuelLiters / moto.maxFuelLiters * 140.0f);
            ComfortMenuGui.func_73734_a((int)(centerX - 168), (int)(top + 64), (int)(centerX - 168 + fuelWidth), (int)(top + 68), (int)-12269702);
            ItemStack motorcycle = new ItemStack(ITEMS.get((Object)ExpansionItemKind.IZH_PLANETA_2_SIDECAR));
            this.field_146296_j.func_180450_b(motorcycle, centerX - 126, top + 82);
            ComfortMenuGui.func_73734_a((int)(centerX - 12), (int)(top + 2), (int)(centerX + 180), (int)(top + 142), (int)-1205786063);
            ComfortMenuGui.func_73734_a((int)(centerX - 8), (int)(top + 6), (int)(centerX + 176), (int)(top + 138), (int)-14273731);
            this.func_73732_a(this.field_146289_q, "\u0421\u041d\u0410\u0421\u0422\u0418 \u0418 \u041f\u041e\u041a\u041b\u0401\u0412\u041a\u0410", centerX + 84, top + 12, -1);
            FightState fight = ChubFishingExpansionSystem.getFight(this.player);
            String state = fight.active ? "\u0412\u044b\u0432\u0430\u0436\u0438\u0432\u0430\u043d\u0438\u0435: " + fight.speciesName : (fight.biteAlert ? "\u041f\u041e\u041a\u041b\u0401\u0412\u041a\u0410!" : "\u041e\u0436\u0438\u0434\u0430\u043d\u0438\u0435 \u043f\u043e\u043a\u043b\u0451\u0432\u043a\u0438");
            this.func_73731_b(this.field_146289_q, state, centerX + 2, top + 34, -865972);
            if (fight.active) {
                this.func_73731_b(this.field_146289_q, String.format(Locale.ROOT, "%.2f \u043a\u0433 | %d \u0441\u043c", Float.valueOf(fight.weightKg), fight.lengthCm), centerX + 2, top + 48, -4201473);
                ComfortMenuGui.func_73734_a((int)(centerX + 2), (int)(top + 64), (int)(centerX + 168), (int)(top + 68), (int)-15657189);
                int tension = Math.round(MathHelper.func_76131_a((float)fight.lineTension, (float)0.0f, (float)1.0f) * 166.0f);
                ComfortMenuGui.func_73734_a((int)(centerX + 2), (int)(top + 64), (int)(centerX + 2 + tension), (int)(top + 68), (int)(tension > 150 ? -2076078 : -12269702));
            }
            super.func_73863_a(mouseX, mouseY, partialTicks);
        }
    }

    private static class MotorcycleItem
    extends Item {
        private MotorcycleItem() {
        }

        public ActionResult<ItemStack> func_77659_a(World world, EntityPlayer player, EnumHand hand) {
            ItemStack stack = player.func_184586_b(hand);
            if (!world.field_72995_K) {
                EntityIzhPlaneta2 motorcycle = new EntityIzhPlaneta2(world);
                motorcycle.func_70107_b(player.field_70165_t + player.func_70040_Z().field_72450_a * 2.0, player.field_70163_u, player.field_70161_v + player.func_70040_Z().field_72449_c * 2.0);
                motorcycle.field_70177_z = player.field_70177_z;
                world.func_72838_d((Entity)motorcycle);
                if (!player.field_71075_bZ.field_75098_d) {
                    stack.func_190918_g(1);
                }
                ChubFishingAllSoundsBundle.playAction(player, ChubFishingAllSoundsBundle.ActionSound.MOTO_START, 1.0f, 1.0f);
            }
            return new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
        }
    }

    private static class MenuItem
    extends Item {
        private MenuItem() {
        }

        public ActionResult<ItemStack> func_77659_a(World world, EntityPlayer player, EnumHand hand) {
            if (world.field_72995_K) {
                ChubFishingExpansionSystem.openMenu(player);
            }
            return new ActionResult(EnumActionResult.SUCCESS, (Object)player.func_184586_b(hand));
        }
    }

    public static final class MotoState {
        public float fuelLiters = 14.0f;
        public final float maxFuelLiters = 18.0f;
        public float wheelAngle;
        public boolean engineRunning = true;
        public final List<ItemStack> sidecarRods = new ArrayList<ItemStack>();

        public NBTTagCompound toNbt() {
            NBTTagCompound tag = new NBTTagCompound();
            tag.func_74776_a("fuel", this.fuelLiters);
            tag.func_74776_a("wheel", this.wheelAngle);
            tag.func_74757_a("running", this.engineRunning);
            NBTTagList rods = new NBTTagList();
            for (ItemStack stack : this.sidecarRods) {
                if (stack.func_190926_b()) continue;
                rods.func_74742_a((NBTBase)stack.func_77955_b(new NBTTagCompound()));
            }
            tag.func_74782_a("rods", (NBTBase)rods);
            return tag;
        }

        public static MotoState fromNbt(@Nullable NBTTagCompound tag) {
            MotoState state = new MotoState();
            if (tag == null) {
                return state;
            }
            state.fuelLiters = MathHelper.func_76131_a((float)tag.func_74760_g("fuel"), (float)0.0f, (float)state.maxFuelLiters);
            state.wheelAngle = tag.func_74760_g("wheel");
            state.engineRunning = tag.func_74767_n("running");
            NBTTagList rods = tag.func_150295_c("rods", 10);
            for (int i = 0; i < rods.func_74745_c() && i < 6; ++i) {
                state.sidecarRods.add(new ItemStack(rods.func_150305_b(i)));
            }
            return state;
        }
    }

    public static final class FightState {
        public boolean active;
        public String speciesName = "\u0413\u043e\u043b\u0430\u0432\u043b\u044c";
        public float weightKg = 1.45f;
        public int lengthCm = 42;
        public float distanceMeters = 26.0f;
        public float lineTension = 0.2f;
        public float fishPull = 0.3f;
        public boolean biteAlert;
        public boolean quiverDip;
        public boolean floatSubmerged;

        public NBTTagCompound toNbt() {
            NBTTagCompound tag = new NBTTagCompound();
            tag.func_74757_a("active", this.active);
            tag.func_74778_a("species", this.speciesName);
            tag.func_74776_a("kg", this.weightKg);
            tag.func_74768_a("cm", this.lengthCm);
            tag.func_74776_a("dist", this.distanceMeters);
            tag.func_74776_a("tension", this.lineTension);
            tag.func_74776_a("pull", this.fishPull);
            tag.func_74757_a("bite", this.biteAlert);
            tag.func_74757_a("quiver", this.quiverDip);
            tag.func_74757_a("floatSub", this.floatSubmerged);
            return tag;
        }

        public static FightState fromNbt(@Nullable NBTTagCompound tag) {
            FightState state = new FightState();
            if (tag == null) {
                return state;
            }
            state.active = tag.func_74767_n("active");
            if (!tag.func_74779_i("species").isEmpty()) {
                state.speciesName = tag.func_74779_i("species");
            }
            state.weightKg = tag.func_74760_g("kg");
            state.lengthCm = tag.func_74762_e("cm");
            state.distanceMeters = tag.func_74760_g("dist");
            state.lineTension = tag.func_74760_g("tension");
            state.fishPull = tag.func_74760_g("pull");
            state.biteAlert = tag.func_74767_n("bite");
            state.quiverDip = tag.func_74767_n("quiver");
            state.floatSubmerged = tag.func_74767_n("floatSub");
            return state;
        }
    }

    public static final class GroundbaitZone {
        public final BlockPos pos;
        public float density;
        public long expiresTick;

        public GroundbaitZone(BlockPos pos, float density, long expiresTick) {
            this.pos = pos.func_185334_h();
            this.density = density;
            this.expiresTick = expiresTick;
        }
    }

    public static enum ExpansionItemKind {
        ROD_MIKADO_PRINCESS,
        ROD_FEEDER_RIVER_100,
        ROD_MAXIMUS_WORKHORSE_10_30,
        ROD_SHIMANO_CATANA_CX,
        ROD_DAIWA_NINJA_X_FEEDER,
        ROD_SALMO_DIAMOND_BOLOGNESE,
        FLOAT_WAGGLER_4G,
        FLOAT_BOLO_8G,
        FLOAT_RIVER_14G,
        FLOAT_FOAM_DIY_12G,
        FLOAT_NIGHT_LED_6G,
        SONAR_CLIP_MODULE,
        IZH_PLANETA_2_SIDECAR;


        public String regName() {
            return this.name().toLowerCase(Locale.ROOT);
        }
    }

    public static enum FloatCatalog {
        WAGGLER_4G("\u0412\u0430\u0433\u043b\u0435\u0440 4 \u0433", 4.0f, 0.85f),
        BOLO_8G("\u0411\u043e\u043b\u043e\u043d\u0441\u043a\u0438\u0439 8 \u0433", 8.0f, 1.0f),
        RIVER_14G("\u0420\u0435\u0447\u043d\u043e\u0439 \u043a\u0430\u043f\u043b\u0435\u0432\u0438\u0434\u043d\u044b\u0439 14 \u0433", 14.0f, 1.15f),
        FOAM_DIY_12G("\u0421\u0430\u043c\u043e\u0434\u0435\u043b\u044c\u043d\u044b\u0439 \u043f\u0435\u043d\u043d\u044b\u0439 12 \u0433", 12.0f, 1.1f),
        NIGHT_LED_6G("\u041d\u043e\u0447\u043d\u043e\u0439 \u0441 \u043f\u043e\u0434\u0441\u0432\u0435\u0442\u043a\u043e\u0439 6 \u0433", 6.0f, 1.05f);

        public final String title;
        public final float grams;
        public final float waveStability;

        private FloatCatalog(String title, float grams, float waveStability) {
            this.title = title;
            this.grams = grams;
            this.waveStability = waveStability;
        }
    }

    public static enum RodCatalog {
        MIKADO_PRINCESS("Mikado Princess", "\u041c\u0430\u0442\u0447/\u043f\u043e\u043f\u043b\u0430\u0432\u043e\u043a", 6.5f, 1.0f, false),
        FEEDER_RIVER_100("Feeder River 100g", "\u0424\u0438\u0434\u0435\u0440 (\u043a\u0432\u0438\u0432\u0435\u0440\u0442\u0438\u043f)", 14.0f, 1.25f, true),
        MAXIMUS_WORKHORSE_10_30("Maximus Workhorse 10-30g", "\u0421\u043f\u0438\u043d\u043d\u0438\u043d\u0433", 11.5f, 1.2f, false),
        SHIMANO_CATANA_CX("Shimano Catana CX", "\u0421\u043f\u0438\u043d\u043d\u0438\u043d\u0433/\u0431\u0435\u0440\u0435\u0433", 10.0f, 1.15f, false),
        DAIWA_NINJA_X_FEEDER("Daiwa Ninja X Feeder", "\u0424\u0438\u0434\u0435\u0440 (\u043a\u0432\u0438\u0432\u0435\u0440\u0442\u0438\u043f)", 13.5f, 1.22f, true),
        SALMO_DIAMOND_BOLOGNESE("Salmo Diamond Bolognese", "\u0411\u043e\u043b\u043e\u043d\u043a\u0430", 8.0f, 1.08f, false);

        public final String title;
        public final String style;
        public final float maxLoadKg;
        public final float sensitivity;
        public final boolean hasQuivertip;

        private RodCatalog(String title, String style, float maxLoadKg, float sensitivity, boolean hasQuivertip) {
            this.title = title;
            this.style = style;
            this.maxLoadKg = maxLoadKg;
            this.sensitivity = sensitivity;
            this.hasQuivertip = hasQuivertip;
        }
    }
}
