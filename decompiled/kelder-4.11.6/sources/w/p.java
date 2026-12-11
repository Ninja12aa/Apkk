package w;

import android.hardware.camera2.params.OutputConfiguration;

/* loaded from: classes.dex */
public final class p extends o {
    @Override // w.o, w.m, w.k
    public final Object c() {
        Object obj = this.f12271a;
        v0.e.a(obj instanceof OutputConfiguration);
        return obj;
    }

    @Override // w.o, w.m, w.k
    public final void g(long j) {
        ((OutputConfiguration) c()).setDynamicRangeProfile(j);
    }

    @Override // w.k
    public final void h(int i5) {
        ((OutputConfiguration) c()).setMirrorMode(i5);
    }

    @Override // w.k
    public final void j(long j) {
        if (j == -1) {
            return;
        }
        ((OutputConfiguration) c()).setStreamUseCase(j);
    }
}
