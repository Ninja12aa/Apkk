package X3;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: g, reason: collision with root package name */
    public static final a f4029g = new a(4201, 4096, 1);

    /* renamed from: h, reason: collision with root package name */
    public static final a f4030h = new a(1033, UserMetadata.MAX_ATTRIBUTE_SIZE, 1);

    /* renamed from: i, reason: collision with root package name */
    public static final a f4031i = new a(67, 64, 1);
    public static final a j = new a(19, 16, 1);

    /* renamed from: k, reason: collision with root package name */
    public static final a f4032k = new a(285, 256, 0);

    /* renamed from: l, reason: collision with root package name */
    public static final a f4033l = new a(301, 256, 1);

    /* renamed from: a, reason: collision with root package name */
    public final int[] f4034a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f4035b;

    /* renamed from: c, reason: collision with root package name */
    public final b f4036c;

    /* renamed from: d, reason: collision with root package name */
    public final int f4037d;

    /* renamed from: e, reason: collision with root package name */
    public final int f4038e;

    /* renamed from: f, reason: collision with root package name */
    public final int f4039f;

    public a(int i5, int i6, int i7) {
        this.f4038e = i5;
        this.f4037d = i6;
        this.f4039f = i7;
        this.f4034a = new int[i6];
        this.f4035b = new int[i6];
        int i8 = 1;
        for (int i9 = 0; i9 < i6; i9++) {
            this.f4034a[i9] = i8;
            i8 <<= 1;
            if (i8 >= i6) {
                i8 = (i8 ^ i5) & (i6 - 1);
            }
        }
        for (int i10 = 0; i10 < i6 - 1; i10++) {
            this.f4035b[this.f4034a[i10]] = i10;
        }
        this.f4036c = new b(this, new int[]{0});
    }

    public final int a(int i5, int i6) {
        if (i5 == 0 || i6 == 0) {
            return 0;
        }
        int[] iArr = this.f4035b;
        return this.f4034a[(iArr[i5] + iArr[i6]) % (this.f4037d - 1)];
    }

    public final String toString() {
        return "GF(0x" + Integer.toHexString(this.f4038e) + ',' + this.f4037d + ')';
    }
}
