package x8;

import aa.k;
import android.graphics.SurfaceTexture;

/* loaded from: classes3.dex */
public abstract class e {

    public static final class a extends e {

        /* renamed from: a, reason: collision with root package name */
        private final SurfaceTexture f36141a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(SurfaceTexture surfaceTexture) {
            super(null);
            k.g(surfaceTexture, "surfaceTexture");
            this.f36141a = surfaceTexture;
        }

        public final SurfaceTexture a() {
            return this.f36141a;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof a) && k.a(this.f36141a, ((a) obj).f36141a);
            }
            return true;
        }

        public int hashCode() {
            SurfaceTexture surfaceTexture = this.f36141a;
            if (surfaceTexture != null) {
                return surfaceTexture.hashCode();
            }
            return 0;
        }

        public String toString() {
            return "Texture(surfaceTexture=" + this.f36141a + ")";
        }
    }

    private e() {
    }

    public /* synthetic */ e(aa.g gVar) {
        this();
    }
}
