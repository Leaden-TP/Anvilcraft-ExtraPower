package com.extra.power.block.just_block;

import com.extra.power.block.blockentity.HydroelectricGeneratorBlockEntity;
import com.extra.power.init.block.ModBlockEntity;
import com.mojang.serialization.MapCodec;
import dev.dubhe.anvilcraft.api.hammer.IHammerRemovable;
import dev.dubhe.anvilcraft.block.better.BetterBaseEntityBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

public class HydroelectricGeneratorBlock extends BetterBaseEntityBlock implements IHammerRemovable {
    /** 三个轴向各自的碰撞箱，横放时随轴摆正（下标为 Axis 序号） */
    private static final VoxelShape[] SHAPES = {
            shapeAlong(Direction.Axis.X), shapeAlong(Direction.Axis.Y), shapeAlong(Direction.Axis.Z)
    };
    /** 水流方向，true 为顺时针，用于让叶轮跟随水流转向 */
    public static final BooleanProperty CLOCKWISE = BooleanProperty.create("clockwise");
    /** 叶轮与检测平面所在的轴，横放时不是 Y */
    public static final EnumProperty<Direction.Axis> AXIS = BlockStateProperties.AXIS;

    /** 沿指定轴由外到内拼出三段：两侧端板与中段环体 */
    private static VoxelShape shapeAlong(Direction.Axis axis) {
        return switch (axis) {
            case X -> Shapes.or(
                    Block.box(0, 0, 0, 3, 16, 16),
                    Block.box(3, 1, 1, 13, 15, 15),
                    Block.box(13, 0, 0, 16, 16, 16)
            );
            case Z -> Shapes.or(
                    Block.box(0, 0, 0, 16, 16, 3),
                    Block.box(1, 1, 3, 15, 15, 13),
                    Block.box(0, 0, 13, 16, 16, 16)
            );
            default -> Shapes.or(
                    Block.box(0, 0, 0, 16, 3, 16),
                    Block.box(1, 3, 1, 15, 13, 15),
                    Block.box(0, 13, 0, 16, 16, 16)
            );
        };
    }

    public HydroelectricGeneratorBlock(Properties pProperties) {
        super(pProperties);
        this.registerDefaultState(this.stateDefinition.any()
                .setValue(CLOCKWISE, true)
                .setValue(AXIS, Direction.Axis.Y));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(CLOCKWISE, AXIS);
    }

    /** 贴着哪一面放置，叶轮轴就朝哪一面，顶面底面为直立 */
    @Override
    public @Nullable BlockState getStateForPlacement(BlockPlaceContext context) {
        return this.defaultBlockState().setValue(AXIS, context.getClickedFace().getAxis());
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return simpleCodec(HydroelectricGeneratorBlock::new);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return new HydroelectricGeneratorBlockEntity(blockPos, blockState);
    }

    @Override
    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(
        Level level, BlockState state, BlockEntityType<T> type) {
        return createTickerHelper(
            type,
            ModBlockEntity.HYDROELECTRIC_GENERATOR.get(),
            HydroelectricGeneratorBlockEntity::tick
        );
    }

    @Override
    public RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPES[state.getValue(AXIS).ordinal()];
    }
}
