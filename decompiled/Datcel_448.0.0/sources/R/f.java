package R;

import A0.l;
import java.util.ArrayList;
import x.C1432j;

/* loaded from: classes.dex */
public final class f implements T.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5644a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5645b;

    public /* synthetic */ f(Object obj, int i9) {
        this.f5644a = i9;
        this.f5645b = obj;
    }

    @Override // T.a
    public final void accept(Object obj) {
        switch (this.f5644a) {
            case 0:
                g gVar = (g) obj;
                if (gVar == null) {
                    gVar = new g(-3);
                }
                ((l) this.f5645b).W(gVar);
                return;
            default:
                g gVar2 = (g) obj;
                synchronized (h.f5650c) {
                    try {
                        C1432j c1432j = h.f5651d;
                        ArrayList arrayList = (ArrayList) c1432j.get((String) this.f5645b);
                        if (arrayList == null) {
                            return;
                        }
                        c1432j.remove((String) this.f5645b);
                        for (int i9 = 0; i9 < arrayList.size(); i9++) {
                            ((T.a) arrayList.get(i9)).accept(gVar2);
                        }
                        return;
                    } finally {
                    }
                }
        }
    }
}
