package kb;

import java.security.MessageDigest;

/* loaded from: classes3.dex */
public final class a0 extends i {

    /* renamed from: f, reason: collision with root package name */
    private final transient byte[][] f30213f;

    /* renamed from: g, reason: collision with root package name */
    private final transient int[] f30214g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(byte[][] bArr, int[] iArr) {
        super(i.f30243d.f());
        aa.k.f(bArr, "segments");
        aa.k.f(iArr, "directory");
        this.f30213f = bArr;
        this.f30214g = iArr;
    }

    private final i F() {
        return new i(E());
    }

    @Override // kb.i
    public void A(f fVar, int i10, int i11) {
        aa.k.f(fVar, "buffer");
        int i12 = i11 + i10;
        int b10 = lb.c.b(this, i10);
        while (i10 < i12) {
            int i13 = b10 == 0 ? 0 : B()[b10 - 1];
            int i14 = B()[b10] - i13;
            int i15 = B()[D().length + b10];
            int min = Math.min(i12, i14 + i13) - i10;
            int i16 = i15 + (i10 - i13);
            y yVar = new y(D()[b10], i16, i16 + min, true, false);
            y yVar2 = fVar.f30232a;
            if (yVar2 == null) {
                yVar.f30292g = yVar;
                yVar.f30291f = yVar;
                fVar.f30232a = yVar;
            } else {
                aa.k.c(yVar2);
                y yVar3 = yVar2.f30292g;
                aa.k.c(yVar3);
                yVar3.c(yVar);
            }
            i10 += min;
            b10++;
        }
        fVar.M(fVar.N() + t());
    }

    public final int[] B() {
        return this.f30214g;
    }

    public final byte[][] D() {
        return this.f30213f;
    }

    public byte[] E() {
        byte[] bArr = new byte[t()];
        int length = D().length;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i10 < length) {
            int i13 = B()[length + i10];
            int i14 = B()[i10];
            int i15 = i14 - i11;
            o9.j.c(D()[i10], bArr, i12, i13, i13 + i15);
            i12 += i15;
            i10++;
            i11 = i14;
        }
        return bArr;
    }

    @Override // kb.i
    public String a() {
        return F().a();
    }

    @Override // kb.i
    public i c(String str) {
        aa.k.f(str, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        int length = D().length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            int i12 = B()[length + i10];
            int i13 = B()[i10];
            messageDigest.update(D()[i10], i12, i13 - i11);
            i10++;
            i11 = i13;
        }
        byte[] digest = messageDigest.digest();
        aa.k.e(digest, "digest.digest()");
        return new i(digest);
    }

    @Override // kb.i
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (iVar.t() == t() && n(0, iVar, 0, t())) {
                return true;
            }
        }
        return false;
    }

    @Override // kb.i
    public int h() {
        return B()[D().length - 1];
    }

    @Override // kb.i
    public int hashCode() {
        int g10 = g();
        if (g10 != 0) {
            return g10;
        }
        int length = D().length;
        int i10 = 0;
        int i11 = 1;
        int i12 = 0;
        while (i10 < length) {
            int i13 = B()[length + i10];
            int i14 = B()[i10];
            byte[] bArr = D()[i10];
            int i15 = (i14 - i12) + i13;
            while (i13 < i15) {
                i11 = (i11 * 31) + bArr[i13];
                i13++;
            }
            i10++;
            i12 = i14;
        }
        p(i11);
        return i11;
    }

    @Override // kb.i
    public String j() {
        return F().j();
    }

    @Override // kb.i
    public byte[] k() {
        return E();
    }

    @Override // kb.i
    public byte l(int i10) {
        c.b(B()[D().length - 1], i10, 1L);
        int b10 = lb.c.b(this, i10);
        return D()[b10][(i10 - (b10 == 0 ? 0 : B()[b10 - 1])) + B()[D().length + b10]];
    }

    @Override // kb.i
    public boolean n(int i10, i iVar, int i11, int i12) {
        aa.k.f(iVar, "other");
        if (i10 < 0 || i10 > t() - i12) {
            return false;
        }
        int i13 = i12 + i10;
        int b10 = lb.c.b(this, i10);
        while (i10 < i13) {
            int i14 = b10 == 0 ? 0 : B()[b10 - 1];
            int i15 = B()[b10] - i14;
            int i16 = B()[D().length + b10];
            int min = Math.min(i13, i15 + i14) - i10;
            if (!iVar.o(i11, D()[b10], i16 + (i10 - i14), min)) {
                return false;
            }
            i11 += min;
            i10 += min;
            b10++;
        }
        return true;
    }

    @Override // kb.i
    public boolean o(int i10, byte[] bArr, int i11, int i12) {
        aa.k.f(bArr, "other");
        if (i10 < 0 || i10 > t() - i12 || i11 < 0 || i11 > bArr.length - i12) {
            return false;
        }
        int i13 = i12 + i10;
        int b10 = lb.c.b(this, i10);
        while (i10 < i13) {
            int i14 = b10 == 0 ? 0 : B()[b10 - 1];
            int i15 = B()[b10] - i14;
            int i16 = B()[D().length + b10];
            int min = Math.min(i13, i15 + i14) - i10;
            if (!c.a(D()[b10], i16 + (i10 - i14), bArr, i11, min)) {
                return false;
            }
            i11 += min;
            i10 += min;
            b10++;
        }
        return true;
    }

    @Override // kb.i
    public String toString() {
        return F().toString();
    }

    @Override // kb.i
    public i y() {
        return F().y();
    }
}
