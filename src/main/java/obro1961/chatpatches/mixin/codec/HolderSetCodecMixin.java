package obro1961.chatpatches.mixin.codec;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.core.registries.codec.HolderSetCodec;
import obro1961.chatpatches.util.TextUtil;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(HolderSetCodec.class)
public abstract class HolderSetCodecMixin {
	@ModifyExpressionValue(
		method = "encode(Lnet/minecraft/core/HolderSet;Lcom/mojang/serialization/DynamicOps;Ljava/lang/Object;)Lcom/mojang/serialization/DataResult;",
		//~ if <26.3 'HolderSet$Named' -> 'HolderSet' >> ';'
		at = @At(value = "INVOKE", target = "Lnet/minecraft/core/HolderSet$Named;canSerializeIn(Lnet/minecraft/core/HolderOwner;)Z")
	)
	private boolean silenceInvalidRegistryErrors(boolean use) {
		return use || !TextUtil.safeCodec.get();
	}
}