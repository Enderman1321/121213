package nopush.n2.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Blokuje odpychanie lokalnego gracza przez inne byty (gracze, moby),
 * dzięki czemu rzut perłą nie jest zaburzany przez tłok.
 */
@Mixin(Entity.class)
public abstract class EntityMixin {
    @Inject(method = "pushAwayFrom", at = @At("HEAD"), cancellable = true)
    private void nopush$cancelPush(Entity other, CallbackInfo ci) {
        if ((Object) this == MinecraftClient.getInstance().player) {
            ci.cancel();
        }
    }
}
