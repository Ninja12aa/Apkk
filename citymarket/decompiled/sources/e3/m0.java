package e3;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class m0 extends o {

    /* renamed from: b, reason: collision with root package name */
    private String f27169b;

    /* renamed from: c, reason: collision with root package name */
    private final List f27170c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f27171d;

    /* renamed from: e, reason: collision with root package name */
    private String f27172e;

    /* renamed from: f, reason: collision with root package name */
    private String f27173f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f27174g;

    public m0(b0 b0Var, t3.b bVar) {
        super(b0Var);
        this.f27171d = false;
        this.f27172e = null;
        this.f27173f = null;
        this.f27174g = false;
        this.f27170c = new ArrayList();
        b(bVar);
    }

    private void b(t3.b bVar) {
        this.f27169b = bVar.l("@name");
        this.f27171d = bVar.a("@GroupBy");
        this.f27172e = l3.i.g(bVar.i("@groupByUpTo", ""));
        this.f27173f = l3.i.g(bVar.i("@descriptionAttribute", ""));
        this.f27174g = bVar.a("@EnableAlphaIndexer");
        Iterator it = bVar.e("attribute").iterator();
        while (it.hasNext()) {
            this.f27170c.add(new l0(this, (t3.b) it.next()));
        }
    }

    public List c() {
        return this.f27170c;
    }

    List d() {
        ArrayList arrayList = new ArrayList();
        for (l0 l0Var : this.f27170c) {
            arrayList.add(l0Var.b());
            if (u3.g0.f34473r.i(this.f27172e) && this.f27172e.equalsIgnoreCase(l0Var.getName())) {
                break;
            }
        }
        return arrayList;
    }

    List e() {
        h l10 = a().l(this.f27173f);
        if (l10 == null) {
            return d();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(l10);
        return arrayList;
    }

    public boolean f() {
        return this.f27174g;
    }

    public int g() {
        return a().k().indexOf(this);
    }

    @Override // e3.o
    public String getName() {
        return u3.g0.f34463h.d(this.f27169b);
    }

    boolean h() {
        return this.f27171d;
    }
}
