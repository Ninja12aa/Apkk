package com.google.protobuf;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class I0 {

    /* renamed from: f, reason: collision with root package name */
    public static final I0 f8276f = new I0(0, new int[0], new Object[0], false);

    /* renamed from: a, reason: collision with root package name */
    public int f8277a;

    /* renamed from: b, reason: collision with root package name */
    public int[] f8278b;

    /* renamed from: c, reason: collision with root package name */
    public Object[] f8279c;

    /* renamed from: d, reason: collision with root package name */
    public int f8280d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f8281e;

    public I0() {
        this(0, new int[8], new Object[8], true);
    }

    public static I0 e(I0 i02, I0 i03) {
        int i5 = i02.f8277a + i03.f8277a;
        int[] copyOf = Arrays.copyOf(i02.f8278b, i5);
        System.arraycopy(i03.f8278b, 0, copyOf, i02.f8277a, i03.f8277a);
        Object[] copyOf2 = Arrays.copyOf(i02.f8279c, i5);
        System.arraycopy(i03.f8279c, 0, copyOf2, i02.f8277a, i03.f8277a);
        return new I0(i5, copyOf, copyOf2, true);
    }

    public final void a() {
        if (!this.f8281e) {
            throw new UnsupportedOperationException();
        }
    }

    public final void b(int i5) {
        int[] iArr = this.f8278b;
        if (i5 > iArr.length) {
            int i6 = this.f8277a;
            int i7 = (i6 / 2) + i6;
            if (i7 >= i5) {
                i5 = i7;
            }
            if (i5 < 8) {
                i5 = 8;
            }
            this.f8278b = Arrays.copyOf(iArr, i5);
            this.f8279c = Arrays.copyOf(this.f8279c, i5);
        }
    }

    public final int c() {
        int D5;
        int F5;
        int D6;
        int i5 = this.f8280d;
        if (i5 != -1) {
            return i5;
        }
        int i6 = 0;
        for (int i7 = 0; i7 < this.f8277a; i7++) {
            int i8 = this.f8278b[i7];
            int i9 = i8 >>> 3;
            int i10 = i8 & 7;
            if (i10 != 0) {
                if (i10 == 1) {
                    ((Long) this.f8279c[i7]).getClass();
                    D6 = AbstractC1251s.D(i9) + 8;
                } else if (i10 == 2) {
                    D6 = AbstractC1251s.z(i9, (AbstractC1236k) this.f8279c[i7]);
                } else if (i10 == 3) {
                    D5 = AbstractC1251s.D(i9) * 2;
                    F5 = ((I0) this.f8279c[i7]).c();
                } else {
                    if (i10 != 5) {
                        throw new IllegalStateException(X.c());
                    }
                    ((Integer) this.f8279c[i7]).getClass();
                    D6 = AbstractC1251s.D(i9) + 4;
                }
                i6 = D6 + i6;
            } else {
                long longValue = ((Long) this.f8279c[i7]).longValue();
                D5 = AbstractC1251s.D(i9);
                F5 = AbstractC1251s.F(longValue);
            }
            i6 = F5 + D5 + i6;
        }
        this.f8280d = i6;
        return i6;
    }

    public final boolean d(int i5, AbstractC1244o abstractC1244o) {
        int z2;
        a();
        int i6 = i5 >>> 3;
        int i7 = i5 & 7;
        if (i7 == 0) {
            f(i5, Long.valueOf(abstractC1244o.r()));
            return true;
        }
        if (i7 == 1) {
            f(i5, Long.valueOf(abstractC1244o.o()));
            return true;
        }
        if (i7 == 2) {
            f(i5, abstractC1244o.k());
            return true;
        }
        if (i7 != 3) {
            if (i7 == 4) {
                return false;
            }
            if (i7 != 5) {
                throw X.c();
            }
            f(i5, Integer.valueOf(abstractC1244o.n()));
            return true;
        }
        I0 i02 = new I0();
        do {
            z2 = abstractC1244o.z();
            if (z2 == 0) {
                break;
            }
        } while (i02.d(z2, abstractC1244o));
        abstractC1244o.a((i6 << 3) | 4);
        f(i5, i02);
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof I0)) {
            return false;
        }
        I0 i02 = (I0) obj;
        int i5 = this.f8277a;
        if (i5 == i02.f8277a) {
            int[] iArr = this.f8278b;
            int[] iArr2 = i02.f8278b;
            int i6 = 0;
            while (true) {
                if (i6 >= i5) {
                    Object[] objArr = this.f8279c;
                    Object[] objArr2 = i02.f8279c;
                    int i7 = this.f8277a;
                    for (int i8 = 0; i8 < i7; i8++) {
                        if (objArr[i8].equals(objArr2[i8])) {
                        }
                    }
                    return true;
                }
                if (iArr[i6] != iArr2[i6]) {
                    break;
                }
                i6++;
            }
        }
        return false;
    }

    public final void f(int i5, Object obj) {
        a();
        b(this.f8277a + 1);
        int[] iArr = this.f8278b;
        int i6 = this.f8277a;
        iArr[i6] = i5;
        this.f8279c[i6] = obj;
        this.f8277a = i6 + 1;
    }

    public final void g(C1229g0 c1229g0) {
        if (this.f8277a == 0) {
            return;
        }
        c1229g0.getClass();
        for (int i5 = 0; i5 < this.f8277a; i5++) {
            int i6 = this.f8278b[i5];
            Object obj = this.f8279c[i5];
            int i7 = i6 >>> 3;
            int i8 = i6 & 7;
            AbstractC1251s abstractC1251s = (AbstractC1251s) c1229g0.f8348a;
            if (i8 == 0) {
                abstractC1251s.Z(i7, ((Long) obj).longValue());
            } else if (i8 == 1) {
                abstractC1251s.O(i7, ((Long) obj).longValue());
            } else if (i8 == 2) {
                abstractC1251s.K(i7, (AbstractC1236k) obj);
            } else if (i8 == 3) {
                abstractC1251s.W(i7, 3);
                ((I0) obj).g(c1229g0);
                abstractC1251s.W(i7, 4);
            } else {
                if (i8 != 5) {
                    throw new RuntimeException(X.c());
                }
                abstractC1251s.M(i7, ((Integer) obj).intValue());
            }
        }
    }

    public final int hashCode() {
        int i5 = this.f8277a;
        int i6 = (527 + i5) * 31;
        int[] iArr = this.f8278b;
        int i7 = 17;
        int i8 = 17;
        for (int i9 = 0; i9 < i5; i9++) {
            i8 = (i8 * 31) + iArr[i9];
        }
        int i10 = (i6 + i8) * 31;
        Object[] objArr = this.f8279c;
        int i11 = this.f8277a;
        for (int i12 = 0; i12 < i11; i12++) {
            i7 = (i7 * 31) + objArr[i12].hashCode();
        }
        return i10 + i7;
    }

    public I0(int i5, int[] iArr, Object[] objArr, boolean z2) {
        this.f8280d = -1;
        this.f8277a = i5;
        this.f8278b = iArr;
        this.f8279c = objArr;
        this.f8281e = z2;
    }
}
