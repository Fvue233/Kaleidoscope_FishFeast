package com.chinaex123.kaleidoscope_fish_feast.init;

import com.chinaex123.kaleidoscope_fish_feast.KaleidoscopeFishFeast;
import com.chinaex123.kaleidoscope_fish_feast.effect.*;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public interface KSFFEffect {
    DeferredRegister<MobEffect> MOB_EFFECTS = DeferredRegister.create(BuiltInRegistries.MOB_EFFECT, KaleidoscopeFishFeast.MODID);

    /** 硬骨头：当受到伤害小于5时，免疫当前伤害。 */
    DeferredHolder<MobEffect, MobEffect> STURDY_BONES = MOB_EFFECTS.register("sturdy_bones", () -> new SturdyBonesEffect(MobEffectCategory.BENEFICIAL, 0xF5F0C8));
    /** 酥壳：缓慢给予额外黄心生命值。 */
    DeferredHolder<MobEffect, MobEffect> CRISPY_SHELL = MOB_EFFECTS.register("crispy_shell", () -> new CrispyShellEffect(MobEffectCategory.BENEFICIAL, 0xE8A84B));
    /** 暖胃：减少饱食度消耗并免疫饥饿效果。 */
    DeferredHolder<MobEffect, MobEffect> WARM_BELLY = MOB_EFFECTS.register("warm_belly", () -> new WarmBellyEffect(MobEffectCategory.BENEFICIAL, 0xFF8C5A));
    /** 鱼来运转：提升钓鱼幸运值、咬钩速度、稀有鱼上钩率。 */
    DeferredHolder<MobEffect, MobEffect> LUCKY_CATCH = MOB_EFFECTS.register("lucky_catch", () -> new LuckyCatchEffect(MobEffectCategory.BENEFICIAL, 0x3FD1B5));
    /** 吐泡泡：不掉氧气条并移除水中挖掘减速。 */
    DeferredHolder<MobEffect, MobEffect> BUBBLE_BLOW = MOB_EFFECTS.register("bubble_blow", () -> new BubbleBlowEffect(MobEffectCategory.BENEFICIAL, 0x7DD8F5));
    /** 魔化：大幅度提升攻击力、攻击速度和移动速度并减少防御，击杀生物续两秒。 */
    DeferredHolder<MobEffect, MobEffect> BEWITCHED = MOB_EFFECTS.register("bewitched", () -> new BewitchedEffect(MobEffectCategory.NEUTRAL, 0x9B30D9));
    /** 古鳞：濒临死亡时触发一次不死图腾效果。 */
    DeferredHolder<MobEffect, MobEffect> ANCIENT_SCALES = MOB_EFFECTS.register("ancient_scales", () -> new AncientScalesEffect(MobEffectCategory.BENEFICIAL, 0x5E8C7A));
    /** 丰饶潮汐：渔获数量翻倍，增加奖励箱概率。 */
    DeferredHolder<MobEffect, MobEffect> BOUNTIFUL_TIDE = MOB_EFFECTS.register("bountiful_tide", () -> new BountifulTideEffect(MobEffectCategory.BENEFICIAL, 0x2AA8C9));
    /** 虚空穿梭：获得时记录当前坐标，效果结束时返回记录坐标，喝牛奶则不触发返回。 */
    DeferredHolder<MobEffect, MobEffect> VOID_TRANSIT = MOB_EFFECTS.register("void_transit", () -> new VoidTransitEffect(MobEffectCategory.BENEFICIAL, 0x6A3FC0));
    /** 虚空行走：可以在空中行走。 */
    DeferredHolder<MobEffect, MobEffect> VOID_WALK = MOB_EFFECTS.register("void_walk", () -> new VoidWalkEffect(MobEffectCategory.BENEFICIAL, 0x4B3AA6));
    /** 点石成金：将附近的黑石变成镶金黑石。 */
    DeferredHolder<MobEffect, MobEffect> MIDAS_TOUCH = MOB_EFFECTS.register("midas_touch", () -> new MidasTouchEffect(MobEffectCategory.BENEFICIAL, 0xFFC93C));
    /** 许愿星：每隔一段时间掉落一次矿物。 */
    DeferredHolder<MobEffect, MobEffect> WISHING_STAR = MOB_EFFECTS.register("wishing_star", () -> new WishingStarEffect(MobEffectCategory.BENEFICIAL, 0xFFF0A0));

    static void register(IEventBus bus) {
        MOB_EFFECTS.register(bus);
    }
}
