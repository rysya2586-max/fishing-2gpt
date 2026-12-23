/*
 * Decompiled with CFR 0.152.
 *
 * Could not load the following classes:
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.world.World
 *  net.minecraftforge.event.RegistryEvent$Register
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.registries.IForgeRegistryEntry
 */
package com.example.chubfishingexp.client.sound;

import java.util.Locale;
import java.util.Optional;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.world.World;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistryEntry;

@Mod.EventBusSubscriber(modid="chubfishing_exp")
public final class ChubFishingAllSoundsBundle {
    public static final String MODID = "chubfishing_exp";

    private ChubFishingAllSoundsBundle() {
    }

    @SubscribeEvent
    public static void onRegisterSounds(RegistryEvent.Register<SoundEvent> event) {
        for (ActionSound actionSound : ActionSound.values()) {
            event.getRegistry().register((IForgeRegistryEntry)actionSound.event);
        }
        for (Enum enum_ : FishSound.values()) {
            event.getRegistry().register((IForgeRegistryEntry)((FishSound)enum_).event);
        }
    }

    public static void playAction(EntityPlayer player, ActionSound action, float volume, float pitch) {
        if (player == null || player.field_70170_p == null || action == null) {
            return;
        }
        ChubFishingAllSoundsBundle.playAt(player.field_70170_p, player.field_70165_t, player.field_70163_u, player.field_70161_v, action.event, action.category, volume, pitch);
    }

    public static void playFish(EntityPlayer player, FishSound fish, float volume, float pitch) {
        if (player == null || player.field_70170_p == null || fish == null) {
            return;
        }
        ChubFishingAllSoundsBundle.playAt(player.field_70170_p, player.field_70165_t, player.field_70163_u, player.field_70161_v, fish.event, SoundCategory.NEUTRAL, volume, pitch);
    }

    public static void playFishSearchAndCatch(EntityPlayer player, String fishToken, boolean caught) {
        if (player == null || player.field_70170_p == null) {
            return;
        }
        ChubFishingAllSoundsBundle.playAction(player, ActionSound.FISH_SEARCH_PING, 0.85f, 1.0f);
        if (!caught) {
            return;
        }
        FishSound fish = FishSound.byIdOrName(fishToken).orElse(FishSound.CHUB);
        ChubFishingAllSoundsBundle.playFish(player, fish, 1.0f, 0.95f + player.func_70681_au().nextFloat() * 0.1f);
        ChubFishingAllSoundsBundle.playAction(player, ActionSound.RAIS_BATYA_CAUGHT_JOY, 1.25f, 1.0f);
    }

    public static void playAt(World world, double x, double y, double z, SoundEvent sound, SoundCategory category, float volume, float pitch) {
        if (world == null || sound == null || category == null) {
            return;
        }
        world.func_184148_a(null, x, y, z, sound, category, volume, pitch);
    }

