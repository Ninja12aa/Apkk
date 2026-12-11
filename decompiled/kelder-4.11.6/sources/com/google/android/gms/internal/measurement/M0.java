package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
public final class M0 {

    /* renamed from: a, reason: collision with root package name */
    public final M f7033a;

    /* renamed from: b, reason: collision with root package name */
    public final String f7034b;

    /* renamed from: c, reason: collision with root package name */
    public final Object[] f7035c;

    /* renamed from: d, reason: collision with root package name */
    public final int f7036d;

    public M0(M m6, String str, Object[] objArr) {
        this.f7033a = m6;
        this.f7034b = str;
        this.f7035c = objArr;
        char charAt = str.charAt(0);
        if (charAt < 55296) {
            this.f7036d = charAt;
            return;
        }
        int i5 = charAt & 8191;
        int i6 = 13;
        int i7 = 1;
        while (true) {
            int i8 = i7 + 1;
            char charAt2 = str.charAt(i7);
            if (charAt2 < 55296) {
                this.f7036d = i5 | (charAt2 << i6);
                return;
            } else {
                i5 |= (charAt2 & 8191) << i6;
                i6 += 13;
                i7 = i8;
            }
        }
    }

    public final int a() {
        int i5 = this.f7036d;
        if ((i5 & 1) != 0) {
            return 1;
        }
        return (i5 & 4) == 4 ? 3 : 2;
    }
}
