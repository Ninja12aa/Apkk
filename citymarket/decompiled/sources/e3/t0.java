package e3;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class t0 implements f0, d0 {

    /* renamed from: e, reason: collision with root package name */
    public static final t0 f27211e = new t0("");

    /* renamed from: a, reason: collision with root package name */
    private String f27212a;

    /* renamed from: b, reason: collision with root package name */
    private f3.b f27213b = f3.b.Inherit;

    /* renamed from: c, reason: collision with root package name */
    public j0 f27214c = new j0(null);

    /* renamed from: d, reason: collision with root package name */
    public List f27215d = new ArrayList();

    public t0(String str) {
        this.f27212a = str;
    }

    private j0 i(String str) {
        return this.f27214c.p1(str);
    }

    public h a(String str) {
        return this.f27214c.k1(str);
    }

    public h b(String str) {
        for (h hVar : this.f27214c.f27142s) {
            if (hVar.S0().equalsIgnoreCase(str)) {
                return hVar;
            }
        }
        return null;
    }

    public h d() {
        return this.f27214c.n1();
    }

    public List e() {
        return this.f27214c.l1();
    }

    @Override // e3.f0, e3.d0
    public String getName() {
        return this.f27212a;
    }

    public j0 h(String str) {
        return this.f27214c.getName().equalsIgnoreCase(str) ? this.f27214c : i(str);
    }

    @Override // e3.d0
    public f3.b h0() {
        return this.f27213b;
    }

    public void k(t0 t0Var) {
        this.f27214c.s1(t0Var.f27214c);
        this.f27215d = t0Var.f27215d;
    }

    public void l(f3.b bVar) {
        this.f27213b = bVar;
    }

    @Override // e3.f0
    public void setName(String str) {
        this.f27212a = str;
    }
}
