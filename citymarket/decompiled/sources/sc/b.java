package sc;

import java.util.Enumeration;
import nc.a1;
import nc.d;
import nc.e;
import nc.f1;
import nc.k;
import nc.m;
import nc.n0;
import nc.o;
import nc.s;
import nc.t;
import nc.v;
import nc.w0;
import nc.y;

/* loaded from: classes3.dex */
public class b extends m {

    /* renamed from: a, reason: collision with root package name */
    private k f34088a;

    /* renamed from: b, reason: collision with root package name */
    private tc.a f34089b;

    /* renamed from: c, reason: collision with root package name */
    private o f34090c;

    /* renamed from: d, reason: collision with root package name */
    private v f34091d;

    /* renamed from: e, reason: collision with root package name */
    private nc.b f34092e;

    private b(t tVar) {
        Enumeration E = tVar.E();
        k C = k.C(E.nextElement());
        this.f34088a = C;
        int y10 = y(C);
        this.f34089b = tc.a.v(E.nextElement());
        this.f34090c = o.C(E.nextElement());
        int i10 = -1;
        while (E.hasMoreElements()) {
            y yVar = (y) E.nextElement();
            int E2 = yVar.E();
            if (E2 <= i10) {
                throw new IllegalArgumentException("invalid optional field in private key info");
            }
            if (E2 == 0) {
                this.f34091d = v.E(yVar, false);
            } else {
                if (E2 != 1) {
                    throw new IllegalArgumentException("unknown optional field in private key info");
                }
                if (y10 < 1) {
                    throw new IllegalArgumentException("'publicKey' requires version v2(1) or later");
                }
                this.f34092e = n0.L(yVar, false);
            }
            i10 = E2;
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

    private static int y(k kVar) {
        int J = kVar.J();
        if (J < 0 || J > 1) {
            throw new IllegalArgumentException("invalid version for private key info");
        }
        return J;
    }

    @Override // nc.m, nc.d
    public s m() {
        e eVar = new e(5);
        eVar.a(this.f34088a);
        eVar.a(this.f34089b);
        eVar.a(this.f34090c);
        v vVar = this.f34091d;
        if (vVar != null) {
            eVar.a(new f1(false, 0, vVar));
        }
        nc.b bVar = this.f34092e;
        if (bVar != null) {
            eVar.a(new f1(false, 1, bVar));
        }
        return new a1(eVar);
    }

    public v u() {
        return this.f34091d;
    }

    public tc.a w() {
        return this.f34089b;
    }

    public nc.b x() {
        return this.f34092e;
    }

    public d z() {
        return s.y(this.f34090c.E());
    }

    public b(tc.a aVar, d dVar) {
        this(aVar, dVar, null, null);
    }

    public b(tc.a aVar, d dVar, v vVar) {
        this(aVar, dVar, vVar, null);
    }

    public b(tc.a aVar, d dVar, v vVar, byte[] bArr) {
        this.f34088a = new k(bArr != null ? xd.b.f36210b : xd.b.f36209a);
        this.f34089b = aVar;
        this.f34090c = new w0(dVar);
        this.f34091d = vVar;
        this.f34092e = bArr == null ? null : new n0(bArr);
    }
}
