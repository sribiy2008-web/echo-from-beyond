package com.pixxxar.echofrombeyond.entity;

import com.pixxxar.echofrombeyond.network.ClientEffectPacket;
import com.pixxxar.echofrombeyond.network.EchoNetwork;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.attributes.AttributeModifierMap;
import net.minecraft.entity.ai.attributes.Attributes;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.monster.MonsterEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.util.DamageSource;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.SoundEvents;
import net.minecraft.util.math.vector.Vector3d;
import net.minecraft.world.World;

public class TheEchoEntity extends MonsterEntity {
    private int observeTicks;
    public TheEchoEntity(EntityType<? extends MonsterEntity> type, World world) { super(type, world); }
    public static AttributeModifierMap.MutableAttribute createAttributes() {
        return MonsterEntity.func_234295_eP_().createMutableAttribute(Attributes.MAX_HEALTH, 24.0D).createMutableAttribute(Attributes.MOVEMENT_SPEED, 0.23D).createMutableAttribute(Attributes.FOLLOW_RANGE, 42.0D).createMutableAttribute(Attributes.ATTACK_DAMAGE, 0.0D);
    }
    @Override protected void registerGoals() {
        this.goalSelector.addGoal(1, new SwimGoal(this));
        this.goalSelector.addGoal(2, new LookAtGoal(this, PlayerEntity.class, 32.0F));
        this.goalSelector.addGoal(3, new RandomWalkingGoal(this, 0.8D));
        this.goalSelector.addGoal(4, new LookRandomlyGoal(this));
        this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, PlayerEntity.class, false));
    }
    @Override public void livingTick() {
        super.livingTick();
        if (!world.isRemote) {
            PlayerEntity p = world.getClosestPlayer(this, 32.0D);
            if (p != null) {
                observeTicks++;
                getLookController().setLookPositionWithEntity(p, 30, 30);
                if (isPlayerLookingAtMe(p) || observeTicks > 20 * 20) {
                    if (p instanceof ServerPlayerEntity) EchoNetwork.sendEffect((ServerPlayerEntity)p, ClientEffectPacket.Type.GLITCH, 55);
                    remove();
                } else if (ticksExisted % 80 == 0 && p instanceof ServerPlayerEntity) {
                    EchoNetwork.sendEffect((ServerPlayerEntity)p, ClientEffectPacket.Type.VHS, 45);
                }
            }
        }
    }
    private boolean isPlayerLookingAtMe(PlayerEntity player) {
        Vector3d look = player.getLookVec().normalize();
        Vector3d diff = new Vector3d(getPosX() - player.getPosX(), getPosYEye() - player.getPosYEye(), getPosZ() - player.getPosZ()).normalize();
        return look.dotProduct(diff) > 0.96D && player.canEntityBeSeen(this);
    }
    @Override protected SoundEvent getAmbientSound() { return SoundEvents.ENTITY_ENDERMAN_AMBIENT; }
    @Override protected SoundEvent getHurtSound(DamageSource source) { return SoundEvents.ENTITY_ENDERMAN_HURT; }
    @Override protected SoundEvent getDeathSound() { return SoundEvents.ENTITY_ENDERMAN_DEATH; }
}
