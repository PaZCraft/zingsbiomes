package com.zing.zingsbiomes.entity;

import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;

import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.animal.golem.SnowGolem;
import net.minecraft.world.entity.animal.golem.IronGolem;
import net.minecraft.world.entity.animal.armadillo.Armadillo;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.Difficulty;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.RandomSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.ai.navigation.WallClimberNavigation;
import net.minecraft.world.entity.monster.skeleton.Skeleton;
import net.minecraft.world.entity.monster.skeleton.Stray;
import net.minecraft.world.entity.monster.spider.Spider;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.Blocks;
import org.jspecify.annotations.Nullable;

import com.zing.zingsbiomes.init.ZingsBiomesModEntities;

public class IcySpiderEntity extends Monster {
	private static final EntityDataAccessor<Byte> DATA_FLAGS_ID;
   	private static final float SPIDER_SPECIAL_EFFECT_CHANCE = 0.1F;

   	public IcySpiderEntity(final EntityType<? extends Spider> type, final Level level) {
      	super(type, level);
   	}

	@Override
	protected void registerGoals() {
      this.goalSelector.addGoal(1, new FloatGoal(this));
      this.goalSelector.addGoal(2, new AvoidEntityGoal(this, Armadillo.class, 6.0F, (double)1.0F, 1.2, (entity) -> !((Armadillo)entity).isScared()));
      this.goalSelector.addGoal(3, new LeapAtTargetGoal(this, 0.4F));
      this.goalSelector.addGoal(4, new SpiderAttackGoal(this));
      this.goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.8));
      this.goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 8.0F));
      this.goalSelector.addGoal(6, new RandomLookAroundGoal(this));
      this.targetSelector.addGoal(1, new HurtByTargetGoal(this, new Class[0]));
      this.targetSelector.addGoal(2, new SpiderTargetGoal(this, Player.class));
      this.targetSelector.addGoal(3, new SpiderTargetGoal(this, IronGolem.class));
   }

	protected PathNavigation createNavigation(final Level level) {
      return new WallClimberNavigation(this, level);
   }

   protected void defineSynchedData(final SynchedEntityData.Builder entityData) {
      super.defineSynchedData(entityData);
      entityData.define(DATA_FLAGS_ID, (byte)0);
   }

   public void tick() {
      super.tick();
      if (!this.level().isClientSide()) {
         this.setClimbing(this.horizontalCollision);
      }

   }

	@Override
	protected void applySpecialAttack(ServerLevel level, LivingEntity target) {
		target.setTicksFrozen(Math.max(target.getTicksFrozen(), 140));
	}

	protected void dropCustomDeathLoot(ServerLevel serverLevel, DamageSource source, boolean recentlyHitIn) {
		super.dropCustomDeathLoot(serverLevel, source, recentlyHitIn);
		this.spawnAtLocation(serverLevel, new ItemStack(Items.STRING));
	}

	@Override
	public SoundEvent getAmbientSound() {
		return BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("zings_biomes:entity.icy_spider.idle"));
	}

	@Override
	public void playStepSound(BlockPos pos, BlockState blockIn) {
		this.playSound(BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("zings_biomes:entity.icy_spider.step")), 0.15f, 1);
	}

	@Override
	public SoundEvent getHurtSound(DamageSource ds) {
		return BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("zings_biomes:entity.icy_spider.hurt"));
	}

	@Override
	public SoundEvent getDeathSound() {
		return BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("zings_biomes:entity.icy_spider.death"));
	}

	public boolean onClimbable() {
      return this.isClimbing();
   }

   public void makeStuckInBlock(final BlockState state, final Vec3 speedMultiplier) {
      if (!state.is(Blocks.COBWEB)) {
         super.makeStuckInBlock(state, speedMultiplier);
      }

   }

   public boolean canBeAffected(final MobEffectInstance newEffect) {
      return newEffect.is(MobEffects.POISON) ? false : super.canBeAffected(newEffect);
   }

   public boolean isClimbing() {
      return ((Byte)this.entityData.get(DATA_FLAGS_ID) & 1) != 0;
   }

   public void setClimbing(final boolean value) {
      byte flags = (Byte)this.entityData.get(DATA_FLAGS_ID);
      if (value) {
         flags = (byte)(flags | 1);
      } else {
         flags = (byte)(flags & -2);
      }

      this.entityData.set(DATA_FLAGS_ID, flags);
   }

	@Override
	public boolean hurtServer(ServerLevel level, DamageSource damagesource, float amount) {
		return super.hurtServer(level, damagesource, amount);
	}

	@Override
	public boolean checkSpawnRules(LevelAccessor level, EntitySpawnReason reason) {
		return this.level().dimension() == Level.OVERWORLD ? super.checkSpawnRules(level, reason) : true;
	}

	public @Nullable SpawnGroupData finalizeSpawn(final ServerLevelAccessor level, final DifficultyInstance difficulty, final EntitySpawnReason spawnReason, @Nullable SpawnGroupData groupData) {
      groupData = super.finalizeSpawn(level, difficulty, spawnReason, groupData);
      RandomSource random = level.getRandom();
      if (random.nextInt(100) == 0) {
         Stray skeleton = (Stray)EntityTypes.STRAY.create(this.level(), EntitySpawnReason.JOCKEY);
         if (skeleton != null) {
            skeleton.snapTo(this.getX(), this.getY(), this.getZ(), this.getYRot(), 0.0F);
            skeleton.finalizeSpawn(level, difficulty, spawnReason, (SpawnGroupData)null);
            skeleton.startRiding(this, false, false);
         }
      }

	  if (groupData == null) {
         groupData = new SpiderEffectsGroupData();
         if (level.getDifficulty() == Difficulty.HARD && random.nextFloat() < 0.1F * difficulty.getSpecialMultiplier()) {
            ((SpiderEffectsGroupData)groupData).setRandomEffect(random);
         }
      }

      if (groupData instanceof SpiderEffectsGroupData spiderEffectsGroupData) {
         Holder<MobEffect> effect = spiderEffectsGroupData.effect;
         if (effect != null) {
            this.addEffect(new MobEffectInstance(effect, -1));
         }
      }

      return groupData;
   }

   public Vec3 getVehicleAttachmentPoint(final Entity vehicle) {
      return vehicle.getBbWidth() <= this.getBbWidth() ? new Vec3((double)0.0F, (double)0.3125F * (double)this.getScale(), (double)0.0F) : super.getVehicleAttachmentPoint(vehicle);
   }

   static {
      DATA_FLAGS_ID = SynchedEntityData.defineId(Spider.class, EntityDataSerializers.BYTE);
   }

   public static class SpiderEffectsGroupData implements SpawnGroupData {
      public @Nullable Holder<MobEffect> effect;

      public SpiderEffectsGroupData() {
      }

      public void setRandomEffect(final RandomSource random) {
         int selection = random.nextInt(5);
         if (selection <= 1) {
            this.effect = MobEffects.SPEED;
         } else if (selection <= 2) {
            this.effect = MobEffects.STRENGTH;
         } else if (selection <= 3) {
            this.effect = MobEffects.REGENERATION;
         } else if (selection <= 4) {
            this.effect = MobEffects.INVISIBILITY;
         }

      }
   }

   private static class SpiderAttackGoal extends MeleeAttackGoal {
      public SpiderAttackGoal(final Spider mob) {
         super(mob, (double)1.0F, true);
      }

      public boolean canUse() {
         return super.canUse() && !this.mob.isVehicle();
      }

      public boolean canContinueToUse() {
         float br = this.mob.getLightLevelDependentMagicValue();
         if (br >= 0.5F && this.mob.getRandom().nextInt(100) == 0) {
            this.mob.setTarget((LivingEntity)null);
            return false;
         } else {
            return super.canContinueToUse();
         }
      }
   }

   private static class SpiderTargetGoal<T extends LivingEntity> extends NearestAttackableTargetGoal<T> {
      public SpiderTargetGoal(final Spider mob, final Class<T> targetType) {
         super(mob, targetType, true);
      }

      public boolean canUse() {
         float br = this.mob.getLightLevelDependentMagicValue();
         return br >= 0.5F ? false : super.canUse();
      }
   }

	 public static AttributeSupplier.Builder createAttributes() {
      return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, (double)16.0F).add(Attributes.MOVEMENT_SPEED, (double)0.3F);
   }
}