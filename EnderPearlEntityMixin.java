package nopush.n2.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.thrown.EnderPearlEntity;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Po trafieniu perłą w blok przesuwa punkt teleportacji w głąb bloku,
 * żeby gracz wylądował w jego środku (działa tam, gdzie klient jest też serwerem, np. singleplayer).
 */
@Mixin(EnderPearlEntity.class)
public abstract class EnderPearlEntityMixin {
    @Inject(method = "onCollision", at = @At("HEAD"))
    private void nopush$intoBlock(HitResult hitResult, CallbackInfo ci) {
        if (hitResult.getType() != HitResult.Type.BLOCK) return;

        EnderPearlEntity self = (EnderPearlEntity) (Object) this;
        Entity owner = self.getOwner();
        var me = MinecraftClient.getInstance().player;
        if (owner == null || me == null || !owner.getUuid().equals(me.getUuid())) return;

        Vec3d dir = self.getVelocity();
        if (dir.lengthSquared() < 1.0E-6) return;
        Vec3d target = hitResult.getPos().add(dir.normalize().multiply(0.6));
        self.setPosition(target);
    }
}
