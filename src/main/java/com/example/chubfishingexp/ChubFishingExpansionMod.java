/*
 * Decompiled with CFR 0.152.
 *
 * Could not load the following classes:
 *  javax.annotation.Nonnull
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.Material
 *  net.minecraft.client.renderer.block.model.ModelResourceLocation
 *  net.minecraft.creativetab.CreativeTabs
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Items
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemBlock
 *  net.minecraft.item.ItemFishingRod
 *  net.minecraft.item.ItemFood
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.ActionResult
 *  net.minecraft.util.EnumActionResult
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.text.ITextComponent
 *  net.minecraft.util.text.TextComponentString
 *  net.minecraft.world.World
 *  net.minecraftforge.client.event.ModelRegistryEvent
 *  net.minecraftforge.client.model.ModelLoader
 *  net.minecraftforge.common.MinecraftForge
 *  net.minecraftforge.event.RegistryEvent$Register
 *  net.minecraftforge.fml.common.Mod
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.Mod$EventHandler
 *  net.minecraftforge.fml.common.SidedProxy
 *  net.minecraftforge.fml.common.event.FMLInitializationEvent
 *  net.minecraftforge.fml.common.event.FMLPreInitializationEvent
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.registry.EntityRegistry
 *  net.minecraftforge.fml.common.registry.GameRegistry
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 *  net.minecraftforge.registries.IForgeRegistryEntry
 */
package com.example.chubfishingexp;

import com.example.chubfishingexp.CommonProxy;
import com.example.chubfishingexp.EntityChub;
import com.example.chubfishingexp.block.BlockFeederPlatform;
import com.example.chubfishingexp.block.BlockFishingChair;
import com.example.chubfishingexp.block.BlockRodRest;
import com.example.chubfishingexp.client.ChubFishing3DModelsBundle;
import com.example.chubfishingexp.entity.EntityFishingSeat;
import com.example.chubfishingexp.entity.EntityGroundbaitBall;
import com.example.chubfishingexp.entity.EntityIzhPlaneta2;
import com.example.chubfishingexp.entity.EntityRodRest;
import com.example.chubfishingexp.item.ItemCustomFishingRod;
import com.example.chubfishingexp.system.ChubFishingCompleteSystem;
import com.example.chubfishingexp.system.ChubFishingExpansionSystem;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nonnull;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.biome.Biome;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.EntityRegistry;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.registries.IForgeRegistryEntry;

