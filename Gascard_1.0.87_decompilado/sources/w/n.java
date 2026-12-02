package w;

import android.hardware.camera2.params.OutputConfiguration;
import m0.AbstractC1394c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class n extends l {
    @Override // w.l, w.j
    public Object c() {
        Object obj = this.f13863a;
        AbstractC1394c.b(obj instanceof m);
        return ((m) obj).f13867a;
    }

    @Override // w.l, w.j
    public final String d() {
        return null;
    }

    @Override // w.l, w.j
    public void g(long j) {
        ((m) this.f13863a).f13868b = j;
    }

    @Override // w.l, w.j
    public final void i(String str) {
        ((OutputConfiguration) c()).setPhysicalCameraId(str);
    }
}
