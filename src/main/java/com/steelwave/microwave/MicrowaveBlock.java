package com.steelwave.microwave;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;

public final class MicrowaveBlock extends Block {
    public static final BooleanProperty POWERED = BooleanProperty.create("powered");
    public static final IntegerProperty MODE = IntegerProperty.create("mode", 0, 3);

    public MicrowaveBlock(Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState().setValue(POWERED, false).setValue(MODE, 0));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(POWERED, MODE);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return defaultBlockState().setValue(POWERED, context.getLevel().hasNeighborSignal(context.getClickedPos()));
    }

    @Override
    protected void neighborChanged(BlockState state, Level level, BlockPos pos, Block block, BlockPos fromPos, boolean notify) {
        boolean nowPowered = level.hasNeighborSignal(pos);
        if (state.getValue(POWERED) != nowPowered) {
            level.setBlock(pos, state.setValue(POWERED, nowPowered), Block.UPDATE_ALL);
            if (nowPowered) {
                level.scheduleTick(pos, this, 2);
                level.playSound(null, pos, SoundEvents.LEVER_CLICK, SoundSource.BLOCKS, 0.65F, 1.35F);
            } else {
                level.playSound(null, pos, SoundEvents.LEVER_CLICK, SoundSource.BLOCKS, 0.5F, 0.8F);
            }
        }
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (!level.isClientSide()) {
            int next = (state.getValue(MODE) + 1) % 4;
            level.setBlock(pos, state.setValue(MODE, next), Block.UPDATE_ALL);
            player.displayClientMessage(net.minecraft.network.chat.Component.literal("Microwave mode: " + modeName(next)), true);
            level.playSound(null, pos, SoundEvents.UI_BUTTON_CLICK.value(), SoundSource.BLOCKS, 0.7F, 1.0F + next * 0.12F);
        }
        return InteractionResult.SUCCESS;
    }

    @Override
    protected void tick(BlockState state, net.minecraft.server.level.ServerLevel level, BlockPos pos) {
        if (!state.getValue(POWERED)) return;
        int mode = state.getValue(MODE);
        double x = pos.getX() + 0.5;
        double y = pos.getY() + 0.58;
        double z = pos.getZ() + 0.5;
        switch (mode) {
            case 0 -> {
                if (level.getGameTime() % 12 == 0) level.sendParticles(ParticleTypes.SMOKE, x, y, z, 2, 0.12, 0.08, 0.12, 0.005);
                if (level.getGameTime() % 40 == 0) level.playSound(null, pos, SoundEvents.BLOCK_FURNACE_FIRE_CRACKLE, SoundSource.BLOCKS, 0.25F, 1.1F);
            }
            case 1 -> {
                if (level.getGameTime() % 5 == 0) level.sendParticles(ParticleTypes.CAMPFIRE_COSY_SMOKE, x, y, z, 3, 0.16, 0.12, 0.16, 0.015);
                if (level.getGameTime() % 30 == 0) level.playSound(null, pos, SoundEvents.BLOCK_NOTE_BLOCK_BASS.value(), SoundSource.BLOCKS, 0.35F, 0.65F);
            }
            case 2 -> {
                if (level.getGameTime() % 3 == 0) level.sendParticles(ParticleTypes.ELECTRIC_SPARK, x, y, z, 5, 0.2, 0.15, 0.2, 0.02);
                if (level.getGameTime() % 20 == 0) level.playSound(null, pos, SoundEvents.BLOCK_AMETHYST_BLOCK_CHIME, SoundSource.BLOCKS, 0.4F, 1.7F);
            }
            case 3 -> {
                if (level.getGameTime() % 10 == 0) level.sendParticles(ParticleTypes.SNOWFLAKE, x, y, z, 4, 0.16, 0.1, 0.16, 0.005);
                if (level.getGameTime() % 45 == 0) level.playSound(null, pos, SoundEvents.BLOCK_GLASS_PLACE, SoundSource.BLOCKS, 0.3F, 1.4F);
            }
        }
        level.scheduleTick(pos, this, 2);
    }

    @Override
    public void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston) {
        super.onPlace(state, level, pos, oldState, movedByPiston);
        if (!level.isClientSide() && state.getValue(POWERED)) level.scheduleTick(pos, this, 2);
    }

    private static String modeName(int mode) {
        return switch (mode) {
            case 1 -> "Overheat";
            case 2 -> "Power Surge";
            case 3 -> "Defrost";
            default -> "Normal Cook";
        };
    }
}
