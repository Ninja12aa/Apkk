package C6;

import android.util.SparseArray;
import io.flutter.plugin.platform.o;
import io.flutter.plugin.platform.p;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class g implements P6.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1188a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1189b;

    public /* synthetic */ g(Object obj, int i9) {
        this.f1188a = i9;
        this.f1189b = obj;
    }

    @Override // P6.a
    public final void a() {
        int i9 = this.f1188a;
    }

    @Override // P6.a
    public final void b() {
        switch (this.f1188a) {
            case 0:
                ((h) this.f1189b).f1191b.y();
                break;
            default:
                P6.b bVar = (P6.b) this.f1189b;
                Iterator it = bVar.f5337u.iterator();
                while (it.hasNext()) {
                    ((P6.a) it.next()).b();
                }
                while (true) {
                    p pVar = bVar.f5334r;
                    SparseArray sparseArray = pVar.f12841y;
                    if (sparseArray.size() <= 0) {
                        while (true) {
                            o oVar = bVar.f5335s;
                            SparseArray sparseArray2 = oVar.f12814v;
                            if (sparseArray2.size() <= 0) {
                                bVar.f5328j.f4980d = null;
                                break;
                            } else {
                                oVar.f12805C.q(sparseArray2.keyAt(0));
                            }
                        }
                    } else {
                        pVar.f12829J.q(sparseArray.keyAt(0));
                    }
                }
        }
    }

    private final void c() {
    }

    private final void d() {
    }
}
