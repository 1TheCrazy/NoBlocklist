package dev.byrichard.mc.mixin;

import com.mojang.patchy.MojangBlockListSupplier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.function.Predicate;

@Mixin(value = MojangBlockListSupplier.class, remap = false)
abstract class MojangBlockListSupplierMixin {
    @Inject(
            method = "createBlockList()Ljava/util/function/Predicate;",
            at = @At("HEAD"),
            cancellable = true,
            require = 1
    )
    private void emptyServerBlocklist$provideEmptyList(
            CallbackInfoReturnable<Predicate<String>> callback) {
        callback.setReturnValue(address -> false);
    }
}