package w;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
import m0.AbstractC1394c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class l extends j {
    @Override // w.j
    public final void a(Surface surface) {
        ((OutputConfiguration) c()).addSurface(surface);
    }

    @Override // w.j
    public final void b() {
        ((OutputConfiguration) c()).enableSurfaceSharing();
    }

    @Override // w.j
    public Object c() {
        Object obj = this.f13863a;
        AbstractC1394c.b(obj instanceof k);
        return ((k) obj).f13864a;
    }

    @Override // w.j
    public String d() {
        return ((k) this.f13863a).f13865b;
    }

    @Override // w.j
    public final boolean f() {
        throw new AssertionError("isSurfaceSharingEnabled() should not be called on API >= 26");
    }

    @Override // w.j
    public void g(long j) {
        ((k) this.f13863a).f13866c = j;
    }

    @Override // w.j
    public void i(String str) {
        ((k) this.f13863a).f13865b = str;
    }
}
