package androidx.datastore.preferences.protobuf;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class e0 {

    /* renamed from: f, reason: collision with root package name */
    public static final e0 f8946f = new e0(0, new int[0], new Object[0], false);

    /* renamed from: a, reason: collision with root package name */
    public int f8947a;

    /* renamed from: b, reason: collision with root package name */
    public int[] f8948b;

    /* renamed from: c, reason: collision with root package name */
    public Object[] f8949c;

    /* renamed from: d, reason: collision with root package name */
    public int f8950d = -1;

    /* renamed from: e, reason: collision with root package name */
    public boolean f8951e;

    public e0(int i9, int[] iArr, Object[] objArr, boolean z8) {
        this.f8947a = i9;
        this.f8948b = iArr;
        this.f8949c = objArr;
        this.f8951e = z8;
    }

    public final void a(int i9) {
        int[] iArr = this.f8948b;
        if (i9 > iArr.length) {
            int i10 = this.f8947a;
            int i11 = (i10 / 2) + i10;
            if (i11 >= i9) {
                i9 = i11;
            }
            if (i9 < 8) {
                i9 = 8;
            }
            this.f8948b = Arrays.copyOf(iArr, i9);
            this.f8949c = Arrays.copyOf(this.f8949c, i9);
        }
    }

    public final int b() {
        int L8;
        int N8;
        int L9;
        int i9 = this.f8950d;
        if (i9 != -1) {
            return i9;
        }
        int i10 = 0;
        for (int i11 = 0; i11 < this.f8947a; i11++) {
            int i12 = this.f8948b[i11];
            int i13 = i12 >>> 3;
            int i14 = i12 & 7;
            if (i14 != 0) {
                if (i14 == 1) {
                    ((Long) this.f8949c[i11]).getClass();
                    L9 = C0378n.L(i13) + 8;
                } else if (i14 == 2) {
                    L9 = C0378n.J(i13, (AbstractC0373i) this.f8949c[i11]);
                } else if (i14 == 3) {
                    L8 = C0378n.L(i13) * 2;
                    N8 = ((e0) this.f8949c[i11]).b();
                } else {
                    if (i14 != 5) {
                        throw new IllegalStateException(B.b());
                    }
                    ((Integer) this.f8949c[i11]).getClass();
                    L9 = C0378n.L(i13) + 4;
                }
                i10 = L9 + i10;
            } else {
                long longValue = ((Long) this.f8949c[i11]).longValue();
                L8 = C0378n.L(i13);
                N8 = C0378n.N(longValue);
            }
            i10 = N8 + L8 + i10;
        }
        this.f8950d = i10;
        return i10;
    }

    public final void c(int i9, Object obj) {
        if (!this.f8951e) {
            throw new UnsupportedOperationException();
        }
        a(this.f8947a + 1);
        int[] iArr = this.f8948b;
        int i10 = this.f8947a;
        iArr[i10] = i9;
        this.f8949c[i10] = obj;
        this.f8947a = i10 + 1;
    }

    public final void d(G g2) {
        if (this.f8947a == 0) {
            return;
        }
        g2.getClass();
        for (int i9 = 0; i9 < this.f8947a; i9++) {
            int i10 = this.f8948b[i9];
            Object obj = this.f8949c[i9];
            int i11 = i10 >>> 3;
            int i12 = i10 & 7;
            C0378n c0378n = (C0378n) g2.f8881a;
            if (i12 == 0) {
                c0378n.h0(i11, ((Long) obj).longValue());
            } else if (i12 == 1) {
                c0378n.X(i11, ((Long) obj).longValue());
            } else if (i12 == 2) {
                c0378n.T(i11, (AbstractC0373i) obj);
            } else if (i12 == 3) {
                c0378n.e0(i11, 3);
                ((e0) obj).d(g2);
                c0378n.e0(i11, 4);
            } else {
                if (i12 != 5) {
                    throw new RuntimeException(B.b());
                }
                c0378n.V(i11, ((Integer) obj).intValue());
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        int i9 = this.f8947a;
        if (i9 == e0Var.f8947a) {
            int[] iArr = this.f8948b;
            int[] iArr2 = e0Var.f8948b;
            int i10 = 0;
            while (true) {
                if (i10 >= i9) {
                    Object[] objArr = this.f8949c;
                    Object[] objArr2 = e0Var.f8949c;
                    int i11 = this.f8947a;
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
        int i9 = this.f8947a;
        int i10 = (527 + i9) * 31;
        int[] iArr = this.f8948b;
        int i11 = 17;
        int i12 = 17;
        for (int i13 = 0; i13 < i9; i13++) {
            i12 = (i12 * 31) + iArr[i13];
        }
        int i14 = (i10 + i12) * 31;
        Object[] objArr = this.f8949c;
        int i15 = this.f8947a;
        for (int i16 = 0; i16 < i15; i16++) {
            i11 = (i11 * 31) + objArr[i16].hashCode();
        }
        return i14 + i11;
    }
}
