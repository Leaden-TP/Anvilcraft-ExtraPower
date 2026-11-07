package com.extra.power.client.renderer.blockentity;

import com.extra.power.block.blockentity.HydroelectricGeneratorBlockEntity;
import com.extra.power.block.just_block.HydroelectricGeneratorBlock;
import com.extra.power.init.AnvilCraftExtrapower;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import dev.dubhe.anvilcraft.client.renderer.blockentity.PowerProducerRenderer;
import dev.dubhe.anvilcraft.client.selection.ModelSelectionRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.core.Direction;

public class HydroelectricGeneratorRenderer extends PowerProducerRenderer<HydroelectricGeneratorBlockEntity> {
    public static final ModelResourceLocation MODEL = ModelResourceLocation.standalone(
        AnvilCraftExtrapower.of("block/hydroelectric_generator_axis")
    );

    public HydroelectricGeneratorRenderer(BlockEntityRendererProvider.Context context) {
    }

    @Override
    protected float elevation() {
        return 0.5f;
    }

    /** 叶轮转速跟随发电量，转向跟随水流方向 */
    @Override
    protected float rotation(HydroelectricGeneratorBlockEntity blockEntity, float partialTick) {
        return blockEntity.getRotation()
            + blockEntity.spinDirection() * blockEntity.getServerPower()
            * HydroelectricGeneratorBlockEntity.ROTATION_PRE_POWER * partialTick;
    }

    @Override
    protected ModelResourceLocation getModel() {
        return MODEL;
    }

    /** 叶轮绕方块自身的轴旋转，横放时先按轴向摆正 */
    @Override
    public void collectSelectionModels(
        HydroelectricGeneratorBlockEntity blockEntity,
        float partialTick,
        PoseStack poseStack,
        ModelSelectionRenderer.ModelConsumer consumer
    ) {
        poseStack.pushPose();
        poseStack.translate(0.5F, this.elevation(), 0.5F);
        // 与方块模型保持一致的 X 先 Y 后顺序摆正
        Direction.Axis axis = blockEntity.getBlockState().getValue(HydroelectricGeneratorBlock.AXIS);
        if (axis == Direction.Axis.X) {
            poseStack.mulPose(Axis.YP.rotationDegrees(90));
            poseStack.mulPose(Axis.XP.rotationDegrees(90));
        } else if (axis == Direction.Axis.Z) {
            poseStack.mulPose(Axis.XP.rotationDegrees(90));
        }
        poseStack.mulPose(Axis.YP.rotationDegrees(this.rotation(blockEntity, partialTick)));
        consumer.accept(this.getModel(), poseStack);
        poseStack.popPose();
    }
}
