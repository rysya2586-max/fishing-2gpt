/*
 * Decompiled with CFR 0.152.
 *
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.model.ModelRenderer
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.entity.Render
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.util.ResourceLocation
 */
package com.example.chubfishingexp.client;

import com.example.chubfishingexp.entity.EntityFishingSeat;
import javax.annotation.Nullable;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;

public class RenderFishingSeat
extends Render<EntityFishingSeat> {
    private final SeatModel model = new SeatModel();

    public RenderFishingSeat(RenderManager manager) {
        super(manager);
    }

    public void doRender(EntityFishingSeat entity, double x, double y, double z, float yaw, float partialTicks) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)((float)x), (float)((float)y + 0.8f), (float)((float)z));
        GlStateManager.func_179114_b((float)180.0f, (float)0.0f, (float)0.0f, (float)1.0f);
        this.model.func_78088_a(entity, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f);
        GlStateManager.func_179121_F();
    }

    @Nullable
    protected ResourceLocation getEntityTexture(EntityFishingSeat entity) {
        return null;
    }

    private static final class SeatModel
    extends ModelBase {
        private final ModelRenderer seat = new ModelRenderer((ModelBase)this, 0, 0);
        private final ModelRenderer back;
        private final ModelRenderer legL;
        private final ModelRenderer legR;

        private SeatModel() {
            this.seat.func_78789_a(-5.0f, -1.0f, -5.0f, 10, 2, 10);
            this.back = new ModelRenderer((ModelBase)this, 0, 14);
            this.back.func_78793_a(0.0f, -1.0f, 4.0f);
            this.back.func_78789_a(-5.0f, -9.0f, -1.0f, 10, 9, 2);
            this.seat.func_78792_a(this.back);
            this.legL = new ModelRenderer((ModelBase)this, 24, 0);
            this.legL.func_78793_a(-4.0f, 0.0f, -3.0f);
            this.legL.func_78789_a(-1.0f, 0.0f, -1.0f, 2, 9, 2);
            this.legL.field_78808_h = -0.12f;
            this.seat.func_78792_a(this.legL);
            this.legR = new ModelRenderer((ModelBase)this, 24, 0);
            this.legR.func_78793_a(4.0f, 0.0f, 3.0f);
            this.legR.func_78789_a(-1.0f, 0.0f, -1.0f, 2, 9, 2);
            this.legR.field_78808_h = 0.12f;
            this.seat.func_78792_a(this.legR);
        }
    }
}