@Mod(modid="chubfishing_exp", name="Chub Fishing Expansion", version="1.0.6", acceptedMinecraftVersions="[1.12.2]")
public class ChubFishingExpansionMod {
    public static final String MOD_ID = "chubfishing_exp";
    public static final String VERSION = "1.0.6";
    @SidedProxy(clientSide="com.example.chubfishingexp.ClientProxy", serverSide="com.example.chubfishingexp.CommonProxy")
    public static CommonProxy PROXY;
    private static final List<Item> ITEMS;
    private static final List<Block> BLOCKS;
    private static final String[] FISH;
    private static final String[] BAITS;
    private static final String[] LINES;
    private static final String[] GROUNDBAITS;
    private static final String[] REELS;
    public static Item FLOAT_ROD;
    public static Item MIKADO_ROD;
    public static Item FEATHER_FLOAT;
    public static Item SONAR;
    public static Item HELPER_SUMMONER;
    public static Block KEEPNET;
    public static Block FISHING_CHAIR;
    public static Block FEEDER_PLATFORM;
    public static Block ROD_REST;
    public static final CreativeTabs TAB;

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        EntityRegistry.registerModEntity((ResourceLocation)new ResourceLocation(MOD_ID, "chub"), EntityChub.class, (String)"chub", (int)1, (Object)this, (int)64, (int)3, (boolean)true);
        EntityRegistry.registerModEntity((ResourceLocation)new ResourceLocation(MOD_ID, "izh_planeta_2"), EntityIzhPlaneta2.class, (String)"izh_planeta_2", (int)2, (Object)this, (int)80, (int)3, (boolean)true);
        EntityRegistry.registerModEntity((ResourceLocation)new ResourceLocation(MOD_ID, "fishing_seat"), EntityFishingSeat.class, (String)"fishing_seat", (int)3, (Object)this, (int)64, (int)3, (boolean)false);
        EntityRegistry.registerModEntity((ResourceLocation)new ResourceLocation(MOD_ID, "rod_rest"), EntityRodRest.class, (String)"rod_rest", (int)4, (Object)this, (int)64, (int)3, (boolean)false);
        EntityRegistry.registerModEntity((ResourceLocation)new ResourceLocation(MOD_ID, "groundbait_ball"), EntityGroundbaitBall.class, (String)"groundbait_ball", (int)5, (Object)this, (int)64, (int)10, (boolean)true);
        EntityRegistry.registerEgg((ResourceLocation)new ResourceLocation(MOD_ID, "izh_planeta_2"), (int)7609372, (int)11052959);
        EntityRegistry.registerEgg((ResourceLocation)new ResourceLocation(MOD_ID, "chub"), (int)10126679, (int)12938296);
        for (Biome biome : Biome.REGISTRY) {
            EntityRegistry.addSpawn(EntityChub.class, 5, 1, 3, EnumCreatureType.WATER_CREATURE, biome);
        }
        PROXY.registerRenderers();
        FLOAT_ROD = ChubFishingExpansionMod.addItem(new ItemCustomFishingRod(), "float_rod");
        FLOAT_ROD.func_77656_e(320);
        MIKADO_ROD = ChubFishingExpansionMod.addItem(new ItemCustomFishingRod(), "mikado_princess_rod");
        MIKADO_ROD.func_77656_e(480);
        FEATHER_FLOAT = ChubFishingExpansionMod.addItem(new Item(), "feather_float");
        SONAR = ChubFishingExpansionMod.addItem(new SonarItem(), "sonar_scanner");
        HELPER_SUMMONER = ChubFishingExpansionMod.addItem(new HelperItem(), "helper_summoner");
        for (String fish : FISH) {
            ChubFishingExpansionMod.addItem((Item)new ItemFood(ChubFishingExpansionMod.foodValue(fish), 0.4f, false), "fish_" + fish);
        }
        for (String bait : BAITS) {
            ChubFishingExpansionMod.addItem(new Item(), "bait_" + bait);
        }
        for (String line : LINES) {
            ChubFishingExpansionMod.addItem(new Item(), line);
        }
        for (String groundbait : GROUNDBAITS) {
            ChubFishingExpansionMod.addItem(new GroundbaitItem(), "gb_" + groundbait);
        }
        for (String reel : REELS) {
            ChubFishingExpansionMod.addItem(new Item(), "reel_" + reel);
        }
        KEEPNET = ChubFishingExpansionMod.addBlock("keepnet", Material.field_151580_n);
        FISHING_CHAIR = ChubFishingExpansionMod.addCustomBlock(new BlockFishingChair(), "fishing_chair");
        FEEDER_PLATFORM = ChubFishingExpansionMod.addCustomBlock(new BlockFeederPlatform(), "platform");
        ROD_REST = ChubFishingExpansionMod.addCustomBlock(new BlockRodRest(), "rod_rest");
        ChubFishingCompleteSystem.initialize();
        ChubFishingExpansionSystem.initialize();
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        for (Item item : ITEMS) {
            if (!item.getRegistryName().func_110623_a().startsWith("fish_")) continue;
            GameRegistry.addSmelting((Item)item, (ItemStack)new ItemStack(Items.field_179566_aV), (float)0.35f);
        }
        GameRegistry.addShapedRecipe((ResourceLocation)new ResourceLocation(MOD_ID, "float_rod"), null, (ItemStack)new ItemStack(FLOAT_ROD), (Object[])new Object[]{"  S", " SW", "S F", Character.valueOf('S'), Items.field_151055_y, Character.valueOf('W'), Items.field_151007_F, Character.valueOf('F'), FEATHER_FLOAT});
        GameRegistry.addShapedRecipe((ResourceLocation)new ResourceLocation(MOD_ID, "mikado_rod"), null, (ItemStack)new ItemStack(MIKADO_ROD), (Object[])new Object[]{"  I", " RS", "S G", Character.valueOf('I'), Items.field_151042_j, Character.valueOf('R'), FLOAT_ROD, Character.valueOf('S'), Items.field_151055_y, Character.valueOf('G'), Items.field_151074_bl});
        GameRegistry.addShapedRecipe((ResourceLocation)new ResourceLocation(MOD_ID, "feather_float"), null, (ItemStack)new ItemStack(FEATHER_FLOAT), (Object[])new Object[]{" F ", " R ", " W ", Character.valueOf('F'), Items.field_151008_G, Character.valueOf('R'), Items.field_151100_aR, Character.valueOf('W'), Items.field_151007_F});
        ChubFishingCompleteSystem.registerRecipes();
    }
    private static Item addItem(Item item, String name) {
        item.setRegistryName(MOD_ID, name);
        item.func_77655_b("chubfishing_exp." + name);
        item.func_77637_a(TAB);
        ITEMS.add(item);
        return item;
    }

    public static Item findItem(String name) {
        for (Item item : ITEMS) {
            if (item.getRegistryName() == null || !name.equals(item.getRegistryName().func_110623_a())) continue;
            return item;
        }
        return null;
    }

    private static Block addBlock(String name, Material material) {
        Block block = new Block(material);
        ChubFishingExpansionMod.configureBlock(block, name);
        return block;
    }

    private static Block addCustomBlock(Block block, String name) {
        ChubFishingExpansionMod.configureBlock(block, name);
        return block;
    }

    private static void configureBlock(Block block, String name) {
        block.setRegistryName(MOD_ID, name);
        block.func_149663_c("chubfishing_exp." + name);
        block.func_149711_c(0.8f);
        block.func_149647_a(TAB);
        BLOCKS.add(block);
    }

    private static int foodValue(String id) {
        if ("whale".equals(id) || "marlin".equals(id) || "taimen".equals(id) || "catfish".equals(id) || "halibut".equals(id)) {
            return 8;
        }
        if ("pike".equals(id) || "tuna".equals(id) || "salmon".equals(id) || "sturgeon".equals(id) || "swordfish".equals(id)) {
            return 6;
        }
        return 3;
    }

    static {
        ITEMS = new ArrayList<Item>();
        BLOCKS = new ArrayList<Block>();
        FISH = new String[]{"bream", "white_bream", "pike", "grayling", "taimen", "catfish", "crucian_carp", "perch", "whale", "swordfish", "gudgeon", "carp", "roach", "zander", "tench", "ide", "chub_mackerel", "tuna", "salmon", "trout", "sturgeon", "sterlet", "burbot", "ruff", "bleak", "asp", "barbel", "dace", "minnow", "sculpin", "eel", "herring", "cod", "pollock", "flounder", "mahi_mahi", "marlin", "barracuda", "halibut", "tilapia", "catla", "rudd", "chub"};
        BAITS = new String[]{"worm", "maggot", "corn", "boilie", "spinner_lure", "wobbler", "dough", "leech"};
        LINES = new String[]{"line_mono_014", "line_mono_022", "line_braid_018", "line_fluoro_020"};
        GROUNDBAITS = new String[]{"groundbait_bream", "groundbait_predator", "groundbait_universal"};
        REELS = new String[]{"shimano_sahara", "daiwa_fuego"};
        TAB = new CreativeTabs("chubfishing_exp_tab"){

            @Nonnull
            public ItemStack func_78016_d() {
                return new ItemStack((Item)(FLOAT_ROD == null ? Items.field_151112_aM : FLOAT_ROD));
            }
        };
    }

    private static class HelperItem
    extends Item {
        private HelperItem() {
        }

        public ActionResult<ItemStack> func_77659_a(World world, EntityPlayer player, EnumHand hand) {
            if (!world.field_72995_K) {
                player.func_145747_a((ITextComponent)new TextComponentString("\u041f\u043e\u043c\u043e\u0449\u043d\u0438\u043a \u0420\u0430\u0438\u0441 \u043f\u0440\u0438\u0441\u043e\u0435\u0434\u0438\u043d\u0438\u043b\u0441\u044f \u043a \u0440\u044b\u0431\u0430\u043b\u043a\u0435!"));
            }
            return new ActionResult(EnumActionResult.SUCCESS, (Object)player.func_184586_b(hand));
        }
    }

    private static class SonarItem
    extends Item {
        private SonarItem() {
        }

        public ActionResult<ItemStack> func_77659_a(World world, EntityPlayer player, EnumHand hand) {
            if (!world.field_72995_K) {
                player.func_145747_a((ITextComponent)new TextComponentString("\u042d\u0445\u043e\u043b\u043e\u0442: \u043f\u0440\u043e\u0432\u0435\u0440\u044c\u0442\u0435 \u0431\u043b\u0438\u0436\u0430\u0439\u0448\u0443\u044e \u0442\u043e\u0447\u043a\u0443 \u043b\u043e\u0432\u043b\u0438."));
            }
            return new ActionResult(EnumActionResult.SUCCESS, (Object)player.func_184586_b(hand));
        }
    }

    private static class GroundbaitItem
    extends Item {
        private GroundbaitItem() {
        }

        public ActionResult<ItemStack> func_77659_a(World world, EntityPlayer player, EnumHand hand) {
            ItemStack stack = player.func_184586_b(hand);
            if (!world.field_72995_K) {
                EntityGroundbaitBall ball = new EntityGroundbaitBall(world, player);
                Vec3d look = player.func_70040_Z();
                ball.func_70016_h(
                    look.field_72450_a * 1.5,
                    look.field_72448_b * 1.5 + 0.1,
                    look.field_72449_c * 1.5
                );
                world.func_72838_d(ball);
                if (!player.field_71075_bZ.field_75098_d) {
                    stack.func_190918_g(1);
                }
            }
            return new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
        }
    }

    @Mod.EventBusSubscriber(modid="chubfishing_exp")
    public static class Registration {
        @SubscribeEvent
        public static void registerItems(RegistryEvent.Register<Item> event) {
            event.getRegistry().registerAll((IForgeRegistryEntry[])ITEMS.toArray(new Item[0]));
            for (Block block : BLOCKS) {
                event.getRegistry().register(new ItemBlock(block).setRegistryName(block.getRegistryName()));
            }
        }

        @SubscribeEvent
        public static void registerBlocks(RegistryEvent.Register<Block> event) {
            event.getRegistry().registerAll((IForgeRegistryEntry[])BLOCKS.toArray(new Block[0]));
        }

        @SubscribeEvent
        @SideOnly(value=Side.CLIENT)
        public static void registerModels(ModelRegistryEvent event) {
            for (Item item : ITEMS) {
                ChubFishing3DModelsBundle.register(item, item.getRegistryName().func_110623_a());
            }
            for (Block block : BLOCKS) {
                Item item = Item.func_150898_a((Block)block);
                ModelLoader.setCustomModelResourceLocation((Item)item, (int)0, (ModelResourceLocation)new ModelResourceLocation(block.getRegistryName(), "inventory"));
            }
        }
    }
}
