package com.google.android.gms.internal.measurement;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class T0 {

    /* renamed from: f, reason: collision with root package name */
    public static final T0 f7121f = new T0(0, new int[0], new Object[0], false);

    /* renamed from: a, reason: collision with root package name */
    public int f7122a;

    /* renamed from: b, reason: collision with root package name */
    public int[] f7123b;

    /* renamed from: c, reason: collision with root package name */
    public Object[] f7124c;

    /* renamed from: d, reason: collision with root package name */
    public int f7125d = -1;

    /* renamed from: e, reason: collision with root package name */
    public boolean f7126e;

    public T0(int i5, int[] iArr, Object[] objArr, boolean z2) {
        this.f7122a = i5;
        this.f7123b = iArr;
        this.f7124c = objArr;
        this.f7126e = z2;
    }

    public static T0 a() {
        return new T0(0, new int[8], new Object[8], true);
    }

    public final void b(P2 p22) {
        if (this.f7122a != 0) {
            for (int i5 = 0; i5 < this.f7122a; i5++) {
                int i6 = this.f7123b[i5];
                Object obj = this.f7124c[i5];
                int i7 = i6 & 7;
                int i8 = i6 >>> 3;
                if (i7 == 0) {
                    ((AbstractC0773a0) p22.f7075T).v(i8, ((Long) obj).longValue());
                } else if (i7 == 1) {
                    ((AbstractC0773a0) p22.f7075T).w(i8, ((Long) obj).longValue());
                } else if (i7 == 2) {
                    ((AbstractC0773a0) p22.f7075T).z(i8, (U) obj);
                } else if (i7 == 3) {
                    ((AbstractC0773a0) p22.f7075T).r(i8, 3);
                    ((T0) obj).b(p22);
                    ((AbstractC0773a0) p22.f7075T).r(i8, 4);
                } else {
                    if (i7 != 5) {
                        throw new RuntimeException(new C0965u0());
                    }
                    ((AbstractC0773a0) p22.f7075T).u(i8, ((Integer) obj).intValue());
                }
            }
        }
    }

    public final int c() {
        int p6;
        int q2;
        int p7;
        int i5 = this.f7125d;
        if (i5 != -1) {
            return i5;
        }
        int i6 = 0;
        for (int i7 = 0; i7 < this.f7122a; i7++) {
            int i8 = this.f7123b[i7];
            int i9 = i8 >>> 3;
            int i10 = i8 & 7;
            if (i10 != 0) {
                if (i10 == 1) {
                    ((Long) this.f7124c[i7]).getClass();
                    p7 = AbstractC0773a0.p(i9 << 3) + 8;
                } else if (i10 == 2) {
                    int i11 = i9 << 3;
                    U u3 = (U) this.f7124c[i7];
                    int p8 = AbstractC0773a0.p(i11);
                    int b2 = u3.b();
                    i6 = android.support.v4.media.session.a.u(b2, b2, p8, i6);
                } else if (i10 == 3) {
                    int p9 = AbstractC0773a0.p(i9 << 3);
                    p6 = p9 + p9;
                    q2 = ((T0) this.f7124c[i7]).c();
                } else {
                    if (i10 != 5) {
                        throw new IllegalStateException(new C0965u0());
                    }
                    ((Integer) this.f7124c[i7]).getClass();
                    p7 = AbstractC0773a0.p(i9 << 3) + 4;
                }
                i6 = p7 + i6;
            } else {
                int i12 = i9 << 3;
                long longValue = ((Long) this.f7124c[i7]).longValue();
                p6 = AbstractC0773a0.p(i12);
                q2 = AbstractC0773a0.q(longValue);
            }
            i6 = q2 + p6 + i6;
        }
        this.f7125d = i6;
        return i6;
    }

    public final void d(int i5, Object obj) {
        if (!this.f7126e) {
            throw new UnsupportedOperationException();
        }
        e(this.f7122a + 1);
        int[] iArr = this.f7123b;
        int i6 = this.f7122a;
        iArr[i6] = i5;
        this.f7124c[i6] = obj;
        this.f7122a = i6 + 1;
    }

    public final void e(int i5) {
        int[] iArr = this.f7123b;
        if (i5 > iArr.length) {
            int i6 = this.f7122a;
            int i7 = (i6 / 2) + i6;
            if (i7 >= i5) {
                i5 = i7;
            }
            if (i5 < 8) {
                i5 = 8;
            }
            this.f7123b = Arrays.copyOf(iArr, i5);
            this.f7124c = Arrays.copyOf(this.f7124c, i5);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof T0)) {
            return false;
        }
        T0 t02 = (T0) obj;
        int i5 = this.f7122a;
        if (i5 == t02.f7122a) {
            int[] iArr = this.f7123b;
            int[] iArr2 = t02.f7123b;
            int i6 = 0;
            while (true) {
                if (i6 >= i5) {
                    Object[] objArr = this.f7124c;
                    Object[] objArr2 = t02.f7124c;
                    int i7 = this.f7122a;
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

    public final int hashCode() {
        int i5 = this.f7122a;
        int i6 = i5 + 527;
        int[] iArr = this.f7123b;
        int i7 = 17;
        int i8 = 17;
        for (int i9 = 0; i9 < i5; i9++) {
            i8 = (i8 * 31) + iArr[i9];
        }
        int i10 = ((i6 * 31) + i8) * 31;
        Object[] objArr = this.f7124c;
        int i11 = this.f7122a;
        for (int i12 = 0; i12 < i11; i12++) {
            i7 = (i7 * 31) + objArr[i12].hashCode();
        }
        return i10 + i7;
    }
}
