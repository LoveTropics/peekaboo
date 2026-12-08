package org.lovetropics.peekaboo.client.item;

import com.mojang.serialization.MapCodec;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.neoforged.neoforge.client.registries.DeferredClientRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import org.lovetropics.peekaboo.PeekabooMod;

public class PeekabooSpecialRenderers {

    public static final DeferredClientRegister<SpecialModelRenderer.Unbaked<?>, MapCodec<? extends SpecialModelRenderer.Unbaked<?>>> REGISTER = new DeferredClientRegister<>(ClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, PeekabooMod.ID);

    private static final DeferredHolder<MapCodec<? extends SpecialModelRenderer.Unbaked<?>>, MapCodec<MobItemSpecialRenderer.Unbaked>> MOB_ITEM = REGISTER.register("mob_item", () -> MobItemSpecialRenderer.Unbaked.MAP_CODEC);
}
