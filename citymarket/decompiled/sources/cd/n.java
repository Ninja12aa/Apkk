package cd;

import java.math.BigInteger;
import nc.a1;
import nc.o;
import nc.s;
import nc.t;
import nc.w0;

/* loaded from: classes3.dex */
public class n extends nc.m {

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f6028a;

    /* renamed from: b, reason: collision with root package name */
    private final byte[] f6029b;

    private n(t tVar) {
        if (!nc.k.C(tVar.D(0)).H(BigInteger.valueOf(0L))) {
            throw new IllegalArgumentException("unknown version of sequence");
        }
        this.f6028a = xd.a.d(o.C(tVar.D(1)).E());
        this.f6029b = xd.a.d(o.C(tVar.D(2)).E());
    }

    public static n u(Object obj) {
        if (obj instanceof n) {
            return (n) obj;
        }
        if (obj != null) {
            return new n(t.C(obj));
        }
        return null;
    }

    @Override // nc.m, nc.d
    public s m() {
        nc.e eVar = new nc.e();
        eVar.a(new nc.k(0L));
        eVar.a(new w0(this.f6028a));
        eVar.a(new w0(this.f6029b));
        return new a1(eVar);
    }

    public byte[] v() {
        return xd.a.d(this.f6028a);
    }

    public byte[] w() {
        return xd.a.d(this.f6029b);
    }

    public n(byte[] bArr, byte[] bArr2) {
        this.f6028a = xd.a.d(bArr);
        this.f6029b = xd.a.d(bArr2);
    }
}
