package dev.superspeeder.neutech.client.render.blockentity.utils;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public abstract class ModularBlockEntityRenderer<B extends BlockEntity> implements BlockEntityRenderer<B, ModularRenderState> {
    private final List<IRenderComponent<B>> renderComponents = new ArrayList<>();
    private final ModularRenderState.Layout renderLayout     = new ModularRenderState.Layout();

    public ModularBlockEntityRenderer(BlockEntityRendererProvider.Context context) {
    }

    protected void addRenderComponent(Function<ModularRenderState.Layout, IRenderComponent<B>> component) {
        renderComponents.add(component.apply(renderLayout));
    }

    @Override
    public ModularRenderState createRenderState() {
        return renderLayout.createState();
    }

    @Override
    public void extractRenderState(B blockEntity, ModularRenderState state, float partialTicks, Vec3 cameraPosition, ModelFeatureRenderer.@Nullable CrumblingOverlay breakProgress) {
        BlockEntityRenderer.super.extractRenderState(blockEntity, state, partialTicks, cameraPosition, breakProgress);
        for (var component : renderComponents) {
            component.extractRenderState(blockEntity, state, partialTicks, cameraPosition, breakProgress);
        }
    }

    @Override
    public void submit(ModularRenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera) {
        for (var component : renderComponents) {
            poseStack.pushPose();
            component.submit(state, poseStack, submitNodeCollector, camera);
            poseStack.popPose();
        }
    }
}