    public static enum FishSound {
        CHUB("fish_chub", "\u0413\u043e\u043b\u0430\u0432\u043b\u044c"),
        WHITE_BREAM("fish_white_bream", "\u0413\u0443\u0441\u0442\u0435\u0440\u0430"),
        ROACH("fish_roach", "\u041f\u043b\u043e\u0442\u0432\u0430"),
        BLEAK("fish_bleak", "\u0423\u043a\u043b\u0435\u0439\u043a\u0430"),
        GUDGEON("fish_gudgeon", "\u041f\u0435\u0441\u043a\u0430\u0440\u044c"),
        PIKE("fish_pike", "\u0429\u0443\u043a\u0430"),
        ASP("fish_asp", "\u0416\u0435\u0440\u0435\u0445"),
        PERCH("fish_perch", "\u041e\u043a\u0443\u043d\u044c"),
        GRAYLING("fish_grayling", "\u0425\u0430\u0440\u0438\u0443\u0441"),
        BURBOT("fish_burbot", "\u041d\u0430\u043b\u0438\u043c"),
        ZANDER("fish_zander", "\u0421\u0443\u0434\u0430\u043a"),
        BREAM("fish_bream", "\u041b\u0435\u0449"),
        CARP("fish_carp", "\u041a\u0430\u0440\u043f"),
        CRUCIAN_CARP("fish_crucian_carp", "\u041a\u0430\u0440\u0430\u0441\u044c"),
        TENCH("fish_tench", "\u041b\u0438\u043d\u044c"),
        IDE("fish_ide", "\u042f\u0437\u044c"),
        RUDD("fish_rudd", "\u041a\u0440\u0430\u0441\u043d\u043e\u043f\u0451\u0440\u043a\u0430"),
        MINNOW("fish_minnow", "\u0413\u043e\u043b\u044c\u044f\u043d"),
        DACE("fish_dace", "\u0415\u043b\u0435\u0446"),
        RUFF("fish_ruff", "\u0401\u0440\u0448"),
        BARBEL("fish_barbel", "\u0423\u0441\u0430\u0447"),
        STERLET("fish_sterlet", "\u0421\u0442\u0435\u0440\u043b\u044f\u0434\u044c"),
        STURGEON("fish_sturgeon", "\u041e\u0441\u0451\u0442\u0440"),
        TAIMEN("fish_taimen", "\u0422\u0430\u0439\u043c\u0435\u043d\u044c"),
        CATFISH("fish_catfish", "\u0421\u043e\u043c"),
        TROUT("fish_trout", "\u0424\u043e\u0440\u0435\u043b\u044c"),
        EEL("fish_eel", "\u0423\u0433\u043e\u0440\u044c"),
        SCULPIN("fish_sculpin", "\u0411\u044b\u0447\u043e\u043a-\u043f\u043e\u0434\u043a\u0430\u043c\u0435\u043d\u0449\u0438\u043a"),
        SALMON("fish_salmon", "\u041b\u043e\u0441\u043e\u0441\u044c"),
        COD("fish_cod", "\u0422\u0440\u0435\u0441\u043a\u0430"),
        HERRING("fish_herring", "\u0421\u0435\u043b\u044c\u0434\u044c"),
        CHUB_MACKEREL("fish_chub_mackerel", "\u0421\u043a\u0443\u043c\u0431\u0440\u0438\u044f"),
        FLOUNDER("fish_flounder", "\u041a\u0430\u043c\u0431\u0430\u043b\u0430"),
        POLLOCK("fish_pollock", "\u041c\u0438\u043d\u0442\u0430\u0439"),
        HALIBUT("fish_halibut", "\u041f\u0430\u043b\u0442\u0443\u0441"),
        TUNA("fish_tuna", "\u0422\u0443\u043d\u0435\u0446"),
        MAHI_MAHI("fish_mahi_mahi", "\u041c\u0430\u0445\u0438-\u043c\u0430\u0445\u0438"),
        SWORDFISH("fish_swordfish", "\u041c\u0435\u0447-\u0440\u044b\u0431\u0430"),
        MARLIN("fish_marlin", "\u041c\u0430\u0440\u043b\u0438\u043d"),
        BARRACUDA("fish_barracuda", "\u0411\u0430\u0440\u0440\u0430\u043a\u0443\u0434\u0430"),
        TILAPIA("fish_tilapia", "\u0422\u0438\u043b\u044f\u043f\u0438\u044f"),
        CATLA("fish_catla", "\u041a\u0430\u0442\u043b\u0430"),
        WHALE("fish_whale", "\u041a\u0438\u0442");

        public final String id;
        public final String nameRu;
        public final SoundEvent event;

        private FishSound(String id, String nameRu) {
            this.id = id;
            this.nameRu = nameRu;
            ResourceLocation location = new ResourceLocation(ChubFishingAllSoundsBundle.MODID, id);
            this.event = (SoundEvent)new SoundEvent(location).setRegistryName(location);
        }

