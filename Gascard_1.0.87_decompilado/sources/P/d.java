package P;

import io.sentry.util.q;
import java.util.ArrayList;
import m0.InterfaceC1392a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d implements InterfaceC1392a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3337a;

    /* renamed from: b, reason: collision with root package name */
    public Object f3338b;

    @Override // m0.InterfaceC1392a
    public final void accept(Object obj) {
        switch (this.f3337a) {
            case 0:
                G5.i.d("Listener is not set.", (InterfaceC1392a) this.f3338b);
                ((InterfaceC1392a) this.f3338b).accept(obj);
                return;
            case 1:
                k0.e eVar = (k0.e) obj;
                if (eVar == null) {
                    eVar = new k0.e(-3);
                }
                ((q) this.f3338b).v(eVar);
                return;
            default:
                k0.e eVar2 = (k0.e) obj;
                synchronized (k0.f.f11406c) {
                    try {
                        Y.k kVar = k0.f.f11407d;
                        ArrayList arrayList = (ArrayList) kVar.get((String) this.f3338b);
                        if (arrayList != null) {
                            kVar.remove((String) this.f3338b);
                            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                ((InterfaceC1392a) arrayList.get(i6)).accept(eVar2);
                            }
                            return;
                        }
                        return;
                    } finally {
                    }
                }
        }
    }

    public /* synthetic */ d(int i6, Object obj) {
        this.f3337a = i6;
        this.f3338b = obj;
    }
}
