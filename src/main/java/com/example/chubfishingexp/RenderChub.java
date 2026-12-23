/*
 * Decompiled with CFR 0.152.
 *
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.entity.RenderLiving
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.util.ResourceLocation
 */
package com.example.chubfishingexp;

import com.example.chubfishingexp.EntityChub;
import com.example.chubfishingexp.client.models.ChubFishingHdModelsSuite;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;

public class RenderChub
extends RenderLiving<EntityChub> {
    public RenderChub(RenderManager manager) {
        super(manager, (ModelBase)new ChubFishingHdModelsSuite.ModelSegmentedFishHd(), 0.2f);
    }

    protected ResourceLocation getEntityTexture(EntityChub entity) {
        return new ResourceLocation(
            "chubfishing_exp",
            "textures/entity/fish_" + entity.getFishSpecies() + ".png"
        );
    }

}
