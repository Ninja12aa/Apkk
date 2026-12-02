package w;

import android.hardware.camera2.params.OutputConfiguration;
import m0.AbstractC1394c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class o extends n {
    @Override // w.n, w.l, w.j
    public final Object c() {
        Object obj = this.f13863a;
        AbstractC1394c.b(obj instanceof OutputConfiguration);
        return obj;
    }

    @Override // w.n, w.l, w.j
    public final void g(long j) {
        ((OutputConfiguration) c()).setDynamicRangeProfile(j);
    }

    @Override // w.j
    public final void h(int i6) {
        ((OutputConfiguration) c()).setMirrorMode(i6);
    }

    @Override // w.j
    public final void j(long j) {
        if (j == -1) {
            return;
        }
        ((OutputConfiguration) c()).setStreamUseCase(j);
    }
}
