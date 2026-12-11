package w;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;

/* loaded from: classes.dex */
public class m extends k {
    @Override // w.k
    public final void a(Surface surface) {
        ((OutputConfiguration) c()).addSurface(surface);
    }

    @Override // w.k
    public final void b() {
        ((OutputConfiguration) c()).enableSurfaceSharing();
    }

    @Override // w.k
    public Object c() {
        Object obj = this.f12271a;
        v0.e.a(obj instanceof l);
        return ((l) obj).f12272a;
    }

    @Override // w.k
    public String d() {
        return ((l) this.f12271a).f12273b;
    }

    @Override // w.k
    public final boolean f() {
        throw new AssertionError("isSurfaceSharingEnabled() should not be called on API >= 26");
    }

    @Override // w.k
    public void g(long j) {
        ((l) this.f12271a).f12274c = j;
    }

    @Override // w.k
    public void i(String str) {
        ((l) this.f12271a).f12273b = str;
    }
}
