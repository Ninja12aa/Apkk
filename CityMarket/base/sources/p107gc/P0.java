package p107gc;

import com.medallia.digital.mobilesdk.C2606t1;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class P0 implements InterfaceC2733f2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H f27890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f27891b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f27892c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f27893d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f27894e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f27895f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public InterfaceC2815t1 f27896g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final byte[] f27897h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f27898i = new a(this);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a f27899j = new a(this);

    public class a extends ByteArrayOutputStream {
        public a(P0 p10) {
        }

        public final byte[] a() {
            return ((ByteArrayOutputStream) this).buf;
        }
    }

    public P0(H h10) {
        this.f27890a = h10;
        int iC = h10.c();
        this.f27891b = iC;
        this.f27897h = new byte[iC];
        if (iC != 16) {
            throw new IllegalArgumentException("cipher required with a block size of 16.");
        }
    }

    @Override // p107gc.InterfaceC2733f2
    public final int a(int i10, byte[] bArr) throws C2750i1 {
        int i11;
        a aVar = this.f27899j;
        byte[] bArrA = aVar.a();
        int size = aVar.size();
        if (this.f27896g == null) {
            throw new IllegalStateException("CCM cipher unitialized.");
        }
        byte[] bArr2 = this.f27893d;
        int length = bArr2.length;
        int i12 = 15 - length;
        if (i12 < 4 && size >= (1 << (i12 * 8))) {
            throw new IllegalStateException("CCM packet too large for choice of q.");
        }
        int i13 = this.f27891b;
        byte[] bArr3 = new byte[i13];
        bArr3[0] = (byte) ((14 - length) & 7);
        System.arraycopy(bArr2, 0, bArr3, 1, bArr2.length);
        U4 u10 = new U4(this.f27890a);
        u10.c(this.f27892c, new C2819u(this.f27896g, bArr3));
        boolean z10 = this.f27892c;
        byte[] bArr4 = this.f27897h;
        if (z10) {
            i11 = this.f27895f + size;
            if (bArr.length < i11 + i10) {
                throw new O3("Output buffer too short.");
            }
            g(0, size, bArrA, bArr4);
            byte[] bArr5 = new byte[i13];
            u10.a(0, 0, bArr4, bArr5);
            int i14 = i10;
            int i15 = 0;
            while (i15 < size - i13) {
                u10.a(i15, i14, bArrA, bArr);
                i14 += i13;
                i15 += i13;
            }
            byte[] bArr6 = new byte[i13];
            int i16 = size - i15;
            System.arraycopy(bArrA, i15, bArr6, 0, i16);
            u10.d(bArr6, 0, u10.f28027c, bArr6, 0);
            System.arraycopy(bArr6, 0, bArr, i14, i16);
            System.arraycopy(bArr5, 0, bArr, i10 + size, this.f27895f);
        } else {
            int i17 = this.f27895f;
            if (size < i17) {
                throw new C2750i1("data too short");
            }
            int i18 = size - i17;
            if (bArr.length < i18 + i10) {
                throw new O3("Output buffer too short.");
            }
            System.arraycopy(bArrA, i18, bArr4, 0, i17);
            u10.a(0, 0, bArr4, bArr4);
            for (int i19 = this.f27895f; i19 != bArr4.length; i19++) {
                bArr4[i19] = 0;
            }
            int i20 = i10;
            int i21 = 0;
            while (i21 < i18 - i13) {
                u10.a(i21, i20, bArrA, bArr);
                i20 += i13;
                i21 += i13;
            }
            byte[] bArr7 = new byte[i13];
            int i22 = i18 - i21;
            System.arraycopy(bArrA, i21, bArr7, 0, i22);
            u10.d(bArr7, 0, u10.f28027c, bArr7, 0);
            System.arraycopy(bArr7, 0, bArr, i20, i22);
            byte[] bArr8 = new byte[i13];
            g(i10, i18, bArr, bArr8);
            if (!C2761k0.i(bArr4, bArr8)) {
                throw new C2750i1("mac check in CCM failed");
            }
            i11 = i18;
        }
        this.f27890a.b();
        this.f27898i.reset();
        this.f27899j.reset();
        return i11;
    }

    @Override // p107gc.InterfaceC2733f2
    public final H b() {
        return this.f27890a;
    }

    @Override // p107gc.InterfaceC2733f2
    public final void b(int i10, int i11, byte[] bArr) throws IOException {
        this.f27898i.write(bArr, i10, i11);
    }

    @Override // p107gc.InterfaceC2733f2
    public final void c(boolean z10, InterfaceC2815t1 interfaceC2815t1) {
        InterfaceC2815t1 interfaceC2815t2;
        this.f27892c = z10;
        if (interfaceC2815t1 instanceof C2810s2) {
            C2810s2 c2810s2 = (C2810s2) interfaceC2815t1;
            this.f27893d = c2810s2.f28415b;
            this.f27894e = c2810s2.f28414a;
            this.f27895f = c2810s2.f28417d / 8;
            interfaceC2815t2 = c2810s2.f28416c;
        } else {
            if (!(interfaceC2815t1 instanceof C2819u)) {
                throw new IllegalArgumentException("invalid parameters passed to CCM: ".concat(interfaceC2815t1.getClass().getName()));
            }
            C2819u c2819u = (C2819u) interfaceC2815t1;
            this.f27893d = c2819u.f28430a;
            this.f27894e = null;
            this.f27895f = this.f27897h.length / 2;
            interfaceC2815t2 = c2819u.f28431b;
        }
        if (interfaceC2815t2 != null) {
            this.f27896g = interfaceC2815t2;
        }
        byte[] bArr = this.f27893d;
        if (bArr == null || bArr.length < 7 || bArr.length > 13) {
            throw new IllegalArgumentException("nonce must have length from 7 to 13 octets");
        }
        this.f27890a.b();
        this.f27898i.reset();
        this.f27899j.reset();
    }

    @Override // p107gc.InterfaceC2733f2
    public final byte[] c() {
        int i10 = this.f27895f;
        byte[] bArr = new byte[i10];
        System.arraycopy(this.f27897h, 0, bArr, 0, i10);
        return bArr;
    }

    @Override // p107gc.InterfaceC2733f2
    public final int d(int i10) {
        return 0;
    }

    @Override // p107gc.InterfaceC2733f2
    public final int e(int i10) {
        int size = this.f27899j.size() + i10;
        if (this.f27892c) {
            return size + this.f27895f;
        }
        int i11 = this.f27895f;
        if (size < i11) {
            return 0;
        }
        return size - i11;
    }

    @Override // p107gc.InterfaceC2733f2
    public final int f(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws IOException {
        if (bArr.length < i10 + i11) {
            throw new Q0("Input buffer too short");
        }
        this.f27899j.write(bArr, i10, i11);
        return 0;
    }

    public final void g(int i10, int i11, byte[] bArr, byte[] bArr2) {
        I0 i12 = new I0(this.f27890a, this.f27895f * 8);
        InterfaceC2815t1 interfaceC2815t1 = this.f27896g;
        int i13 = 0;
        while (true) {
            byte[] bArr3 = i12.f27739b;
            if (i13 >= bArr3.length) {
                break;
            }
            bArr3[i13] = 0;
            i13++;
        }
        i12.f27740c = 0;
        i12.f27741d.b();
        i12.f27741d.c(true, interfaceC2815t1);
        byte[] bArr4 = new byte[16];
        int size = this.f27898i.size();
        byte[] bArr5 = this.f27894e;
        if (size + (bArr5 == null ? 0 : bArr5.length) > 0) {
            bArr4[0] = (byte) (bArr4[0] | 64);
        }
        int i14 = 2;
        byte b10 = (byte) (bArr4[0] | ((((i12.f27743f - 2) / 2) & 7) << 3));
        bArr4[0] = b10;
        byte[] bArr6 = this.f27893d;
        bArr4[0] = (byte) (b10 | ((14 - bArr6.length) & 7));
        System.arraycopy(bArr6, 0, bArr4, 1, bArr6.length);
        int i15 = i11;
        int i16 = 1;
        while (i15 > 0) {
            bArr4[16 - i16] = (byte) (i15 & C2606t1.f25309c);
            i15 >>>= 8;
            i16++;
        }
        i12.b(0, 16, bArr4);
        int size2 = this.f27898i.size();
        byte[] bArr7 = this.f27894e;
        if (size2 + (bArr7 == null ? 0 : bArr7.length) > 0) {
            int size3 = this.f27898i.size();
            byte[] bArr8 = this.f27894e;
            int length = size3 + (bArr8 == null ? 0 : bArr8.length);
            if (length < 65280) {
                i12.a((byte) (length >> 8));
                i12.a((byte) length);
            } else {
                i12.a((byte) -1);
                i12.a((byte) -2);
                i12.a((byte) (length >> 24));
                i12.a((byte) (length >> 16));
                i12.a((byte) (length >> 8));
                i12.a((byte) length);
                i14 = 6;
            }
            byte[] bArr9 = this.f27894e;
            if (bArr9 != null) {
                i12.b(0, bArr9.length, bArr9);
            }
            a aVar = this.f27898i;
            if (aVar.size() > 0) {
                i12.b(0, aVar.size(), aVar.a());
            }
            int i17 = (i14 + length) % 16;
            if (i17 != 0) {
                while (i17 != 16) {
                    i12.a((byte) 0);
                    i17++;
                }
            }
        }
        i12.b(i10, i11, bArr);
        D0 d10 = i12.f27741d;
        int iC = d10.f27657e.c();
        N n10 = i12.f27742e;
        byte[] bArr10 = i12.f27738a;
        byte[] bArr11 = i12.f27739b;
        if (n10 == null) {
            while (true) {
                int i18 = i12.f27740c;
                if (i18 >= iC) {
                    break;
                }
                bArr11[i18] = 0;
                i12.f27740c = i18 + 1;
            }
        } else {
            if (i12.f27740c == iC) {
                d10.a(0, 0, bArr11, bArr10);
                i12.f27740c = 0;
            }
            n10.a(i12.f27740c, bArr11);
        }
        d10.a(0, 0, bArr11, bArr10);
        System.arraycopy(bArr10, 0, bArr2, 0, i12.f27743f);
        int i19 = 0;
        while (true) {
            byte[] bArr12 = i12.f27739b;
            if (i19 >= bArr12.length) {
                i12.f27740c = 0;
                i12.f27741d.b();
                return;
            } else {
                bArr12[i19] = 0;
                i19++;
            }
        }
    }
}
