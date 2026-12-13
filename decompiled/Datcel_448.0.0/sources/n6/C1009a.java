package n6;

import l5.g;

/* renamed from: n6.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1009a {

    /* renamed from: e, reason: collision with root package name */
    public static final C1009a f14379e = new C1009a();

    /* renamed from: a, reason: collision with root package name */
    public final int[] f14380a = new int[929];

    /* renamed from: b, reason: collision with root package name */
    public final int[] f14381b = new int[929];

    /* renamed from: c, reason: collision with root package name */
    public final g f14382c;

    /* renamed from: d, reason: collision with root package name */
    public final g f14383d;

    public C1009a() {
        int i9 = 1;
        for (int i10 = 0; i10 < 929; i10++) {
            this.f14380a[i10] = i9;
            i9 = (i9 * 3) % 929;
        }
        for (int i11 = 0; i11 < 928; i11++) {
            this.f14381b[this.f14380a[i11]] = i11;
        }
        this.f14382c = new g(this, new int[]{0});
        this.f14383d = new g(this, new int[]{1});
    }

    public final int a(int i9, int i10) {
        return (i9 + i10) % 929;
    }

    public final int b(int i9) {
        if (i9 == 0) {
            throw new ArithmeticException();
        }
        return this.f14380a[928 - this.f14381b[i9]];
    }

    public final int c(int i9, int i10) {
        if (i9 == 0 || i10 == 0) {
            return 0;
        }
        int[] iArr = this.f14381b;
        return this.f14380a[(iArr[i9] + iArr[i10]) % 928];
    }
}
