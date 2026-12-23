/*
 * Decompiled with CFR 0.152.
 *
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.entity.EntityPlayerSP
 *  net.minecraft.client.settings.KeyBinding
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraftforge.common.MinecraftForge
 *  net.minecraftforge.fml.client.registry.ClientRegistry
 *  net.minecraftforge.fml.client.registry.RenderingRegistry
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$ClientTickEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$Phase
 */
package com.example.chubfishingexp;

import com.example.chubfishingexp.CommonProxy;
import com.example.chubfishingexp.EntityChub;
import com.example.chubfishingexp.RenderChub;
import com.example.chubfishingexp.client.RenderFishingSeat;
import com.example.chubfishingexp.client.RenderIzhPlaneta2;
import com.example.chubfishingexp.client.RenderRodRest;
import com.example.chubfishingexp.entity.EntityFishingSeat;
import com.example.chubfishingexp.entity.EntityGroundbaitBall;
import com.example.chubfishingexp.entity.EntityIzhPlaneta2;
import com.example.chubfishingexp.entity.EntityRodRest;
import com.example.chubfishingexp.system.ChubFishingCompleteSystem;
import com.example.chubfishingexp.system.ChubFishingExpansionSystem;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.renderer.entity.RenderSnowball;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

public class ClientProxy
extends CommonProxy {
    private static final Map<String, KeyBinding> KEYS = new HashMap<String, KeyBinding>();

    @Override
    public void registerRenderers() {
        RenderingRegistry.registerEntityRenderingHandler(EntityChub.class, RenderChub::new);
        RenderingRegistry.registerEntityRenderingHandler(
            EntityGroundbaitBall.class,
            manager -> new RenderSnowball<>(
                manager,
                ChubFishingExpansionMod.findItem("gb_groundbait_universal"),
                Minecraft.func_71410_x().func_175599_af()
            )
        );
        RenderingRegistry.registerEntityRenderingHandler(EntityIzhPlaneta2.class, RenderIzhPlaneta2::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityFishingSeat.class, RenderFishingSeat::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityRodRest.class, RenderRodRest::new);
        this.registerKey("strike_or_reel", 19);
        this.registerKey("open_rig_gui", 36);
        this.registerKey("open_comfort_gui", 37);
        this.registerKey("quick_groundbait", 34);
        this.registerKey("read_sonar", 35);
        this.registerKey("store_rod_sidecar", 47);
        MinecraftForge.EVENT_BUS.register((Object)this);
    }

    private void registerKey(String name, int keyCode) {
        KeyBinding binding = new KeyBinding("key.chubfishing." + name, keyCode, "key.categories.chubfishing");
        ClientRegistry.registerKeyBinding((KeyBinding)binding);
        KEYS.put(name, binding);
    }

    @SubscribeEvent
    public void onClientTick(TickEvent.ClientTickEvent event) {
        EntityPlayerSP player;
        if (event.phase != TickEvent.Phase.END) {
            return;
        }
        if (KEYS.get("strike_or_reel").func_151468_f() && (player = Minecraft.func_71410_x().field_71439_g) != null) {
            ChubFishingExpansionSystem.sendAction(ChubFishingExpansionSystem.getFight((EntityPlayer)player).biteAlert ? 1 : 2);
        }
        if (KEYS.get("open_rig_gui").func_151468_f()) {
            ChubFishingCompleteSystem.openRigGui();
        }
        if (KEYS.get("open_comfort_gui").func_151468_f()) {
            ChubFishingExpansionSystem.openComfortGui();
        }
        if (KEYS.get("quick_groundbait").func_151468_f()) {
            ChubFishingExpansionSystem.sendAction(6);
        }
        if (KEYS.get("read_sonar").func_151468_f()) {
            ChubFishingExpansionSystem.sendAction(3);
        }
        if (KEYS.get("store_rod_sidecar").func_151468_f()) {
            ChubFishingExpansionSystem.sendAction(5);
        }
    }
}
