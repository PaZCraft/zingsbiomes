package com.zing.zingsbiomes.entity;

import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ProjectileItem;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.entity.projectile.ItemSupplier;
import net.minecraft.world.entity.projectile.LlamaSpit;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.sounds.SoundSource;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;

import com.zing.zingsbiomes.procedures.BleatshroomSpitWhileProjectileFlyingTickProcedure;
import com.zing.zingsbiomes.init.ZingsBiomesModItems;
import com.zing.zingsbiomes.init.ZingsBiomesModEntities;
import com.zing.zingsbiomes.entity.BleatshroomEntity;
import com.zing.zingsbiomes.entity.BleatshroomSpitEntity;

import javax.annotation.Nullable;

public class BleatshroomSpitEntity extends Projectile  {
	public BleatshroomSpitEntity(final EntityType<? extends BleatshroomSpitEntity> type, final Level level) {
		super(type, level);
	}

	public BleatshroomSpitEntity(final Level level, final BleatshroomEntity owner) {
		this(EntityTypes.LLAMA_SPIT, level);
		this.setOwner(owner);
		this.setPos(owner.getX() - (double)(owner.getBbWidth() + 1.0F) * (double)0.5F * (double)Mth.sin((double)(owner.yBodyRot * ((float)Math.PI / 180F))), owner.getEyeY() - (double)0.1F, owner.getZ() + (double)(owner.getBbWidth() + 1.0F) * (double)0.5F * (double)Mth.cos((double)(owner.yBodyRot * ((float)Math.PI / 180F))));
	}

	protected double getDefaultGravity() {
      return 0.06;
   }

	public void tick() {
      super.tick();
      Vec3 movement = this.getDeltaMovement();
      HitResult hitResult = ProjectileUtil.getHitResultOnMoveVector(this, this::canHitEntity);
      this.hitTargetOrDeflectSelf(hitResult);
      double x = this.getX() + movement.x;
      double y = this.getY() + movement.y;
      double z = this.getZ() + movement.z;
      this.updateRotation();
      boolean touchesNoAir = this.level().findBlocksIn(this.getBoundingBox()).filterState(BlockBehaviour.BlockStateBase::isAir).noneMatched();
      if (touchesNoAir) {
         this.discard();
      } else if (this.isInWater()) {
         this.discard();
      } else {
         this.setDeltaMovement(movement.scale((double)this.getAirDrag()));
         this.applyGravity();
         this.setPos(x, y, z);
      }
   }

   protected float getAirDrag() {
      return 0.99F;
   }

	protected void onHitEntity(final EntityHitResult hitResult) {
      super.onHitEntity(hitResult);
      Entity target = this.getOwner();
      if (target instanceof LivingEntity livingOwner) {
         target = hitResult.getEntity();
         DamageSource damageSource = this.damageSources().spit(this, livingOwner);
         Level var6 = this.level();
         if (var6 instanceof ServerLevel serverLevel) {
            if (target.hurtServer(serverLevel, damageSource, 1.0F)) {
               EnchantmentHelper.doPostAttackEffects(serverLevel, target, damageSource);
            }
         }
      }

   }

   protected void onHitBlock(final BlockHitResult hitResult) {
      super.onHitBlock(hitResult);
      if (!this.level().isClientSide()) {
         this.discard();
      }

   }

   protected void defineSynchedData(final SynchedEntityData.Builder entityData) {
   }

   public void recreateFromPacket(final ClientboundAddEntityPacket packet) {
      super.recreateFromPacket(packet);
      Vec3 movement = packet.getMovement();

      for(int i = 0; i < 7; ++i) {
         double k = 0.4 + 0.1 * (double)i;
         this.level().addParticle(ParticleTypes.SPIT, this.getX(), this.getY(), this.getZ(), movement.x * k, movement.y, movement.z * k);
      }

      this.setDeltaMovement(movement);
   }
}