package I;

import B.A;
import B.M0;
import O2.A5;
import R4.n;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import s0.D;
import s0.J;
import s0.M;
import s5.C1682j;
import s5.C1686n;
import t5.AbstractC1724c;
import t5.AbstractC1731j;
import u0.j;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class g implements Function1 {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f1441H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ Object f1442L;

    public /* synthetic */ g(int i6, Object obj) {
        this.f1441H = i6;
        this.f1442L = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f1441H) {
            case 0:
                h hVar = (h) this.f1442L;
                hVar.f1445n.getClass();
                hVar.l(obj);
                return C1686n.f12852a;
            case 1:
                n nVar = (n) this.f1442L;
                Integer num = (Integer) obj;
                G5.i.c(num);
                nVar.invoke(num);
                return C1686n.f12852a;
            case 2:
                ((n) this.f1442L).invoke(Double.valueOf(((M0) obj).c()));
                return C1686n.f12852a;
            case 3:
                n nVar2 = (n) this.f1442L;
                List<s4.g> list = (List) obj;
                G5.i.c(list);
                ArrayList arrayList = new ArrayList(AbstractC1731j.f(list));
                for (s4.g gVar : list) {
                    G5.i.c(gVar);
                    arrayList.add(A5.b(gVar));
                }
                nVar2.invoke(arrayList);
                return C1686n.f12852a;
            case 4:
                return ((A) this.f1442L).f73m;
            case 5:
                ((X5.c) this.f1442L).e(null);
                return C1686n.f12852a;
            case j.STRING_SET_FIELD_NUMBER /* 6 */:
                D d6 = (D) this.f1442L;
                C1682j c1682j = d6.f12609b0;
                Throwable th = (Throwable) obj;
                if (th != null) {
                    d6.f12607Z.Q(new M(th));
                }
                if (c1682j.a()) {
                    ((J) c1682j.getValue()).close();
                }
                return C1686n.f12852a;
            default:
                if (obj == ((AbstractC1724c) this.f1442L)) {
                    return "(this Collection)";
                }
                return String.valueOf(obj);
        }
    }

    public /* synthetic */ g(X5.c cVar, X5.b bVar) {
        this.f1441H = 5;
        this.f1442L = cVar;
    }
}
