package androidx.datastore.preferences.protobuf;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class f0 {

    /* renamed from: f, reason: collision with root package name */
    public static final f0 f5730f = new f0(0, new int[0], new Object[0], false);

    /* renamed from: a, reason: collision with root package name */
    public int f5731a;

    /* renamed from: b, reason: collision with root package name */
    public int[] f5732b;

    /* renamed from: c, reason: collision with root package name */
    public Object[] f5733c;

    /* renamed from: d, reason: collision with root package name */
    public int f5734d = -1;

    /* renamed from: e, reason: collision with root package name */
    public boolean f5735e;

    public f0(int i5, int[] iArr, Object[] objArr, boolean z2) {
        this.f5731a = i5;
        this.f5732b = iArr;
        this.f5733c = objArr;
        this.f5735e = z2;
    }

    public final void a(int i5) {
        int[] iArr = this.f5732b;
        if (i5 > iArr.length) {
            int i6 = this.f5731a;
            int i7 = (i6 / 2) + i6;
            if (i7 >= i5) {
                i5 = i7;
            }
            if (i5 < 8) {
                i5 = 8;
            }
            this.f5732b = Arrays.copyOf(iArr, i5);
            this.f5733c = Arrays.copyOf(this.f5733c, i5);
        }
    }

    public final int b() {
        int i5;
        int k6;
        int i6;
        int i7 = this.f5734d;
        if (i7 != -1) {
            return i7;
        }
        int i8 = 0;
        for (int i9 = 0; i9 < this.f5731a; i9++) {
            int i10 = this.f5732b[i9];
            int i11 = i10 >>> 3;
            int i12 = i10 & 7;
            if (i12 != 0) {
                if (i12 == 1) {
                    ((Long) this.f5733c[i9]).getClass();
                    i6 = C0632o.i(i11) + 8;
                } else if (i12 == 2) {
                    i6 = C0632o.g(i11, (AbstractC0626i) this.f5733c[i9]);
                } else if (i12 == 3) {
                    i5 = C0632o.i(i11) * 2;
                    k6 = ((f0) this.f5733c[i9]).b();
                } else {
                    if (i12 != 5) {
                        throw new IllegalStateException(C.b());
                    }
                    ((Integer) this.f5733c[i9]).getClass();
                    i6 = C0632o.i(i11) + 4;
                }
                i8 = i6 + i8;
            } else {
                long longValue = ((Long) this.f5733c[i9]).longValue();
                i5 = C0632o.i(i11);
                k6 = C0632o.k(longValue);
            }
            i8 = k6 + i5 + i8;
        }
        this.f5734d = i8;
        return i8;
    }

    public final void c(int i5, Object obj) {
        if (!this.f5735e) {
            throw new UnsupportedOperationException();
        }
        a(this.f5731a + 1);
        int[] iArr = this.f5732b;
        int i6 = this.f5731a;
        iArr[i6] = i5;
        this.f5733c[i6] = obj;
        this.f5731a = i6 + 1;
    }

    public final void d(H h6) {
        if (this.f5731a == 0) {
            return;
        }
        h6.getClass();
        for (int i5 = 0; i5 < this.f5731a; i5++) {
            int i6 = this.f5732b[i5];
            Object obj = this.f5733c[i5];
            int i7 = i6 >>> 3;
            int i8 = i6 & 7;
            C0632o c0632o = (C0632o) h6.f5662a;
            if (i8 == 0) {
                c0632o.E(i7, ((Long) obj).longValue());
            } else if (i8 == 1) {
                c0632o.u(i7, ((Long) obj).longValue());
            } else if (i8 == 2) {
                c0632o.q(i7, (AbstractC0626i) obj);
            } else if (i8 == 3) {
                c0632o.B(i7, 3);
                ((f0) obj).d(h6);
                c0632o.B(i7, 4);
            } else {
                if (i8 != 5) {
                    throw new RuntimeException(C.b());
                }
                c0632o.s(i7, ((Integer) obj).intValue());
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        int i5 = this.f5731a;
        if (i5 == f0Var.f5731a) {
            int[] iArr = this.f5732b;
            int[] iArr2 = f0Var.f5732b;
            int i6 = 0;
            while (true) {
                if (i6 >= i5) {
                    Object[] objArr = this.f5733c;
                    Object[] objArr2 = f0Var.f5733c;
                    int i7 = this.f5731a;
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
        int i5 = this.f5731a;
        int i6 = (527 + i5) * 31;
        int[] iArr = this.f5732b;
        int i7 = 17;
        int i8 = 17;
        for (int i9 = 0; i9 < i5; i9++) {
            i8 = (i8 * 31) + iArr[i9];
        }
        int i10 = (i6 + i8) * 31;
        Object[] objArr = this.f5733c;
        int i11 = this.f5731a;
        for (int i12 = 0; i12 < i11; i12++) {
            i7 = (i7 * 31) + objArr[i12].hashCode();
        }
        return i10 + i7;
    }
}
