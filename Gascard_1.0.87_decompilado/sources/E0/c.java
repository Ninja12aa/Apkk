package E0;

import F3.f;
import Y.l;
import androidx.lifecycle.V;
import q2.C1560d;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class c extends V {

    /* renamed from: f, reason: collision with root package name */
    public static final f f784f = new f(2);

    /* renamed from: d, reason: collision with root package name */
    public final l f785d = new l();

    /* renamed from: e, reason: collision with root package name */
    public boolean f786e = false;

    @Override // androidx.lifecycle.V
    public final void b() {
        l lVar = this.f785d;
        int i6 = lVar.f5262M;
        for (int i7 = 0; i7 < i6; i7++) {
            a aVar = (a) lVar.f5261L[i7];
            C1560d c1560d = aVar.f779l;
            c1560d.a();
            c1560d.f12421c = true;
            b bVar = aVar.f781n;
            if (bVar != null) {
                aVar.j(bVar);
            }
            a aVar2 = c1560d.f12419a;
            if (aVar2 != null) {
                if (aVar2 == aVar) {
                    c1560d.f12419a = null;
                    if (bVar != null) {
                        boolean z3 = bVar.f783b;
                    }
                    c1560d.f12422d = true;
                    c1560d.f12420b = false;
                    c1560d.f12421c = false;
                    c1560d.f12423e = false;
                } else {
                    throw new IllegalArgumentException("Attempting to unregister the wrong listener");
                }
            } else {
                throw new IllegalStateException("No listener register");
            }
        }
        int i8 = lVar.f5262M;
        Object[] objArr = lVar.f5261L;
        for (int i9 = 0; i9 < i8; i9++) {
            objArr[i9] = null;
        }
        lVar.f5262M = 0;
    }
}
