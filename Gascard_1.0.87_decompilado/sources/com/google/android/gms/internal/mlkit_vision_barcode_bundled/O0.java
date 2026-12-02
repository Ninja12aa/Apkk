package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import B.AbstractC0025m0;
import java.util.Arrays;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class O0 {

    /* renamed from: f, reason: collision with root package name */
    public static final O0 f6758f = new O0(0, new int[0], new Object[0], false);

    /* renamed from: a, reason: collision with root package name */
    public int f6759a;

    /* renamed from: b, reason: collision with root package name */
    public int[] f6760b;

    /* renamed from: c, reason: collision with root package name */
    public Object[] f6761c;

    /* renamed from: d, reason: collision with root package name */
    public int f6762d = -1;

    /* renamed from: e, reason: collision with root package name */
    public boolean f6763e;

    public O0(int i6, int[] iArr, Object[] objArr, boolean z3) {
        this.f6759a = i6;
        this.f6760b = iArr;
        this.f6761c = objArr;
        this.f6763e = z3;
    }

    public static O0 b() {
        return new O0(0, new int[8], new Object[8], true);
    }

    public final int a() {
        int r6;
        int s6;
        int r7;
        int i6 = this.f6762d;
        if (i6 == -1) {
            int i7 = 0;
            for (int i8 = 0; i8 < this.f6759a; i8++) {
                int i9 = this.f6760b[i8];
                int i10 = i9 >>> 3;
                int i11 = i9 & 7;
                if (i11 != 0) {
                    if (i11 != 1) {
                        if (i11 != 2) {
                            if (i11 != 3) {
                                if (i11 == 5) {
                                    ((Integer) this.f6761c[i8]).getClass();
                                    r7 = U.r(i10 << 3) + 4;
                                } else {
                                    throw new IllegalStateException(new C0853p0());
                                }
                            } else {
                                int r8 = U.r(i10 << 3);
                                r6 = r8 + r8;
                                s6 = ((O0) this.f6761c[i8]).a();
                            }
                        } else {
                            int i12 = i10 << 3;
                            T t6 = (T) this.f6761c[i8];
                            int r9 = U.r(i12);
                            int g6 = t6.g();
                            i7 = AbstractC0025m0.b(g6, g6, r9, i7);
                        }
                    } else {
                        ((Long) this.f6761c[i8]).getClass();
                        r7 = U.r(i10 << 3) + 8;
                    }
                    i7 = r7 + i7;
                } else {
                    int i13 = i10 << 3;
                    long longValue = ((Long) this.f6761c[i8]).longValue();
                    r6 = U.r(i13);
                    s6 = U.s(longValue);
                }
                i7 = s6 + r6 + i7;
            }
            this.f6762d = i7;
            return i7;
        }
        return i6;
    }

    public final void c(int i6, Object obj) {
        if (this.f6763e) {
            e(this.f6759a + 1);
            int[] iArr = this.f6760b;
            int i7 = this.f6759a;
            iArr[i7] = i6;
            this.f6761c[i7] = obj;
            this.f6759a = i7 + 1;
            return;
        }
        throw new UnsupportedOperationException();
    }

    public final void d(C0862u0 c0862u0) {
        if (this.f6759a != 0) {
            for (int i6 = 0; i6 < this.f6759a; i6++) {
                int i7 = this.f6760b[i6];
                Object obj = this.f6761c[i6];
                int i8 = i7 & 7;
                int i9 = i7 >>> 3;
                if (i8 != 0) {
                    if (i8 != 1) {
                        if (i8 != 2) {
                            if (i8 != 3) {
                                if (i8 == 5) {
                                    ((U) c0862u0.f6906a).w(i9, ((Integer) obj).intValue());
                                } else {
                                    throw new RuntimeException(new C0853p0());
                                }
                            } else {
                                ((U) c0862u0.f6906a).D(i9, 3);
                                ((O0) obj).d(c0862u0);
                                ((U) c0862u0.f6906a).D(i9, 4);
                            }
                        } else {
                            ((U) c0862u0.f6906a).v(i9, (T) obj);
                        }
                    } else {
                        ((U) c0862u0.f6906a).y(((Long) obj).longValue(), i9);
                    }
                } else {
                    ((U) c0862u0.f6906a).G(((Long) obj).longValue(), i9);
                }
            }
        }
    }

    public final void e(int i6) {
        int[] iArr = this.f6760b;
        if (i6 > iArr.length) {
            int i7 = this.f6759a;
            int i8 = (i7 / 2) + i7;
            if (i8 >= i6) {
                i6 = i8;
            }
            if (i6 < 8) {
                i6 = 8;
            }
            this.f6760b = Arrays.copyOf(iArr, i6);
            this.f6761c = Arrays.copyOf(this.f6761c, i6);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof O0)) {
            return false;
        }
        O0 o02 = (O0) obj;
        int i6 = this.f6759a;
        if (i6 == o02.f6759a) {
            int[] iArr = this.f6760b;
            int[] iArr2 = o02.f6760b;
            int i7 = 0;
            while (true) {
                if (i7 < i6) {
                    if (iArr[i7] != iArr2[i7]) {
                        break;
                    }
                    i7++;
                } else {
                    Object[] objArr = this.f6761c;
                    Object[] objArr2 = o02.f6761c;
                    int i8 = this.f6759a;
                    for (int i9 = 0; i9 < i8; i9++) {
                        if (objArr[i9].equals(objArr2[i9])) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6 = this.f6759a;
        int i7 = i6 + 527;
        int[] iArr = this.f6760b;
        int i8 = 17;
        int i9 = 17;
        for (int i10 = 0; i10 < i6; i10++) {
            i9 = (i9 * 31) + iArr[i10];
        }
        int i11 = ((i7 * 31) + i9) * 31;
        Object[] objArr = this.f6761c;
        int i12 = this.f6759a;
        for (int i13 = 0; i13 < i12; i13++) {
            i8 = (i8 * 31) + objArr[i13].hashCode();
        }
        return i11 + i8;
    }
}
