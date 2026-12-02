package androidx.datastore.preferences.protobuf;

import java.util.Arrays;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class j0 {

    /* renamed from: f, reason: collision with root package name */
    public static final j0 f5930f = new j0(0, new int[0], new Object[0], false);

    /* renamed from: a, reason: collision with root package name */
    public int f5931a;

    /* renamed from: b, reason: collision with root package name */
    public int[] f5932b;

    /* renamed from: c, reason: collision with root package name */
    public Object[] f5933c;

    /* renamed from: d, reason: collision with root package name */
    public int f5934d = -1;

    /* renamed from: e, reason: collision with root package name */
    public boolean f5935e;

    public j0(int i6, int[] iArr, Object[] objArr, boolean z3) {
        this.f5931a = i6;
        this.f5932b = iArr;
        this.f5933c = objArr;
        this.f5935e = z3;
    }

    public final void a(int i6) {
        int[] iArr = this.f5932b;
        if (i6 > iArr.length) {
            int i7 = this.f5931a;
            int i8 = (i7 / 2) + i7;
            if (i8 >= i6) {
                i6 = i8;
            }
            if (i6 < 8) {
                i6 = 8;
            }
            this.f5932b = Arrays.copyOf(iArr, i6);
            this.f5933c = Arrays.copyOf(this.f5933c, i6);
        }
    }

    public final int b() {
        int i6;
        int k6;
        int i7;
        int i8 = this.f5934d;
        if (i8 != -1) {
            return i8;
        }
        int i9 = 0;
        for (int i10 = 0; i10 < this.f5931a; i10++) {
            int i11 = this.f5932b[i10];
            int i12 = i11 >>> 3;
            int i13 = i11 & 7;
            if (i13 != 0) {
                if (i13 != 1) {
                    if (i13 != 2) {
                        if (i13 != 3) {
                            if (i13 == 5) {
                                ((Integer) this.f5933c[i10]).getClass();
                                i7 = C0691n.i(i12) + 4;
                            } else {
                                throw new IllegalStateException(E.b());
                            }
                        } else {
                            i6 = C0691n.i(i12) * 2;
                            k6 = ((j0) this.f5933c[i10]).b();
                        }
                    } else {
                        i7 = C0691n.g(i12, (C0684g) this.f5933c[i10]);
                    }
                } else {
                    ((Long) this.f5933c[i10]).getClass();
                    i7 = C0691n.i(i12) + 8;
                }
                i9 = i7 + i9;
            } else {
                long longValue = ((Long) this.f5933c[i10]).longValue();
                i6 = C0691n.i(i12);
                k6 = C0691n.k(longValue);
            }
            i9 = k6 + i6 + i9;
        }
        this.f5934d = i9;
        return i9;
    }

    public final void c(int i6, Object obj) {
        if (this.f5935e) {
            a(this.f5931a + 1);
            int[] iArr = this.f5932b;
            int i7 = this.f5931a;
            iArr[i7] = i6;
            this.f5933c[i7] = obj;
            this.f5931a = i7 + 1;
            return;
        }
        throw new UnsupportedOperationException();
    }

    public final void d(K k6) {
        if (this.f5931a != 0) {
            k6.getClass();
            C0691n c0691n = (C0691n) k6.f5844a;
            for (int i6 = 0; i6 < this.f5931a; i6++) {
                int i7 = this.f5932b[i6];
                Object obj = this.f5933c[i6];
                int i8 = i7 >>> 3;
                int i9 = i7 & 7;
                if (i9 != 0) {
                    if (i9 != 1) {
                        if (i9 != 2) {
                            if (i9 != 3) {
                                if (i9 == 5) {
                                    c0691n.s(i8, ((Integer) obj).intValue());
                                } else {
                                    throw new RuntimeException(E.b());
                                }
                            } else {
                                c0691n.B(i8, 3);
                                ((j0) obj).d(k6);
                                c0691n.B(i8, 4);
                            }
                        } else {
                            k6.a(i8, (C0684g) obj);
                        }
                    } else {
                        c0691n.u(((Long) obj).longValue(), i8);
                    }
                } else {
                    c0691n.E(((Long) obj).longValue(), i8);
                }
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) obj;
        int i6 = this.f5931a;
        if (i6 == j0Var.f5931a) {
            int[] iArr = this.f5932b;
            int[] iArr2 = j0Var.f5932b;
            int i7 = 0;
            while (true) {
                if (i7 < i6) {
                    if (iArr[i7] != iArr2[i7]) {
                        break;
                    }
                    i7++;
                } else {
                    Object[] objArr = this.f5933c;
                    Object[] objArr2 = j0Var.f5933c;
                    int i8 = this.f5931a;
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
        int i6 = this.f5931a;
        int i7 = (527 + i6) * 31;
        int[] iArr = this.f5932b;
        int i8 = 17;
        int i9 = 17;
        for (int i10 = 0; i10 < i6; i10++) {
            i9 = (i9 * 31) + iArr[i10];
        }
        int i11 = (i7 + i9) * 31;
        Object[] objArr = this.f5933c;
        int i12 = this.f5931a;
        for (int i13 = 0; i13 < i12; i13++) {
            i8 = (i8 * 31) + objArr[i13].hashCode();
        }
        return i11 + i8;
    }
}
