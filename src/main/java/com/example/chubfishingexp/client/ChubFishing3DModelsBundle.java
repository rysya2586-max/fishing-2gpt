/*
 * Decompiled with CFR 0.152.
 *
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.entity.EntityPlayerSP
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.model.ModelRenderer
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.block.model.ModelResourceLocation
 *  net.minecraft.client.renderer.tileentity.TileEntityItemStackRenderer
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.MathHelper
 *  net.minecraftforge.client.model.ModelLoader
 */
package com.example.chubfishingexp.client;

import com.example.chubfishingexp.system.ChubFishingExpansionSystem;
import com.example.chubfishingexp.client.models.ChubFishingHdModelsSuite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.tileentity.TileEntityItemStackRenderer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.client.model.ModelLoader;

public final class ChubFishing3DModelsBundle {
    private static final Map<Item, String> FISH_ITEMS = new HashMap<Item, String>();
    private static final Map<Item, TackleType> TACKLE_ITEMS = new HashMap<Item, TackleType>();
    private static final UnifiedFishingItemRenderer RENDERER = new UnifiedFishingItemRenderer();

    private ChubFishing3DModelsBundle() {
    }

    public static void register(Item item, String id) {
        if (id.startsWith("fish_")) {
            FISH_ITEMS.put(item, id);
        } else if (id.endsWith("_rod") || id.startsWith("rod_") || id.startsWith("feeder_")) {
            TACKLE_ITEMS.put(item, TackleType.ROD);
        } else if (id.startsWith("reel_")) {
            TACKLE_ITEMS.put(item, TackleType.REEL);
        } else if (id.startsWith("line_")) {
            TACKLE_ITEMS.put(item, TackleType.LINE);
        } else if (id.startsWith("bait_")) {
            TACKLE_ITEMS.put(item, TackleType.BAIT);
        } else if (id.startsWith("gb_") || id.startsWith("groundbait")) {
            TACKLE_ITEMS.put(item, TackleType.GROUNDBAIT);
        } else if (id.startsWith("float_") || id.startsWith("feather_float")) {
            TACKLE_ITEMS.put(item, TackleType.FLOAT);
        } else if (id.startsWith("sonar_") || id.equals("sonar_scanner")) {
            TACKLE_ITEMS.put(item, TackleType.SONAR);
        } else {
            TACKLE_ITEMS.put(item, TackleType.ACCESSORY);
        }
        if (FISH_ITEMS.containsKey(item) || TACKLE_ITEMS.containsKey(item)) {
            item.setTileEntityItemStackRenderer((TileEntityItemStackRenderer)RENDERER);
        }
        ModelLoader.setCustomModelResourceLocation((Item)item, (int)0, (ModelResourceLocation)new ModelResourceLocation(item.getRegistryName(), "inventory"));
    }

    private static ResourceLocation texture(String name) {
        return new ResourceLocation("chubfishing_exp", "textures/items/" + name + ".png");
    }

    public static final class AnimatedAccessory3DModel
    extends ModelBase {
        private final ModelRenderer body;
        private final ModelRenderer accent;
        private final ModelRenderer base;

        public AnimatedAccessory3DModel() {
            this.field_78090_t = 32;
            this.field_78089_u = 32;
            this.body = new ModelRenderer((ModelBase)this, 0, 0);
            this.body.func_78789_a(-3.0f, -3.0f, -2.0f, 6, 6, 4);
            this.accent = new ModelRenderer((ModelBase)this, 0, 12);
            this.accent.func_78789_a(-2.0f, -2.0f, -3.0f, 4, 4, 1);
            this.base = new ModelRenderer((ModelBase)this, 12, 12);
            this.base.func_78789_a(-2.0f, 2.5f, -2.5f, 4, 1, 5);
            this.body.func_78792_a(this.accent);
            this.body.func_78792_a(this.base);
        }

        public void renderAnimated(float scale, float time) {
            this.body.field_78796_g = MathHelper.func_76126_a((float)(time * 0.06f)) * 0.04f;
            this.body.func_78785_a(scale);
        }
    }

