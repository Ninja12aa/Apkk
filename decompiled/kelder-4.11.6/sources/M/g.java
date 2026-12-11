package M;

import h0.C1439j;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class g implements v0.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2398a;

    /* renamed from: b, reason: collision with root package name */
    public Object f2399b;

    @Override // v0.a
    public final void accept(Object obj) {
        switch (this.f2398a) {
            case 0:
                kotlin.jvm.internal.l.d((v0.a) this.f2399b, "Listener is not set.");
                ((v0.a) this.f2399b).accept(obj);
                return;
            case 1:
                t0.e eVar = (t0.e) obj;
                if (eVar == null) {
                    eVar = new t0.e(-3);
                }
                ((n2.g) this.f2399b).n(eVar);
                return;
            default:
                t0.e eVar2 = (t0.e) obj;
                synchronized (t0.f.f11800c) {
                    try {
                        C1439j c1439j = t0.f.f11801d;
                        ArrayList arrayList = (ArrayList) c1439j.get((String) this.f2399b);
                        if (arrayList == null) {
                            return;
                        }
                        c1439j.remove((String) this.f2399b);
                        for (int i5 = 0; i5 < arrayList.size(); i5++) {
                            ((v0.a) arrayList.get(i5)).accept(eVar2);
                        }
                        return;
                    } finally {
                    }
                }
        }
    }

    public /* synthetic */ g(int i5, Object obj) {
        this.f2398a = i5;
        this.f2399b = obj;
    }
}
