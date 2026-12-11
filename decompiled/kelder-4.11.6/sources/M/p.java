package M;

import B.C0025m;
import B.C0026n;
import F.s;
import V.E;
import X2.AbstractC0294o;
import android.net.Uri;
import android.view.Surface;
import c0.C0736y;
import e5.r;
import java.util.Map;
import n1.C1638j;

/* loaded from: classes.dex */
public final /* synthetic */ class p implements v0.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2454a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2455b;

    public /* synthetic */ p(int i5, Object obj) {
        this.f2454a = i5;
        this.f2455b = obj;
    }

    @Override // v0.a
    public final void accept(Object obj) {
        switch (this.f2454a) {
            case 0:
                C0026n c0026n = (C0026n) obj;
                for (Map.Entry entry : ((Map) this.f2455b).entrySet()) {
                    int i5 = c0026n.f235b - ((O.b) entry.getKey()).f2776f;
                    if (((O.b) entry.getKey()).f2777g) {
                        i5 = -i5;
                    }
                    int h6 = s.h(i5);
                    n nVar = (n) entry.getValue();
                    nVar.getClass();
                    AbstractC0294o.c(new k(nVar, h6, -1));
                }
                break;
            case 1:
                ((E) this.f2455b).f3228H = (Uri) obj;
                break;
            case 2:
                C0025m c0025m = (C0025m) obj;
                h hVar = (h) this.f2455b;
                B5.a.b("VideoEncoderSession", "Surface can be closed: " + c0025m.f231b.hashCode());
                Surface surface = hVar.f2401b;
                Surface surface2 = c0025m.f231b;
                if (surface2 == surface) {
                    hVar.f2401b = null;
                    ((androidx.concurrent.futures.k) hVar.f2412n).b((C0736y) hVar.f2406g);
                    hVar.a();
                    break;
                } else {
                    surface2.release();
                    break;
                }
            case 3:
                ((e5.q) ((r) this.f2455b)).g((C1638j) obj);
                break;
            default:
                ((Surface) this.f2455b).release();
                break;
        }
    }
}
