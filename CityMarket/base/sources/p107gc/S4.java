package p107gc;

import android.R;

/* JADX INFO: loaded from: classes3.dex */
public class S4 extends AbstractC2790p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f27970b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f27971c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f27972d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f27973e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f27974f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final H f27975g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f27976h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f27977i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f27978j;

    public S4(H h10) {
        super(h10);
        this.f27976h = true;
        this.f27975g = h10;
        int iC = h10.c();
        this.f27974f = iC;
        if (iC != 8) {
            throw new IllegalArgumentException("GCTR only for 64 bit block ciphers");
        }
        this.f27970b = new byte[h10.c()];
        this.f27971c = new byte[h10.c()];
        this.f27972d = new byte[h10.c()];
    }

    public static int e(int i10, byte[] bArr) {
        return ((bArr[i10 + 3] << 24) & (-16777216)) + ((bArr[i10 + 2] << 16) & 16711680) + ((bArr[i10 + 1] << 8) & 65280) + (bArr[i10] & 255);
    }

    public static void f(int i10, int i11, byte[] bArr) {
        bArr[i11 + 3] = (byte) (i10 >>> 24);
        bArr[i11 + 2] = (byte) (i10 >>> 16);
        bArr[i11 + 1] = (byte) (i10 >>> 8);
        bArr[i11] = (byte) i10;
    }

    @Override // p107gc.H
    public final int a(int i10, int i11, byte[] bArr, byte[] bArr2) {
        d(bArr, i10, this.f27974f, bArr2, i11);
        return this.f27974f;
    }

    @Override // p107gc.H
    public final String a() {
        return this.f27975g.a() + "/GCTR";
    }

    @Override // p107gc.AbstractC2790p
    public final byte b(byte b10) {
        int i10 = this.f27973e;
        byte[] bArr = this.f27972d;
        byte[] bArr2 = this.f27971c;
        if (i10 == 0) {
            boolean z10 = this.f27976h;
            H h10 = this.f27975g;
            if (z10) {
                this.f27976h = false;
                h10.a(0, 0, bArr2, bArr);
                this.f27977i = e(0, bArr);
                this.f27978j = e(4, bArr);
            }
            int i11 = this.f27977i + R.attr.cacheColorHint;
            this.f27977i = i11;
            int i12 = this.f27978j;
            int i13 = i12 + R.attr.hand_minute;
            this.f27978j = i13;
            if (i13 < 16843012 && i13 > 0) {
                this.f27978j = i12 + R.attr.format;
            }
            f(i11, 0, bArr2);
            f(this.f27978j, 4, bArr2);
            h10.a(0, 0, bArr2, bArr);
        }
        int i14 = this.f27973e;
        int i15 = i14 + 1;
        this.f27973e = i15;
        byte b11 = (byte) (b10 ^ bArr[i14]);
        int i16 = this.f27974f;
        if (i15 == i16) {
            this.f27973e = 0;
            System.arraycopy(bArr2, i16, bArr2, 0, bArr2.length - i16);
            System.arraycopy(bArr, 0, bArr2, bArr2.length - i16, i16);
        }
        return b11;
    }

    @Override // p107gc.H
    public final void b() {
        this.f27976h = true;
        this.f27977i = 0;
        this.f27978j = 0;
        byte[] bArr = this.f27970b;
        System.arraycopy(bArr, 0, this.f27971c, 0, bArr.length);
        this.f27973e = 0;
        this.f27975g.b();
    }

    @Override // p107gc.H
    public final int c() {
        return this.f27974f;
    }

    @Override // p107gc.H
    public final void c(boolean z10, InterfaceC2815t1 interfaceC2815t1) {
        this.f27976h = true;
        this.f27977i = 0;
        this.f27978j = 0;
        boolean z11 = interfaceC2815t1 instanceof C2819u;
        H h10 = this.f27975g;
        if (z11) {
            C2819u c2819u = (C2819u) interfaceC2815t1;
            byte[] bArr = c2819u.f28430a;
            int length = bArr.length;
            byte[] bArr2 = this.f27970b;
            if (length < bArr2.length) {
                System.arraycopy(bArr, 0, bArr2, bArr2.length - bArr.length, bArr.length);
                for (int i10 = 0; i10 < bArr2.length - bArr.length; i10++) {
                    bArr2[i10] = 0;
                }
            } else {
                System.arraycopy(bArr, 0, bArr2, 0, bArr2.length);
            }
            b();
            interfaceC2815t1 = c2819u.f28431b;
            if (interfaceC2815t1 == null) {
                return;
            }
        } else {
            b();
            if (interfaceC2815t1 == null) {
                return;
            }
        }
        h10.c(true, interfaceC2815t1);
    }
}
