package cd;

import nc.a1;
import nc.o;
import nc.s;
import nc.t;
import nc.w0;

/* loaded from: classes3.dex */
public class g extends nc.m {

    /* renamed from: a, reason: collision with root package name */
    private nc.k f5995a;

    /* renamed from: b, reason: collision with root package name */
    private nc.n f5996b;

    /* renamed from: c, reason: collision with root package name */
    private nc.k f5997c;

    /* renamed from: d, reason: collision with root package name */
    private byte[][] f5998d;

    /* renamed from: e, reason: collision with root package name */
    private byte[][] f5999e;

    /* renamed from: f, reason: collision with root package name */
    private byte[] f6000f;

    public g(int i10, short[][] sArr, short[][] sArr2, short[] sArr3) {
        this.f5995a = new nc.k(0L);
        this.f5997c = new nc.k(i10);
        this.f5998d = id.a.c(sArr);
        this.f5999e = id.a.c(sArr2);
        this.f6000f = id.a.a(sArr3);
    }

    public static g y(Object obj) {
        if (obj instanceof g) {
            return (g) obj;
        }
        if (obj != null) {
            return new g(t.C(obj));
        }
        return null;
    }

    @Override // nc.m, nc.d
    public s m() {
        nc.e eVar = new nc.e();
        nc.d dVar = this.f5995a;
        if (dVar == null) {
            dVar = this.f5996b;
        }
        eVar.a(dVar);
        eVar.a(this.f5997c);
        nc.e eVar2 = new nc.e();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            byte[][] bArr = this.f5998d;
            if (i11 >= bArr.length) {
                break;
            }
            eVar2.a(new w0(bArr[i11]));
            i11++;
        }
        eVar.a(new a1(eVar2));
        nc.e eVar3 = new nc.e();
        while (true) {
            byte[][] bArr2 = this.f5999e;
            if (i10 >= bArr2.length) {
                eVar.a(new a1(eVar3));
                nc.e eVar4 = new nc.e();
                eVar4.a(new w0(this.f6000f));
                eVar.a(new a1(eVar4));
                return new a1(eVar);
            }
            eVar3.a(new w0(bArr2[i10]));
            i10++;
        }
    }

    public short[][] u() {
        return id.a.d(this.f5998d);
    }

    public short[] v() {
        return id.a.b(this.f6000f);
    }

    public short[][] w() {
        return id.a.d(this.f5999e);
    }

    public int x() {
        return this.f5997c.J();
    }

    private g(t tVar) {
        if (tVar.D(0) instanceof nc.k) {
            this.f5995a = nc.k.C(tVar.D(0));
        } else {
            this.f5996b = nc.n.J(tVar.D(0));
        }
        this.f5997c = nc.k.C(tVar.D(1));
        t C = t.C(tVar.D(2));
        this.f5998d = new byte[C.size()][];
        for (int i10 = 0; i10 < C.size(); i10++) {
            this.f5998d[i10] = o.C(C.D(i10)).E();
        }
        t tVar2 = (t) tVar.D(3);
        this.f5999e = new byte[tVar2.size()][];
        for (int i11 = 0; i11 < tVar2.size(); i11++) {
            this.f5999e[i11] = o.C(tVar2.D(i11)).E();
        }
        this.f6000f = o.C(((t) tVar.D(4)).D(0)).E();
    }
}
