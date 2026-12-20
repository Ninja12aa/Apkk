package e3;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class x0 implements f0 {

    /* renamed from: a, reason: collision with root package name */
    private String f27235a;

    /* renamed from: c, reason: collision with root package name */
    private t0 f27237c;

    /* renamed from: b, reason: collision with root package name */
    private String f27236b = "";

    /* renamed from: d, reason: collision with root package name */
    private final List f27238d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    private final i0 f27239e = new i0();

    public t0 a() {
        if (this.f27237c == null && this.f27236b != null) {
            this.f27237c = u3.g0.f34456a.getDefinition().f(this.f27236b);
        }
        return this.f27237c;
    }

    public String b() {
        return this.f27236b;
    }

    public Iterable c() {
        ArrayList arrayList = new ArrayList();
        for (v0 v0Var : this.f27238d) {
            if (v0Var.b() != null) {
                arrayList.add(v0Var.b());
            }
            if (v0Var.a() != null) {
                arrayList.add(v0Var.a());
                arrayList.addAll(v0Var.a().T0());
            }
        }
        return arrayList;
    }

    public i0 d() {
        return this.f27239e;
    }

    public v0 e(int i10) {
        return (v0) this.f27238d.get(i10);
    }

    public v0 f(String str) {
        if (!u3.g0.f34473r.i(str)) {
            return e(0);
        }
        for (int i10 = 0; i10 < this.f27238d.size(); i10++) {
            v0 e10 = e(i10);
            if (e10.getName().equalsIgnoreCase(str)) {
                return e10;
            }
        }
        return null;
    }

    public List g() {
        return this.f27238d;
    }

    @Override // e3.f0, e3.d0
    public String getName() {
        return this.f27235a;
    }

    public void h(String str) {
        this.f27236b = str;
    }

    @Override // e3.f0
    public void setName(String str) {
        this.f27235a = str;
    }
}
