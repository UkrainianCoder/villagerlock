package com.villagerlock.blocks.entities;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.NonNull;

public class VillagerPostBlockEntity extends AbstractVillagerPostBlockEntity {
	public VillagerPostBlockEntity(BlockPos pos, BlockState state) {
		super(pos, state);
	}

	@Override
	public @NonNull CompoundTag getUpdateTag(HolderLookup.@NonNull Provider registries) {
		return saveCustomOnly(registries);
	}
}
