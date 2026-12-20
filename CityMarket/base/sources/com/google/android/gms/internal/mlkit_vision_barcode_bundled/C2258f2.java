package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.f2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2258f2 extends H0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int[] f19232h = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, 610, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Integer.MAX_VALUE};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f19233c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final H0 f19234d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final H0 f19235e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f19236f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f19237g;

    private C2258f2(H0 h10, H0 h11) {
        this.f19234d = h10;
        this.f19235e = h11;
        int iE = h10.e();
        this.f19236f = iE;
        this.f19233c = h11.e() + iE;
        this.f19237g = Math.max(h10.g(), h11.g()) + 1;
    }

    public static int B(int i10) {
        int[] iArr = f19232h;
        if (i10 >= 47) {
            return Integer.MAX_VALUE;
        }
        return iArr[i10];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static H0 C(H0 h10, H0 h11) {
        if (h11.e() == 0) {
            return h10;
        }
        if (h10.e() == 0) {
            return h11;
        }
        int iE = h11.e() + h10.e();
        if (iE < 128) {
            int iE2 = h10.e();
            int iE3 = h11.e();
            int i10 = iE2 + iE3;
            byte[] bArr = new byte[i10];
            H0.w(0, iE2, h10.e());
            H0.w(0, iE2, i10);
            if (iE2 > 0) {
                h10.f(0, bArr, 0, iE2);
            }
            H0.w(0, iE3, h11.e());
            H0.w(iE2, i10, i10);
            if (iE3 > 0) {
                h11.f(0, bArr, iE2, iE3);
            }
            return new G0(bArr);
        }
        if (h10 instanceof C2258f2) {
            C2258f2 c2258f2 = (C2258f2) h10;
            H0 h12 = c2258f2.f19235e;
            int iE4 = h11.e() + h12.e();
            H0 h13 = c2258f2.f19234d;
            if (iE4 < 128) {
                int iE5 = h12.e();
                int iE6 = h11.e();
                int i11 = iE5 + iE6;
                byte[] bArr2 = new byte[i11];
                H0.w(0, iE5, h12.e());
                H0.w(0, iE5, i11);
                if (iE5 > 0) {
                    h12.f(0, bArr2, 0, iE5);
                }
                H0.w(0, iE6, h11.e());
                H0.w(iE5, i11, i11);
                if (iE6 > 0) {
                    h11.f(0, bArr2, iE5, iE6);
                }
                return new C2258f2(h13, new G0(bArr2));
            }
            if (h13.g() > h12.g() && c2258f2.f19237g > h11.g()) {
                return new C2258f2(h13, new C2258f2(h12, h11));
            }
        }
        if (iE >= B(Math.max(h10.g(), h11.g()) + 1)) {
            return new C2258f2(h10, h11);
        }
        Object[] objArr = 0;
        C2233a2 c2233a2 = new C2233a2(null);
        c2233a2.a(h10);
        c2233a2.a(h11);
        ArrayDeque arrayDeque = c2233a2.f19223a;
        H0 c2258f3 = (H0) arrayDeque.pop();
        while (!arrayDeque.isEmpty()) {
            c2258f3 = new C2258f2((H0) arrayDeque.pop(), c2258f3);
        }
        return c2258f3;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H0
    public final byte b(int i10) {
        H0.A(i10, this.f19233c);
        return c(i10);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H0
    public final byte c(int i10) {
        int i11 = this.f19236f;
        return i10 < i11 ? this.f19234d.c(i10) : this.f19235e.c(i10 - i11);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H0
    public final int e() {
        return this.f19233c;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H0
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof H0)) {
            return false;
        }
        H0 h10 = (H0) obj;
        int iE = h10.e();
        int i10 = this.f19233c;
        if (i10 != iE) {
            return false;
        }
        if (i10 == 0) {
            return true;
        }
        int i11 = this.f19147a;
        int i12 = h10.f19147a;
        if (i11 != 0 && i12 != 0 && i11 != i12) {
            return false;
        }
        C2248d2 c2248d2 = new C2248d2(this, null);
        F0 f0A = c2248d2.next();
        C2248d2 c2248d3 = new C2248d2(h10, null);
        F0 f0A2 = c2248d3.next();
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        while (true) {
            int iE2 = f0A.e() - i13;
            int iE3 = f0A2.e() - i14;
            int iMin = Math.min(iE2, iE3);
            if (!(i13 == 0 ? f0A.B(f0A2, i14, iMin) : f0A2.B(f0A, i13, iMin))) {
                return false;
            }
            i15 += iMin;
            if (i15 >= i10) {
                if (i15 == i10) {
                    return true;
                }
                throw new IllegalStateException();
            }
            if (iMin == iE2) {
                f0A = c2248d2.next();
                i13 = 0;
            } else {
                i13 += iMin;
            }
            if (iMin == iE3) {
                f0A2 = c2248d3.next();
                i14 = 0;
            } else {
                i14 += iMin;
            }
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H0
    public final void f(int i10, byte[] bArr, int i11, int i12) {
        int i13 = i10 + i12;
        H0 h10 = this.f19234d;
        int i14 = this.f19236f;
        if (i13 <= i14) {
            h10.f(i10, bArr, i11, i12);
            return;
        }
        H0 h11 = this.f19235e;
        if (i10 >= i14) {
            h11.f(i10 - i14, bArr, i11, i12);
            return;
        }
        int i15 = i14 - i10;
        h10.f(i10, bArr, i11, i15);
        h11.f(0, bArr, i11 + i15, i12 - i15);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H0
    public final int g() {
        return this.f19237g;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H0
    public final boolean h() {
        return this.f19233c >= B(this.f19237g);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H0
    public final int i(int i10, int i11, int i12) {
        int i13 = i11 + i12;
        H0 h10 = this.f19234d;
        int i14 = this.f19236f;
        if (i13 <= i14) {
            return h10.i(i10, i11, i12);
        }
        H0 h11 = this.f19235e;
        if (i11 >= i14) {
            return h11.i(i10, i11 - i14, i12);
        }
        int i15 = i14 - i11;
        return h11.i(h10.i(i10, i11, i15), 0, i12 - i15);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H0, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new Y1(this);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H0
    public final int p(int i10, int i11, int i12) {
        int i13 = i11 + i12;
        H0 h10 = this.f19234d;
        int i14 = this.f19236f;
        if (i13 <= i14) {
            return h10.p(i10, i11, i12);
        }
        H0 h11 = this.f19235e;
        if (i11 >= i14) {
            return h11.p(i10, i11 - i14, i12);
        }
        int i15 = i14 - i11;
        return h11.p(h10.p(i10, i11, i15), 0, i12 - i15);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H0
    public final H0 q(int i10, int i11) {
        int i12 = this.f19233c;
        int iW = H0.w(i10, i11, i12);
        if (iW == 0) {
            return H0.f19146b;
        }
        if (iW == i12) {
            return this;
        }
        H0 h10 = this.f19234d;
        int i13 = this.f19236f;
        if (i11 <= i13) {
            return h10.q(i10, i11);
        }
        H0 h11 = this.f19235e;
        if (i10 < i13) {
            return new C2258f2(h10.q(i10, h10.e()), h11.q(0, i11 - i13));
        }
        return h11.q(i10 - i13, i11 - i13);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H0
    public final String s(Charset charset) {
        byte[] bArr;
        int iE = e();
        if (iE == 0) {
            bArr = C2312q1.f19300b;
        } else {
            byte[] bArr2 = new byte[iE];
            f(0, bArr2, 0, iE);
            bArr = bArr2;
        }
        return new String(bArr, charset);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H0
    public final void t(M0 m1) {
        this.f19234d.t(m1);
        this.f19235e.t(m1);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H0
    public final boolean v() {
        int iP = this.f19234d.p(0, 0, this.f19236f);
        H0 h10 = this.f19235e;
        return h10.p(iP, 0, h10.e()) == 0;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H0
    /* JADX INFO: renamed from: x */
    public final B0 iterator() {
        return new Y1(this);
    }
}
