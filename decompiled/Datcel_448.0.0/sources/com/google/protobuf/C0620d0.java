package com.google.protobuf;

/* renamed from: com.google.protobuf.d0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0620d0 {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0639w f11341a;

    /* renamed from: b, reason: collision with root package name */
    public final String f11342b;

    /* renamed from: c, reason: collision with root package name */
    public final Object[] f11343c;

    /* renamed from: d, reason: collision with root package name */
    public final int f11344d;

    public C0620d0(AbstractC0639w abstractC0639w, String str, Object[] objArr) {
        this.f11341a = abstractC0639w;
        this.f11342b = str;
        this.f11343c = objArr;
        char charAt = str.charAt(0);
        if (charAt < 55296) {
            this.f11344d = charAt;
            return;
        }
        int i9 = charAt & 8191;
        int i10 = 1;
        int i11 = 13;
        while (true) {
            int i12 = i10 + 1;
            char charAt2 = str.charAt(i10);
            if (charAt2 < 55296) {
                this.f11344d = i9 | (charAt2 << i11);
                return;
            } else {
                i9 |= (charAt2 & 8191) << i11;
                i11 += 13;
                i10 = i12;
            }
        }
    }

    public final int a() {
        int i9 = this.f11344d;
        if ((i9 & 1) != 0) {
            return 1;
        }
        return (i9 & 4) == 4 ? 3 : 2;
    }
}
