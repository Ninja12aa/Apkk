package u;

import X2.AbstractC0329u;
import android.hardware.camera2.TotalCaptureResult;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class K implements N {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ M f11884a;

    public K(M m6) {
        this.f11884a = m6;
    }

    @Override // u.N
    public final boolean a() {
        Iterator it = this.f11884a.f11895h.iterator();
        while (it.hasNext()) {
            if (((N) it.next()).a()) {
                return true;
            }
        }
        return false;
    }

    @Override // u.N
    public final ListenableFuture b(TotalCaptureResult totalCaptureResult) {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f11884a.f11895h.iterator();
        while (it.hasNext()) {
            arrayList.add(((N) it.next()).b(totalCaptureResult));
        }
        H.p b2 = H.l.b(arrayList);
        B.Z z2 = new B.Z(4);
        return H.l.j(b2, new J3.c(18, z2), AbstractC0329u.a());
    }

    @Override // u.N
    public final void c() {
        Iterator it = this.f11884a.f11895h.iterator();
        while (it.hasNext()) {
            ((N) it.next()).c();
        }
    }
}
