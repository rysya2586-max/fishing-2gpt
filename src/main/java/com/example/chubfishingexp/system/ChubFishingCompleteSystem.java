/*
 * Decompiled with CFR 0.152.
 *
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.GuiButton
 *  net.minecraft.client.gui.GuiScreen
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.init.Items
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemFishingRod
 *  net.minecraft.item.ItemStack
 *  net.minecraft.item.crafting.Ingredient
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.nbt.NBTTagString
 *  net.minecraft.util.ActionResult
 *  net.minecraft.util.EnumActionResult
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.EnumParticleTypes
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.util.math.Vec3i
 *  net.minecraft.util.text.ITextComponent
 *  net.minecraft.util.text.TextComponentString
 *  net.minecraft.world.World
 *  net.minecraft.world.biome.Biome
 *  net.minecraftforge.client.event.ModelRegistryEvent
 *  net.minecraftforge.event.RegistryEvent$Register
 *  net.minecraftforge.event.entity.player.ItemFishedEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.gameevent.PlayerEvent$PlayerLoggedInEvent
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
import com.example.chubfishingexp.client.ChubFishing3DModelsBundle;
import com.example.chubfishingexp.client.sound.ChubFishingAllSoundsBundle;
import com.example.chubfishingexp.item.ItemCustomFishingRod;
import com.example.chubfishingexp.system.ChubFishingExpansionSystem;
import io.netty.buffer.ByteBuf;
import java.io.IOException;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemFishingRod;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.event.entity.player.ItemFishedEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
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
public final class ChubFishingCompleteSystem {
    private static final String NBT_RIG = "ChubRigConfig";
    private static final String NBT_ENCYCLOPEDIA_GIVEN = "ChubEncyclopediaGiven";
    private static final Map<TackleItemKind, Item> ITEMS = new HashMap<TackleItemKind, Item>();
    private static final List<Item> NEW_ITEMS = new ArrayList<Item>();
    private static final Map<FeedSpotKey, FeedSpot> FEED_SPOTS = new HashMap<FeedSpotKey, FeedSpot>();
    private static final SimpleNetworkWrapper NETWORK = NetworkRegistry.INSTANCE.newSimpleChannel("chubfishingsystem");
    private static boolean initialized;

    private ChubFishingCompleteSystem() {
    }

    public static void initialize() {
        if (initialized) {
            return;
        }
        initialized = true;
        NETWORK.registerMessage(UpdateRigHandler.class, UpdateRigMessage.class, 0, Side.SERVER);
        ChubFishingCompleteSystem.bind(TackleItemKind.ROD_MIKADO_PRINCESS, ChubFishingExpansionMod.MIKADO_ROD);
        ChubFishingCompleteSystem.bind(TackleItemKind.REEL_SHIMANO_SAHARA, ChubFishingCompleteSystem.registered("reel_shimano_sahara"));
        ChubFishingCompleteSystem.bind(TackleItemKind.REEL_DAIWA_FUEGO, ChubFishingCompleteSystem.registered("reel_daiwa_fuego"));
        ChubFishingCompleteSystem.bind(TackleItemKind.CHAIR, Item.func_150898_a((Block)ChubFishingExpansionMod.FISHING_CHAIR));
        ChubFishingCompleteSystem.bind(TackleItemKind.KEEPNET, Item.func_150898_a((Block)ChubFishingExpansionMod.KEEPNET));
        ChubFishingCompleteSystem.bind(TackleItemKind.PLATFORM, Item.func_150898_a((Block)ChubFishingExpansionMod.FEEDER_PLATFORM));
        ChubFishingCompleteSystem.addItem(TackleItemKind.ROD_FEEDER_PRO, new ItemCustomFishingRod().func_77656_e(600));
        ChubFishingCompleteSystem.addItem(TackleItemKind.LANDING_NET, new Item().func_77625_d(1).func_77656_e(180));
        ChubFishingCompleteSystem.addItem(TackleItemKind.ENCYCLOPEDIA, new EncyclopediaItem());
    }

    private static Item registered(String name) {
        return ChubFishingExpansionMod.findItem(name);
    }

    private static void bind(TackleItemKind kind, @Nullable Item item) {
        if (item != null && item != Items.field_190931_a) {
            ITEMS.put(kind, item);
        }
    }

    private static void addItem(TackleItemKind kind, Item item) {
        item.setRegistryName("chubfishing_exp", kind.registryName);
        item.func_77655_b("chubfishing_exp." + kind.registryName);
        item.func_77637_a(ChubFishingExpansionMod.TAB);
        ITEMS.put(kind, item);
        NEW_ITEMS.add(item);
    }

    public static Item getItem(TackleItemKind kind) {
        return ITEMS.get((Object)kind);
    }

    public static RigConfig getRig(EntityPlayer player) {
        return RigConfig.fromNbt(player.getEntityData().func_74775_l(NBT_RIG));
    }

    public static void saveRig(EntityPlayer player, RigConfig config) {
        player.getEntityData().func_74782_a(NBT_RIG, (NBTBase)config.toNbt());
    }

    @Nullable
    public static String recordCustomCatch(EntityPlayer player, String speciesName, float weightKg, int lengthCm) {
        FishSpecies caught = null;
        for (FishSpecies species : FishSpecies.values()) {
            if (species.title.equals(speciesName)) {
                caught = species;
                break;
            }
        }
        if (caught == null) {
            return null;
        }
        Item fishItem = ChubFishingExpansionMod.findItem("fish_" + caught.id);
        if (fishItem == null) {
            return null;
        }

        String record = String.format(
            Locale.ROOT,
            "%s (%.2f \u043a\u0433, %d \u0441\u043c)",
            caught.title,
            weightKg,
            lengthCm
        );
        RigConfig rig = ChubFishingCompleteSystem.getRig(player);
        if (rig.hasKeepnet) {
            rig.keepnetFish.add(record);
            ChubFishingCompleteSystem.saveRig(player, rig);
        } else {
            ItemStack stack = new ItemStack(fishItem);
            NBTTagCompound fishData = new NBTTagCompound();
            fishData.func_74778_a("FishSpecies", caught.id);
            fishData.func_74776_a("WeightKg", weightKg);
            fishData.func_74768_a("LengthCm", lengthCm);
            stack.func_77982_d(fishData);
            stack.func_151001_c(record);
            if (!player.field_71071_by.func_70441_a(stack)) {
                player.func_71019_a(stack, false);
            }
        }
        return caught.id;
    }

    public static void dropGroundbaitAtSpot(World world, EntityPlayer player) {
        if (world.field_72995_K) {
            return;
        }
        RigConfig config = ChubFishingCompleteSystem.getRig(player);
        BlockPos pos = player.func_180425_c().func_177967_a(player.func_174811_aO(), config.targetFeedMeters / 2);
        ChubFishingCompleteSystem.dropGroundbaitAtSpot(world, player, pos);
    }

    public static void dropGroundbaitAtSpot(World world, EntityPlayer player, BlockPos pos) {
        if (world.field_72995_K) {
            return;
        }
        RigConfig config = ChubFishingCompleteSystem.getRig(player);
        float power = (config.baseA.attraction + config.baseB.attraction) * 0.5f * (config.aroma == GroundbaitAroma.NONE ? 1.0f : 1.25f);
        FEED_SPOTS.put(
            new FeedSpotKey(world, pos),
            new FeedSpot(power, world.func_82737_E() + 2400L)
        );
        for (int i = 0; i < 18; ++i) {
            world.func_175688_a(EnumParticleTypes.SUSPENDED, (double)pos.func_177958_n() + 0.5 + (world.field_73012_v.nextDouble() - 0.5) * 2.0, (double)pos.func_177956_o() + 0.15, (double)pos.func_177952_p() + 0.5 + (world.field_73012_v.nextDouble() - 0.5) * 2.0, 0.0, 0.015, 0.0, new int[0]);
        }
        ChubFishingAllSoundsBundle.playAction(player, ChubFishingAllSoundsBundle.ActionSound.GROUNDBAIT_THROW, 0.9f, 1.0f);
        player.func_145747_a((ITextComponent)new TextComponentString("\u041f\u0440\u0438\u043a\u043e\u0440\u043c\u043a\u0430: " + config.baseA.title + " + " + config.baseB.title + " (" + config.aroma.title + ")"));
    }

    public static float getFeedAttraction(World world, BlockPos pos) {
        long now = world.func_82737_E();
        FEED_SPOTS.entrySet().removeIf(
            entry -> entry.getKey().world == world && entry.getValue().expiresAt <= now
        );
        float attraction = 1.0f;
        for (Map.Entry<FeedSpotKey, FeedSpot> entry : FEED_SPOTS.entrySet()) {
            if (entry.getKey().world == world
                && entry.getKey().pos.func_177951_i((Vec3i)pos) <= 144.0) {
                attraction = Math.max(attraction, entry.getValue().power);
            }
        }
        return attraction;
    }

    public static void registerRecipes() {
        if (ITEMS.get((Object)TackleItemKind.ROD_FEEDER_PRO) != null) {
            GameRegistry.addShapedRecipe((ResourceLocation)new ResourceLocation("chubfishing_exp", "feeder_pro"), null, (ItemStack)new ItemStack(ITEMS.get((Object)TackleItemKind.ROD_FEEDER_PRO)), (Object[])new Object[]{"  R", " S ", "I I", Character.valueOf('R'), Items.field_151112_aM, Character.valueOf('S'), Items.field_151055_y, Character.valueOf('I'), Items.field_151042_j});
        }
        if (ITEMS.get((Object)TackleItemKind.PLATFORM) != null) {
            GameRegistry.addShapedRecipe((ResourceLocation)new ResourceLocation("chubfishing_exp", "platform"), null, (ItemStack)new ItemStack(ITEMS.get((Object)TackleItemKind.PLATFORM)), (Object[])new Object[]{"III", "S S", "S S", Character.valueOf('I'), Items.field_151042_j, Character.valueOf('S'), Items.field_151055_y});
        }
        if (ITEMS.get((Object)TackleItemKind.LANDING_NET) != null) {
            GameRegistry.addShapedRecipe((ResourceLocation)new ResourceLocation("chubfishing_exp", "landing_net"), null, (ItemStack)new ItemStack(ITEMS.get((Object)TackleItemKind.LANDING_NET)), (Object[])new Object[]{" SS", "S S", "  S", Character.valueOf('S'), Items.field_151055_y});
        }
        if (ChubFishingExpansionMod.ROD_REST != null) {
            GameRegistry.addShapedRecipe((ResourceLocation)new ResourceLocation("chubfishing_exp", "rod_rest"), null, (ItemStack)new ItemStack(ChubFishingExpansionMod.ROD_REST), (Object[])new Object[]{" I ", " I ", "ISI", Character.valueOf('I'), Items.field_151042_j, Character.valueOf('S'), Items.field_151055_y});
        }
        if (ITEMS.get((Object)TackleItemKind.ENCYCLOPEDIA) != null) {
            GameRegistry.addShapelessRecipe((ResourceLocation)new ResourceLocation("chubfishing_exp", "encyclopedia"), null, (ItemStack)new ItemStack(ITEMS.get((Object)TackleItemKind.ENCYCLOPEDIA)), (Ingredient[])new Ingredient[]{Ingredient.func_193367_a((Item)Items.field_151122_aG), Ingredient.func_193367_a((Item)Items.field_151112_aM)});
        }
    }

    @SubscribeEvent
    public static void onRegisterItems(RegistryEvent.Register<Item> event) {
        if (!NEW_ITEMS.isEmpty()) {
            event.getRegistry().registerAll((IForgeRegistryEntry[])NEW_ITEMS.toArray(new Item[0]));
        }
    }

    @SubscribeEvent
    @SideOnly(value=Side.CLIENT)
    public static void onRegisterModels(ModelRegistryEvent event) {
        for (Item item : NEW_ITEMS) {
            ChubFishing3DModelsBundle.register(item, item.getRegistryName().func_110623_a());
        }
    }

    @SubscribeEvent
    public static void onPlayerLogin(PlayerEvent.PlayerLoggedInEvent event) {
        Item encyclopedia;
        EntityPlayer player = event.player;
        if (player.field_70170_p.field_72995_K) {
            return;
        }
        NBTTagCompound data = player.getEntityData();
        if (!data.func_74767_n(NBT_ENCYCLOPEDIA_GIVEN) && (encyclopedia = ITEMS.get((Object)TackleItemKind.ENCYCLOPEDIA)) != null) {
            player.field_71071_by.func_70441_a(new ItemStack(encyclopedia));
            data.func_74757_a(NBT_ENCYCLOPEDIA_GIVEN, true);
        }
    }

    @SubscribeEvent
    public static void onPlayerFished(ItemFishedEvent event) {
        EntityPlayer player = event.getEntityPlayer();
        if (player == null || player.field_70170_p.field_72995_K) {
            return;
        }
        Item rod = player.func_184614_ca().func_77973_b();
        if (!(rod instanceof ItemFishingRod)) {
            rod = player.func_184592_cb().func_77973_b();
        }
        if (!(rod instanceof ItemFishingRod)) {
            return;
        }
        RigConfig rig = ChubFishingCompleteSystem.getRig(player);
        Biome biome = player.field_70170_p.func_180494_b(player.func_180425_c());
        String biomeName = biome.func_185359_l().toLowerCase(Locale.ROOT);
        boolean river = biomeName.contains("river") || biomeName.contains("beach");
        boolean day = player.field_70170_p.func_72935_r();
        long now = player.field_70170_p.func_82737_E();
        World world = player.field_70170_p;
        FEED_SPOTS.entrySet().removeIf(
            entry -> entry.getKey().world == world && entry.getValue().expiresAt <= now
        );
        float feedBonus = 1.0f;
        for (Map.Entry<FeedSpotKey, FeedSpot> entry2 : FEED_SPOTS.entrySet()) {
            if (entry2.getKey().world != world
                || entry2.getKey().pos.func_177951_i((Vec3i)player.func_180425_c()) > 36.0) {
                continue;
            }
            feedBonus = Math.max(feedBonus, entry2.getValue().power);
        }
        float clipBonus = Math.abs(rig.clipMeters - rig.targetFeedMeters) <= 2 ? 1.25f : 0.85f;
        float setupBonus = (rig.hasChair ? 1.08f : 1.0f) * (rig.hasPlatform ? 1.18f : 1.0f);
        float reelBonus = ChubFishingCompleteSystem.getInventoryBonus(player, "reel_", 1.0f);
        ArrayList<FishSpecies> pool = new ArrayList<FishSpecies>();
        for (FishSpecies fish : FishSpecies.values()) {
            if (!fish.baits.contains((Object)rig.bait)) continue;
            float score = 1.0f;
            if (fish.likesCurrent == river) {
                score += 0.5f;
            }
            if (fish.likesDay == day) {
                score += 0.35f;
            }
            score *= rig.line.stealth * rig.hook.sizeFactor * feedBonus * clipBonus * setupBonus * reelBonus;
            if (!(player.field_70170_p.field_73012_v.nextFloat() < MathHelper.func_76131_a((float)(score * 0.25f), (float)0.05f, (float)0.9f))) continue;
            pool.add(fish);
        }
        if (pool.isEmpty()) {
            return;
        }
        FishSpecies caught = (FishSpecies)((Object)pool.get(player.field_70170_p.field_73012_v.nextInt(pool.size())));
        float weight = caught.minKg + player.field_70170_p.field_73012_v.nextFloat() * (caught.maxKg - caught.minKg);
        if (weight > rig.line.breakingKg && !rig.hasLandingNet) {
            event.getDrops().clear();
            player.func_146105_b((ITextComponent)new TextComponentString("\u041e\u0431\u0440\u044b\u0432 \u043b\u0435\u0441\u043a\u0438 \u2014 \u0442\u0440\u043e\u0444\u0435\u0439 \u0443\u0448\u0451\u043b."), true);
            return;
        }
        Item fishItem = (Item)Item.field_150901_e.func_82594_a((Object)new ResourceLocation("chubfishing_exp", "fish_" + caught.id));
        if (fishItem == null || fishItem == Items.field_190931_a) {
            return;
        }
        event.getDrops().clear();
        String result = caught.title + " (" + String.format(Locale.ROOT, "%.2f \u043a\u0433", Float.valueOf(weight)) + ", \u043f\u043e\u0432\u043e\u0434\u043e\u043a " + rig.leader.cm + " \u0441\u043c)";
        if (rig.hasKeepnet) {
            rig.keepnetFish.add(result);
            ChubFishingCompleteSystem.saveRig(player, rig);
        } else {
            event.getDrops().add((Object)new ItemStack(fishItem));
        }
        player.func_146105_b((ITextComponent)new TextComponentString("\u041f\u043e\u0439\u043c\u0430\u043d\u043e: " + result), true);
        boolean feeder = rod.getRegistryName() != null && rod.getRegistryName().func_110623_a().contains("feeder");
        int lengthCm = Math.max(
            3,
            Math.round(35.0f * (float)Math.cbrt(weight))
                + player.field_70170_p.field_73012_v.nextInt(7) - 3
        );
        ChubFishingExpansionSystem.startBite(player, caught.title, weight, lengthCm, 26.0f, feeder);
        ChubFishingAllSoundsBundle.playFishSearchAndCatch(player, caught.id, true);
    }

    private static float getInventoryBonus(EntityPlayer player, String prefix, float fallback) {
        float bonus = fallback;
        for (ItemStack stack : player.field_71071_by.field_70462_a) {
            if (stack.func_190926_b() || stack.func_77973_b().getRegistryName() == null || !stack.func_77973_b().getRegistryName().func_110623_a().startsWith(prefix)) continue;
            TackleItemKind kind = stack.func_77973_b() == ITEMS.get((Object)TackleItemKind.REEL_DAIWA_FUEGO) ? TackleItemKind.REEL_DAIWA_FUEGO : TackleItemKind.REEL_SHIMANO_SAHARA;
            bonus = Math.max(bonus, kind.bonus);
        }
        return bonus;
    }

    @SideOnly(value=Side.CLIENT)
    private static void openRigGui(EntityPlayer player) {
        Minecraft.func_71410_x().func_147108_a((GuiScreen)new RigConfigGui(player));
    }

    @SideOnly(value=Side.CLIENT)
    public static void openRigGui() {
        Minecraft mc = Minecraft.func_71410_x();
        if (mc.field_71439_g != null) {
            ChubFishingCompleteSystem.openRigGui((EntityPlayer)mc.field_71439_g);
        }
    }

    public static final class UpdateRigHandler
    implements IMessageHandler<UpdateRigMessage, IMessage> {
        @Nullable
        public IMessage onMessage(UpdateRigMessage message, MessageContext context) {
            EntityPlayerMP player = context.getServerHandler().field_147369_b;
            context.getServerHandler().field_147369_b.func_71121_q().func_152344_a(() -> UpdateRigHandler.lambda$onMessage$0((EntityPlayer)player, message));
            return null;
        }

        private static /* synthetic */ void lambda$onMessage$0(EntityPlayer player, UpdateRigMessage message) {
            ChubFishingCompleteSystem.saveRig(player, message.config);
        }
    }

    public static final class UpdateRigMessage
    implements IMessage {
        private RigConfig config;

        public UpdateRigMessage() {
        }

        private UpdateRigMessage(RigConfig config) {
            this.config = config;
        }

        public void fromBytes(ByteBuf buf) {
            this.config = RigConfig.fromNbt(ByteBufUtils.readTag((ByteBuf)buf));
        }

        public void toBytes(ByteBuf buf) {
            ByteBufUtils.writeTag((ByteBuf)buf, (NBTTagCompound)this.config.toNbt());
        }
    }

    @SideOnly(value=Side.CLIENT)
    private static final class RigConfigGui
    extends GuiScreen {
        private final EntityPlayer player;
        private final RigConfig config;

        private RigConfigGui(EntityPlayer player) {
            this.player = player;
            this.config = ChubFishingCompleteSystem.getRig(player);
        }

        public void func_73866_w_() {
            this.field_146292_n.clear();
            int x = this.field_146294_l / 2 - 110;
            int y = this.field_146295_m / 2 - 102;
            this.field_146292_n.add(new GuiButton(1, x, y, 220, 20, "\u041b\u0435\u0441\u043a\u0430: " + this.config.line.title));
            this.field_146292_n.add(new GuiButton(2, x, y + 23, 220, 20, "\u041a\u0440\u044e\u0447\u043e\u043a: " + this.config.hook.title));
            this.field_146292_n.add(new GuiButton(3, x, y + 46, 220, 20, "\u041f\u043e\u0432\u043e\u0434\u043e\u043a: " + this.config.leader.cm + " \u0441\u043c"));
            this.field_146292_n.add(new GuiButton(4, x, y + 69, 220, 20, "\u041d\u0430\u0436\u0438\u0432\u043a\u0430: " + this.config.bait.title));
            this.field_146292_n.add(new GuiButton(5, x, y + 92, 220, 20, "\u041a\u043b\u0438\u043f\u0441\u0430: " + this.config.clipMeters + " \u043c"));
            this.field_146292_n.add(new GuiButton(6, x, y + 115, 220, 20, "\u0421\u0430\u0434\u043e\u043a: " + (this.config.hasKeepnet ? "\u0412\u041a\u041b" : "\u0412\u042b\u041a\u041b")));
            this.field_146292_n.add(new GuiButton(7, x, y + 138, 220, 20, "\u041f\u0440\u0438\u043a\u043e\u0440\u043c\u043a\u0430: " + this.config.baseA.title + " + " + this.config.baseB.title));
            this.field_146292_n.add(new GuiButton(8, x, y + 161, 220, 20, "\u0421\u0442\u0443\u043b: " + (this.config.hasChair ? "\u0412\u041a\u041b" : "\u0412\u042b\u041a\u041b") + " | \u041f\u043b\u0430\u0442\u0444\u043e\u0440\u043c\u0430: " + (this.config.hasPlatform ? "\u0412\u041a\u041b" : "\u0412\u042b\u041a\u041b")));
            this.field_146292_n.add(new GuiButton(9, x, y + 184, 220, 20, "\u0421\u043e\u0445\u0440\u0430\u043d\u0438\u0442\u044c"));
        }

        protected void func_146284_a(GuiButton button) throws IOException {
            switch (button.field_146127_k) {
                case 1: {
                    this.config.line = (LineType)RigConfigGui.next((Enum[])LineType.values(), (Enum)this.config.line);
                    break;
                }
                case 2: {
                    this.config.hook = (HookSize)RigConfigGui.next((Enum[])HookSize.values(), (Enum)this.config.hook);
                    break;
                }
                case 3: {
                    this.config.leader = (LeaderLength)RigConfigGui.next((Enum[])LeaderLength.values(), (Enum)this.config.leader);
                    break;
                }
                case 4: {
                    this.config.bait = (BaitType)RigConfigGui.next((Enum[])BaitType.values(), (Enum)this.config.bait);
                    break;
                }
                case 5: {
                    this.config.targetFeedMeters = this.config.clipMeters = this.config.clipMeters >= 60 ? 5 : this.config.clipMeters + 5;
                    break;
                }
                case 6: {
                    this.config.hasKeepnet = !this.config.hasKeepnet;
                    break;
                }
                case 7: {
                    this.config.baseA = (GroundbaitBase)RigConfigGui.next((Enum[])GroundbaitBase.values(), (Enum)this.config.baseA);
                    this.config.baseB = (GroundbaitBase)RigConfigGui.next((Enum[])GroundbaitBase.values(), (Enum)this.config.baseB);
                    this.config.aroma = (GroundbaitAroma)RigConfigGui.next((Enum[])GroundbaitAroma.values(), (Enum)this.config.aroma);
                    break;
                }
                case 8: {
                    this.config.hasChair = !this.config.hasChair;
                    this.config.hasPlatform = !this.config.hasPlatform;
                    break;
                }
                case 9: {
                    ChubFishingCompleteSystem.saveRig(this.player, this.config);
                    NETWORK.sendToServer((IMessage)new UpdateRigMessage(this.config));
                    this.player.func_145747_a((ITextComponent)new TextComponentString("\u041d\u0430\u0441\u0442\u0440\u043e\u0439\u043a\u0438 \u0441\u043d\u0430\u0441\u0442\u0435\u0439 \u0441\u043e\u0445\u0440\u0430\u043d\u0435\u043d\u044b."));
                    this.field_146297_k.func_147108_a(null);
                    return;
                }
                default: {
                    return;
                }
            }
            this.func_73866_w_();
        }

        private static <T extends Enum<T>> T next(T[] values, T current) {
            return values[(current.ordinal() + 1) % values.length];
        }

        public void func_73863_a(int mouseX, int mouseY, float partialTicks) {
            this.func_146276_q_();
            this.func_73732_a(this.field_146289_q, "\u041d\u0430\u0441\u0442\u0440\u043e\u0439\u043a\u0430 \u0441\u043d\u0430\u0441\u0442\u0435\u0439", this.field_146294_l / 2, this.field_146295_m / 2 - 117, 0xFFFFFF);
            super.func_73863_a(mouseX, mouseY, partialTicks);
        }
    }

    private static class EncyclopediaItem
    extends Item {
        private EncyclopediaItem() {
        }

        public ActionResult<ItemStack> func_77659_a(World world, EntityPlayer player, EnumHand hand) {
            if (world.field_72995_K) {
                ChubFishingCompleteSystem.openRigGui(player);
            }
            return new ActionResult(EnumActionResult.SUCCESS, (Object)player.func_184586_b(hand));
        }
    }

    private static final class FeedSpot {
        private final float power;
        private final long expiresAt;

        private FeedSpot(float power, long expiresAt) {
            this.power = power;
            this.expiresAt = expiresAt;
        }
    }

    private static final class FeedSpotKey {
        private final World world;
        private final BlockPos pos;

        private FeedSpotKey(World world, BlockPos pos) {
            this.world = world;
            this.pos = pos;
        }

        @Override
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FeedSpotKey)) {
                return false;
            }
            FeedSpotKey key = (FeedSpotKey)other;
            return this.world == key.world && this.pos.equals(key.pos);
        }

        @Override
        public int hashCode() {
            return 31 * System.identityHashCode(this.world) + this.pos.hashCode();
        }
    }

    public static final class RigConfig {
        public LineType line = LineType.MONO_030;
        public HookSize hook = HookSize.HOOK_8;
        public LeaderLength leader = LeaderLength.L_50;
        public BaitType bait = BaitType.WORM;
        public GroundbaitBase baseA = GroundbaitBase.BRAN;
        public GroundbaitBase baseB = GroundbaitBase.HEMP;
        public GroundbaitAroma aroma = GroundbaitAroma.GARLIC;
        public int clipMeters = 25;
        public int targetFeedMeters = 25;
        public boolean hasChair;
        public boolean hasPlatform;
        public boolean hasKeepnet = true;
        public boolean hasLandingNet = true;
        public final List<String> keepnetFish = new ArrayList<String>();

        public NBTTagCompound toNbt() {
            NBTTagCompound tag = new NBTTagCompound();
            tag.func_74778_a("line", this.line.name());
            tag.func_74778_a("hook", this.hook.name());
            tag.func_74768_a("leader", this.leader.cm);
            tag.func_74778_a("bait", this.bait.name());
            tag.func_74778_a("baseA", this.baseA.name());
            tag.func_74778_a("baseB", this.baseB.name());
            tag.func_74778_a("aroma", this.aroma.name());
            tag.func_74768_a("clip", this.clipMeters);
            tag.func_74768_a("feedDist", this.targetFeedMeters);
            tag.func_74757_a("chair", this.hasChair);
            tag.func_74757_a("platform", this.hasPlatform);
            tag.func_74757_a("keepnet", this.hasKeepnet);
            tag.func_74757_a("landingNet", this.hasLandingNet);
            NBTTagList fish = new NBTTagList();
            for (String entry : this.keepnetFish) {
                fish.func_74742_a((NBTBase)new NBTTagString(entry));
            }
            tag.func_74782_a("fish", (NBTBase)fish);
            return tag;
        }

        public static RigConfig fromNbt(@Nullable NBTTagCompound tag) {
            RigConfig config = new RigConfig();
            if (tag == null) {
                return config;
            }
            config.line = (LineType)RigConfig.enumValue((Enum[])LineType.values(), (String)tag.func_74779_i("line"), (Enum)config.line);
            config.hook = (HookSize)RigConfig.enumValue((Enum[])HookSize.values(), (String)tag.func_74779_i("hook"), (Enum)config.hook);
            config.bait = (BaitType)RigConfig.enumValue((Enum[])BaitType.values(), (String)tag.func_74779_i("bait"), (Enum)config.bait);
            config.baseA = (GroundbaitBase)RigConfig.enumValue((Enum[])GroundbaitBase.values(), (String)tag.func_74779_i("baseA"), (Enum)config.baseA);
            config.baseB = (GroundbaitBase)RigConfig.enumValue((Enum[])GroundbaitBase.values(), (String)tag.func_74779_i("baseB"), (Enum)config.baseB);
            config.aroma = (GroundbaitAroma)RigConfig.enumValue((Enum[])GroundbaitAroma.values(), (String)tag.func_74779_i("aroma"), (Enum)config.aroma);
            int leaderCm = tag.func_74762_e("leader");
            for (LeaderLength length : LeaderLength.values()) {
                if (length.cm != leaderCm) continue;
                config.leader = length;
            }
            config.clipMeters = MathHelper.func_76125_a((int)tag.func_74762_e("clip"), (int)5, (int)60);
            config.targetFeedMeters = MathHelper.func_76125_a((int)tag.func_74762_e("feedDist"), (int)5, (int)60);
            config.hasChair = tag.func_74767_n("chair");
            config.hasPlatform = tag.func_74767_n("platform");
            config.hasKeepnet = tag.func_74764_b("keepnet") ? tag.func_74767_n("keepnet") : true;
            config.hasLandingNet = tag.func_74764_b("landingNet") ? tag.func_74767_n("landingNet") : true;
            NBTTagList fish = tag.func_150295_c("fish", 8);
            for (int i = 0; i < fish.func_74745_c(); ++i) {
                config.keepnetFish.add(fish.func_150307_f(i));
            }
            return config;
        }

        private static <T extends Enum<T>> T enumValue(T[] values, String name, T fallback) {
            try {
                return Enum.valueOf(fallback.getDeclaringClass(), name);
            }
            catch (IllegalArgumentException ex) {
                return fallback;
            }
        }
    }

    public static enum FishSpecies {
        CHUB("chub", "\u0413\u043e\u043b\u0430\u0432\u043b\u044c", 0.1f, 8.0f, true, false, EnumSet.of(BaitType.LIVER, BaitType.CRANK, BaitType.DOUGH)),
        WHITE_BREAM("white_bream", "\u0413\u0443\u0441\u0442\u0435\u0440\u0430", 0.02f, 2.0f, true, false, EnumSet.of(BaitType.WORM, BaitType.MAGGOT)),
        ROACH("roach", "\u041f\u043b\u043e\u0442\u0432\u0430", 0.01f, 2.0f, false, false, EnumSet.of(BaitType.MAGGOT, BaitType.DOUGH, BaitType.CORN)),
        BLEAK("bleak", "\u0423\u043a\u043b\u0435\u0439\u043a\u0430", 0.005f, 0.08f, true, true, EnumSet.of(BaitType.MAGGOT, BaitType.DOUGH)),
        GUDGEON("gudgeon", "\u041f\u0435\u0441\u043a\u0430\u0440\u044c", 0.003f, 0.2f, true, false, EnumSet.of(BaitType.WORM, BaitType.MAGGOT)),
        PIKE("pike", "\u0429\u0443\u043a\u0430", 0.1f, 35.0f, false, false, EnumSet.of(BaitType.MINNOW, BaitType.SPOON)),
        ASP("asp", "\u0416\u0435\u0440\u0435\u0445", 0.5f, 6.0f, true, true, EnumSet.of(BaitType.SPOON, BaitType.CRANK)),
        PERCH("perch", "\u041e\u043a\u0443\u043d\u044c", 0.01f, 5.0f, false, false, EnumSet.of(BaitType.WORM, BaitType.CRANK, BaitType.SPOON)),
        GRAYLING("grayling", "\u0425\u0430\u0440\u0438\u0443\u0441", 0.1f, 6.0f, true, true, EnumSet.of(BaitType.MAGGOT, BaitType.SPOON)),
        BURBOT("burbot", "\u041d\u0430\u043b\u0438\u043c", 0.2f, 20.0f, true, false, EnumSet.of(BaitType.LIVER, BaitType.WORM)),
        BARBEL("barbel", "\u0423\u0441\u0430\u0447", 0.3f, 8.0f, true, false, EnumSet.of(BaitType.WORM, BaitType.MAGGOT)),
        BARRACUDA("barracuda", "\u0411\u0430\u0440\u0440\u0430\u043a\u0443\u0434\u0430", 1.0f, 45.0f, false, true, EnumSet.of(BaitType.CRANK, BaitType.SPOON, BaitType.MINNOW)),
        BREAM("bream", "\u041b\u0435\u0449", 0.1f, 8.0f, true, false, EnumSet.of(BaitType.WORM, BaitType.MAGGOT, BaitType.DOUGH, BaitType.CORN)),
        CARP("carp", "\u041a\u0430\u0440\u043f", 0.2f, 35.0f, true, false, EnumSet.of(BaitType.CORN, BaitType.DOUGH, BaitType.LIVER)),
        CATFISH("catfish", "\u0421\u043e\u043c", 1.0f, 100.0f, false, false, EnumSet.of(BaitType.LIVER, BaitType.WORM, BaitType.MINNOW)),
        CATLA("catla", "\u041a\u0430\u0442\u043b\u0430", 1.0f, 40.0f, true, true, EnumSet.of(BaitType.CORN, BaitType.DOUGH)),
        CHUB_MACKEREL("chub_mackerel", "\u0421\u043a\u0443\u043c\u0431\u0440\u0438\u044f", 0.1f, 2.0f, false, true, EnumSet.of(BaitType.SPOON, BaitType.CRANK)),
        COD("cod", "\u0422\u0440\u0435\u0441\u043a\u0430", 0.3f, 50.0f, false, false, EnumSet.of(BaitType.WORM, BaitType.MINNOW)),
        CRUCIAN_CARP("crucian_carp", "\u041a\u0430\u0440\u0430\u0441\u044c", 0.05f, 3.0f, true, false, EnumSet.of(BaitType.WORM, BaitType.MAGGOT, BaitType.CORN, BaitType.DOUGH)),
        DACE("dace", "\u0415\u043b\u0435\u0446", 0.01f, 0.8f, true, true, EnumSet.of(BaitType.MAGGOT, BaitType.WORM)),
        EEL("eel", "\u0423\u0433\u043e\u0440\u044c", 0.05f, 10.0f, false, false, EnumSet.of(BaitType.LIVER, BaitType.WORM)),
        FLOUNDER("flounder", "\u041a\u0430\u043c\u0431\u0430\u043b\u0430", 0.1f, 8.0f, false, false, EnumSet.of(BaitType.WORM, BaitType.LIVER)),
        HALIBUT("halibut", "\u041f\u0430\u043b\u0442\u0443\u0441", 0.5f, 300.0f, false, false, EnumSet.of(BaitType.MINNOW, BaitType.LIVER)),
        HERRING("herring", "\u0421\u0435\u043b\u044c\u0434\u044c", 0.01f, 1.0f, false, true, EnumSet.of(BaitType.MAGGOT, BaitType.WORM)),
        IDE("ide", "\u042f\u0437\u044c", 0.1f, 6.0f, true, false, EnumSet.of(BaitType.CORN, BaitType.MAGGOT, BaitType.WORM)),
        MAHI_MAHI("mahi_mahi", "\u041c\u0430\u0445\u0438-\u043c\u0430\u0445\u0438", 1.0f, 40.0f, false, true, EnumSet.of(BaitType.MINNOW, BaitType.CRANK, BaitType.SPOON)),
        MARLIN("marlin", "\u041c\u0430\u0440\u043b\u0438\u043d", 20.0f, 700.0f, false, true, EnumSet.of(BaitType.MINNOW, BaitType.SPOON)),
        MINNOW("minnow", "\u0413\u043e\u043b\u044c\u044f\u043d", 0.001f, 0.02f, true, true, EnumSet.of(BaitType.MAGGOT, BaitType.WORM)),
        POLLOCK("pollock", "\u041c\u0438\u043d\u0442\u0430\u0439", 0.3f, 20.0f, false, false, EnumSet.of(BaitType.MINNOW, BaitType.WORM)),
        RUDD("rudd", "\u041a\u0440\u0430\u0441\u043d\u043e\u043f\u0451\u0440\u043a\u0430", 0.02f, 2.0f, true, true, EnumSet.of(BaitType.MAGGOT, BaitType.CORN)),
        RUFF("ruff", "\u0401\u0440\u0448", 0.005f, 0.4f, true, false, EnumSet.of(BaitType.WORM, BaitType.MAGGOT)),
        SALMON("salmon", "\u041b\u043e\u0441\u043e\u0441\u044c", 0.3f, 45.0f, true, true, EnumSet.of(BaitType.MINNOW, BaitType.SPOON, BaitType.WORM)),
        SCULPIN("sculpin", "\u0411\u044b\u0447\u043e\u043a-\u043f\u043e\u0434\u043a\u0430\u043c\u0435\u043d\u0449\u0438\u043a", 0.005f, 0.4f, true, false, EnumSet.of(BaitType.WORM, BaitType.MAGGOT)),
        STERLET("sterlet", "\u0421\u0442\u0435\u0440\u043b\u044f\u0434\u044c", 0.3f, 20.0f, true, false, EnumSet.of(BaitType.LIVER, BaitType.WORM)),
        STURGEON("sturgeon", "\u041e\u0441\u0451\u0442\u0440", 1.0f, 600.0f, true, false, EnumSet.of(BaitType.LIVER, BaitType.MINNOW)),
        SWORDFISH("swordfish", "\u0420\u044b\u0431\u0430-\u043c\u0435\u0447", 20.0f, 650.0f, false, true, EnumSet.of(BaitType.MINNOW, BaitType.SPOON)),
        TAIMEN("taimen", "\u0422\u0430\u0439\u043c\u0435\u043d\u044c", 0.5f, 100.0f, true, false, EnumSet.of(BaitType.MINNOW, BaitType.SPOON)),
        TENCH("tench", "\u041b\u0438\u043d\u044c", 0.05f, 8.0f, true, false, EnumSet.of(BaitType.WORM, BaitType.CORN, BaitType.DOUGH)),
        TILAPIA("tilapia", "\u0422\u0438\u043b\u044f\u043f\u0438\u044f", 0.05f, 6.0f, true, true, EnumSet.of(BaitType.CORN, BaitType.DOUGH)),
        TROUT("trout", "\u0424\u043e\u0440\u0435\u043b\u044c", 0.05f, 30.0f, true, true, EnumSet.of(BaitType.WORM, BaitType.MAGGOT, BaitType.SPOON)),
        TUNA("tuna", "\u0422\u0443\u043d\u0435\u0446", 1.0f, 700.0f, false, true, EnumSet.of(BaitType.MINNOW, BaitType.SPOON)),
        WHALE("whale", "\u041a\u0438\u0442", 5000.0f, 100000.0f, false, false, EnumSet.of(BaitType.MINNOW, BaitType.SPOON)),
        ZANDER("zander", "\u0421\u0443\u0434\u0430\u043a", 0.1f, 20.0f, false, false, EnumSet.of(BaitType.MINNOW, BaitType.WORM, BaitType.SPOON));

        public final String id;
        public final String title;
        public final float minKg;
        public final float maxKg;
        public final boolean likesCurrent;
        public final boolean likesDay;
        public final Set<BaitType> baits;

        private FishSpecies(String id, String title, float minKg, float maxKg, boolean likesCurrent, boolean likesDay, Set<BaitType> baits) {
            this.id = id;
            this.title = title;
            this.minKg = minKg;
            this.maxKg = maxKg;
            this.likesCurrent = likesCurrent;
            this.likesDay = likesDay;
            this.baits = baits;
        }
    }

    public static enum TackleItemKind {
        ROD_MIKADO_PRINCESS("Mikado Princess", "mikado_princess_rod", true, 6.0f, 1.0f),
        ROD_FEEDER_PRO("Feeder River 100g", "rod_feeder_pro", true, 12.0f, 1.2f),
        REEL_SHIMANO_SAHARA("Shimano Sahara", "reel_shimano_sahara", false, 8.5f, 1.15f),
        REEL_DAIWA_FUEGO("Daiwa Fuego", "reel_daiwa_fuego", false, 11.5f, 1.3f),
        CHAIR("\u0420\u044b\u0431\u043e\u043b\u043e\u0432\u043d\u044b\u0439 \u0441\u0442\u0443\u043b", "fishing_chair", false, 0.0f, 1.1f),
        PLATFORM("\u0424\u0438\u0434\u0435\u0440\u043d\u0430\u044f \u043f\u043b\u0430\u0442\u0444\u043e\u0440\u043c\u0430", "platform", false, 0.0f, 1.35f),
        KEEPNET("\u0421\u0430\u0434\u043e\u043a", "keepnet", false, 0.0f, 1.0f),
        LANDING_NET("\u041f\u043e\u0434\u0441\u0430\u0447\u0435\u043a", "landing_net", false, 0.0f, 1.25f),
        ENCYCLOPEDIA("\u042d\u043d\u0446\u0438\u043a\u043b\u043e\u043f\u0435\u0434\u0438\u044f \u0440\u044b\u0431\u043e\u043b\u043e\u0432\u0430", "encyclopedia", false, 0.0f, 1.0f);

        public final String title;
        public final String registryName;
        public final boolean isRod;
        public final float dragKg;
        public final float bonus;

        private TackleItemKind(String title, String registryName, boolean isRod, float dragKg, float bonus) {
            this.title = title;
            this.registryName = registryName;
            this.isRod = isRod;
            this.dragKg = dragKg;
            this.bonus = bonus;
        }
    }

    public static enum GroundbaitAroma {
        NONE("\u0411\u0435\u0437 \u0430\u0440\u043e\u043c\u0430\u0442\u0430"),
        GARLIC("\u0427\u0435\u0441\u043d\u043e\u043a"),
        HONEY("\u041c\u0451\u0434"),
        ANISE("\u0410\u043d\u0438\u0441");

        public final String title;

        private GroundbaitAroma(String title) {
            this.title = title;
        }
    }

    public static enum GroundbaitBase {
        BRAN("\u041e\u0442\u0440\u0443\u0431\u0438", 1.0f),
        BISCUIT("\u041f\u0430\u043d\u0438\u0440\u043e\u0432\u043a\u0430", 1.15f),
        HEMP("\u041a\u043e\u043d\u043e\u043f\u043b\u044f", 1.3f),
        FISHMEAL("\u0420\u044b\u0431\u043d\u0430\u044f \u043c\u0443\u043a\u0430", 1.35f);

        public final String title;
        public final float attraction;

        private GroundbaitBase(String title, float attraction) {
            this.title = title;
            this.attraction = attraction;
        }
    }

    public static enum BaitType {
        WORM("\u0427\u0435\u0440\u0432\u044c"),
        MAGGOT("\u041e\u043f\u0430\u0440\u044b\u0448"),
        CORN("\u041a\u0443\u043a\u0443\u0440\u0443\u0437\u0430"),
        DOUGH("\u0422\u0435\u0441\u0442\u043e"),
        LIVER("\u041a\u0443\u0440\u0438\u043d\u0430\u044f \u043f\u0435\u0447\u0435\u043d\u044c"),
        CRANK("\u0412\u043e\u0431\u043b\u0435\u0440 \u043a\u0440\u044d\u043d\u043a"),
        SPOON("\u041a\u043e\u043b\u0435\u0431\u0430\u043b\u043a\u0430"),
        MINNOW("\u041c\u0438\u043d\u043d\u043e\u0443 130SP");

        public final String title;

        private BaitType(String title) {
            this.title = title;
        }
    }

    public static enum LeaderLength {
        L_15(15),
        L_30(30),
        L_50(50),
        L_80(80),
        L_120(120);

        public final int cm;

        private LeaderLength(int cm) {
            this.cm = cm;
        }
    }

    public static enum HookSize {
        HOOK_4("\u041a\u0440\u044e\u0447\u043e\u043a \u21164", 1.25f),
        HOOK_8("\u041a\u0440\u044e\u0447\u043e\u043a \u21168", 1.05f),
        HOOK_12("\u041a\u0440\u044e\u0447\u043e\u043a \u211612", 0.95f),
        HOOK_16("\u041a\u0440\u044e\u0447\u043e\u043a \u211616", 0.8f);

        public final String title;
        public final float sizeFactor;

        private HookSize(String title, float sizeFactor) {
            this.title = title;
            this.sizeFactor = sizeFactor;
        }
    }

    public static enum LineType {
        MONO_020("\u041c\u043e\u043d\u043e\u0444\u0438\u043b 0.20 \u043c\u043c", 4.2f, 0.85f),
        MONO_030("\u041c\u043e\u043d\u043e\u0444\u0438\u043b 0.30 \u043c\u043c", 8.8f, 0.7f),
        FLUORO_024("\u0424\u043b\u044e\u043e\u0440\u043e\u043a\u0430\u0440\u0431\u043e\u043d 0.24 \u043c\u043c", 6.1f, 0.96f),
        BRAID_014("\u041f\u043b\u0435\u0442\u0451\u043d\u043a\u0430 PE 10 \u043a\u0433", 10.0f, 0.62f);

        public final String title;
        public final float breakingKg;
        public final float stealth;

        private LineType(String title, float breakingKg, float stealth) {
            this.title = title;
            this.breakingKg = breakingKg;
            this.stealth = stealth;
        }
    }
}
