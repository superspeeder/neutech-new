package dev.superspeeder.neutech.client.render.blockentity.utils;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.entity.Display;
import net.minecraft.world.entity.ItemOwner;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemInstance;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

import java.util.function.*;

public class ItemRenderComponent<B extends BlockEntity & ItemOwner> implements IRenderComponent<B> {
    private final int                    itemFieldId;
    private final int                    itemPresentFieldId;
    private final Function<B, ItemStack> itemProvider;
    private final ItemModelResolver      itemModelResolver;
    private final ItemDisplayContext     itemDisplayContext;
    private final PoseTransformer        poseTransformer;

    public ItemRenderComponent(ModularRenderState.Layout stateLayout, Function<B, ItemStack> itemProvider, ItemModelResolver itemModelResolver, ItemDisplayContext itemDisplayContext, PoseTransformer poseTransformer) {
        this.itemFieldId        = stateLayout.<ItemStackRenderState>addField(ItemStackRenderState.class, ItemStackRenderState::new);
        this.itemPresentFieldId = stateLayout.addField(Boolean.class, false);
        this.itemProvider       = itemProvider;
        this.itemModelResolver  = itemModelResolver;
        this.itemDisplayContext = itemDisplayContext;
        this.poseTransformer    = poseTransformer;
    }

    @Override
    public void extractRenderState(B blockEntity, ModularRenderState state, float partialTicks, Vec3 cameraPosition, ModelFeatureRenderer.@Nullable CrumblingOverlay breakProgress) {
        ItemStack item = itemProvider.apply(blockEntity);
        state.set(itemPresentFieldId, !item.isEmpty());
        if (!item.isEmpty()) {
            itemModelResolver.updateForTopItem(state.<ItemStackRenderState>get(itemFieldId), item, itemDisplayContext, blockEntity.getLevel(), blockEntity, 0);
        }
    }


    @Override
    public void submit(ModularRenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState cameraRenderState) {
        if (state.<Boolean>get(itemPresentFieldId)) {
            poseStack.pushPose();
            poseTransformer.transform(poseStack, state, state.get(itemFieldId), state.<Boolean>get(itemPresentFieldId));
            state.<ItemStackRenderState>get(itemFieldId).submit(poseStack, submitNodeCollector, state.lightCoords, OverlayTexture.NO_OVERLAY, 0);
            poseStack.popPose();
        }
    }

    @FunctionalInterface
    public interface PoseTransformer {
        void transform(PoseStack poseStack, ModularRenderState state, ItemStackRenderState itemState, boolean itemIsPresent);
    }
}
