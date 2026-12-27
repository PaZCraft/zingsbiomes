package com.zing.zingsbiomes.entity;

import javax.annotation.Nullable;

import com.mojang.serialization.Codec;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.decoration.Cushion;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gamerules.GameRules;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

import com.zing.zingsbiomes.item.CustomCushionColor;
import com.zing.zingsbiomes.init.ZingsBiomesModItems;

public class ColoredCushionEntity extends Cushion {
	private static final EntityDataAccessor<String> DATA_CUSTOM_COLOR = SynchedEntityData.defineId(ColoredCushionEntity.class, EntityDataSerializers.STRING);

	public ColoredCushionEntity(EntityType<Cushion> type, Level level) {
		super(type, level);
	}

	public CustomCushionColor getCustomColor() {
		return CustomCushionColor.fromName(this.entityData.get(DATA_CUSTOM_COLOR));
	}

	public void setCustomColor(CustomCushionColor color) {
		this.entityData.set(DATA_CUSTOM_COLOR, color.getName());
	}

	@Override
	public void dropItem(ServerLevel level, @Nullable Entity causedBy) {
		this.playSound(SoundEvents.CUSHION_BREAK, 1.0F, 1.0F);
		if (level.getGameRules().get(GameRules.ENTITY_DROPS) && !(causedBy instanceof Player player && player.hasInfiniteMaterials())) {
			ItemStack stack = new ItemStack(this.getCushionItem());
			if (this.hasCustomName()) {
				stack.set(DataComponents.CUSTOM_NAME, this.getCustomName());
			}
			ItemEntity itemEntity = this.spawnAtLocation(level, stack);
			if (itemEntity != null && causedBy instanceof LightningBolt) {
				itemEntity.setInvulnerableTime(20);
			}
		}
	}

	@Override
	public ItemStack getPickResult() {
		return new ItemStack(this.getCushionItem());
	}

	@Override
	protected void defineSynchedData(SynchedEntityData.Builder entityData) {
		super.defineSynchedData(entityData);
		entityData.define(DATA_CUSTOM_COLOR, CustomCushionColor.CRIMSON.getName());
	}

	@Override
	protected void addAdditionalSaveData(ValueOutput output) {
		super.addAdditionalSaveData(output);
		output.store("custom_color", Codec.STRING, this.getCustomColor().getName());
	}

	@Override
	protected void readAdditionalSaveData(ValueInput input) {
		super.readAdditionalSaveData(input);
		input.read("custom_color", Codec.STRING).ifPresent(name -> this.setCustomColor(CustomCushionColor.fromName(name)));
	}

	private Item getCushionItem() {
		return switch (this.getCustomColor()) {
			case CRIMSON -> ZingsBiomesModItems.CRIMSON_CUSHION.get();
			case VIOLET -> ZingsBiomesModItems.VIOLET_CUSHION.get();
			case MINT -> ZingsBiomesModItems.MINT_CUSHION.get();
			case PALE_ORANGE -> ZingsBiomesModItems.PALE_ORANGE_CUSHION.get();
			case PALE_LIGHT_BLUE -> ZingsBiomesModItems.PALE_LIGHT_BLUE_CUSHION.get();
			case NEON_YELLOW -> ZingsBiomesModItems.NEON_YELLOW_CUSHION.get();
			case NEON_ORANGE -> ZingsBiomesModItems.NEON_ORANGE_CUSHION.get();
		};
	}
}
