/*
 * Decompiled with CFR 0.152.
 *
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.model.ModelRenderer
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.block.model.ItemCameraTransforms$TransformType
 *  net.minecraft.client.renderer.entity.Render
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.ResourceLocation
 */
package com.example.chubfishingexp.client;

import com.example.chubfishingexp.entity.EntityRodRest;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

public class RenderRodRest
extends Render<EntityRodRest> {
    private final RodRestModel model = new RodRestModel();

    public RenderRodRest(RenderManager manager) {
        super(manager);
        this.field_76989_e = 0.25f;
    }

    public void doRender(EntityRodRest entity, double x, double y, double z, float yaw, float partialTicks) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)((float)x), (float)((float)y + 1.35f), (float)((float)z));
        GlStateManager.func_179114_b((float)180.0f, (float)0.0f, (float)0.0f, (float)1.0f);
        this.model.func_78088_a(entity, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f);
        ItemStack rod = entity.getStoredRod();
        if (!rod.func_190926_b()) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179114_b((float)-62.0f, (float)0.0f, (float)0.0f, (float)1.0f);
            GlStateManager.func_179109_b((float)-0.65f, (float)0.25f, (float)0.0f);
            Minecraft.func_71410_x().func_175599_af().func_181564_a(rod, ItemCameraTransforms.TransformType.GROUND);
            GlStateManager.func_179121_F();
        }
        GlStateManager.func_179121_F();
    }

    @Nullable
    protected ResourceLocation getEntityTexture(EntityRodRest entity) {
        return null;
    }

    private static final class RodRestModel
    extends ModelBase {
        private final ModelRenderer pole = new ModelRenderer((ModelBase)this, 0, 0);
        private final ModelRenderer fork;
        private final ModelRenderer cross;

        private RodRestModel() {
            this.pole.func_78789_a(-1.0f, -20.0f, -1.0f, 2, 20, 2);
            this.fork = new ModelRenderer((ModelBase)this, 8, 0);
            this.fork.func_78793_a(0.0f, -20.0f, 0.0f);
            this.fork.func_78789_a(-4.0f, -2.0f, -1.0f, 8, 2, 2);
            this.cross = new ModelRenderer((ModelBase)this, 8, 4);
            this.cross.func_78793_a(-3.0f, -1.0f, 0.0f);
            this.cross.func_78789_a(-1.0f, -5.0f, -1.0f, 2, 6, 2);
            this.fork.func_78792_a(this.cross);
            this.pole.func_78792_a(this.fork);
        }
    }
}
