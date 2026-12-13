package com.google.protobuf;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class m0 {

    /* renamed from: f, reason: collision with root package name */
    public static final m0 f11374f = new m0(0, new int[0], new Object[0], false);

    /* renamed from: a, reason: collision with root package name */
    public int f11375a;

    /* renamed from: b, reason: collision with root package name */
    public int[] f11376b;

    /* renamed from: c, reason: collision with root package name */
    public Object[] f11377c;

    /* renamed from: d, reason: collision with root package name */
    public int f11378d = -1;

    /* renamed from: e, reason: collision with root package name */
    public boolean f11379e;

    public m0(int i9, int[] iArr, Object[] objArr, boolean z8) {
        this.f11375a = i9;
        this.f11376b = iArr;
        this.f11377c = objArr;
        this.f11379e = z8;
    }

    public static m0 c() {
        return new m0(0, new int[8], new Object[8], true);
    }

    public final void a(int i9) {
        int[] iArr = this.f11376b;
        if (i9 > iArr.length) {
            int i10 = this.f11375a;
            int i11 = (i10 / 2) + i10;
            if (i11 >= i9) {
                i9 = i11;
            }
            if (i9 < 8) {
                i9 = 8;
            }
            this.f11376b = Arrays.copyOf(iArr, i9);
            this.f11377c = Arrays.copyOf(this.f11377c, i9);
        }
    }

    public final int b() {
        int z8;
        int B8;
        int z9;
        int i9 = this.f11378d;
        if (i9 != -1) {
            return i9;
        }
        int i10 = 0;
        for (int i11 = 0; i11 < this.f11375a; i11++) {
            int i12 = this.f11376b[i11];
            int i13 = i12 >>> 3;
            int i14 = i12 & 7;
            if (i14 != 0) {
                if (i14 == 1) {
                    ((Long) this.f11377c[i11]).getClass();
                    z9 = C0627j.z(i13) + 8;
                } else if (i14 == 2) {
                    z9 = C0627j.v(i13, (AbstractC0626i) this.f11377c[i11]);
                } else if (i14 == 3) {
                    z8 = C0627j.z(i13) * 2;
                    B8 = ((m0) this.f11377c[i11]).b();
                } else {
                    if (i14 != 5) {
                        int i15 = F.f11292a;
                        throw new IllegalStateException(new E("Protocol message tag had invalid wire type."));
                    }
                    ((Integer) this.f11377c[i11]).getClass();
                    z9 = C0627j.z(i13) + 4;
                }
                i10 = z9 + i10;
            } else {
                long longValue = ((Long) this.f11377c[i11]).longValue();
                z8 = C0627j.z(i13);
                B8 = C0627j.B(longValue);
            }
            i10 = B8 + z8 + i10;
        }
        this.f11378d = i10;
        return i10;
    }

    public final void d(int i9, Object obj) {
        if (!this.f11379e) {
            throw new UnsupportedOperationException();
        }
        a(this.f11375a + 1);
        int[] iArr = this.f11376b;
        int i10 = this.f11375a;
        iArr[i10] = i9;
        this.f11377c[i10] = obj;
        this.f11375a = i10 + 1;
    }

    public final void e(O o8) {
        if (this.f11375a == 0) {
            return;
        }
        o8.getClass();
        for (int i9 = 0; i9 < this.f11375a; i9++) {
            int i10 = this.f11376b[i9];
            Object obj = this.f11377c[i9];
            int i11 = i10 >>> 3;
            int i12 = i10 & 7;
            C0627j c0627j = (C0627j) o8.f11311a;
            if (i12 == 0) {
                c0627j.N(i11, ((Long) obj).longValue());
            } else if (i12 == 1) {
                c0627j.H(i11, ((Long) obj).longValue());
            } else if (i12 == 2) {
                c0627j.L(i11, 2);
                c0627j.E((AbstractC0626i) obj);
            } else if (i12 == 3) {
                c0627j.L(i11, 3);
                ((m0) obj).e(o8);
                c0627j.L(i11, 4);
            } else {
                if (i12 != 5) {
                    int i13 = F.f11292a;
                    throw new RuntimeException(new E("Protocol message tag had invalid wire type."));
                }
                c0627j.F(i11, ((Integer) obj).intValue());
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof m0)) {
            return false;
        }
        m0 m0Var = (m0) obj;
        int i9 = this.f11375a;
        if (i9 == m0Var.f11375a) {
            int[] iArr = this.f11376b;
            int[] iArr2 = m0Var.f11376b;
            int i10 = 0;
            while (true) {
                if (i10 >= i9) {
                    Object[] objArr = this.f11377c;
                    Object[] objArr2 = m0Var.f11377c;
                    int i11 = this.f11375a;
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
        int i9 = this.f11375a;
        int i10 = (527 + i9) * 31;
        int[] iArr = this.f11376b;
        int i11 = 17;
        int i12 = 17;
        for (int i13 = 0; i13 < i9; i13++) {
            i12 = (i12 * 31) + iArr[i13];
        }
        int i14 = (i10 + i12) * 31;
        Object[] objArr = this.f11377c;
        int i15 = this.f11375a;
        for (int i16 = 0; i16 < i15; i16++) {
            i11 = (i11 * 31) + objArr[i16].hashCode();
        }
        return i14 + i11;
    }
}