    public static final class AnimatedSonar3DModel
    extends ModelBase {
        private final ModelRenderer unit;
        private final ModelRenderer screen;
        private final ModelRenderer handle;

        public AnimatedSonar3DModel() {
            this.field_78090_t = 32;
            this.field_78089_u = 32;
            this.unit = new ModelRenderer((ModelBase)this, 0, 0);
            this.unit.func_78789_a(-4.0f, -3.0f, -2.0f, 8, 6, 4);
            this.screen = new ModelRenderer((ModelBase)this, 0, 16);
            this.screen.func_78789_a(-3.0f, -2.0f, -2.5f, 6, 4, 1);
            this.handle = new ModelRenderer((ModelBase)this, 16, 16);
            this.handle.func_78789_a(-1.0f, 3.0f, -1.0f, 2, 5, 2);
            this.unit.func_78792_a(this.screen);
            this.unit.func_78792_a(this.handle);
        }

        public void renderAnimated(float scale, float time) {
            this.unit.field_78796_g = MathHelper.func_76126_a((float)(time * 0.06f)) * 0.1f;
            this.unit.func_78785_a(scale);
        }
    }

    public static final class AnimatedFloat3DModel
    extends ModelBase {
        private final ModelRenderer body;
        private final ModelRenderer antenna;

        public AnimatedFloat3DModel() {
            this.field_78090_t = 32;
            this.field_78089_u = 32;
            this.body = new ModelRenderer((ModelBase)this, 0, 0);
            this.body.func_78789_a(-2.0f, -4.0f, -2.0f, 4, 8, 4);
            this.antenna = new ModelRenderer((ModelBase)this, 12, 0);
            this.antenna.func_78789_a(-0.5f, -10.0f, -0.5f, 1, 6, 1);
            this.body.func_78792_a(this.antenna);
        }

        public void renderAnimated(float scale, float time) {
            this.body.field_78808_h = MathHelper.func_76126_a((float)(time * 0.12f)) * 0.08f;
            this.body.func_78785_a(scale);
        }
    }

    public static final class AnimatedGroundbait3DModel
    extends ModelBase {
        private final ModelRenderer bucket;
        private final ModelRenderer rim;

        public AnimatedGroundbait3DModel() {
            this.field_78090_t = 32;
            this.field_78089_u = 32;
            this.bucket = new ModelRenderer((ModelBase)this, 0, 0);
            this.bucket.func_78789_a(-3.5f, -3.0f, -3.5f, 7, 6, 7);
            this.rim = new ModelRenderer((ModelBase)this, 0, 16);
            this.rim.func_78789_a(-4.0f, -4.0f, -4.0f, 8, 1, 8);
            this.bucket.func_78792_a(this.rim);
        }

        public void renderAnimated(float scale, float time) {
            this.bucket.field_78796_g = time * 0.035f;
            this.bucket.func_78785_a(scale);
        }
    }

    public static final class AnimatedBait3DModel
    extends ModelBase {
        private final ModelRenderer ball;
        private final ModelRenderer hook;

        public AnimatedBait3DModel() {
            this.field_78090_t = 32;
            this.field_78089_u = 32;
            this.ball = new ModelRenderer((ModelBase)this, 0, 0);
            this.ball.func_78789_a(-2.5f, -2.5f, -2.5f, 5, 5, 5);
            this.hook = new ModelRenderer((ModelBase)this, 16, 0);
            this.hook.func_78789_a(-0.5f, 2.0f, -0.5f, 1, 5, 1);
            this.hook.field_78808_h = 0.45f;
            this.ball.func_78792_a(this.hook);
        }

        public void renderAnimated(float scale, float time) {
            this.ball.field_78796_g = MathHelper.func_76126_a((float)(time * 0.08f)) * 0.12f;
            this.ball.func_78785_a(scale);
        }
    }

