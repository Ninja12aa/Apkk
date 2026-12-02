package com.google.crypto.tink.shaded.protobuf;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class g0 {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0873a f7013a;

    /* renamed from: b, reason: collision with root package name */
    public final String f7014b;

    /* renamed from: c, reason: collision with root package name */
    public final Object[] f7015c;

    /* renamed from: d, reason: collision with root package name */
    public final int f7016d;

    public g0(AbstractC0873a abstractC0873a, String str, Object[] objArr) {
        this.f7013a = abstractC0873a;
        this.f7014b = str;
        this.f7015c = objArr;
        char charAt = str.charAt(0);
        if (charAt < 55296) {
            this.f7016d = charAt;
            return;
        }
        int i6 = charAt & 8191;
        int i7 = 13;
        int i8 = 1;
        while (true) {
            int i9 = i8 + 1;
            char charAt2 = str.charAt(i8);
            if (charAt2 >= 55296) {
                i6 |= (charAt2 & 8191) << i7;
                i7 += 13;
                i8 = i9;
            } else {
                this.f7016d = i6 | (charAt2 << i7);
                return;
            }
        }
    }
}
