/*
 * Decompiled with CFR 0.152.
 *
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.model.ModelRenderer
 *  net.minecraft.entity.Entity
 *  net.minecraft.util.math.MathHelper
 */
package com.example.chubfishingexp;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class ModelChub
extends ModelBase {
    public final ModelRenderer bodyFront;
    public final ModelRenderer head;
    public final ModelRenderer bodyBack;
    public final ModelRenderer tailFin;
    public final ModelRenderer dorsalFin;
    public final ModelRenderer analFin;
    public final ModelRenderer pectoralLeft;
    public final ModelRenderer pectoralRight;
    public final ModelRenderer pelvicLeft;
    public final ModelRenderer pelvicRight;

    public ModelChub() {
        this.field_78090_t = 64;
        this.field_78089_u = 32;
        this.bodyFront = new ModelRenderer((ModelBase)this, 0, 0);
        this.bodyFront.func_78793_a(0.0f, 0.0f, -2.0f);
        this.bodyFront.func_78790_a(-2.0f, -2.5f, -3.0f, 4, 5, 8, 0.0f);
        this.head = new ModelRenderer((ModelBase)this, 24, 0);
        this.head.func_78793_a(0.0f, 0.2f, -3.0f);
        this.head.func_78790_a(-2.0f, -2.0f, -3.5f, 4, 4, 4, 0.0f);
        this.bodyFront.func_78792_a(this.head);
        this.bodyBack = new ModelRenderer((ModelBase)this, 0, 13);
        this.bodyBack.func_78793_a(0.0f, 0.0f, 5.0f);
        this.bodyBack.func_78790_a(-1.5f, -2.0f, 0.0f, 3, 4, 6, 0.0f);
        this.bodyFront.func_78792_a(this.bodyBack);
        this.tailFin = new ModelRenderer((ModelBase)this, 20, 12);
        this.tailFin.func_78793_a(0.0f, 0.0f, 6.0f);
        this.tailFin.func_78790_a(-0.5f, -2.5f, 0.0f, 1, 5, 5, 0.0f);
        this.bodyBack.func_78792_a(this.tailFin);
        this.dorsalFin = new ModelRenderer((ModelBase)this, 32, 10);
        this.dorsalFin.func_78793_a(0.0f, -2.5f, 1.0f);
        this.dorsalFin.func_78790_a(-0.5f, -3.0f, 0.0f, 1, 3, 4, 0.0f);
        this.bodyFront.func_78792_a(this.dorsalFin);
        this.analFin = new ModelRenderer((ModelBase)this, 32, 17);
        this.analFin.func_78793_a(0.0f, 2.0f, 2.0f);
        this.analFin.func_78790_a(-0.5f, 0.0f, 0.0f, 1, 2, 3, 0.0f);
        this.bodyBack.func_78792_a(this.analFin);
        this.pectoralLeft = new ModelRenderer((ModelBase)this, 40, 0);
        this.pectoralLeft.func_78793_a(2.0f, 1.5f, -1.5f);
        this.pectoralLeft.func_78790_a(0.0f, 0.0f, 0.0f, 3, 1, 2, 0.0f);
        ModelChub.setRotation(this.pectoralLeft, -0.2f, -0.4f, 0.6f);
        this.bodyFront.func_78792_a(this.pectoralLeft);
        this.pectoralRight = new ModelRenderer((ModelBase)this, 40, 4);
        this.pectoralRight.func_78793_a(-2.0f, 1.5f, -1.5f);
        this.pectoralRight.func_78790_a(-3.0f, 0.0f, 0.0f, 3, 1, 2, 0.0f);
        ModelChub.setRotation(this.pectoralRight, -0.2f, 0.4f, -0.6f);
        this.bodyFront.func_78792_a(this.pectoralRight);
        this.pelvicLeft = new ModelRenderer((ModelBase)this, 40, 8);
        this.pelvicLeft.func_78793_a(1.5f, 2.5f, 2.5f);
        this.pelvicLeft.func_78790_a(0.0f, 0.0f, 0.0f, 2, 1, 2, 0.0f);
        ModelChub.setRotation(this.pelvicLeft, -0.3f, -0.3f, 0.8f);
        this.bodyFront.func_78792_a(this.pelvicLeft);
        this.pelvicRight = new ModelRenderer((ModelBase)this, 40, 12);
        this.pelvicRight.func_78793_a(-1.5f, 2.5f, 2.5f);
        this.pelvicRight.func_78790_a(-2.0f, 0.0f, 0.0f, 2, 1, 2, 0.0f);
        ModelChub.setRotation(this.pelvicRight, -0.3f, 0.3f, -0.8f);
        this.bodyFront.func_78792_a(this.pelvicRight);
    }

    public void func_78088_a(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale) {
        this.func_78087_a(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale, entity);
        this.bodyFront.func_78785_a(scale);
    }

    public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entity) {
        float speed = entity.func_70090_H() ? 0.6f : 1.5f;
        float degree = entity.func_70090_H() ? 0.15f : 0.45f;
        float baseWave = MathHelper.func_76126_a((float)(ageInTicks * speed));
        float delayedWave = MathHelper.func_76126_a((float)(ageInTicks * speed - 1.2f));
        this.bodyFront.field_78796_g = baseWave * degree * 0.4f;
        this.head.field_78796_g = -baseWave * degree * 0.25f;
        this.bodyBack.field_78796_g = baseWave * degree * 1.1f;
        this.tailFin.field_78796_g = delayedWave * degree * 1.6f;
        float finWave = MathHelper.func_76134_b((float)(ageInTicks * speed * 0.8f)) * 0.25f;
        this.pectoralLeft.field_78796_g = -0.4f + finWave;
        this.pectoralRight.field_78796_g = 0.4f - finWave;
        this.pelvicLeft.field_78808_h = 0.8f + finWave * 0.4f;
        this.pelvicRight.field_78808_h = -0.8f - finWave * 0.4f;
    }

    private static void setRotation(ModelRenderer model, float x, float y, float z) {
        model.field_78795_f = x;
        model.field_78796_g = y;
        model.field_78808_h = z;
    }
}
