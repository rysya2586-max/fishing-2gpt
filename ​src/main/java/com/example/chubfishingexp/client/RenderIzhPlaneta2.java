
package com.example.chubfishingexp.client;

import com.example.chubfishingexp.client.models.ChubFishingHdModelsSuite;
import com.example.chubfishingexp.entity.EntityIzhPlaneta2;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

import javax.annotation.Nullable;

/**
 * Исправленный рендер мотоцикла Иж Планета 2 с коляской для Minecraft 1.12.2 Forge.
 * Поворачивает модель плавно, прижимает колеса к земле и использует оригинальную текстуру мода.
 */
@SideOnly(Side.CLIENT)
public class RenderIzhPlaneta2 extends Render<EntityIzhPlaneta2> {

    private static final ResourceLocation TEXTURE = new ResourceLocation(
            "chubfishing_exp",
            "textures/entity/izh_planeta_2_sidecar.png"
    );

    private final ModelBase model;

    public RenderIzhPlaneta2(RenderManager renderManager) {
        super(renderManager);
        this.shadowSize = 1.1F;
        // Используем твою HD-модель мотоцикла с коляской из архива
        this.model = new ChubFishingHdModelsSuite.ModelIzhPlaneta2SidecarHd();
    }

    @Override
    public void doRender(EntityIzhPlaneta2 entity, double x, double y, double z, float entityYaw, float partialTicks) {
        GlStateManager.pushMatrix();

        // Переносим матрицу в позицию сущности
        GlStateManager.translate((float) x, (float) y + 0.05F, (float) z);

        // Плавный поворот мотоцикла (исправляет рывки и инверсию)
        float yaw = entity.prevRotationYaw + (entity.rotationYaw - entity.prevRotationYaw) * partialTicks;
        GlStateManager.rotate(180.0F - yaw, 0.0F, 1.0F, 0.0F);

        // Небольшой наклон при повороте/движении, если нужно — пока выравниваем модель прямо
        GlStateManager.scale(-1.0F, -1.0F, 1.0F);
        GlStateManager.translate(0.0F, -1.5F, 0.0F);

        this.bindEntityTexture(entity);

        // Отрисовка модели
        float limbSwing = entity.ticksExisted + partialTicks;
        float limbSwingAmount = Math.abs(entity.getCurrentSpeed());
        this.model.render(entity, limbSwing, limbSwingAmount, 0.0F, 0.0F, 0.0F, 0.0625F);

        GlStateManager.popMatrix();

        super.doRender(entity, x, y, z, entityYaw, partialTicks);
    }

    @Nullable
    @Override
    protected ResourceLocation getEntityTexture(EntityIzhPlaneta2 entity) {
        return TEXTURE;
    }
}
