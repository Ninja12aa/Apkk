package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class F0 {

    /* renamed from: a, reason: collision with root package name */
    public final J f6722a;

    /* renamed from: b, reason: collision with root package name */
    public final String f6723b;

    /* renamed from: c, reason: collision with root package name */
    public final Object[] f6724c;

    /* renamed from: d, reason: collision with root package name */
    public final int f6725d;

    public F0(J j, String str, Object[] objArr) {
        this.f6722a = j;
        this.f6723b = str;
        this.f6724c = objArr;
        char charAt = str.charAt(0);
        if (charAt < 55296) {
            this.f6725d = charAt;
            return;
        }
        int i6 = charAt & 8191;
        int i7 = 1;
        int i8 = 13;
        while (true) {
            int i9 = i7 + 1;
            char charAt2 = str.charAt(i7);
            if (charAt2 >= 55296) {
                i6 |= (charAt2 & 8191) << i8;
                i8 += 13;
                i7 = i9;
            } else {
                this.f6725d = i6 | (charAt2 << i8);
                return;
            }
        }
    }

    public final int a() {
        int i6 = this.f6725d;
        if ((i6 & 1) != 0) {
            return 1;
        }
        if ((i6 & 4) == 4) {
            return 3;
        }
        return 2;
    }
}
