package x1;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: x1.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1865l implements v0.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1873u f12537a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f12538b;

    public /* synthetic */ C1865l(C1873u c1873u, int i5) {
        this.f12537a = c1873u;
        this.f12538b = i5;
    }

    @Override // v0.a
    public final void accept(Object obj) {
        V.G g2;
        V.Y y6 = (V.Y) obj;
        if (y6 instanceof V.W) {
            Log.d("Y2.D0", "Capture Started");
            return;
        }
        if (y6 instanceof V.T) {
            V.T t3 = (V.T) y6;
            boolean z2 = t3.f3320c != 0;
            C1873u c1873u = this.f12537a;
            int i5 = this.f12538b;
            if (!z2) {
                Log.d("Y2.D0", "Video capture succeeded: " + t3.f3319b.f3341a);
                H4.c cVar = c1873u.f12583d0;
                kotlin.jvm.internal.l.c(cVar);
                ((D4.b) cVar.get(i5)).a(Boolean.TRUE);
                return;
            }
            F f6 = c1873u.f12578Y;
            if (f6 == null) {
                kotlin.jvm.internal.l.k("cameraState");
                throw null;
            }
            ArrayList arrayList = f6.f12421c0;
            if (arrayList != null && (g2 = (V.G) arrayList.get(i5)) != null) {
                g2.close();
            }
            ArrayList arrayList2 = f6.f12421c0;
            if (arrayList2 != null) {
                if (!arrayList2.isEmpty()) {
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        if (!((V.G) it.next()).f3279S.get()) {
                            break;
                        }
                    }
                }
                f6.f12421c0 = null;
            }
            Log.e("Y2.D0", "Video capture ends with error: " + t3.f3320c);
            H4.c cVar2 = c1873u.f12583d0;
            kotlin.jvm.internal.l.c(cVar2);
            ((D4.b) cVar2.get(i5)).a(Boolean.FALSE);
        }
    }
}
