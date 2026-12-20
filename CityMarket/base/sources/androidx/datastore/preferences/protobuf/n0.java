package androidx.datastore.preferences.protobuf;

import java.util.Arrays;

/* JADX INFO: compiled from: UnknownFieldSetLite.java */
/* JADX INFO: loaded from: classes.dex */
public final class n0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final n0 f14788f = new n0(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f14790b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f14791c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f14792d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f14793e;

    private n0() {
        this(0, new int[8], new Object[8], true);
    }

    private n0(int i10, int[] iArr, Object[] objArr, boolean z10) {
        this.f14792d = -1;
        this.f14789a = i10;
        this.f14790b = iArr;
        this.f14791c = objArr;
        this.f14793e = z10;
    }

    public static n0 c(n0 n0Var, n0 n0Var2) {
        int i10 = n0Var.f14789a + n0Var2.f14789a;
        int[] iArrCopyOf = Arrays.copyOf(n0Var.f14790b, i10);
        System.arraycopy(n0Var2.f14790b, 0, iArrCopyOf, n0Var.f14789a, n0Var2.f14789a);
        Object[] objArrCopyOf = Arrays.copyOf(n0Var.f14791c, i10);
        System.arraycopy(n0Var2.f14791c, 0, objArrCopyOf, n0Var.f14789a, n0Var2.f14789a);
        return new n0(i10, iArrCopyOf, objArrCopyOf, true);
    }

    public static n0 d() {
        return new n0();
    }

    public final void a(int i10) {
        int[] iArr = this.f14790b;
        if (i10 > iArr.length) {
            int i11 = this.f14789a;
            int i12 = (i11 / 2) + i11;
            if (i12 >= i10) {
                i10 = i12;
            }
            if (i10 < 8) {
                i10 = 8;
            }
            this.f14790b = Arrays.copyOf(iArr, i10);
            this.f14791c = Arrays.copyOf(this.f14791c, i10);
        }
    }

    public final int b() {
        int iY;
        int i10 = this.f14792d;
        if (i10 != -1) {
            return i10;
        }
        int iB = 0;
        for (int i11 = 0; i11 < this.f14789a; i11++) {
            int i12 = this.f14790b[i11];
            int i13 = i12 >>> 3;
            int i14 = i12 & 7;
            if (i14 == 0) {
                iY = AbstractC1450l.y(i13, ((Long) this.f14791c[i11]).longValue());
            } else if (i14 == 1) {
                ((Long) this.f14791c[i11]).getClass();
                iY = AbstractC1450l.h(i13);
            } else if (i14 != 2) {
                if (i14 == 3) {
                    iB = ((n0) this.f14791c[i11]).b() + (AbstractC1450l.v(i13) * 2) + iB;
                } else {
                    if (i14 != 5) {
                        throw new IllegalStateException(A.b());
                    }
                    ((Integer) this.f14791c[i11]).getClass();
                    iY = AbstractC1450l.g(i13);
                }
            } else {
                iY = AbstractC1450l.c(i13, (AbstractC1447i) this.f14791c[i11]);
            }
            iB = iY + iB;
        }
        this.f14792d = iB;
        return iB;
    }

    public final void e(int i10, Object obj) {
        if (!this.f14793e) {
            throw new UnsupportedOperationException();
        }
        a(this.f14789a + 1);
        int[] iArr = this.f14790b;
        int i11 = this.f14789a;
        iArr[i11] = i10;
        this.f14791c[i11] = obj;
        this.f14789a = i11 + 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof n0)) {
            return false;
        }
        n0 n0Var = (n0) obj;
        int i10 = this.f14789a;
        if (i10 == n0Var.f14789a) {
            int[] iArr = this.f14790b;
            int[] iArr2 = n0Var.f14790b;
            for (int i11 = 0; i11 < i10; i11++) {
                if (iArr[i11] == iArr2[i11]) {
                }
            }
            Object[] objArr = this.f14791c;
            Object[] objArr2 = n0Var.f14791c;
            int i12 = this.f14789a;
            for (int i13 = 0; i13 < i12; i13++) {
                if (objArr[i13].equals(objArr2[i13])) {
                }
            }
            return true;
        }
        return false;
    }

    public final void f(Writer writer) {
        if (this.f14789a == 0) {
            return;
        }
        C1451m c1451m = (C1451m) writer;
        c1451m.getClass();
        Writer.FieldOrder fieldOrder = Writer.FieldOrder.ASCENDING;
        for (int i10 = 0; i10 < this.f14789a; i10++) {
            int i11 = this.f14790b[i10];
            Object obj = this.f14791c[i10];
            int i12 = i11 >>> 3;
            int i13 = i11 & 7;
            if (i13 == 0) {
                c1451m.k(i12, ((Long) obj).longValue());
            } else if (i13 == 1) {
                c1451m.g(i12, ((Long) obj).longValue());
            } else if (i13 == 2) {
                c1451m.c(i12, (AbstractC1447i) obj);
            } else if (i13 == 3) {
                c1451m.getClass();
                Writer.FieldOrder fieldOrder2 = Writer.FieldOrder.ASCENDING;
                AbstractC1450l abstractC1450l = c1451m.f14785a;
                abstractC1450l.S(i12, 3);
                ((n0) obj).f(writer);
                abstractC1450l.S(i12, 4);
            } else {
                if (i13 != 5) {
                    throw new RuntimeException(A.b());
                }
                c1451m.f(i12, ((Integer) obj).intValue());
            }
        }
    }

    public final int hashCode() {
        int i10 = this.f14789a;
        int i11 = (527 + i10) * 31;
        int[] iArr = this.f14790b;
        int iHashCode = 17;
        int i12 = 17;
        for (int i13 = 0; i13 < i10; i13++) {
            i12 = (i12 * 31) + iArr[i13];
        }
        int i14 = (i11 + i12) * 31;
        Object[] objArr = this.f14791c;
        int i15 = this.f14789a;
        for (int i16 = 0; i16 < i15; i16++) {
            iHashCode = (iHashCode * 31) + objArr[i16].hashCode();
        }
        return i14 + iHashCode;
    }
}
