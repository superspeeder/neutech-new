package dev.superspeeder.neutech.client.render.blockentity;

import dev.superspeeder.neutech.client.render.blockentity.utils.ItemRenderComponent;
import dev.superspeeder.neutech.client.render.blockentity.utils.ModularBlockEntityRenderer;
import dev.superspeeder.neutech.common.blockentities.StandBlockEntity;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.world.item.ItemDisplayContext;
import org.joml.AxisAngle4f;
import org.joml.Math;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.lwjgl.glfw.GLFW;

public class StandBlockEntityRenderer extends ModularBlockEntityRenderer<StandBlockEntity> {

    public StandBlockEntityRenderer(BlockEntityRendererProvider.Context context) {
        super(context);
        addRenderComponent(layout -> new ItemRenderComponent<StandBlockEntity>(layout, StandBlockEntity::getItem, context.itemModelResolver(), ItemDisplayContext.GROUND, (poseStack, state, itemState, itemIsPresent) -> {
            poseStack.translate(0.5f, 1.0f + itemState.getModelBoundingBox().getYsize() / 4.0f, 0.5f);
            poseStack.scale(1.5f, 1.5f, 1.5f);
            float       rotation = (float) ((GLFW.glfwGetTime() / 5.0) % 1.0f) * Math.PI_f * 2.0f;
            Quaternionf quat     = new Quaternionf(new AxisAngle4f(rotation, new Vector3f(0.0f, 1.0f, 0.0f)));
            poseStack.rotateAround(quat, 0.0f, 0.0f, 0.0f);
        }));
    }
}
