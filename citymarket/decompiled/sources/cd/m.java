package cd;

import nc.a1;
import nc.f1;
import nc.o;
import nc.s;
import nc.t;
import nc.w0;
import nc.y;

/* loaded from: classes3.dex */
public class m extends nc.m {

    /* renamed from: a, reason: collision with root package name */
    private final int f6020a;

    /* renamed from: b, reason: collision with root package name */
    private final int f6021b;

    /* renamed from: c, reason: collision with root package name */
    private final byte[] f6022c;

    /* renamed from: d, reason: collision with root package name */
    private final byte[] f6023d;

    /* renamed from: e, reason: collision with root package name */
    private final byte[] f6024e;

    /* renamed from: f, reason: collision with root package name */
    private final byte[] f6025f;

    /* renamed from: g, reason: collision with root package name */
    private final int f6026g;

    /* renamed from: h, reason: collision with root package name */
    private final byte[] f6027h;

    public m(int i10, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        this.f6020a = 0;
        this.f6021b = i10;
        this.f6022c = xd.a.d(bArr);
        this.f6023d = xd.a.d(bArr2);
        this.f6024e = xd.a.d(bArr3);
        this.f6025f = xd.a.d(bArr4);
        this.f6027h = xd.a.d(bArr5);
        this.f6026g = -1;
    }

    public static m v(Object obj) {
        if (obj instanceof m) {
            return (m) obj;
        }
        if (obj != null) {
            return new m(t.C(obj));
        }
        return null;
    }

    public byte[] A() {
        return xd.a.d(this.f6022c);
    }

    public int B() {
        return this.f6020a;
    }

    public int h() {
        return this.f6021b;
    }

    @Override // nc.m, nc.d
    public s m() {
        nc.e eVar = new nc.e();
        eVar.a(this.f6026g >= 0 ? new nc.k(1L) : new nc.k(0L));
        nc.e eVar2 = new nc.e();
        eVar2.a(new nc.k(this.f6021b));
        eVar2.a(new w0(this.f6022c));
        eVar2.a(new w0(this.f6023d));
        eVar2.a(new w0(this.f6024e));
        eVar2.a(new w0(this.f6025f));
        int i10 = this.f6026g;
        if (i10 >= 0) {
            eVar2.a(new f1(false, 0, new nc.k(i10)));
        }
        eVar.a(new a1(eVar2));
        eVar.a(new f1(true, 0, new w0(this.f6027h)));
        return new a1(eVar);
    }

    public byte[] u() {
        return xd.a.d(this.f6027h);
    }

    public int w() {
        return this.f6026g;
    }

    public byte[] x() {
        return xd.a.d(this.f6024e);
    }

    public byte[] y() {
        return xd.a.d(this.f6025f);
    }

    public byte[] z() {
        return xd.a.d(this.f6023d);
    }

    public m(int i10, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, int i11) {
        this.f6020a = 1;
        this.f6021b = i10;
        this.f6022c = xd.a.d(bArr);
        this.f6023d = xd.a.d(bArr2);
        this.f6024e = xd.a.d(bArr3);
        this.f6025f = xd.a.d(bArr4);
        this.f6027h = xd.a.d(bArr5);
        this.f6026g = i11;
    }

    private m(t tVar) {
        int i10;
        nc.k C = nc.k.C(tVar.D(0));
        if (!C.H(xd.b.f36209a) && !C.H(xd.b.f36210b)) {
            throw new IllegalArgumentException("unknown version of sequence");
        }
        this.f6020a = C.J();
        if (tVar.size() != 2 && tVar.size() != 3) {
            throw new IllegalArgumentException("key sequence wrong size");
        }
        t C2 = t.C(tVar.D(1));
        this.f6021b = nc.k.C(C2.D(0)).J();
        this.f6022c = xd.a.d(o.C(C2.D(1)).E());
        this.f6023d = xd.a.d(o.C(C2.D(2)).E());
        this.f6024e = xd.a.d(o.C(C2.D(3)).E());
        this.f6025f = xd.a.d(o.C(C2.D(4)).E());
        if (C2.size() == 6) {
            y C3 = y.C(C2.D(5));
            if (C3.E() != 0) {
                throw new IllegalArgumentException("unknown tag in XMSSPrivateKey");
            }
            i10 = nc.k.D(C3, false).J();
        } else {
            if (C2.size() != 5) {
                throw new IllegalArgumentException("keySeq should be 5 or 6 in length");
            }
            i10 = -1;
        }
        this.f6026g = i10;
        if (tVar.size() == 3) {
            this.f6027h = xd.a.d(o.D(y.C(tVar.D(2)), true).E());
        } else {
            this.f6027h = null;
        }
    }
}
