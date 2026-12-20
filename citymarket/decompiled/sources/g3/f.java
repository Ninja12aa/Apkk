package g3;

import g3.q;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes.dex */
public final class f implements q {

    /* renamed from: b, reason: collision with root package name */
    public static final a f28028b = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final List f28029a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }
    }

    public f(t3.b bVar) {
        aa.k.f(bVar, "node");
        this.f28029a = new ArrayList();
        for (t3.b bVar2 : bVar.e("parameter")) {
            List list = this.f28029a;
            q b10 = s.b(bVar2);
            aa.k.e(b10, "parse(parameterNode)");
            list.add(b10);
        }
    }

    @Override // g3.q
    public void C(HashMap hashMap) {
        aa.k.f(hashMap, "nameTypes");
        Iterator it = this.f28029a.iterator();
        while (it.hasNext()) {
            ((q) it.next()).C(hashMap);
        }
    }

    @Override // g3.q
    public q.b J(c0 c0Var) {
        Iterator it = this.f28029a.iterator();
        r3.l lVar = null;
        while (it.hasNext()) {
            q.b J = ((q) it.next()).J(c0Var);
            aa.k.e(J, "parameter.eval(context)");
            if (lVar == null) {
                lVar = new r3.l(J.o());
            }
            lVar.add(J.l());
        }
        q.b u10 = q.b.u(lVar);
        aa.k.e(u10, "newCollection(collection)");
        return u10;
    }

    @Override // g3.q
    public boolean U0() {
        List list = this.f28029a;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((q) it.next()).U0()) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        String H;
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f28029a.iterator();
        while (it.hasNext()) {
            arrayList.add(((q) it.next()).toString());
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(PolyshapeWriter.KEY_ARG_START);
        H = o9.w.H(arrayList, null, null, null, 0, null, null, 63, null);
        sb2.append(H);
        sb2.append(PolyshapeWriter.KEY_ARG_END);
        return sb2.toString();
    }
}
