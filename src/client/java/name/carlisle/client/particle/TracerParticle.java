package name.carlisle.client.particle;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.RandomSource;
import org.jetbrains.annotations.Nullable;

public class TracerParticle extends SingleQuadParticle {
    private final SpriteSet sprites;
    private final SingleQuadParticle.Layer layer;

    public TracerParticle(ClientLevel level, double x, double y, double z,
                          double xd, double yd, double zd, SpriteSet sprites) {
        super(level, x, y, z, xd, yd, zd, sprites.first());
        this.sprites = sprites;
        this.layer = SingleQuadParticle.Layer.bySprite(this.sprite);

        this.lifetime = 20;
        this.quadSize = 0.05F;
        this.gravity = 0.1F;
        this.setSpriteFromAge(sprites);
    }

    @Override
    public void tick() {
        super.tick();
        this.setSpriteFromAge(this.sprites);
        float progress = (float) this.age / (float) this.lifetime;
        float brightness = 1.0F - progress;

        this.rCol = brightness;
        this.gCol = brightness;
        this.bCol = brightness;
    }

    @Override
    protected SingleQuadParticle.Layer getLayer() {
        return this.layer;
    }

    @Override
    public SingleQuadParticle.FacingCameraMode getFacingCameraMode() {
        return SingleQuadParticle.FacingCameraMode.LOOKAT_Y;
    }

    public static class Provider implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet sprites;

        public Provider(SpriteSet sprites) {
            this.sprites = sprites;
        }

        @Override
        public Particle createParticle(SimpleParticleType type, ClientLevel level,
                                       double x, double y, double z,
                                       double xd, double yd, double zd, RandomSource random) {
            return new TracerParticle(level, x, y, z, xd, yd, zd, this.sprites);
        }
    }
}
