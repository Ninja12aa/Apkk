package n3;

import e3.c0;
import e3.h0;
import e3.k0;
import java.util.ArrayList;
import java.util.List;
import l3.i;
import l3.m;
import u3.g0;
import x3.v;

/* loaded from: classes.dex */
abstract class a extends d {

    /* renamed from: b, reason: collision with root package name */
    private final String f31526b;

    /* renamed from: c, reason: collision with root package name */
    private final String f31527c;

    /* renamed from: d, reason: collision with root package name */
    private final ArrayList f31528d;

    /* renamed from: e, reason: collision with root package name */
    private final String f31529e;

    /* renamed from: f, reason: collision with root package name */
    private final String f31530f;

    /* renamed from: g, reason: collision with root package name */
    private final List f31531g;

    /* renamed from: h, reason: collision with root package name */
    private final List f31532h;

    a(c0 c0Var, t3.b bVar) {
        super(c0Var);
        String str;
        this.f31526b = i.g(bVar.l("@call"));
        this.f31527c = bVar.l("@instanceComponent");
        this.f31529e = bVar.l("@control");
        ArrayList arrayList = new ArrayList();
        this.f31528d = arrayList;
        m.r(c0Var, arrayList, bVar);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        t3.b c10 = bVar.c("afterService");
        if (c10 != null) {
            str = c10.l("@service");
            t3.b c11 = c10.c("inputs");
            if (c11 != null) {
                m.q(c0Var, arrayList2, c11);
            }
            t3.b c12 = c10.c("outputs");
            if (c12 != null) {
                m.q(c0Var, arrayList3, c12);
            }
        } else {
            str = null;
        }
        this.f31530f = str;
        this.f31531g = e3.b.e(arrayList2);
        this.f31532h = e3.b.e(arrayList3);
    }

    public String b() {
        return this.f31529e;
    }

    public List c() {
        return this.f31528d;
    }

    public e3.a d() {
        e3.a aVar = new e3.a(a());
        aVar.d1((short) 4);
        aVar.c1(this.f31526b);
        aVar.b("@instanceComponent", this.f31527c);
        aVar.c().addAll(this.f31528d);
        if (v.d(this.f31530f)) {
            e3.a aVar2 = new e3.a(a());
            aVar2.b("@DependencyService", this.f31530f);
            aVar2.b("@DependencyServiceInput", this.f31531g);
            aVar2.b("@DependencyServiceOutput", this.f31532h);
            aVar.Z0().add(aVar2);
        }
        return aVar;
    }

    public boolean e(e3.b bVar) {
        int indexOf = this.f31528d.indexOf(bVar);
        if (indexOf != -1) {
            String str = this.f31526b;
            if (v.d(this.f31527c)) {
                str = String.format("%s.%s", this.f31526b, this.f31527c);
            }
            h0 x10 = g0.f34456a.getDefinition().x(str);
            if (x10 != null && indexOf < x10.c().size()) {
                return ((k0) x10.c().get(indexOf)).l1();
            }
        }
        return false;
    }

    public String toString() {
        return String.format("prompt(%s, %s) on %s", this.f31526b, this.f31528d, this.f31529e);
    }
}