        public static Optional<FishSound> byIdOrName(String token) {
            if (token == null) {
                return Optional.empty();
            }
            String normalized = token.trim().toLowerCase(Locale.ROOT);
            for (FishSound fish : FishSound.values()) {
                if (!fish.id.equals(normalized) && !fish.name().toLowerCase(Locale.ROOT).equals(normalized) && !fish.nameRu.toLowerCase(Locale.ROOT).equals(normalized)) continue;
                return Optional.of(fish);
            }
            return Optional.empty();
        }
    }

    public static enum ActionSound {
        CAST_ROD("action_cast_rod", SoundCategory.PLAYERS, "\u0417\u0430\u0431\u0440\u043e\u0441 \u0441\u043d\u0430\u0441\u0442\u0438"),
        CLIP_SET("action_clip_set", SoundCategory.PLAYERS, "\u0423\u0441\u0442\u0430\u043d\u043e\u0432\u043a\u0430 \u043a\u043b\u0438\u043f\u0441\u044b \u043d\u0430 \u043a\u0430\u0442\u0443\u0448\u043a\u0435"),
        GROUNDBAIT_MIX("action_groundbait_mix", SoundCategory.PLAYERS, "\u0421\u043c\u0435\u0448\u0438\u0432\u0430\u043d\u0438\u0435 \u043f\u0440\u0438\u043a\u043e\u0440\u043c\u043a\u0438"),
        GROUNDBAIT_THROW("action_groundbait_throw", SoundCategory.PLAYERS, "\u0417\u0430\u043a\u043e\u0440\u043c \u0442\u043e\u0447\u043a\u0438"),
        SONAR_SCAN("action_sonar_scan", SoundCategory.PLAYERS, "\u041f\u043e\u0438\u0441\u043a \u0440\u044b\u0431\u044b \u044d\u0445\u043e\u043b\u043e\u0442\u043e\u043c"),
        FISH_SEARCH_PING("action_fish_search_ping", SoundCategory.PLAYERS, "\u041f\u043e\u0438\u0441\u043a \u0440\u044b\u0431\u044b \u0432 \u043f\u044f\u0442\u043d\u0435"),
        BITE_QUIVERTIP("action_bite_quivertip", SoundCategory.PLAYERS, "\u041f\u043e\u043a\u043b\u0451\u0432\u043a\u0430 \u043f\u043e \u043a\u0432\u0438\u0432\u0435\u0440\u0442\u0438\u043f\u0443"),
        BITE_FLOAT("action_bite_float", SoundCategory.PLAYERS, "\u041f\u043e\u043a\u043b\u0451\u0432\u043a\u0430 \u043f\u043e \u043f\u043e\u043f\u043b\u0430\u0432\u043a\u0443"),
        STRIKE_HOOK("action_strike_hook", SoundCategory.PLAYERS, "\u041f\u043e\u0434\u0441\u0435\u0447\u043a\u0430 \u0440\u044b\u0431\u044b"),
        REEL_TURN("action_reel_turn", SoundCategory.PLAYERS, "\u041e\u0431\u043e\u0440\u043e\u0442 \u043a\u0430\u0442\u0443\u0448\u043a\u0438"),
        DRAG_SCREAM("action_drag_scream", SoundCategory.PLAYERS, "\u0422\u0440\u0435\u0441\u043a \u0444\u0440\u0438\u043a\u0446\u0438\u043e\u043d\u0430"),
        LINE_SNAP("action_line_snap", SoundCategory.PLAYERS, "\u041e\u0431\u0440\u044b\u0432 \u043b\u0435\u0441\u043a\u0438"),
        FISH_ESCAPE("action_fish_escape", SoundCategory.PLAYERS, "\u0421\u0445\u043e\u0434 \u0440\u044b\u0431\u044b"),
        LANDING_NET("action_landing_net", SoundCategory.PLAYERS, "\u041f\u0440\u0438\u0451\u043c \u0432 \u043f\u043e\u0434\u0441\u0430\u0447\u0435\u043a"),
        KEEPNET_PUT("action_keepnet_put", SoundCategory.PLAYERS, "\u041f\u043e\u0441\u0430\u0434\u043a\u0430 \u0432 \u0441\u0430\u0434\u043e\u043a"),
        CHAIR_DEPLOY("action_chair_deploy", SoundCategory.BLOCKS, "\u0423\u0441\u0442\u0430\u043d\u043e\u0432\u043a\u0430 \u0441\u0442\u0443\u043b\u0430"),
        PLATFORM_DEPLOY("action_platform_deploy", SoundCategory.BLOCKS, "\u0423\u0441\u0442\u0430\u043d\u043e\u0432\u043a\u0430 \u0444\u0438\u0434\u0435\u0440\u043d\u043e\u0439 \u043f\u043b\u0430\u0442\u0444\u043e\u0440\u043c\u044b"),
        SIDECAR_STORE("action_sidecar_store", SoundCategory.PLAYERS, "\u0423\u043a\u043b\u0430\u0434\u043a\u0430 \u0443\u0434\u043e\u0447\u043a\u0438 \u0432 \u043a\u043e\u043b\u044f\u0441\u043a\u0443"),
        MOTO_REFUEL("action_moto_refuel", SoundCategory.PLAYERS, "\u0417\u0430\u043f\u0440\u0430\u0432\u043a\u0430 \u0418\u0416 \u041f\u043b\u0430\u043d\u0435\u0442\u0430-2"),
        MOTO_START("action_moto_start", SoundCategory.NEUTRAL, "\u0417\u0430\u043f\u0443\u0441\u043a \u0434\u0432\u0438\u0433\u0430\u0442\u0435\u043b\u044f \u0418\u0416 \u041f\u043b\u0430\u043d\u0435\u0442\u0430-2"),
        MOTO_IDLE("action_moto_idle", SoundCategory.NEUTRAL, "\u0425\u043e\u043b\u043e\u0441\u0442\u043e\u0439 \u0445\u043e\u0434 \u0418\u0416 \u041f\u043b\u0430\u043d\u0435\u0442\u0430-2"),
        MOTO_REV("action_moto_rev", SoundCategory.NEUTRAL, "\u041f\u0435\u0440\u0435\u0433\u0430\u0437\u043e\u0432\u043a\u0430 \u0418\u0416 \u041f\u043b\u0430\u043d\u0435\u0442\u0430-2"),
        MOTO_EXHAUST_POP("action_moto_exhaust_pop", SoundCategory.NEUTRAL, "\u0425\u043b\u043e\u043f\u043e\u043a \u0433\u043b\u0443\u0448\u0438\u0442\u0435\u043b\u044f \u0418\u0416 \u041f\u043b\u0430\u043d\u0435\u0442\u0430-2"),
        GUI_CLICK("action_gui_click", SoundCategory.MASTER, "\u041a\u043b\u0438\u043a \u0432 \u043c\u0435\u043d\u044e \u0441\u043d\u0430\u0441\u0442\u0435\u0439"),
        ENCYCLOPEDIA_OPEN("action_encyclopedia_open", SoundCategory.PLAYERS, "\u041e\u0442\u043a\u0440\u044b\u0442\u0438\u0435 \u044d\u043d\u0446\u0438\u043a\u043b\u043e\u043f\u0435\u0434\u0438\u0438"),
        RAIS_BATYA_CAUGHT_JOY("rais_batya_caught_joy", SoundCategory.VOICE, "\u0420\u0430\u0438\u0441 \u0431\u0430\u0442\u044f: \u0435\u0441\u0442\u044c, \u043f\u043e\u0439\u043c\u0430\u043b, \u043a\u0440\u0430\u0441\u043e\u0442\u0430!");

        public final String id;
        public final SoundCategory category;
        public final String subtitleRu;
        public final SoundEvent event;

        private ActionSound(String id, SoundCategory category, String subtitleRu) {
            this.id = id;
            this.category = category;
            this.subtitleRu = subtitleRu;
            ResourceLocation location = new ResourceLocation(ChubFishingAllSoundsBundle.MODID, id);
            this.event = (SoundEvent)new SoundEvent(location).setRegistryName(location);
        }
    }
}
