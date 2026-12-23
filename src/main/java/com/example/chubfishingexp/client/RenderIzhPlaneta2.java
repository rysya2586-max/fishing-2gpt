/*
 * Decompiled with CFR 0.152.
 *
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.entity.Render
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.entity.Entity
 *  net.minecraft.util.ResourceLocation
 */
package com.example.chubfishingexp.client;

import com.example.chubfishingexp.client.models.ChubFishingHdModelsSuite;
import com.example.chubfishingexp.entity.EntityIzhPlaneta2;
import javax.annotation.Nullable;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;

public class RenderIzhPlaneta2
extends Render<EntityIzhPlaneta2> {
    private static final ResourceLocation TEXTURE = new ResourceLocation("chubfishing_exp", "textures/entity/izh_planeta_2_sidecar.png");
    private final ChubFishingHdModelsSuite.ModelIzhPlaneta2SidecarHd model = new ChubFishingHdModelsSuite.ModelIzhPlaneta2SidecarHd();

    public RenderIzhPlaneta2(RenderManager manager) {
        super(manager);
        this.field_76989_e = 0.75f;
    }

    public void doRender(EntityIzhPlaneta2 entity, double x, double y, double z, float yaw, float partialTicks) {
        this.func_180548_c((Entity)entity);
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)((float)x), (float)((float)y + 0.28f), (float)((float)z));
        GlStateManager.func_179114_b((float)(90.0f - yaw), (float)0.0f, (float)1.0f, (float)0.0f);
        GlStateManager.func_179152_a((float)1.0f, (float)1.0f, (float)1.0f);
        float wheel = (float)entity.field_70173_aa + partialTicks;
        float vibration = entity.isRunning() ? (float)Math.sin(wheel * 0.5f) * 0.012f : 0.0f;
        this.model.renderAnimated((Entity)entity, wheel * 0.18f, 0.0f, vibration, true, 0.075f);
        GlStateManager.func_179121_F();
        super.func_76986_a((Entity)entity, x, y, z, yaw, partialTicks);
    }

    @Nullable
    protected ResourceLocation getEntityTexture(EntityIzhPlaneta2 entity) {
        return TEXTURE;
    }
}
