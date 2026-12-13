package com.google.crypto.tink.shaded.protobuf;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class g0 {

    /* renamed from: f, reason: collision with root package name */
    public static final g0 f10861f = new g0(0, new int[0], new Object[0], false);

    /* renamed from: a, reason: collision with root package name */
    public int f10862a;

    /* renamed from: b, reason: collision with root package name */
    public int[] f10863b;

    /* renamed from: c, reason: collision with root package name */
    public Object[] f10864c;

    /* renamed from: d, reason: collision with root package name */
    public int f10865d = -1;

    /* renamed from: e, reason: collision with root package name */
    public boolean f10866e;

    public g0(int i9, int[] iArr, Object[] objArr, boolean z8) {
        this.f10862a = i9;
        this.f10863b = iArr;
        this.f10864c = objArr;
        this.f10866e = z8;
    }

    public static g0 c() {
        return new g0(0, new int[8], new Object[8], true);
    }

    public final void a(int i9) {
        int[] iArr = this.f10863b;
        if (i9 > iArr.length) {
            int i10 = this.f10862a;
            int i11 = (i10 / 2) + i10;
            if (i11 >= i9) {
                i9 = i11;
            }
            if (i9 < 8) {
                i9 = 8;
            }
            this.f10863b = Arrays.copyOf(iArr, i9);
            this.f10864c = Arrays.copyOf(this.f10864c, i9);
        }
    }

    public final int b() {
        int X6;
        int Z8;
        int T2;
        int i9 = this.f10865d;
        if (i9 != -1) {
            return i9;
        }
        int i10 = 0;
        for (int i11 = 0; i11 < this.f10862a; i11++) {
            int i12 = this.f10863b[i11];
            int i13 = i12 >>> 3;
            int i14 = i12 & 7;
            if (i14 != 0) {
                if (i14 == 1) {
                    ((Long) this.f10864c[i11]).getClass();
                    T2 = C0596l.T(i13);
                } else if (i14 == 2) {
                    T2 = C0596l.Q(i13, (AbstractC0593i) this.f10864c[i11]);
                } else if (i14 == 3) {
                    X6 = C0596l.X(i13) * 2;
                    Z8 = ((g0) this.f10864c[i11]).b();
                } else {
                    if (i14 != 5) {
                        throw new IllegalStateException(D.c());
                    }
                    ((Integer) this.f10864c[i11]).getClass();
                    T2 = C0596l.S(i13);
                }
                i10 = T2 + i10;
            } else {
                long longValue = ((Long) this.f10864c[i11]).longValue();
                X6 = C0596l.X(i13);
                Z8 = C0596l.Z(longValue);
            }
            i10 = Z8 + X6 + i10;
        }
        this.f10865d = i10;
        return i10;
    }

    public final void d(int i9, Object obj) {
        if (!this.f10866e) {
            throw new UnsupportedOperationException();
        }
        a(this.f10862a + 1);
        int[] iArr = this.f10863b;
        int i10 = this.f10862a;
        iArr[i10] = i9;
        this.f10864c[i10] = obj;
        this.f10862a = i10 + 1;
    }

    public final void e(M m) {
        if (this.f10862a == 0) {
            return;
        }
        m.getClass();
        for (int i9 = 0; i9 < this.f10862a; i9++) {
            int i10 = this.f10863b[i9];
            Object obj = this.f10864c[i9];
            int i11 = i10 >>> 3;
            int i12 = i10 & 7;
            C0596l c0596l = (C0596l) m.f10813a;
            if (i12 == 0) {
                c0596l.j0(i11, ((Long) obj).longValue());
            } else if (i12 == 1) {
                c0596l.e0(i11, ((Long) obj).longValue());
            } else if (i12 == 2) {
                m.a(i11, (AbstractC0593i) obj);
            } else if (i12 == 3) {
                c0596l.h0(i11, 3);
                ((g0) obj).e(m);
                c0596l.h0(i11, 4);
            } else {
                if (i12 != 5) {
                    throw new RuntimeException(D.c());
                }
                c0596l.c0(i11, ((Integer) obj).intValue());
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        int i9 = this.f10862a;
        if (i9 == g0Var.f10862a) {
            int[] iArr = this.f10863b;
            int[] iArr2 = g0Var.f10863b;
            int i10 = 0;
            while (true) {
                if (i10 >= i9) {
                    Object[] objArr = this.f10864c;
                    Object[] objArr2 = g0Var.f10864c;
                    int i11 = this.f10862a;
                    for (int i12 = 0; i12 < i11; i12++) {
                        if (objArr[i12].equals(objArr2[i12])) {
                        }
                    }
                    return true;
                }
                if (iArr[i10] != iArr2[i10]) {
                    break;
                }
                i10++;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i9 = this.f10862a;
        int i10 = (527 + i9) * 31;
        int[] iArr = this.f10863b;
        int i11 = 17;
        int i12 = 17;
        for (int i13 = 0; i13 < i9; i13++) {
            i12 = (i12 * 31) + iArr[i13];
        }
        int i14 = (i10 + i12) * 31;
        Object[] objArr = this.f10864c;
        int i15 = this.f10862a;
        for (int i16 = 0; i16 < i15; i16++) {
            i11 = (i11 * 31) + objArr[i16].hashCode();
        }
        return i14 + i11;
    }
}
