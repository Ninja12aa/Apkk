package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* loaded from: classes.dex */
public final class W5 {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC1032b5 f7790a;

    /* renamed from: b, reason: collision with root package name */
    public final String f7791b;

    /* renamed from: c, reason: collision with root package name */
    public final Object[] f7792c;

    /* renamed from: d, reason: collision with root package name */
    public final int f7793d;

    public W5(AbstractC1032b5 abstractC1032b5, String str, Object[] objArr) {
        this.f7790a = abstractC1032b5;
        this.f7791b = str;
        this.f7792c = objArr;
        char charAt = str.charAt(0);
        if (charAt < 55296) {
            this.f7793d = charAt;
            return;
        }
        int i5 = charAt & 8191;
        int i6 = 13;
        int i7 = 1;
        while (true) {
            int i8 = i7 + 1;
            char charAt2 = str.charAt(i7);
            if (charAt2 < 55296) {
                this.f7793d = i5 | (charAt2 << i6);
                return;
            } else {
                i5 |= (charAt2 & 8191) << i6;
                i6 += 13;
                i7 = i8;
            }
        }
    }

    public final int a() {
        int i5 = this.f7793d;
        if ((i5 & 1) != 0) {
            return 1;
        }
        return (i5 & 4) == 4 ? 3 : 2;
    }
}
