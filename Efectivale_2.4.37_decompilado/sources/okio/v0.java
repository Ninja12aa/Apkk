package okio;

import java.nio.charset.Charset;
import java.security.MessageDigest;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class v0 extends f {

    /* renamed from: i, reason: collision with root package name */
    private final transient byte[][] f14259i;

    /* renamed from: j, reason: collision with root package name */
    private final transient int[] f14260j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(byte[][] bArr, int[] iArr) {
        super(f.f14178h.f());
        s5.h.f(bArr, "segments");
        s5.h.f(iArr, "directory");
        this.f14259i = bArr;
        this.f14260j = iArr;
    }

    private final f K() {
        return new f(J());
    }

    @Override // okio.f
    public String B(Charset charset) {
        s5.h.f(charset, "charset");
        return K().B(charset);
    }

    @Override // okio.f
    public f C(int i6, int i7) {
        int e6 = b.e(this, i7);
        if (i6 >= 0) {
            if (e6 <= z()) {
                int i8 = e6 - i6;
                if (i8 >= 0) {
                    if (i6 == 0 && e6 == z()) {
                        return this;
                    }
                    if (i6 == e6) {
                        return f.f14178h;
                    }
                    int b7 = c6.f.b(this, i6);
                    int b8 = c6.f.b(this, e6 - 1);
                    byte[][] bArr = (byte[][]) kotlin.collections.g.i(I(), b7, b8 + 1);
                    int[] iArr = new int[bArr.length * 2];
                    int i9 = 0;
                    if (b7 <= b8) {
                        int i10 = b7;
                        int i11 = 0;
                        while (true) {
                            iArr[i11] = Math.min(H()[i10] - i6, i8);
                            int i12 = i11 + 1;
                            iArr[i11 + bArr.length] = H()[I().length + i10];
                            if (i10 == b8) {
                                break;
                            }
                            i10++;
                            i11 = i12;
                        }
                    }
                    if (b7 != 0) {
                        i9 = H()[b7 - 1];
                    }
                    int length = bArr.length;
                    iArr[length] = iArr[length] + (i6 - i9);
                    return new v0(bArr, iArr);
                }
                throw new IllegalArgumentException(("endIndex=" + e6 + " < beginIndex=" + i6).toString());
            }
            throw new IllegalArgumentException(("endIndex=" + e6 + " > length(" + z() + ')').toString());
        }
        throw new IllegalArgumentException(("beginIndex=" + i6 + " < 0").toString());
    }

    @Override // okio.f
    public f E() {
        return K().E();
    }

    @Override // okio.f
    public void G(e eVar, int i6, int i7) {
        int i8;
        s5.h.f(eVar, "buffer");
        int i9 = i6 + i7;
        int b7 = c6.f.b(this, i6);
        while (i6 < i9) {
            if (b7 == 0) {
                i8 = 0;
            } else {
                i8 = H()[b7 - 1];
            }
            int i10 = H()[b7] - i8;
            int i11 = H()[I().length + b7];
            int min = Math.min(i9, i10 + i8) - i6;
            int i12 = i11 + (i6 - i8);
            t0 t0Var = new t0(I()[b7], i12, i12 + min, true, false);
            t0 t0Var2 = eVar.f14166b;
            if (t0Var2 == null) {
                t0Var.f14252g = t0Var;
                t0Var.f14251f = t0Var;
                eVar.f14166b = t0Var;
            } else {
                s5.h.c(t0Var2);
                t0 t0Var3 = t0Var2.f14252g;
                s5.h.c(t0Var3);
                t0Var3.c(t0Var);
            }
            i6 += min;
            b7++;
        }
        eVar.x0(eVar.size() + i7);
    }

    public final int[] H() {
        return this.f14260j;
    }

    public final byte[][] I() {
        return this.f14259i;
    }

    public byte[] J() {
        byte[] bArr = new byte[z()];
        int length = I().length;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (i6 < length) {
            int i9 = H()[length + i6];
            int i10 = H()[i6];
            int i11 = i10 - i7;
            kotlin.collections.g.d(I()[i6], bArr, i8, i9, i9 + i11);
            i8 += i11;
            i6++;
            i7 = i10;
        }
        return bArr;
    }

    @Override // okio.f
    public String a() {
        return K().a();
    }

    @Override // okio.f
    public f c(String str) {
        s5.h.f(str, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        int length = I().length;
        int i6 = 0;
        int i7 = 0;
        while (i6 < length) {
            int i8 = H()[length + i6];
            int i9 = H()[i6];
            messageDigest.update(I()[i6], i8, i9 - i7);
            i6++;
            i7 = i9;
        }
        byte[] digest = messageDigest.digest();
        s5.h.c(digest);
        return new f(digest);
    }

    @Override // okio.f
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (fVar.z() == z() && t(0, fVar, 0, z())) {
                return true;
            }
        }
        return false;
    }

    @Override // okio.f
    public int h() {
        return H()[I().length - 1];
    }

    @Override // okio.f
    public int hashCode() {
        int g6 = g();
        if (g6 != 0) {
            return g6;
        }
        int length = I().length;
        int i6 = 0;
        int i7 = 1;
        int i8 = 0;
        while (i6 < length) {
            int i9 = H()[length + i6];
            int i10 = H()[i6];
            byte[] bArr = I()[i6];
            int i11 = (i10 - i8) + i9;
            while (i9 < i11) {
                i7 = (i7 * 31) + bArr[i9];
                i9++;
            }
            i6++;
            i8 = i10;
        }
        v(i7);
        return i7;
    }

    @Override // okio.f
    public String j() {
        return K().j();
    }

    @Override // okio.f
    public int l(byte[] bArr, int i6) {
        s5.h.f(bArr, "other");
        return K().l(bArr, i6);
    }

    @Override // okio.f
    public byte[] n() {
        return J();
    }

    @Override // okio.f
    public byte o(int i6) {
        int i7;
        b.b(H()[I().length - 1], i6, 1L);
        int b7 = c6.f.b(this, i6);
        if (b7 == 0) {
            i7 = 0;
        } else {
            i7 = H()[b7 - 1];
        }
        return I()[b7][(i6 - i7) + H()[I().length + b7]];
    }

    @Override // okio.f
    public int q(byte[] bArr, int i6) {
        s5.h.f(bArr, "other");
        return K().q(bArr, i6);
    }

    @Override // okio.f
    public boolean t(int i6, f fVar, int i7, int i8) {
        int i9;
        s5.h.f(fVar, "other");
        if (i6 < 0 || i6 > z() - i8) {
            return false;
        }
        int i10 = i8 + i6;
        int b7 = c6.f.b(this, i6);
        while (i6 < i10) {
            if (b7 == 0) {
                i9 = 0;
            } else {
                i9 = H()[b7 - 1];
            }
            int i11 = H()[b7] - i9;
            int i12 = H()[I().length + b7];
            int min = Math.min(i10, i11 + i9) - i6;
            if (!fVar.u(i7, I()[b7], i12 + (i6 - i9), min)) {
                return false;
            }
            i7 += min;
            i6 += min;
            b7++;
        }
        return true;
    }

    @Override // okio.f
    public String toString() {
        return K().toString();
    }

    @Override // okio.f
    public boolean u(int i6, byte[] bArr, int i7, int i8) {
        int i9;
        s5.h.f(bArr, "other");
        if (i6 < 0 || i6 > z() - i8 || i7 < 0 || i7 > bArr.length - i8) {
            return false;
        }
        int i10 = i8 + i6;
        int b7 = c6.f.b(this, i6);
        while (i6 < i10) {
            if (b7 == 0) {
                i9 = 0;
            } else {
                i9 = H()[b7 - 1];
            }
            int i11 = H()[b7] - i9;
            int i12 = H()[I().length + b7];
            int min = Math.min(i10, i11 + i9) - i6;
            if (!b.a(I()[b7], i12 + (i6 - i9), bArr, i7, min)) {
                return false;
            }
            i7 += min;
            i6 += min;
            b7++;
        }
        return true;
    }
}