    public static final class AnimatedLine3DModel
    extends ModelBase {
        private final ModelRenderer spool;
        private final ModelRenderer sideA;
        private final ModelRenderer sideB;

        public AnimatedLine3DModel() {
            this.field_78090_t = 32;
            this.field_78089_u = 32;
            this.spool = new ModelRenderer((ModelBase)this, 0, 0);
            this.spool.func_78789_a(-4.0f, -4.0f, -1.5f, 8, 8, 3);
            this.sideA = new ModelRenderer((ModelBase)this, 16, 0);
            this.sideA.func_78789_a(-5.0f, -3.5f, -2.0f, 1, 7, 4);
            this.sideB = new ModelRenderer((ModelBase)this, 16, 0);
            this.sideB.func_78789_a(4.0f, -3.5f, -2.0f, 1, 7, 4);
            this.spool.func_78792_a(this.sideA);
            this.spool.func_78792_a(this.sideB);
        }

        public void renderAnimated(float scale, float phase) {
            this.spool.field_78808_h = phase;
            this.spool.func_78785_a(scale);
        }
    }

    public static final class AnimatedReel3DModel
    extends ModelBase {
        private final ModelRenderer body;
        private final ModelRenderer foot;
        private final ModelRenderer spool;
        private final ModelRenderer rotor;
        private final ModelRenderer handle;

        public AnimatedReel3DModel() {
            this.field_78090_t = 32;
            this.field_78089_u = 32;
            this.body = new ModelRenderer((ModelBase)this, 0, 0);
            this.body.func_78789_a(-2.0f, -2.5f, -2.0f, 4, 5, 4);
            this.foot = new ModelRenderer((ModelBase)this, 0, 12);
            this.foot.func_78789_a(-1.0f, 2.0f, -4.0f, 2, 1, 6);
            this.spool = new ModelRenderer((ModelBase)this, 16, 0);
            this.spool.func_78789_a(-2.4f, -5.5f, -2.4f, 5, 3, 5);
            this.rotor = new ModelRenderer((ModelBase)this, 16, 10);
            this.rotor.func_78789_a(-3.0f, -3.5f, -0.8f, 6, 1, 2);
            this.handle = new ModelRenderer((ModelBase)this, 16, 15);
            this.handle.func_78789_a(2.0f, -1.0f, -0.5f, 4, 1, 1);
            this.body.func_78792_a(this.foot);
            this.body.func_78792_a(this.spool);
            this.body.func_78792_a(this.rotor);
            this.body.func_78792_a(this.handle);
        }

        public void renderAnimated(float scale, float rotorAngle, boolean fuegoAccent) {
            this.rotor.field_78796_g = rotorAngle;
            this.handle.field_78808_h = rotorAngle * 0.5f;
            this.spool.field_78808_h = fuegoAccent ? 0.06f : 0.0f;
            this.body.func_78785_a(scale);
        }
    }

