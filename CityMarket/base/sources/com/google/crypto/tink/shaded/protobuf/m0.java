package com.google.crypto.tink.shaded.protobuf;

import java.util.Arrays;

/* JADX INFO: compiled from: UnknownFieldSetLite.java */
/* JADX INFO: loaded from: classes.dex */
public final class m0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final m0 f21352f = new m0(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f21354b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f21355c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f21356d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f21357e;

    private m0() {
        this(0, new int[8], new Object[8], true);
    }

    private m0(int i10, int[] iArr, Object[] objArr, boolean z10) {
        this.f21356d = -1;
        this.f21353a = i10;
        this.f21354b = iArr;
        this.f21355c = objArr;
        this.f21357e = z10;
    }

    public static m0 c(m0 m0Var, m0 m0Var2) {
        int i10 = m0Var.f21353a + m0Var2.f21353a;
        int[] iArrCopyOf = Arrays.copyOf(m0Var.f21354b, i10);
        System.arraycopy(m0Var2.f21354b, 0, iArrCopyOf, m0Var.f21353a, m0Var2.f21353a);
        Object[] objArrCopyOf = Arrays.copyOf(m0Var.f21355c, i10);
        System.arraycopy(m0Var2.f21355c, 0, objArrCopyOf, m0Var.f21353a, m0Var2.f21353a);
        return new m0(i10, iArrCopyOf, objArrCopyOf, true);
    }

    public static m0 d() {
        return new m0();
    }

    public final void a(int i10) {
        int[] iArr = this.f21354b;
        if (i10 > iArr.length) {
            int i11 = this.f21353a;
            int i12 = (i11 / 2) + i11;
            if (i12 >= i10) {
                i10 = i12;
            }
            if (i10 < 8) {
                i10 = 8;
            }
            this.f21354b = Arrays.copyOf(iArr, i10);
            this.f21355c = Arrays.copyOf(this.f21355c, i10);
        }
    }

    public final int b() {
        int iX;
        int i10 = this.f21356d;
        if (i10 != -1) {
            return i10;
        }
        int iB = 0;
        for (int i11 = 0; i11 < this.f21353a; i11++) {
            int i12 = this.f21354b[i11];
            int i13 = i12 >>> 3;
            int i14 = i12 & 7;
            if (i14 == 0) {
                iX = AbstractC2419l.x(i13, ((Long) this.f21355c[i11]).longValue());
            } else if (i14 == 1) {
                ((Long) this.f21355c[i11]).getClass();
                iX = AbstractC2419l.g(i13);
            } else if (i14 != 2) {
                if (i14 == 3) {
                    iB = ((m0) this.f21355c[i11]).b() + (AbstractC2419l.u(i13) * 2) + iB;
                } else {
                    if (i14 != 5) {
                        throw new IllegalStateException(A.c());
                    }
                    ((Integer) this.f21355c[i11]).getClass();
                    iX = AbstractC2419l.f(i13);
                }
            } else {
                iX = AbstractC2419l.b(i13, (AbstractC2416i) this.f21355c[i11]);
            }
            iB = iX + iB;
        }
        this.f21356d = iB;
        return iB;
    }

    public final void e(int i10, Object obj) {
        if (!this.f21357e) {
            throw new UnsupportedOperationException();
        }
        a(this.f21353a + 1);
        int[] iArr = this.f21354b;
        int i11 = this.f21353a;
        iArr[i11] = i10;
        this.f21355c[i11] = obj;
        this.f21353a = i11 + 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof m0)) {
            return false;
        }
        m0 m0Var = (m0) obj;
        int i10 = this.f21353a;
        if (i10 == m0Var.f21353a) {
            int[] iArr = this.f21354b;
            int[] iArr2 = m0Var.f21354b;
            for (int i11 = 0; i11 < i10; i11++) {
                if (iArr[i11] == iArr2[i11]) {
                }
            }
            Object[] objArr = this.f21355c;
            Object[] objArr2 = m0Var.f21355c;
            int i12 = this.f21353a;
            for (int i13 = 0; i13 < i12; i13++) {
                if (objArr[i13].equals(objArr2[i13])) {
                }
            }
            return true;
        }
        return false;
    }

    public final void f(Writer writer) {
        if (this.f21353a == 0) {
            return;
        }
        C2420m c2420m = (C2420m) writer;
        c2420m.getClass();
        Writer.FieldOrder fieldOrder = Writer.FieldOrder.ASCENDING;
        for (int i10 = 0; i10 < this.f21353a; i10++) {
            int i11 = this.f21354b[i10];
            Object obj = this.f21355c[i10];
            int i12 = i11 >>> 3;
            int i13 = i11 & 7;
            if (i13 == 0) {
                c2420m.k(i12, ((Long) obj).longValue());
            } else if (i13 == 1) {
                c2420m.g(i12, ((Long) obj).longValue());
            } else if (i13 == 2) {
                c2420m.c(i12, (AbstractC2416i) obj);
            } else if (i13 == 3) {
                c2420m.getClass();
                Writer.FieldOrder fieldOrder2 = Writer.FieldOrder.ASCENDING;
                AbstractC2419l abstractC2419l = c2420m.f21351a;
                abstractC2419l.P(i12, 3);
                ((m0) obj).f(writer);
                abstractC2419l.P(i12, 4);
            } else {
                if (i13 != 5) {
                    throw new RuntimeException(A.c());
                }
                c2420m.f(i12, ((Integer) obj).intValue());
            }
        }
    }

    public final int hashCode() {
        int i10 = this.f21353a;
        int i11 = (527 + i10) * 31;
        int[] iArr = this.f21354b;
        int iHashCode = 17;
        int i12 = 17;
        for (int i13 = 0; i13 < i10; i13++) {
            i12 = (i12 * 31) + iArr[i13];
        }
        int i14 = (i11 + i12) * 31;
        Object[] objArr = this.f21355c;
        int i15 = this.f21353a;
        for (int i16 = 0; i16 < i15; i16++) {
            iHashCode = (iHashCode * 31) + objArr[i16].hashCode();
        }
        return i14 + iHashCode;
    }
}
