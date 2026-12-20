package yb;

import hc.o;
import ob.n;

/* loaded from: classes3.dex */
public class b {

    /* renamed from: b, reason: collision with root package name */
    private int f36644b;

    /* renamed from: c, reason: collision with root package name */
    private n f36645c;

    /* renamed from: a, reason: collision with root package name */
    private int f36643a = 0;

    /* renamed from: d, reason: collision with root package name */
    private o f36646d = null;

    public qb.d a(int i10, qb.d dVar, qb.d dVar2) {
        e();
        return new d(i10, dVar, dVar2);
    }

    public qb.d b(int i10, Object obj, int i11, int i12) {
        e();
        return new e(i10, obj, i11, i12);
    }

    public qb.d c(int i10, Object obj, int i11, int i12, int i13, int i14) {
        e();
        return new f(i10, obj, i11, i12, i13, i14);
    }

    public qb.d d(int i10, qb.d dVar) {
        e();
        return new g(i10, dVar);
    }

    public void e() {
        if (this.f36646d != null) {
            int i10 = this.f36643a;
            this.f36643a = i10 + 1;
            int i11 = this.f36644b;
            if (i10 > i11) {
                this.f36645c.j("http://www.w3.org/TR/xml-schema-1", "maxOccurLimit", new Object[]{new Integer(i11)}, (short) 2);
                this.f36643a = 0;
            }
        }
    }

    public void f() {
        o oVar = this.f36646d;
        if (oVar != null) {
            this.f36644b = oVar.b();
        }
    }

    public void g(kc.b bVar) {
        this.f36645c = (n) bVar.a("http://apache.org/xml/properties/internal/error-reporter");
        try {
            this.f36646d = (o) bVar.a("http://apache.org/xml/properties/security-manager");
            f();
        } catch (kc.c unused) {
            this.f36646d = null;
        }
    }

    public void h() {
        this.f36643a = 0;
    }
}
