package com.zing.zingsbiomes.potion;

import net.neoforged.neoforge.event.ModifyDefaultComponentsEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.item.consume_effects.RemoveStatusEffectsConsumeEffect;
import net.minecraft.world.item.consume_effects.ConsumeEffect;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.Items;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.monster.Phantom;
import net.minecraft.world.entity.monster.Vex;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.Difficulty;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.core.component.DataComponents;

import com.zing.zingsbiomes.init.ZingsBiomesModMobEffects;

import java.util.List;

import org.jspecify.annotations.Nullable;

import java.util.ArrayList;

@EventBusSubscriber
public class SnoozeMobEffect extends InstantenousMobEffect {
	public SnoozeMobEffect() {
		super();
		this.withSoundOnAdded(BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("entity.fox.sleep")));
	}

	@Override
	public void applyInstantaneousEffect(ServerLevel level, Entity source, Entity indirectSource, LivingEntity entity, int amplifier, double health) {
		entity.hurtServer(level, new DamageSource(level.holderOrThrow(DamageTypes.GENERIC)), 0);
		int vexCount;
		int phantomChance;
		if (level.getServer().isHardcore()) {
			vexCount = 4;
			phantomChance = 90;
		} else {
			switch (level.getDifficulty()) {
				case EASY -> {
					vexCount = 1;
					phantomChance = 5;
				}
				case NORMAL -> {
					vexCount = 2;
					phantomChance = 15;
				}
				case HARD -> {
					vexCount = 3;
					phantomChance = 50;
				}
				case PEACEFUL -> {
					vexCount = 0;
					phantomChance = 0;
				}
				default -> throw new IllegalStateException("Unhandled difficulty: " + level.getDifficulty());
			}
		}

		for (int i = 0; i < vexCount; i++) {
			double x = entity.getX() + entity.getRandom().nextDouble() * 3.0D - 1.5D;
			double y = entity.getY();
			double z = entity.getZ() + entity.getRandom().nextDouble() * 3.0D - 1.5D;
			Entity vexEntity = BuiltInRegistries.ENTITY_TYPE.getValue(Identifier.parse("minecraft:vex"))
					.spawn(level, BlockPos.containing(x, y, z), EntitySpawnReason.MOB_SUMMONED);
			if (vexEntity instanceof Vex vex)
				vex.setTarget(entity);
		}

		if (phantomChance > 0 && entity.getRandom().nextInt(100) < phantomChance) {
			double x = entity.getX() + entity.getRandom().nextDouble() * 5.0D - 2.5D;
			double y = entity.getY() + 10.0D;
			double z = entity.getZ() + entity.getRandom().nextDouble() * 5.0D - 2.5D;
			Entity phantomEntity = BuiltInRegistries.ENTITY_TYPE.getValue(Identifier.parse("minecraft:phantom"))
					.spawn(level, BlockPos.containing(x, y, z), EntitySpawnReason.MOB_SUMMONED);
			if (phantomEntity instanceof Phantom phantom)
				phantom.setTarget(entity);
		}
	}

	@SubscribeEvent
	public static void modifyItemComponents(ModifyDefaultComponentsEvent event) {
		Consumable original = Consumables.HONEY_BOTTLE;
		List<ConsumeEffect> onConsumeEffects = new ArrayList<>(original.onConsumeEffects());
		onConsumeEffects.add(new RemoveStatusEffectsConsumeEffect(ZingsBiomesModMobEffects.SNOOZE));
		Consumable replacementConsumable = new Consumable(original.consumeSeconds(), original.animation(), original.sound(), original.hasConsumeParticles(), onConsumeEffects);
		event.modify(Items.HONEY_BOTTLE, (builder, _, _) -> builder.set(DataComponents.CONSUMABLE, replacementConsumable));
	}
}