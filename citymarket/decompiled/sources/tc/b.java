package tc;

import java.util.Enumeration;
import nc.a1;
import nc.d;
import nc.e;
import nc.m;
import nc.n0;
import nc.s;
import nc.t;

/* loaded from: classes3.dex */
public class b extends m {

    /* renamed from: a, reason: collision with root package name */
    private a f34277a;

    /* renamed from: b, reason: collision with root package name */
    private n0 f34278b;

    public b(t tVar) {
        if (tVar.size() == 2) {
            Enumeration E = tVar.E();
            this.f34277a = a.v(E.nextElement());
            this.f34278b = n0.K(E.nextElement());
        } else {
            throw new IllegalArgumentException("Bad sequence size: " + tVar.size());
        }
    }

    public static b v(Object obj) {
        if (obj instanceof b) {
            return (b) obj;
        }
        if (obj != null) {
            return new b(t.C(obj));
        }
        return null;
    }

    @Override // nc.m, nc.d
    public s m() {
        e eVar = new e(2);
        eVar.a(this.f34277a);
        eVar.a(this.f34278b);
        return new a1(eVar);
    }

    public a u() {
        return this.f34277a;
    }

    public n0 w() {
        return this.f34278b;
    }

    public s x() {
        return s.y(this.f34278b.H());
    }

    public b(a aVar, d dVar) {
        this.f34278b = new n0(dVar);
        this.f34277a = aVar;
    }

    public b(a aVar, byte[] bArr) {
        this.f34278b = new n0(bArr);
        this.f34277a = aVar;
    }
}
