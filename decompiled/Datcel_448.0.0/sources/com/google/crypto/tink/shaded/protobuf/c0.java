package com.google.crypto.tink.shaded.protobuf;

/* loaded from: classes.dex */
public final class c0 {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0585a f10847a;

    /* renamed from: b, reason: collision with root package name */
    public final String f10848b;

    /* renamed from: c, reason: collision with root package name */
    public final Object[] f10849c;

    /* renamed from: d, reason: collision with root package name */
    public final int f10850d;

    public c0(AbstractC0585a abstractC0585a, String str, Object[] objArr) {
        this.f10847a = abstractC0585a;
        this.f10848b = str;
        this.f10849c = objArr;
        char charAt = str.charAt(0);
        if (charAt < 55296) {
            this.f10850d = charAt;
            return;
        }
        int i9 = charAt & 8191;
        int i10 = 1;
        int i11 = 13;
        while (true) {
            int i12 = i10 + 1;
            char charAt2 = str.charAt(i10);
            if (charAt2 < 55296) {
                this.f10850d = i9 | (charAt2 << i11);
                return;
            } else {
                i9 |= (charAt2 & 8191) << i11;
                i11 += 13;
                i10 = i12;
            }
        }
    }
}