    public static final class AnimatedRod3DModel
    extends ModelBase {
        private final ModelRenderer handle;
        private final ModelRenderer reelSeat;
        private final ModelRenderer middle;
        private final ModelRenderer tip;

        public AnimatedRod3DModel() {
            this.field_78090_t = 32;
            this.field_78089_u = 32;
            this.handle = new ModelRenderer((ModelBase)this, 0, 0);
            this.handle.func_78789_a(-1.2f, 0.0f, -1.2f, 2, 10, 2);
            this.handle.func_78793_a(0.0f, 8.0f, 0.0f);
            this.reelSeat = new ModelRenderer((ModelBase)this, 10, 0);
            this.reelSeat.func_78789_a(-1.6f, -1.5f, -2.5f, 3, 3, 3);
            this.reelSeat.func_78793_a(0.0f, 6.0f, -1.0f);
            this.middle = new ModelRenderer((ModelBase)this, 0, 14);
            this.middle.func_78789_a(-0.7f, -14.0f, -0.7f, 1, 14, 1);
            this.middle.func_78793_a(0.0f, 8.0f, 0.0f);
            this.tip = new ModelRenderer((ModelBase)this, 6, 14);
            this.tip.func_78789_a(-0.4f, -14.0f, -0.4f, 1, 14, 1);
            this.tip.func_78793_a(0.0f, -14.0f, 0.0f);
            this.middle.func_78792_a(this.tip);
        }

        public void renderAnimated(float scale, float bend, float sway, float time, String rodId) {
            float lengthFactor = rodId.contains("feeder") ? 1.25f : (rodId.contains("bolognese") ? 1.18f : (rodId.contains("workhorse") || rodId.contains("catana") ? 1.1f : (rodId.contains("mikado") || rodId.contains("float") ? 0.92f : 1.0f)));
            this.middle.field_78795_f = (bend * 0.32f + sway) * lengthFactor;
            this.tip.field_78795_f = bend * (rodId.contains("feeder") ? 1.05f : 0.78f) + MathHelper.func_76126_a((float)(time * 0.8f)) * bend * 0.08f;
            GlStateManager.func_179094_E();
            GlStateManager.func_179152_a((float)lengthFactor, (float)lengthFactor, (float)lengthFactor);
            this.handle.func_78785_a(scale);
            this.reelSeat.func_78785_a(scale);
            this.middle.func_78785_a(scale);
            GlStateManager.func_179121_F();
        }
    }

    public static final class AnimatedFish3DModel
    extends ModelBase {
        private final ModelRenderer body;
        private final ModelRenderer rear;
        private final ModelRenderer tail;
        private final ModelRenderer dorsal;
        private final ModelRenderer leftFin;
        private final ModelRenderer rightFin;

        public AnimatedFish3DModel() {
            this.field_78090_t = 32;
            this.field_78089_u = 32;
            this.body = new ModelRenderer((ModelBase)this, 0, 0);
            this.body.func_78789_a(-2.0f, -2.0f, -5.0f, 4, 4, 8);
            this.rear = new ModelRenderer((ModelBase)this, 0, 13);
            this.rear.func_78789_a(-1.5f, -1.5f, 0.0f, 3, 3, 4);
            this.rear.func_78793_a(0.0f, 0.0f, 2.0f);
            this.tail = new ModelRenderer((ModelBase)this, 16, 13);
            this.tail.func_78789_a(-0.5f, -3.0f, 0.0f, 1, 6, 4);
            this.tail.func_78793_a(0.0f, 0.0f, 4.0f);
            this.dorsal = new ModelRenderer((ModelBase)this, 18, 0);
            this.dorsal.func_78789_a(-0.5f, -3.0f, -1.0f, 1, 3, 5);
            this.dorsal.func_78793_a(0.0f, -1.5f, 0.0f);
            this.leftFin = new ModelRenderer((ModelBase)this, 20, 8);
            this.leftFin.func_78789_a(0.0f, 0.0f, -1.0f, 3, 1, 3);
            this.leftFin.func_78793_a(1.8f, 0.5f, -1.0f);
            this.rightFin = new ModelRenderer((ModelBase)this, 20, 8);
            this.rightFin.field_78809_i = true;
            this.rightFin.func_78789_a(-3.0f, 0.0f, -1.0f, 3, 1, 3);
            this.rightFin.func_78793_a(-1.8f, 0.5f, -1.0f);
            this.body.func_78792_a(this.rear);
            this.rear.func_78792_a(this.tail);
            this.body.func_78792_a(this.dorsal);
            this.body.func_78792_a(this.leftFin);
            this.body.func_78792_a(this.rightFin);
        }

        public void renderAnimated(float scale, float phase, float amplitude, boolean tallDorsal, boolean longSnout, String fishId) {
            this.dorsal.field_78795_f = tallDorsal ? -0.12f : 0.0f;
            this.body.field_78796_g = MathHelper.func_76126_a((float)phase) * 0.12f * amplitude;
            this.rear.field_78796_g = MathHelper.func_76126_a((float)(phase - 0.9f)) * 0.3f * amplitude;
            this.tail.field_78796_g = MathHelper.func_76126_a((float)(phase - 1.8f)) * 0.5f * amplitude;
            float finFlap = MathHelper.func_76134_b((float)(phase * 1.3f)) * 0.3f * amplitude;
            this.leftFin.field_78808_h = -0.3f + finFlap;
            this.rightFin.field_78808_h = 0.3f - finFlap;
            GlStateManager.func_179094_E();
            if (fishId.contains("eel")) {
                GlStateManager.func_179152_a((float)0.55f, (float)0.7f, (float)1.45f);
            } else if (fishId.contains("catfish") || fishId.contains("sturgeon")) {
                GlStateManager.func_179152_a((float)1.25f, (float)1.15f, (float)1.15f);
            } else if (fishId.contains("pike") || fishId.contains("barracuda") || fishId.contains("swordfish") || fishId.contains("marlin")) {
                GlStateManager.func_179152_a((float)0.82f, (float)0.82f, (float)1.45f);
            } else if (fishId.contains("whale")) {
                GlStateManager.func_179152_a((float)1.8f, (float)1.55f, (float)1.55f);
            } else if (fishId.contains("dace") || fishId.contains("bleak") || fishId.contains("minnow")) {
                GlStateManager.func_179152_a((float)0.65f, (float)0.65f, (float)0.95f);
            }
            this.body.func_78785_a(scale);
            GlStateManager.func_179121_F();
        }
    }

