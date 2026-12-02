package u;

import H.C0079i;
import H.C0085l;
import H.G0;
import H.T0;
import H.W0;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1755o implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f13333H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ Object f13334L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ Object f13335M;

    /* renamed from: Q, reason: collision with root package name */
    public final /* synthetic */ Object f13336Q;

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ Object f13337X;

    /* renamed from: Y, reason: collision with root package name */
    public final /* synthetic */ Object f13338Y;

    /* renamed from: Z, reason: collision with root package name */
    public final /* synthetic */ Object f13339Z;

    public /* synthetic */ RunnableC1755o(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, int i6) {
        this.f13333H = i6;
        this.f13334L = obj;
        this.f13335M = obj2;
        this.f13336Q = obj3;
        this.f13337X = obj4;
        this.f13338Y = obj5;
        this.f13339Z = obj6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13333H) {
            case 0:
                C1737A c1737a = (C1737A) this.f13334L;
                String str = (String) this.f13335M;
                G0 g02 = (G0) this.f13336Q;
                W0 w02 = (W0) this.f13337X;
                C0085l c0085l = (C0085l) this.f13338Y;
                List list = (List) this.f13339Z;
                c1737a.getClass();
                c1737a.u("Use case " + str + " UPDATED", null);
                c1737a.f13089H.R(str, g02, w02, c0085l, list);
                c1737a.K();
                return;
            case 1:
                C1737A c1737a2 = (C1737A) this.f13334L;
                String str2 = (String) this.f13335M;
                G0 g03 = (G0) this.f13336Q;
                W0 w03 = (W0) this.f13337X;
                C0085l c0085l2 = (C0085l) this.f13338Y;
                List list2 = (List) this.f13339Z;
                c1737a2.u("Use case " + str2 + " ACTIVE", null);
                LinkedHashMap linkedHashMap = (LinkedHashMap) c1737a2.f13089H.f9934M;
                T0 t0 = (T0) linkedHashMap.get(str2);
                if (t0 == null) {
                    t0 = new T0(g03, w03, c0085l2, list2);
                    linkedHashMap.put(str2, t0);
                }
                t0.f1233f = true;
                c1737a2.f13089H.R(str2, g03, w03, c0085l2, list2);
                c1737a2.K();
                return;
            case 2:
                C1737A c1737a3 = (C1737A) this.f13334L;
                String str3 = (String) this.f13335M;
                G0 g04 = (G0) this.f13336Q;
                W0 w04 = (W0) this.f13337X;
                C0085l c0085l3 = (C0085l) this.f13338Y;
                List list3 = (List) this.f13339Z;
                c1737a3.u("Use case " + str3 + " RESET", null);
                c1737a3.f13089H.R(str3, g04, w04, c0085l3, list3);
                c1737a3.q();
                c1737a3.D();
                c1737a3.K();
                if (c1737a3.f13093X == EnumC1763x.OPENED) {
                    c1737a3.C();
                    return;
                }
                return;
            default:
                ((C0079i) this.f13334L).d((H.E) this.f13335M, (H.E) this.f13336Q, (P.l) this.f13337X, (P.l) this.f13338Y, (Map.Entry) this.f13339Z);
                return;
        }
    }
}
