package com.google.android.gms.internal.measurement;

import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class M2 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final M2 f17560f = new M2(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f17561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f17562b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f17563c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f17564d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f17565e;

    private M2() {
        this(0, new int[8], new Object[8], true);
    }

    private M2(int i10, int[] iArr, Object[] objArr, boolean z10) {
        this.f17564d = -1;
        this.f17561a = i10;
        this.f17562b = iArr;
        this.f17563c = objArr;
        this.f17565e = z10;
    }

    public static M2 a() {
        return new M2(0, new int[8], new Object[8], true);
    }

    public static M2 b(M2 m10, M2 m11) {
        int i10 = m10.f17561a + m11.f17561a;
        int[] iArrCopyOf = Arrays.copyOf(m10.f17562b, i10);
        System.arraycopy(m11.f17562b, 0, iArrCopyOf, m10.f17561a, m11.f17561a);
        Object[] objArrCopyOf = Arrays.copyOf(m10.f17563c, i10);
        System.arraycopy(m11.f17563c, 0, objArrCopyOf, m10.f17561a, m11.f17561a);
        return new M2(i10, iArrCopyOf, objArrCopyOf, true);
    }

    public final void c() {
        if (this.f17565e) {
            this.f17565e = false;
        }
    }

    public final void d(C1940x1 c1940x1) {
        if (this.f17561a != 0) {
            for (int i10 = 0; i10 < this.f17561a; i10++) {
                int i11 = this.f17562b[i10];
                Object obj = this.f17563c[i10];
                int i12 = i11 >>> 3;
                int i13 = i11 & 7;
                if (i13 == 0) {
                    c1940x1.f(i12, ((Long) obj).longValue());
                } else if (i13 == 1) {
                    c1940x1.m(i12, ((Long) obj).longValue());
                } else if (i13 == 2) {
                    c1940x1.p(i12, (AbstractC1754m1) obj);
                } else if (i13 == 3) {
                    c1940x1.f18465a.c(i12, 3);
                    ((M2) obj).d(c1940x1);
                    c1940x1.f18465a.c(i12, 4);
                } else {
                    if (i13 != 5) {
                        throw new RuntimeException(new C1586c2("Protocol message tag had invalid wire type."));
                    }
                    c1940x1.n(i12, ((Integer) obj).intValue());
                }
            }
        }
    }

    public final int e() {
        int iNumberOfLeadingZeros;
        int i10 = this.f17564d;
        if (i10 != -1) {
            return i10;
        }
        int iE = 0;
        for (int i11 = 0; i11 < this.f17561a; i11++) {
            int i12 = this.f17562b[i11];
            int i13 = i12 >>> 3;
            int i14 = i12 & 7;
            if (i14 == 0) {
                iNumberOfLeadingZeros = ((352 - (Integer.numberOfLeadingZeros(i13 << 3) * 9)) >>> 6) + ((640 - (Long.numberOfLeadingZeros(((Long) this.f17563c[i11]).longValue()) * 9)) >>> 6);
            } else if (i14 == 1) {
                ((Long) this.f17563c[i11]).getClass();
                iNumberOfLeadingZeros = ((352 - (Integer.numberOfLeadingZeros(i13 << 3) * 9)) >>> 6) + 8;
            } else if (i14 != 2) {
                if (i14 == 3) {
                    int iNumberOfLeadingZeros2 = (352 - (Integer.numberOfLeadingZeros(i13 << 3) * 9)) >>> 6;
                    iE = p246p8.a.e(iNumberOfLeadingZeros2, iNumberOfLeadingZeros2, ((M2) this.f17563c[i11]).e(), iE);
                } else {
                    if (i14 != 5) {
                        throw new IllegalStateException(new C1586c2("Protocol message tag had invalid wire type."));
                    }
                    ((Integer) this.f17563c[i11]).getClass();
                    iNumberOfLeadingZeros = ((352 - (Integer.numberOfLeadingZeros(i13 << 3) * 9)) >>> 6) + 4;
                }
            } else {
                int i15 = i13 << 3;
                AbstractC1754m1 abstractC1754m1 = (AbstractC1754m1) this.f17563c[i11];
                int iNumberOfLeadingZeros3 = Integer.numberOfLeadingZeros(i15) * 9;
                int iC = abstractC1754m1.c();
                iNumberOfLeadingZeros = ((352 - iNumberOfLeadingZeros3) >>> 6) + (androidx.camera.camera2.pipe.internal.j.c(iC, 9, 352) >>> 6) + iC;
            }
            iE = iNumberOfLeadingZeros + iE;
        }
        this.f17564d = iE;
        return iE;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof M2)) {
            return false;
        }
        M2 m10 = (M2) obj;
        int i10 = this.f17561a;
        if (i10 == m10.f17561a) {
            int[] iArr = this.f17562b;
            int[] iArr2 = m10.f17562b;
            for (int i11 = 0; i11 < i10; i11++) {
                if (iArr[i11] == iArr2[i11]) {
                }
            }
            Object[] objArr = this.f17563c;
            Object[] objArr2 = m10.f17563c;
            int i12 = this.f17561a;
            for (int i13 = 0; i13 < i12; i13++) {
                if (objArr[i13].equals(objArr2[i13])) {
                }
            }
            return true;
        }
        return false;
    }

    public final void f(int i10, Object obj) {
        if (!this.f17565e) {
            throw new UnsupportedOperationException();
        }
        g(this.f17561a + 1);
        int[] iArr = this.f17562b;
        int i11 = this.f17561a;
        iArr[i11] = i10;
        this.f17563c[i11] = obj;
        this.f17561a = i11 + 1;
    }

    public final void g(int i10) {
        int[] iArr = this.f17562b;
        if (i10 > iArr.length) {
            int i11 = this.f17561a;
            int i12 = (i11 / 2) + i11;
            if (i12 >= i10) {
                i10 = i12;
            }
            if (i10 < 8) {
                i10 = 8;
            }
            this.f17562b = Arrays.copyOf(iArr, i10);
            this.f17563c = Arrays.copyOf(this.f17563c, i10);
        }
    }

    public final int hashCode() {
        int i10 = this.f17561a;
        int i11 = i10 + 527;
        int[] iArr = this.f17562b;
        int iHashCode = 17;
        int i12 = 17;
        for (int i13 = 0; i13 < i10; i13++) {
            i12 = (i12 * 31) + iArr[i13];
        }
        int i14 = ((i11 * 31) + i12) * 31;
        Object[] objArr = this.f17563c;
        int i15 = this.f17561a;
        for (int i16 = 0; i16 < i15; i16++) {
            iHashCode = (iHashCode * 31) + objArr[i16].hashCode();
        }
        return i14 + iHashCode;
    }
}
