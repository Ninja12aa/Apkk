package com.google.crypto.tink.shaded.protobuf;

import java.util.Arrays;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class l0 {

    /* renamed from: f, reason: collision with root package name */
    public static final l0 f7048f = new l0(0, new int[0], new Object[0], false);

    /* renamed from: a, reason: collision with root package name */
    public int f7049a;

    /* renamed from: b, reason: collision with root package name */
    public int[] f7050b;

    /* renamed from: c, reason: collision with root package name */
    public Object[] f7051c;

    /* renamed from: d, reason: collision with root package name */
    public int f7052d = -1;

    /* renamed from: e, reason: collision with root package name */
    public boolean f7053e;

    public l0(int i6, int[] iArr, Object[] objArr, boolean z3) {
        this.f7049a = i6;
        this.f7050b = iArr;
        this.f7051c = objArr;
        this.f7053e = z3;
    }

    public static l0 c() {
        return new l0(0, new int[8], new Object[8], true);
    }

    public final void a(int i6) {
        int[] iArr = this.f7050b;
        if (i6 > iArr.length) {
            int i7 = this.f7049a;
            int i8 = (i7 / 2) + i7;
            if (i8 >= i6) {
                i6 = i8;
            }
            if (i6 < 8) {
                i6 = 8;
            }
            this.f7050b = Arrays.copyOf(iArr, i6);
            this.f7051c = Arrays.copyOf(this.f7051c, i6);
        }
    }

    public final int b() {
        int h6;
        int j;
        int d6;
        int i6 = this.f7052d;
        if (i6 != -1) {
            return i6;
        }
        int i7 = 0;
        for (int i8 = 0; i8 < this.f7049a; i8++) {
            int i9 = this.f7050b[i8];
            int i10 = i9 >>> 3;
            int i11 = i9 & 7;
            if (i11 != 0) {
                if (i11 != 1) {
                    if (i11 != 2) {
                        if (i11 != 3) {
                            if (i11 == 5) {
                                ((Integer) this.f7051c[i8]).getClass();
                                d6 = C0884l.c(i10);
                            } else {
                                throw new IllegalStateException(G.c());
                            }
                        } else {
                            h6 = C0884l.h(i10) * 2;
                            j = ((l0) this.f7051c[i8]).b();
                        }
                    } else {
                        d6 = C0884l.a(i10, (AbstractC0880h) this.f7051c[i8]);
                    }
                } else {
                    ((Long) this.f7051c[i8]).getClass();
                    d6 = C0884l.d(i10);
                }
                i7 = d6 + i7;
            } else {
                long longValue = ((Long) this.f7051c[i8]).longValue();
                h6 = C0884l.h(i10);
                j = C0884l.j(longValue);
            }
            i7 = j + h6 + i7;
        }
        this.f7052d = i7;
        return i7;
    }

    public final void d(int i6, Object obj) {
        if (this.f7053e) {
            a(this.f7049a + 1);
            int[] iArr = this.f7050b;
            int i7 = this.f7049a;
            iArr[i7] = i6;
            this.f7051c[i7] = obj;
            this.f7049a = i7 + 1;
            return;
        }
        throw new UnsupportedOperationException();
    }

    public final void e(P p6) {
        if (this.f7049a != 0) {
            p6.getClass();
            for (int i6 = 0; i6 < this.f7049a; i6++) {
                int i7 = this.f7050b[i6];
                Object obj = this.f7051c[i6];
                int i8 = i7 >>> 3;
                int i9 = i7 & 7;
                if (i9 != 0) {
                    if (i9 != 1) {
                        if (i9 != 2) {
                            if (i9 != 3) {
                                if (i9 == 5) {
                                    p6.e(i8, ((Integer) obj).intValue());
                                } else {
                                    throw new RuntimeException(G.c());
                                }
                            } else {
                                C0884l c0884l = (C0884l) p6.f6974a;
                                c0884l.r(i8, 3);
                                ((l0) obj).e(p6);
                                c0884l.r(i8, 4);
                            }
                        } else {
                            p6.b(i8, (AbstractC0880h) obj);
                        }
                    } else {
                        p6.f(((Long) obj).longValue(), i8);
                    }
                } else {
                    p6.j(((Long) obj).longValue(), i8);
                }
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof l0)) {
            return false;
        }
        l0 l0Var = (l0) obj;
        int i6 = this.f7049a;
        if (i6 == l0Var.f7049a) {
            int[] iArr = this.f7050b;
            int[] iArr2 = l0Var.f7050b;
            int i7 = 0;
            while (true) {
                if (i7 < i6) {
                    if (iArr[i7] != iArr2[i7]) {
                        break;
                    }
                    i7++;
                } else {
                    Object[] objArr = this.f7051c;
                    Object[] objArr2 = l0Var.f7051c;
                    int i8 = this.f7049a;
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
        int i6 = this.f7049a;
        int i7 = (527 + i6) * 31;
        int[] iArr = this.f7050b;
        int i8 = 17;
        int i9 = 17;
        for (int i10 = 0; i10 < i6; i10++) {
            i9 = (i9 * 31) + iArr[i10];
        }
        int i11 = (i7 + i9) * 31;
        Object[] objArr = this.f7051c;
        int i12 = this.f7049a;
        for (int i13 = 0; i13 < i12; i13++) {
            i8 = (i8 * 31) + objArr[i13].hashCode();
        }
        return i11 + i8;
    }
}
