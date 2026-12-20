package e7;

import aa.k;
import com.onesignal.a3;
import com.onesignal.e2;
import com.onesignal.i4;
import com.onesignal.j3;
import com.onesignal.w3;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import o9.p;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap f27351a;

    /* renamed from: b, reason: collision with root package name */
    private final c f27352b;

    public f(a3 a3Var, e2 e2Var, j3 j3Var) {
        k.f(a3Var, "preferences");
        k.f(e2Var, "logger");
        k.f(j3Var, "timeProvider");
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.f27351a = concurrentHashMap;
        c cVar = new c(a3Var);
        this.f27352b = cVar;
        d7.a aVar = d7.a.f26192c;
        concurrentHashMap.put(aVar.a(), new b(cVar, e2Var, j3Var));
        concurrentHashMap.put(aVar.b(), new d(cVar, e2Var, j3Var));
    }

    public final void a(JSONObject jSONObject, List list) {
        k.f(jSONObject, "jsonObject");
        k.f(list, "influences");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            f7.a aVar = (f7.a) it.next();
            if (e.f27350a[aVar.c().ordinal()] == 1) {
                g().a(jSONObject, aVar);
            }
        }
    }

    public final a b(w3.s sVar) {
        k.f(sVar, "entryAction");
        if (sVar.c()) {
            return g();
        }
        return null;
    }

    public final List c() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(g());
        arrayList.add(e());
        return arrayList;
    }

    public final List d(w3.s sVar) {
        k.f(sVar, "entryAction");
        ArrayList arrayList = new ArrayList();
        if (sVar.a()) {
            return arrayList;
        }
        a g10 = sVar.b() ? g() : null;
        if (g10 != null) {
            arrayList.add(g10);
        }
        arrayList.add(e());
        return arrayList;
    }

    public final a e() {
        Object obj = this.f27351a.get(d7.a.f26192c.a());
        k.c(obj);
        return (a) obj;
    }

    public final List f() {
        Collection values = this.f27351a.values();
        k.e(values, "trackers.values");
        Collection collection = values;
        ArrayList arrayList = new ArrayList(p.p(collection, 10));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(((a) it.next()).e());
        }
        return arrayList;
    }

    public final a g() {
        Object obj = this.f27351a.get(d7.a.f26192c.b());
        k.c(obj);
        return (a) obj;
    }

    public final List h() {
        Collection values = this.f27351a.values();
        k.e(values, "trackers.values");
        ArrayList arrayList = new ArrayList();
        for (Object obj : values) {
            if (!k.a(((a) obj).h(), d7.a.f26192c.a())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(p.p(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((a) it.next()).e());
        }
        return arrayList2;
    }

    public final void i() {
        Collection values = this.f27351a.values();
        k.e(values, "trackers.values");
        Iterator it = values.iterator();
        while (it.hasNext()) {
            ((a) it.next()).p();
        }
    }

    public final void j(i4.e eVar) {
        k.f(eVar, "influenceParams");
        this.f27352b.q(eVar);
    }
}
