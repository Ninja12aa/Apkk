package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.util.Arrays;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.d6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1049d6 {

    /* renamed from: f, reason: collision with root package name */
    public static final C1049d6 f7857f = new C1049d6(0, new int[0], new Object[0], false);

    /* renamed from: a, reason: collision with root package name */
    public int f7858a;

    /* renamed from: b, reason: collision with root package name */
    public int[] f7859b;

    /* renamed from: c, reason: collision with root package name */
    public Object[] f7860c;

    /* renamed from: d, reason: collision with root package name */
    public int f7861d = -1;

    /* renamed from: e, reason: collision with root package name */
    public boolean f7862e;

    public C1049d6(int i5, int[] iArr, Object[] objArr, boolean z2) {
        this.f7858a = i5;
        this.f7859b = iArr;
        this.f7860c = objArr;
        this.f7862e = z2;
    }

    public static C1049d6 b() {
        return new C1049d6(0, new int[8], new Object[8], true);
    }

    public final int a() {
        int b2;
        int c6;
        int b4;
        int i5 = this.f7861d;
        if (i5 != -1) {
            return i5;
        }
        int i6 = 0;
        for (int i7 = 0; i7 < this.f7858a; i7++) {
            int i8 = this.f7859b[i7];
            int i9 = i8 >>> 3;
            int i10 = i8 & 7;
            if (i10 != 0) {
                if (i10 == 1) {
                    ((Long) this.f7860c[i7]).getClass();
                    b4 = C1104k5.b(i9 << 3) + 8;
                } else if (i10 == 2) {
                    int i11 = i9 << 3;
                    AbstractC1096j5 abstractC1096j5 = (AbstractC1096j5) this.f7860c[i7];
                    int b6 = C1104k5.b(i11);
                    int c7 = abstractC1096j5.c();
                    i6 = android.support.v4.media.session.a.v(c7, c7, b6, i6);
                } else if (i10 == 3) {
                    int b7 = C1104k5.b(i9 << 3);
                    b2 = b7 + b7;
                    c6 = ((C1049d6) this.f7860c[i7]).a();
                } else {
                    if (i10 != 5) {
                        throw new IllegalStateException(new G5());
                    }
                    ((Integer) this.f7860c[i7]).getClass();
                    b4 = C1104k5.b(i9 << 3) + 4;
                }
                i6 = b4 + i6;
            } else {
                int i12 = i9 << 3;
                long longValue = ((Long) this.f7860c[i7]).longValue();
                b2 = C1104k5.b(i12);
                c6 = C1104k5.c(longValue);
            }
            i6 = c6 + b2 + i6;
        }
        this.f7861d = i6;
        return i6;
    }

    public final void c(int i5, Object obj) {
        if (!this.f7862e) {
            throw new UnsupportedOperationException();
        }
        e(this.f7858a + 1);
        int[] iArr = this.f7859b;
        int i6 = this.f7858a;
        iArr[i6] = i5;
        this.f7860c[i6] = obj;
        this.f7858a = i6 + 1;
    }

    public final void d(L5 l52) {
        if (this.f7858a != 0) {
            for (int i5 = 0; i5 < this.f7858a; i5++) {
                int i6 = this.f7859b[i5];
                Object obj = this.f7860c[i5];
                int i7 = i6 & 7;
                int i8 = i6 >>> 3;
                if (i7 == 0) {
                    ((C1104k5) l52.f7724a).q(i8, ((Long) obj).longValue());
                } else if (i7 == 1) {
                    ((C1104k5) l52.f7724a).i(i8, ((Long) obj).longValue());
                } else if (i7 == 2) {
                    C1104k5 c1104k5 = (C1104k5) l52.f7724a;
                    c1104k5.p((i8 << 3) | 2);
                    c1104k5.f((AbstractC1096j5) obj);
                } else if (i7 == 3) {
                    ((C1104k5) l52.f7724a).n(i8, 3);
                    ((C1049d6) obj).d(l52);
                    ((C1104k5) l52.f7724a).n(i8, 4);
                } else {
                    if (i7 != 5) {
                        throw new RuntimeException(new G5());
                    }
                    ((C1104k5) l52.f7724a).g(i8, ((Integer) obj).intValue());
                }
            }
        }
    }

    public final void e(int i5) {
        int[] iArr = this.f7859b;
        if (i5 > iArr.length) {
            int i6 = this.f7858a;
            int i7 = (i6 / 2) + i6;
            if (i7 >= i5) {
                i5 = i7;
            }
            if (i5 < 8) {
                i5 = 8;
            }
            this.f7859b = Arrays.copyOf(iArr, i5);
            this.f7860c = Arrays.copyOf(this.f7860c, i5);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C1049d6)) {
            return false;
        }
        C1049d6 c1049d6 = (C1049d6) obj;
        int i5 = this.f7858a;
        if (i5 == c1049d6.f7858a) {
            int[] iArr = this.f7859b;
            int[] iArr2 = c1049d6.f7859b;
            int i6 = 0;
            while (true) {
                if (i6 >= i5) {
                    Object[] objArr = this.f7860c;
                    Object[] objArr2 = c1049d6.f7860c;
                    int i7 = this.f7858a;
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
        int i5 = this.f7858a;
        int i6 = i5 + 527;
        int[] iArr = this.f7859b;
        int i7 = 17;
        int i8 = 17;
        for (int i9 = 0; i9 < i5; i9++) {
            i8 = (i8 * 31) + iArr[i9];
        }
        int i10 = ((i6 * 31) + i8) * 31;
        Object[] objArr = this.f7860c;
        int i11 = this.f7858a;
        for (int i12 = 0; i12 < i11; i12++) {
            i7 = (i7 * 31) + objArr[i12].hashCode();
        }
        return i10 + i7;
    }
}
