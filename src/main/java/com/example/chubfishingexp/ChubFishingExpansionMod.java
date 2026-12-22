package com.example.chubfishingexp;

import com.example.chubfishingexp.client.RenderIzhPlaneta2;
import com.example.chubfishingexp.entity.EntityFishingSeat;
import com.example.chubfishingexp.entity.EntityIzhPlaneta2;
import com.example.chubfishingexp.entity.EntityRodRest;
import com.example.chubfishingexp.item.ItemIzhPlaneta2;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.EntityRegistry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@Mod(
        modid = ChubFishingExpansionMod.MODID,
        name = ChubFishingExpansionMod.NAME,
        version = ChubFishingExpansionMod.VERSION
)
public class ChubFishingExpansionMod {

    public static final String MODID = "chubfishingexp";
    public static final String NAME = "Chub Fishing Expansion";
    public static final String VERSION = "2.2";

    @Mod.Instance(MODID)
    public static ChubFishingExpansionMod instance;

    public static final Item IZH_PLANETA_2 = new ItemIzhPlaneta2()
            .setRegistryName(MODID, "izh_planeta_2")
            .setTranslationKey("izh_planeta_2");

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        int id = 0;
        EntityRegistry.registerModEntity(
                new ResourceLocation(MODID, "izh_planeta_2"),
                EntityIzhPlaneta2.class,
                "izh_planeta_2",
                id++,
                this,
                80,
                1,
                true
        );
        EntityRegistry.registerModEntity(
                new ResourceLocation(MODID, "fishing_seat"),
                EntityFishingSeat.class,
                "fishing_seat",
                id++,
                this,
                64,
                3,
                true
        );
        EntityRegistry.registerModEntity(
                new ResourceLocation(MODID, "rod_rest"),
                EntityRodRest.class,
                "rod_rest",
                id++,
                this,
                64,
                3,
                true
        );

        if (event.getSide().isClient()) {
            registerClientRenderers();
        }
    }

    @SideOnly(Side.CLIENT)
    private void registerClientRenderers() {
        RenderingRegistry.registerEntityRenderingHandler(
                EntityIzhPlaneta2.class,
                RenderIzhPlaneta2::new
        );
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
    }

    @Mod.EventBusSubscriber(modid = MODID)
    public static class RegistrationHandler {

        @SubscribeEvent
        public static void registerItems(RegistryEvent.Register<Item> event) {
            event.getRegistry().register(IZH_PLANETA_2);
        }

        @SideOnly(Side.CLIENT)
        @SubscribeEvent
        public static void registerModels(ModelRegistryEvent event) {
            ModelLoader.setCustomModelResourceLocation(
                    IZH_PLANETA_2,
                    0,
                    new ModelResourceLocation(IZH_PLANETA_2.getRegistryName(), "inventory")
            );
        }
    }
}
