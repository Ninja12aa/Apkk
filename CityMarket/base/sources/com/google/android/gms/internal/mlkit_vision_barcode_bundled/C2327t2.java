package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.t2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2327t2 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C2327t2 f19323f = new C2327t2(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f19324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f19325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f19326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f19327d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f19328e;

    private C2327t2() {
        this(0, new int[8], new Object[8], true);
    }

    private C2327t2(int i10, int[] iArr, Object[] objArr, boolean z10) {
        this.f19327d = -1;
        this.f19324a = i10;
        this.f19325b = iArr;
        this.f19326c = objArr;
        this.f19328e = z10;
    }

    public static C2327t2 b(C2327t2 c2327t2, C2327t2 c2327t3) {
        int i10 = c2327t2.f19324a + c2327t3.f19324a;
        int[] iArrCopyOf = Arrays.copyOf(c2327t2.f19325b, i10);
        System.arraycopy(c2327t3.f19325b, 0, iArrCopyOf, c2327t2.f19324a, c2327t3.f19324a);
        Object[] objArrCopyOf = Arrays.copyOf(c2327t2.f19326c, i10);
        System.arraycopy(c2327t3.f19326c, 0, objArrCopyOf, c2327t2.f19324a, c2327t3.f19324a);
        return new C2327t2(i10, iArrCopyOf, objArrCopyOf, true);
    }

    public static C2327t2 c() {
        return new C2327t2(0, new int[8], new Object[8], true);
    }

    public final int a() {
        int iA;
        int iB;
        int iA2;
        int i10 = this.f19327d;
        if (i10 != -1) {
            return i10;
        }
        int iA3 = 0;
        for (int i11 = 0; i11 < this.f19324a; i11++) {
            int i12 = this.f19325b[i11];
            int i13 = i12 >>> 3;
            int i14 = i12 & 7;
            if (i14 != 0) {
                if (i14 != 1) {
                    if (i14 == 2) {
                        int i15 = i13 << 3;
                        H0 h10 = (H0) this.f19326c[i11];
                        int iA4 = P0.a(i15);
                        int iE = h10.e();
                        iA3 = P0.a(iE) + iE + iA4 + iA3;
                    } else if (i14 == 3) {
                        int iA5 = P0.a(i13 << 3);
                        iA = iA5 + iA5;
                        iB = ((C2327t2) this.f19326c[i11]).a();
                    } else {
                        if (i14 != 5) {
                            throw new IllegalStateException(new C2316r1("Protocol message tag had invalid wire type."));
                        }
                        ((Integer) this.f19326c[i11]).getClass();
                        iA2 = P0.a(i13 << 3) + 4;
                    }
                } else {
                    ((Long) this.f19326c[i11]).getClass();
                    iA2 = P0.a(i13 << 3) + 8;
                }
                iA3 = iA2 + iA3;
            } else {
                int i16 = i13 << 3;
                long jLongValue = ((Long) this.f19326c[i11]).longValue();
                iA = P0.a(i16);
                iB = P0.b(jLongValue);
            }
            iA3 = iB + iA + iA3;
        }
        this.f19327d = iA3;
        return iA3;
    }

    public final void d(int i10, Object obj) {
        if (!this.f19328e) {
            throw new UnsupportedOperationException();
        }
        f(this.f19324a + 1);
        int[] iArr = this.f19325b;
        int i11 = this.f19324a;
        iArr[i11] = i10;
        this.f19326c[i11] = obj;
        this.f19324a = i11 + 1;
    }

    public final void e(F2 f10) {
        if (this.f19324a != 0) {
            for (int i10 = 0; i10 < this.f19324a; i10++) {
                int i11 = this.f19325b[i10];
                Object obj = this.f19326c[i10];
                int i12 = i11 & 7;
                int i13 = i11 >>> 3;
                if (i12 == 0) {
                    ((Q0) f10).q(i13, ((Long) obj).longValue());
                } else if (i12 == 1) {
                    ((Q0) f10).m(i13, ((Long) obj).longValue());
                } else if (i12 == 2) {
                    ((Q0) f10).h(i13, (H0) obj);
                } else if (i12 == 3) {
                    Q0 q10 = (Q0) f10;
                    q10.f19162a.p(i13, 3);
                    ((C2327t2) obj).e(f10);
                    q10.f19162a.p(i13, 4);
                } else {
                    if (i12 != 5) {
                        throw new RuntimeException(new C2316r1("Protocol message tag had invalid wire type."));
                    }
                    ((Q0) f10).l(i13, ((Integer) obj).intValue());
                }
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C2327t2)) {
            return false;
        }
        C2327t2 c2327t2 = (C2327t2) obj;
        int i10 = this.f19324a;
        if (i10 == c2327t2.f19324a) {
            int[] iArr = this.f19325b;
            int[] iArr2 = c2327t2.f19325b;
            for (int i11 = 0; i11 < i10; i11++) {
                if (iArr[i11] == iArr2[i11]) {
                }
            }
            Object[] objArr = this.f19326c;
            Object[] objArr2 = c2327t2.f19326c;
            int i12 = this.f19324a;
            for (int i13 = 0; i13 < i12; i13++) {
                if (objArr[i13].equals(objArr2[i13])) {
                }
            }
            return true;
        }
        return false;
    }

    public final void f(int i10) {
        int[] iArr = this.f19325b;
        if (i10 > iArr.length) {
            int i11 = this.f19324a;
            int i12 = (i11 / 2) + i11;
            if (i12 >= i10) {
                i10 = i12;
            }
            if (i10 < 8) {
                i10 = 8;
            }
            this.f19325b = Arrays.copyOf(iArr, i10);
            this.f19326c = Arrays.copyOf(this.f19326c, i10);
        }
    }

    public final int hashCode() {
        int i10 = this.f19324a;
        int i11 = i10 + 527;
        int[] iArr = this.f19325b;
        int iHashCode = 17;
        int i12 = 17;
        for (int i13 = 0; i13 < i10; i13++) {
            i12 = (i12 * 31) + iArr[i13];
        }
        int i14 = ((i11 * 31) + i12) * 31;
        Object[] objArr = this.f19326c;
        int i15 = this.f19324a;
        for (int i16 = 0; i16 < i15; i16++) {
            iHashCode = (iHashCode * 31) + objArr[i16].hashCode();
        }
        return i14 + iHashCode;
    }
}