    public static final class UnifiedFishingItemRenderer
    extends TileEntityItemStackRenderer {
        private final AnimatedFish3DModel fishModel = new AnimatedFish3DModel();
        private final AnimatedRod3DModel rodModel = new AnimatedRod3DModel();
        private final AnimatedReel3DModel reelModel = new AnimatedReel3DModel();
        private final AnimatedLine3DModel lineModel = new AnimatedLine3DModel();
        private final AnimatedBait3DModel baitModel = new AnimatedBait3DModel();
        private final AnimatedGroundbait3DModel groundbaitModel = new AnimatedGroundbait3DModel();
        private final AnimatedFloat3DModel floatModel = new AnimatedFloat3DModel();
        private final AnimatedSonar3DModel sonarModel = new AnimatedSonar3DModel();
        private final AnimatedAccessory3DModel accessoryModel = new AnimatedAccessory3DModel();
        private final ChubFishingHdModelsSuite.ModelFeederRodRigHd feederRigModel =
            new ChubFishingHdModelsSuite.ModelFeederRodRigHd();

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public void func_192838_a(ItemStack stack, float partialTicks) {
            Item item = stack.func_77973_b();
            Minecraft minecraft = Minecraft.func_71410_x();
            EntityPlayerSP player = minecraft.field_71439_g;
            float time = (player == null ? 0.0f : (float)player.field_70173_aa) + partialTicks;
            GlStateManager.func_179094_E();
            GlStateManager.func_179091_B();
            GlStateManager.func_179147_l();
            GlStateManager.func_179120_a((int)770, (int)771, (int)1, (int)0);
            try {
                String fishId = (String)FISH_ITEMS.get(item);
                if (fishId != null) {
                    minecraft.func_110434_K().func_110577_a(ChubFishing3DModelsBundle.texture("fish_" + fishId.substring(5) + "_32"));
                    GlStateManager.func_179109_b((float)0.5f, (float)0.5f, (float)0.5f);
                    GlStateManager.func_179114_b((float)180.0f, (float)0.0f, (float)0.0f, (float)1.0f);
                    GlStateManager.func_179152_a((float)0.82f, (float)0.82f, (float)0.82f);
                    float flop = player != null && player.func_184587_cr() && player.func_184607_cu().func_77973_b() == item ? 1.0f : 0.25f;
                    float phase = time * 0.28f;
                    this.fishModel.renderAnimated(0.0625f, phase, flop, "grayling".equals(fishId.substring(5)), "pike".equals(fishId.substring(5)), fishId);
                } else {
                    TackleType tackle = (TackleType)((Object)TACKLE_ITEMS.get(item));
                    if (tackle == null) {
                        return;
                    }
                    String textureName = item.getRegistryName().func_110623_a();
                    String itemTexture = textureName + "_32";
                    if (textureName.startsWith("rod_")
                        && !textureName.equals("rod_feeder_pro")) {
                        itemTexture = "rod_feeder_pro_32";
                    }
                    minecraft.func_110434_K().func_110577_a(ChubFishing3DModelsBundle.texture(itemTexture));
                    GlStateManager.func_179109_b((float)0.5f, (float)0.5f, (float)0.5f);
                    GlStateManager.func_179114_b((float)180.0f, (float)0.0f, (float)0.0f, (float)1.0f);
                    if (tackle == TackleType.ROD) {
                        float bend = 0.0f;
                        ChubFishingExpansionSystem.FightState fight =
                            player == null
                                ? new ChubFishingExpansionSystem.FightState()
                                : ChubFishingExpansionSystem.getFight(player);
                        if (player != null && player.func_184587_cr() && player.func_184607_cu().func_77973_b() == item) {
                            bend = MathHelper.func_76131_a((float)((float)(stack.func_77988_m() - player.func_184605_cv()) / 18.0f), (float)0.0f, (float)1.0f);
                        }
                        float sway = MathHelper.func_76126_a((float)(time * 0.07f)) * 0.03f;
                        if (textureName.contains("feeder") || textureName.contains("ninja")) {
                            this.feederRigModel.renderRig(
                                time,
                                fight.biteAlert ? 0.45f : 0.0f,
                                fight.active ? fight.lineTension : 0.0f,
                                fight.active ? time * 0.8f : 0.0f,
                                false,
                                0.0625f
                            );
                        } else {
                            this.rodModel.renderAnimated(0.0625f, bend, sway, time, textureName);
                        }
                    } else if (tackle == TackleType.REEL) {
                        GlStateManager.func_179152_a((float)1.15f, (float)1.15f, (float)1.15f);
                        this.reelModel.renderAnimated(0.0625f, time * 0.45f, item.getRegistryName().func_110623_a().endsWith("fuego"));
                    } else if (tackle == TackleType.LINE) {
                        GlStateManager.func_179152_a((float)1.08f, (float)1.08f, (float)1.08f);
                        this.lineModel.renderAnimated(0.0625f, time * 0.32f);
                    } else if (tackle == TackleType.BAIT) {
                        GlStateManager.func_179152_a((float)0.72f, (float)0.72f, (float)0.72f);
                        this.baitModel.renderAnimated(0.0625f, time);
                    } else if (tackle == TackleType.GROUNDBAIT) {
                        GlStateManager.func_179152_a((float)0.88f, (float)0.88f, (float)0.88f);
                        this.groundbaitModel.renderAnimated(0.0625f, time);
                    } else if (tackle == TackleType.FLOAT) {
                        GlStateManager.func_179152_a((float)0.82f, (float)0.82f, (float)0.82f);
                        this.floatModel.renderAnimated(0.0625f, time);
                    } else if (tackle == TackleType.SONAR) {
                        GlStateManager.func_179152_a((float)0.92f, (float)0.92f, (float)0.92f);
                        this.sonarModel.renderAnimated(0.0625f, time);
                    } else {
                        GlStateManager.func_179152_a((float)0.9f, (float)0.9f, (float)0.9f);
                        this.accessoryModel.renderAnimated(0.0625f, time);
                    }
                }
            }
            finally {
                GlStateManager.func_179084_k();
                GlStateManager.func_179101_C();
                GlStateManager.func_179121_F();
            }
        }
    }

    private static enum TackleType {
        ROD,
        REEL,
        LINE,
        BAIT,
        GROUNDBAIT,
        FLOAT,
        SONAR,
        ACCESSORY;

    }
}
