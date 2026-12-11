package w;

import android.hardware.camera2.params.OutputConfiguration;

/* loaded from: classes.dex */
public class o extends m {
    @Override // w.m, w.k
    public Object c() {
        Object obj = this.f12271a;
        v0.e.a(obj instanceof n);
        return ((n) obj).f12275a;
    }

    @Override // w.m, w.k
    public final String d() {
        return null;
    }

    @Override // w.m, w.k
    public void g(long j) {
        ((n) this.f12271a).f12276b = j;
    }

    @Override // w.m, w.k
    public final void i(String str) {
        ((OutputConfiguration) c()).setPhysicalCameraId(str);
    }
}
