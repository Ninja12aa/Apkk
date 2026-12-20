package h3;

import e3.b0;
import e3.o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import u3.g0;

/* loaded from: classes.dex */
public class d extends o {

    /* renamed from: b, reason: collision with root package name */
    private final String f28633b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f28634c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f28635d;

    /* renamed from: e, reason: collision with root package name */
    private final List f28636e;

    /* renamed from: f, reason: collision with root package name */
    private final int f28637f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f28638g;

    d(b0 b0Var, t3.b bVar) {
        super(b0Var);
        this.f28633b = bVar.l("@caption");
        this.f28635d = bVar.a("@optionForIndividualFields");
        this.f28634c = bVar.a("@alwaysVisible");
        this.f28636e = new ArrayList();
        t3.a e10 = bVar.e("attribute");
        for (int i10 = 0; i10 < e10.length(); i10++) {
            this.f28636e.add(new c(b0Var, e10.M(i10)));
        }
        this.f28637f = bVar.l("@filterOperator").equalsIgnoreCase("Begins with") ? 2 : 1;
        this.f28638g = !bVar.l("@breakBy").equalsIgnoreCase("Disabled");
    }

    public List b() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f28636e.iterator();
        while (it.hasNext()) {
            arrayList.add(((c) it.next()).getName());
        }
        return arrayList;
    }

    public List c() {
        return this.f28636e;
    }

    public String d() {
        return g0.f34463h.d(this.f28633b);
    }

    public int e() {
        return this.f28637f;
    }

    public boolean f() {
        return this.f28638g;
    }

    @Override // e3.o
    public String getName() {
        return "Search";
    }
}
