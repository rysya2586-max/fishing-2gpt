/*
 * Decompiled with CFR 0.152.
 *
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.model.ModelRenderer
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.entity.Entity
 *  net.minecraft.util.math.MathHelper
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package com.example.chubfishingexp.client.models;

import com.example.chubfishingexp.EntityChub;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(value=Side.CLIENT)
public final class ChubFishingHdModelsSuite {
    private ChubFishingHdModelsSuite() {
    }

    public static final class ModelSegmentedFishHd
    extends ModelBase {
        private final ModelRenderer head;
        private final ModelRenderer midBody;
        private final ModelRenderer tailBase;
        private final ModelRenderer tailFin;
        private final ModelRenderer analFin;
        private final ModelRenderer pectoralRight;
        private final ModelRenderer pectoralLeft;
        private final ModelRenderer pelvicRight;
        private final ModelRenderer pelvicLeft;

        public ModelSegmentedFishHd() {
            this.field_78090_t = 64;
            this.field_78089_u = 32;
            this.head = new ModelRenderer((ModelBase)this, 0, 0);
            this.head.func_78789_a(-2.5f, -2.5f, -6.0f, 5, 5, 6);
            this.head.func_78793_a(0.0f, 18.0f, -2.0f);
            this.midBody = new ModelRenderer((ModelBase)this, 22, 0);
            this.midBody.func_78789_a(-2.2f, -2.8f, 0.0f, 4, 6, 7);
            this.head.func_78792_a(this.midBody);
            ModelRenderer dorsalFin = new ModelRenderer((ModelBase)this, 44, 0);
            dorsalFin.func_78789_a(-0.4f, -6.5f, 1.5f, 1, 4, 4);
            this.midBody.func_78792_a(dorsalFin);
            this.pectoralRight = new ModelRenderer((ModelBase)this, 36, 16);
            this.pectoralRight.func_78789_a(-3.5f, 0.0f, -1.0f, 4, 1, 3);
            this.pectoralRight.func_78793_a(-2.0f, 1.5f, 1.0f);
            this.midBody.func_78792_a(this.pectoralRight);
            this.pectoralLeft = new ModelRenderer((ModelBase)this, 36, 16);
            this.pectoralLeft.field_78809_i = true;
            this.pectoralLeft.func_78789_a(-0.5f, 0.0f, -1.0f, 4, 1, 3);
            this.pectoralLeft.func_78793_a(2.0f, 1.5f, 1.0f);
            this.midBody.func_78792_a(this.pectoralLeft);
            this.tailBase = new ModelRenderer((ModelBase)this, 0, 14);
            this.tailBase.func_78793_a(0.0f, 0.0f, 7.0f);
            this.tailBase.func_78789_a(-1.4f, -2.0f, 0.0f, 3, 4, 5);
            this.midBody.func_78792_a(this.tailBase);
            this.tailFin = new ModelRenderer((ModelBase)this, 18, 16);
            this.tailFin.func_78793_a(0.0f, 0.0f, 5.0f);
            this.tailFin.func_78789_a(-0.4f, -4.5f, 0.0f, 1, 9, 5);
            this.tailBase.func_78792_a(this.tailFin);
            this.analFin = new ModelRenderer((ModelBase)this, 32, 17);
            this.analFin.func_78789_a(-0.5f, 0.0f, 0.0f, 1, 2, 3);
            this.analFin.func_78793_a(0.0f, 2.0f, 2.0f);
            this.midBody.func_78792_a(this.analFin);
            this.pelvicRight = new ModelRenderer((ModelBase)this, 40, 12);
            this.pelvicRight.func_78789_a(-2.0f, 0.0f, 0.0f, 2, 1, 2);
            this.pelvicRight.func_78793_a(-1.5f, 2.5f, 2.5f);
            this.midBody.func_78792_a(this.pelvicRight);
            this.pelvicLeft = new ModelRenderer((ModelBase)this, 40, 8);
            this.pelvicLeft.field_78809_i = true;
            this.pelvicLeft.func_78789_a(0.0f, 0.0f, 0.0f, 2, 1, 2);
            this.pelvicLeft.func_78793_a(1.5f, 2.5f, 2.5f);
            this.midBody.func_78792_a(this.pelvicLeft);
        }

        public void renderSwim(float ageInTicks, float struggleIntensity, float weightScale, float scale, String species) {
            float frequency = 0.35f + struggleIntensity * 0.55f;
            float amplitude = 0.2f + struggleIntensity * 0.45f;
            this.midBody.field_78796_g = MathHelper.func_76126_a((float)(ageInTicks * frequency)) * amplitude * 0.5f;
            this.tailBase.field_78796_g = MathHelper.func_76126_a((float)(ageInTicks * frequency - 0.8f)) * amplitude;
            this.tailFin.field_78796_g = MathHelper.func_76126_a((float)(ageInTicks * frequency - 1.5f)) * amplitude * 1.25f;
            this.pectoralRight.field_78808_h = -0.35f + MathHelper.func_76134_b((float)(ageInTicks * frequency)) * 0.3f;
            this.pectoralLeft.field_78808_h = 0.35f - MathHelper.func_76134_b((float)(ageInTicks * frequency)) * 0.3f;
            float finWave = MathHelper.func_76134_b((float)(ageInTicks * frequency * 0.8f)) * 0.2f;
            this.pelvicRight.field_78808_h = -0.35f - finWave;
            this.pelvicLeft.field_78808_h = 0.35f + finWave;
            float size = MathHelper.func_76131_a((float)weightScale, (float)0.08f, (float)8.0f);
            float width = 1.0f;
            float height = 1.0f;
            float length = 1.0f;
            if ("whale".equals(species)) {
                width = 1.5f;
                height = 1.25f;
                length = 1.4f;
            } else if ("flounder".equals(species) || "halibut".equals(species)) {
                width = 1.4f;
                height = 0.55f;
                length = 1.15f;
            } else if ("eel".equals(species) || "burbot".equals(species)
                || "catfish".equals(species) || "sturgeon".equals(species)
                || "sterlet".equals(species)) {
                width = 0.85f;
                height = 0.9f;
                length = 1.35f;
            } else if ("pike".equals(species) || "zander".equals(species)
                || "asp".equals(species) || "salmon".equals(species)
                || "trout".equals(species) || "taimen".equals(species)
                || "barracuda".equals(species) || "marlin".equals(species)
                || "swordfish".equals(species) || "tuna".equals(species)
                || "mahi_mahi".equals(species) || "chub_mackerel".equals(species)
                || "pollock".equals(species) || "cod".equals(species)) {
                width = 0.78f;
                height = 0.78f;
                length = 1.35f;
            } else if ("bream".equals(species) || "white_bream".equals(species)
                || "carp".equals(species) || "crucian_carp".equals(species)
                || "tench".equals(species) || "tilapia".equals(species)
                || "catla".equals(species) || "rudd".equals(species)) {
                width = 1.15f;
                height = 1.2f;
                length = 0.9f;
            } else if ("bleak".equals(species) || "minnow".equals(species)
                || "dace".equals(species) || "roach".equals(species)
                || "herring".equals(species) || "gudgeon".equals(species)
                || "ruff".equals(species)) {
                width = 0.8f;
                height = 0.82f;
                length = 1.18f;
            }
            GlStateManager.func_179094_E();
            GlStateManager.func_179152_a((float)(size * width), (float)(size * height), (float)(size * length));
            this.head.func_78785_a(scale);
            GlStateManager.func_179121_F();
        }

        @Override
        public void func_78088_a(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale) {
            float size = entity instanceof EntityChub
                ? ((EntityChub)entity).getModelScale()
                : 1.0f;
            String species = entity instanceof EntityChub
                ? ((EntityChub)entity).getFishSpecies()
                : "chub";
            this.renderSwim(ageInTicks, limbSwingAmount, size, scale, species);
        }
    }

    public static final class ModelShoreGearHd
    extends ModelBase {
        private final ModelRenderer chairSeat;
        private final ModelRenderer platformDeck;
        private final ModelRenderer netPole;
        private final ModelRenderer netBag;

        public ModelShoreGearHd() {
            this.field_78090_t = 64;
            this.field_78089_u = 64;
            this.chairSeat = new ModelRenderer((ModelBase)this, 0, 0);
            this.chairSeat.func_78789_a(-6.0f, -2.0f, -6.0f, 12, 2, 12);
            this.chairSeat.func_78793_a(0.0f, 14.0f, 0.0f);
            ModelRenderer chairBack = new ModelRenderer((ModelBase)this, 0, 16);
            chairBack.func_78789_a(-6.0f, -11.0f, 4.0f, 12, 10, 2);
            chairBack.field_78795_f = -0.15f;
            this.chairSeat.func_78792_a(chairBack);
            ModelRenderer legA = new ModelRenderer((ModelBase)this, 36, 0);
            legA.func_78789_a(-5.5f, 0.0f, -5.5f, 2, 10, 2);
            legA.field_78808_h = -0.12f;
            this.chairSeat.func_78792_a(legA);
            ModelRenderer legB = new ModelRenderer((ModelBase)this, 36, 0);
            legB.func_78789_a(3.5f, 0.0f, 3.5f, 2, 10, 2);
            legB.field_78808_h = 0.12f;
            this.chairSeat.func_78792_a(legB);
            this.platformDeck = new ModelRenderer((ModelBase)this, 0, 30);
            this.platformDeck.func_78789_a(-9.0f, -2.0f, -7.0f, 18, 3, 14);
            this.platformDeck.func_78793_a(0.0f, 15.0f, 0.0f);
            ModelRenderer platformBox = new ModelRenderer((ModelBase)this, 0, 48);
            platformBox.func_78789_a(-7.0f, -7.0f, -5.0f, 14, 5, 9);
            this.platformDeck.func_78792_a(platformBox);
            ModelRenderer platformTray = new ModelRenderer((ModelBase)this, 40, 30);
            platformTray.func_78789_a(9.0f, -4.0f, -4.0f, 7, 1, 8);
            this.platformDeck.func_78792_a(platformTray);
            this.netPole = new ModelRenderer((ModelBase)this, 48, 0);
            this.netPole.func_78789_a(-0.8f, -0.8f, -18.0f, 2, 2, 18);
            this.netPole.func_78793_a(0.0f, 14.0f, 0.0f);
            ModelRenderer netRim = new ModelRenderer((ModelBase)this, 32, 48);
            netRim.func_78789_a(-5.0f, -2.0f, -26.0f, 10, 3, 9);
            this.netPole.func_78792_a(netRim);
            this.netBag = new ModelRenderer((ModelBase)this, 0, 30);
            this.netBag.func_78790_a(-4.5f, 1.0f, -25.0f, 9, 12, 8, -0.4f);
            this.netPole.func_78792_a(this.netBag);
        }

        public void renderChair(float scale) {
            this.chairSeat.func_78785_a(scale);
        }

        public void renderPlatform(float scale) {
            this.platformDeck.func_78785_a(scale);
        }

        public void renderLandingNet(float swingAngle, float scale) {
            this.netPole.field_78795_f = swingAngle;
            this.netPole.func_78785_a(scale);
        }

        public void renderKeepnet(float currentWave, float scale) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b((float)0.0f, (float)(currentWave * 0.08f), (float)0.0f);
            this.netPole.func_78785_a(scale * 1.45f);
            GlStateManager.func_179121_F();
        }
    }

    public static final class ModelFeederRodRigHd
    extends ModelBase {
        private final ModelRenderer buttGrip;
        private final ModelRenderer spoolRotor;
        private final ModelRenderer midBlank;
        private final ModelRenderer quiverTip;
        private final ModelRenderer floatBobber;

        public ModelFeederRodRigHd() {
            this.field_78090_t = 32;
            this.field_78089_u = 32;
            this.buttGrip = new ModelRenderer((ModelBase)this, 0, 0);
            this.buttGrip.func_78789_a(-1.0f, 0.0f, -1.0f, 2, 10, 2);
            this.buttGrip.func_78793_a(0.0f, 8.0f, 0.0f);
            ModelRenderer reelSeat = new ModelRenderer((ModelBase)this, 10, 0);
            reelSeat.func_78790_a(-1.2f, -3.0f, -1.2f, 2, 3, 2, 0.1f);
            this.buttGrip.func_78792_a(reelSeat);
            this.spoolRotor = new ModelRenderer((ModelBase)this, 20, 0);
            this.spoolRotor.func_78793_a(0.0f, -1.5f, -2.4f);
            this.spoolRotor.func_78789_a(-1.8f, -1.8f, -1.5f, 4, 4, 3);
            reelSeat.func_78792_a(this.spoolRotor);
            ModelRenderer sonarClip = new ModelRenderer((ModelBase)this, 18, 12);
            sonarClip.func_78793_a(0.0f, -5.0f, -1.5f);
            sonarClip.func_78789_a(-1.5f, -1.2f, -1.6f, 3, 2, 2);
            reelSeat.func_78792_a(sonarClip);
            this.midBlank = new ModelRenderer((ModelBase)this, 0, 14);
            this.midBlank.func_78793_a(0.0f, -3.0f, 0.0f);
            this.midBlank.func_78790_a(-0.7f, -14.0f, -0.7f, 1, 14, 1, 0.15f);
            reelSeat.func_78792_a(this.midBlank);
            this.quiverTip = new ModelRenderer((ModelBase)this, 8, 14);
            this.quiverTip.func_78793_a(0.0f, -14.0f, 0.0f);
            this.quiverTip.func_78789_a(-0.45f, -10.0f, -0.45f, 1, 10, 1);
            this.midBlank.func_78792_a(this.quiverTip);
            this.floatBobber = new ModelRenderer((ModelBase)this, 20, 20);
            this.floatBobber.func_78793_a(0.0f, -8.0f, -4.5f);
            this.floatBobber.func_78789_a(-1.0f, -2.5f, -1.0f, 2, 5, 2);
            this.midBlank.func_78792_a(this.floatBobber);
        }

        public void renderRig(float ageInTicks, float biteBend, float fightLoad, float reelSpin, boolean showFloat, float scale) {
            this.spoolRotor.field_78808_h = reelSpin;
            this.midBlank.field_78795_f = fightLoad * 0.35f;
            this.quiverTip.field_78795_f = biteBend + MathHelper.func_76126_a((float)(ageInTicks * 0.85f)) * (biteBend > 0.1f ? 0.18f : 0.02f);
            this.floatBobber.field_78806_j = showFloat;
            this.floatBobber.field_78797_d = -8.0f + MathHelper.func_76126_a((float)(ageInTicks * 0.35f)) * (showFloat ? 2.2f : 0.4f);
            GlStateManager.func_179094_E();
            GlStateManager.func_179152_a((float)1.0f, (float)1.05f, (float)1.0f);
            this.buttGrip.func_78785_a(scale);
            GlStateManager.func_179121_F();
        }
    }

    public static final class ModelIzhPlaneta2SidecarHd
    extends ModelBase {
        private final ModelRenderer root;
        private final ModelRenderer frontFork;
        private final ModelRenderer frontWheelPivot;
        private final ModelRenderer rearWheelPivot;
        private final ModelRenderer sidecarWheelPivot;
        private final ModelRenderer sidecarRodBundle;

        public ModelIzhPlaneta2SidecarHd() {
            this.field_78090_t = 64;
            this.field_78089_u = 64;
            this.root = new ModelRenderer((ModelBase)this, 0, 0);
            this.root.func_78793_a(0.0f, 18.0f, 0.0f);
            ModelRenderer frame = new ModelRenderer((ModelBase)this, 0, 0);
            frame.func_78789_a(-2.0f, -2.0f, -10.0f, 4, 3, 20);
            this.root.func_78792_a(frame);
            ModelRenderer engine = new ModelRenderer((ModelBase)this, 0, 24);
            engine.func_78789_a(-3.5f, -4.5f, -4.0f, 7, 5, 8);
            this.root.func_78792_a(engine);
            ModelRenderer cylinderFins = new ModelRenderer((ModelBase)this, 30, 24);
            cylinderFins.func_78790_a(-2.5f, -7.5f, -2.5f, 5, 3, 5, 0.2f);
            this.root.func_78792_a(cylinderFins);
            ModelRenderer fuelTank = new ModelRenderer((ModelBase)this, 0, 38);
            fuelTank.func_78789_a(-4.0f, -11.5f, -6.5f, 8, 5, 11);
            fuelTank.field_78795_f = 0.06f;
            this.root.func_78792_a(fuelTank);
            ModelRenderer seat = new ModelRenderer((ModelBase)this, 32, 38);
            seat.func_78790_a(-3.5f, -11.0f, 4.5f, 7, 4, 9, 0.1f);
            this.root.func_78792_a(seat);
            ModelRenderer rearFender = new ModelRenderer((ModelBase)this, 0, 54);
            rearFender.func_78789_a(-3.5f, -8.5f, 9.0f, 7, 2, 8);
            rearFender.field_78795_f = 0.35f;
            this.root.func_78792_a(rearFender);
            this.frontFork = new ModelRenderer((ModelBase)this, 48, 0);
            this.frontFork.func_78793_a(0.0f, -8.5f, -8.5f);
            this.frontFork.field_78795_f = -0.32f;
            this.frontFork.func_78789_a(-3.0f, -2.0f, -1.5f, 6, 12, 3);
            this.root.func_78792_a(this.frontFork);
            ModelRenderer frontFender = new ModelRenderer((ModelBase)this, 34, 52);
            frontFender.func_78789_a(-3.2f, 5.5f, -5.0f, 6, 2, 7);
            this.frontFork.func_78792_a(frontFender);
            ModelRenderer headlight = new ModelRenderer((ModelBase)this, 48, 16);
            headlight.func_78789_a(-2.5f, -5.0f, -5.5f, 5, 5, 4);
            this.frontFork.func_78792_a(headlight);
            ModelRenderer handlebars = new ModelRenderer((ModelBase)this, 24, 18);
            handlebars.func_78789_a(-11.0f, -3.5f, -1.0f, 22, 2, 2);
            this.frontFork.func_78792_a(handlebars);
            ModelRenderer exhaust = new ModelRenderer((ModelBase)this, 28, 0);
            exhaust.func_78793_a(-4.5f, -2.5f, 1.0f);
            exhaust.field_78795_f = -0.08f;
            exhaust.func_78790_a(-1.2f, -1.2f, 0.0f, 2, 2, 16, 0.25f);
            this.root.func_78792_a(exhaust);
            this.frontWheelPivot = this.wheel(0.0f, 1.5f, -12.5f);
            this.rearWheelPivot = this.wheel(0.0f, 1.5f, 11.5f);
            this.root.func_78792_a(this.frontWheelPivot);
            this.root.func_78792_a(this.rearWheelPivot);
            ModelRenderer sidecar = new ModelRenderer((ModelBase)this, 0, 0);
            sidecar.func_78793_a(13.5f, -1.0f, 0.0f);
            this.root.func_78792_a(sidecar);
            ModelRenderer tub = new ModelRenderer((ModelBase)this, 0, 0);
            tub.func_78789_a(-5.5f, -6.5f, -6.0f, 11, 7, 15);
            sidecar.func_78792_a(tub);
            ModelRenderer nose = new ModelRenderer((ModelBase)this, 26, 26);
            nose.func_78790_a(-4.5f, -5.5f, -12.0f, 9, 6, 6, -0.2f);
            sidecar.func_78792_a(nose);
            ModelRenderer sidecarSeat = new ModelRenderer((ModelBase)this, 36, 36);
            sidecarSeat.func_78789_a(-4.5f, -5.0f, 1.0f, 9, 3, 6);
            sidecar.func_78792_a(sidecarSeat);
            ModelRenderer rack = new ModelRenderer((ModelBase)this, 36, 48);
            rack.func_78790_a(-4.0f, -8.5f, 8.5f, 8, 2, 5, -0.2f);
            sidecar.func_78792_a(rack);
            this.sidecarWheelPivot = this.wheel(0.0f, 2.5f, 1.0f);
            sidecar.func_78792_a(this.sidecarWheelPivot);
            this.sidecarRodBundle = new ModelRenderer((ModelBase)this, 0, 20);
            this.sidecarRodBundle.func_78793_a(-1.5f, -7.5f, -2.0f);
            this.sidecarRodBundle.field_78795_f = -0.38f;
            this.sidecarRodBundle.func_78790_a(-2.5f, -1.0f, -14.0f, 5, 1, 22, -0.2f);
            sidecar.func_78792_a(this.sidecarRodBundle);
        }

        private ModelRenderer wheel(float x, float y, float z) {
            ModelRenderer pivot = new ModelRenderer((ModelBase)this, 44, 44);
            pivot.func_78793_a(x, y, z);
            ModelRenderer tire = new ModelRenderer((ModelBase)this, 42, 42);
            tire.func_78790_a(-1.4f, -5.5f, -5.5f, 3, 11, 11, 0.15f);
            pivot.func_78792_a(tire);
            return pivot;
        }

        public void renderAnimated(Entity entity, float wheelAngleRad, float steerRad, float engineVibration, boolean hasRodsInSidecar, float scale) {
            this.frontWheelPivot.field_78795_f = wheelAngleRad;
            this.rearWheelPivot.field_78795_f = wheelAngleRad;
            this.sidecarWheelPivot.field_78795_f = wheelAngleRad;
            this.frontFork.field_78796_g = steerRad;
            this.sidecarRodBundle.field_78806_j = hasRodsInSidecar;
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b((float)0.0f, (float)engineVibration, (float)0.0f);
            this.root.func_78785_a(scale);
            GlStateManager.func_179121_F();
        }
    }
}
