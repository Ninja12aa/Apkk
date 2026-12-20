package cd;

import nc.a1;
import nc.f1;
import nc.o;
import nc.s;
import nc.t;
import nc.w0;
import nc.y;

/* loaded from: classes3.dex */
public class k extends nc.m {

    /* renamed from: a, reason: collision with root package name */
    private final int f6010a;

    /* renamed from: b, reason: collision with root package name */
    private final long f6011b;

    /* renamed from: c, reason: collision with root package name */
    private final long f6012c;

    /* renamed from: d, reason: collision with root package name */
    private final byte[] f6013d;

    /* renamed from: e, reason: collision with root package name */
    private final byte[] f6014e;

    /* renamed from: f, reason: collision with root package name */
    private final byte[] f6015f;

    /* renamed from: g, reason: collision with root package name */
    private final byte[] f6016g;

    /* renamed from: h, reason: collision with root package name */
    private final byte[] f6017h;

    public k(long j10, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        this.f6010a = 0;
        this.f6011b = j10;
        this.f6013d = xd.a.d(bArr);
        this.f6014e = xd.a.d(bArr2);
        this.f6015f = xd.a.d(bArr3);
        this.f6016g = xd.a.d(bArr4);
        this.f6017h = xd.a.d(bArr5);
        this.f6012c = -1L;
    }

    public static k w(Object obj) {
        if (obj instanceof k) {
            return (k) obj;
        }
        if (obj != null) {
            return new k(t.C(obj));
        }
        return null;
    }

    public byte[] A() {
        return xd.a.d(this.f6014e);
    }

    public byte[] B() {
        return xd.a.d(this.f6013d);
    }

    public int C() {
        return this.f6010a;
    }

    @Override // nc.m, nc.d
    public s m() {
        nc.e eVar = new nc.e();
        eVar.a(this.f6012c >= 0 ? new nc.k(1L) : new nc.k(0L));
        nc.e eVar2 = new nc.e();
        eVar2.a(new nc.k(this.f6011b));
        eVar2.a(new w0(this.f6013d));
        eVar2.a(new w0(this.f6014e));
        eVar2.a(new w0(this.f6015f));
        eVar2.a(new w0(this.f6016g));
        long j10 = this.f6012c;
        if (j10 >= 0) {
            eVar2.a(new f1(false, 0, new nc.k(j10)));
        }
        eVar.a(new a1(eVar2));
        eVar.a(new f1(true, 0, new w0(this.f6017h)));
        return new a1(eVar);
    }

    public byte[] u() {
        return xd.a.d(this.f6017h);
    }

    public long v() {
        return this.f6011b;
    }

    public long x() {
        return this.f6012c;
    }

    public byte[] y() {
        return xd.a.d(this.f6015f);
    }

    public byte[] z() {
        return xd.a.d(this.f6016g);
    }

    public k(long j10, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, long j11) {
        this.f6010a = 1;
        this.f6011b = j10;
        this.f6013d = xd.a.d(bArr);
        this.f6014e = xd.a.d(bArr2);
        this.f6015f = xd.a.d(bArr3);
        this.f6016g = xd.a.d(bArr4);
        this.f6017h = xd.a.d(bArr5);
        this.f6012c = j11;
    }

    private k(t tVar) {
        long j10;
        nc.k C = nc.k.C(tVar.D(0));
        if (!C.H(xd.b.f36209a) && !C.H(xd.b.f36210b)) {
            throw new IllegalArgumentException("unknown version of sequence");
        }
        this.f6010a = C.J();
        if (tVar.size() != 2 && tVar.size() != 3) {
            throw new IllegalArgumentException("key sequence wrong size");
        }
        t C2 = t.C(tVar.D(1));
        this.f6011b = nc.k.C(C2.D(0)).Q();
        this.f6013d = xd.a.d(o.C(C2.D(1)).E());
        this.f6014e = xd.a.d(o.C(C2.D(2)).E());
        this.f6015f = xd.a.d(o.C(C2.D(3)).E());
        this.f6016g = xd.a.d(o.C(C2.D(4)).E());
        if (C2.size() == 6) {
            y C3 = y.C(C2.D(5));
            if (C3.E() != 0) {
                throw new IllegalArgumentException("unknown tag in XMSSPrivateKey");
            }
            j10 = nc.k.D(C3, false).Q();
        } else {
            if (C2.size() != 5) {
                throw new IllegalArgumentException("keySeq should be 5 or 6 in length");
            }
            j10 = -1;
        }
        this.f6012c = j10;
        if (tVar.size() == 3) {
            this.f6017h = xd.a.d(o.D(y.C(tVar.D(2)), true).E());
        } else {
            this.f6017h = null;
        }
    }
}
