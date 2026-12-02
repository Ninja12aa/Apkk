package d1;

import G5.i;
import android.util.Log;
import android.view.Surface;
import app.rive.rive_native.RiveNativePluginKt;
import io.flutter.view.TextureRegistry$SurfaceProducer;
import io.flutter.view.u;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: d1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0905b implements u {

    /* renamed from: H, reason: collision with root package name */
    public final TextureRegistry$SurfaceProducer f7126H;

    /* renamed from: L, reason: collision with root package name */
    public Surface f7127L;

    /* renamed from: M, reason: collision with root package name */
    public long f7128M;

    public C0905b(TextureRegistry$SurfaceProducer textureRegistry$SurfaceProducer, int i6, int i7) {
        this.f7126H = textureRegistry$SurfaceProducer;
        textureRegistry$SurfaceProducer.setSize(i6, i7);
        textureRegistry$SurfaceProducer.setCallback(this);
        Surface surface = textureRegistry$SurfaceProducer.getSurface();
        i.e("getSurface(...)", surface);
        this.f7127L = surface;
        this.f7128M = RiveNativePluginKt.createRiveRenderer(surface, i6, i7);
    }

    public final void a() {
        synchronized (this) {
            long j = this.f7128M;
            if (j != 0) {
                RiveNativePluginKt.destroyRiveRenderer(j);
                this.f7128M = 0L;
            }
            try {
                this.f7127L.release();
                this.f7126H.release();
            } catch (Exception e5) {
                Log.w("RiveNativePlugin", "release: error releasing surface: " + e5);
            }
        }
    }

    @Override // io.flutter.view.u
    public final void b() {
        synchronized (this) {
            long j = this.f7128M;
            if (j != 0) {
                RiveNativePluginKt.markDestroyedRiveRenderer(j);
            }
        }
        Surface surface = this.f7126H.getSurface();
        i.e("getSurface(...)", surface);
        this.f7127L = surface;
    }

    @Override // io.flutter.view.u
    public final void i() {
        synchronized (this) {
            long j = this.f7128M;
            if (j != 0) {
                RiveNativePluginKt.markDestroyedRiveRenderer(j);
            }
        }
    }
}
