package C4;

import com.google.android.libraries.barhopper.RecognitionOptions;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: g, reason: collision with root package name */
    public static final a f715g = new a(4201, RecognitionOptions.AZTEC, 1);

    /* renamed from: h, reason: collision with root package name */
    public static final a f716h = new a(1033, RecognitionOptions.UPC_E, 1);

    /* renamed from: i, reason: collision with root package name */
    public static final a f717i = new a(67, 64, 1);
    public static final a j = new a(19, 16, 1);

    /* renamed from: k, reason: collision with root package name */
    public static final a f718k = new a(285, RecognitionOptions.QR_CODE, 0);

    /* renamed from: l, reason: collision with root package name */
    public static final a f719l = new a(301, RecognitionOptions.QR_CODE, 1);

    /* renamed from: a, reason: collision with root package name */
    public final int[] f720a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f721b;

    /* renamed from: c, reason: collision with root package name */
    public final b f722c;

    /* renamed from: d, reason: collision with root package name */
    public final int f723d;

    /* renamed from: e, reason: collision with root package name */
    public final int f724e;

    /* renamed from: f, reason: collision with root package name */
    public final int f725f;

    public a(int i6, int i7, int i8) {
        this.f724e = i6;
        this.f723d = i7;
        this.f725f = i8;
        this.f720a = new int[i7];
        this.f721b = new int[i7];
        int i9 = 1;
        for (int i10 = 0; i10 < i7; i10++) {
            this.f720a[i10] = i9;
            i9 <<= 1;
            if (i9 >= i7) {
                i9 = (i9 ^ i6) & (i7 - 1);
            }
        }
        for (int i11 = 0; i11 < i7 - 1; i11++) {
            this.f721b[this.f720a[i11]] = i11;
        }
        this.f722c = new b(this, new int[]{0});
    }

    public final int a(int i6, int i7) {
        if (i6 != 0 && i7 != 0) {
            int[] iArr = this.f721b;
            return this.f720a[(iArr[i6] + iArr[i7]) % (this.f723d - 1)];
        }
        return 0;
    }

    public final String toString() {
        return "GF(0x" + Integer.toHexString(this.f724e) + ',' + this.f723d + ')';
    }
}
