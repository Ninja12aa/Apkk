package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.nio.charset.Charset;
import java.util.Iterator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class I0 extends T {

    /* renamed from: a0, reason: collision with root package name */
    public static final int[] f6731a0 = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, 610, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Integer.MAX_VALUE};

    /* renamed from: M, reason: collision with root package name */
    public final int f6732M;

    /* renamed from: Q, reason: collision with root package name */
    public final T f6733Q;

    /* renamed from: X, reason: collision with root package name */
    public final T f6734X;

    /* renamed from: Y, reason: collision with root package name */
    public final int f6735Y;

    /* renamed from: Z, reason: collision with root package name */
    public final int f6736Z;

    public I0(T t6, T t7) {
        this.f6733Q = t6;
        this.f6734X = t7;
        int g6 = t6.g();
        this.f6735Y = g6;
        this.f6732M = t7.g() + g6;
        this.f6736Z = Math.max(t6.i(), t7.i()) + 1;
    }

    public static int y(int i6) {
        if (i6 >= 47) {
            return Integer.MAX_VALUE;
        }
        return f6731a0[i6];
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.T
    public final byte d(int i6) {
        T.x(i6, this.f6732M);
        return e(i6);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.T
    public final byte e(int i6) {
        int i7 = this.f6735Y;
        if (i6 < i7) {
            return this.f6733Q.e(i6);
        }
        return this.f6734X.e(i6 - i7);
    }

    public final boolean equals(Object obj) {
        boolean z3;
        if (obj != this) {
            if (obj instanceof T) {
                T t6 = (T) obj;
                int g6 = t6.g();
                int i6 = this.f6732M;
                if (i6 == g6) {
                    if (i6 != 0) {
                        int i7 = this.f6769H;
                        int i8 = t6.f6769H;
                        if (i7 == 0 || i8 == 0 || i7 == i8) {
                            H0 h0 = new H0(this);
                            S a6 = h0.a();
                            H0 h02 = new H0(t6);
                            S a7 = h02.a();
                            int i9 = 0;
                            int i10 = 0;
                            int i11 = 0;
                            while (true) {
                                int g7 = a6.g() - i9;
                                int g8 = a7.g() - i10;
                                int min = Math.min(g7, g8);
                                if (i9 == 0) {
                                    z3 = a6.z(a7, i10, min);
                                } else {
                                    z3 = a7.z(a6, i9, min);
                                }
                                if (!z3) {
                                    break;
                                }
                                i11 += min;
                                if (i11 >= i6) {
                                    if (i11 == i6) {
                                        return true;
                                    }
                                    throw new IllegalStateException();
                                }
                                if (min == g7) {
                                    a6 = h0.a();
                                    i9 = 0;
                                } else {
                                    i9 += min;
                                }
                                if (min == g8) {
                                    a7 = h02.a();
                                    i10 = 0;
                                } else {
                                    i10 += min;
                                }
                            }
                        }
                    } else {
                        return true;
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.T
    public final int g() {
        return this.f6732M;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.T
    public final void h(int i6, int i7, int i8, byte[] bArr) {
        int i9 = i6 + i8;
        T t6 = this.f6733Q;
        int i10 = this.f6735Y;
        if (i9 <= i10) {
            t6.h(i6, i7, i8, bArr);
            return;
        }
        T t7 = this.f6734X;
        if (i6 >= i10) {
            t7.h(i6 - i10, i7, i8, bArr);
            return;
        }
        int i11 = i10 - i6;
        t6.h(i6, i7, i11, bArr);
        t7.h(0, i7 + i11, i8 - i11, bArr);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.T
    public final int i() {
        return this.f6736Z;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.T, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new G0(this);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.T
    public final boolean j() {
        if (this.f6732M >= y(this.f6736Z)) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.T
    public final int k(int i6, int i7, int i8) {
        int i9 = i7 + i8;
        T t6 = this.f6733Q;
        int i10 = this.f6735Y;
        if (i9 <= i10) {
            return t6.k(i6, i7, i8);
        }
        T t7 = this.f6734X;
        if (i7 >= i10) {
            return t7.k(i6, i7 - i10, i8);
        }
        int i11 = i10 - i7;
        return t7.k(t6.k(i6, i7, i11), 0, i8 - i11);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.T
    public final int l(int i6, int i7, int i8) {
        int i9 = i7 + i8;
        T t6 = this.f6733Q;
        int i10 = this.f6735Y;
        if (i9 <= i10) {
            return t6.l(i6, i7, i8);
        }
        T t7 = this.f6734X;
        if (i7 >= i10) {
            return t7.l(i6, i7 - i10, i8);
        }
        int i11 = i10 - i7;
        return t7.l(t6.l(i6, i7, i11), 0, i8 - i11);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.T
    public final T m(int i6, int i7) {
        int i8 = this.f6732M;
        int s6 = T.s(i6, i7, i8);
        if (s6 == 0) {
            return T.f6768L;
        }
        if (s6 == i8) {
            return this;
        }
        T t6 = this.f6733Q;
        int i9 = this.f6735Y;
        if (i7 <= i9) {
            return t6.m(i6, i7);
        }
        T t7 = this.f6734X;
        if (i6 >= i9) {
            return t7.m(i6 - i9, i7 - i9);
        }
        return new I0(t6.m(i6, t6.g()), t7.m(0, i7 - i9));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.T
    public final String n(Charset charset) {
        byte[] bArr;
        int g6 = g();
        if (g6 == 0) {
            bArr = AbstractC0851o0.f6880b;
        } else {
            byte[] bArr2 = new byte[g6];
            h(0, 0, g6, bArr2);
            bArr = bArr2;
        }
        return new String(bArr, charset);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.T
    public final void p(U u6) {
        this.f6733Q.p(u6);
        this.f6734X.p(u6);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.T
    public final boolean r() {
        int l4 = this.f6733Q.l(0, 0, this.f6735Y);
        T t6 = this.f6734X;
        if (t6.l(l4, 0, t6.g()) != 0) {
            return false;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.T
    /* renamed from: u */
    public final P iterator() {
        return new G0(this);
    }
}
