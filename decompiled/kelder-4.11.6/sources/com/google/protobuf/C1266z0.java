package com.google.protobuf;

/* renamed from: com.google.protobuf.z0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1266z0 {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1245o0 f8433a;

    /* renamed from: b, reason: collision with root package name */
    public final String f8434b;

    /* renamed from: c, reason: collision with root package name */
    public final Object[] f8435c;

    /* renamed from: d, reason: collision with root package name */
    public final int f8436d;

    public C1266z0(InterfaceC1245o0 interfaceC1245o0, String str, Object[] objArr) {
        this.f8433a = interfaceC1245o0;
        this.f8434b = str;
        this.f8435c = objArr;
        char charAt = str.charAt(0);
        if (charAt < 55296) {
            this.f8436d = charAt;
            return;
        }
        int i5 = charAt & 8191;
        int i6 = 13;
        int i7 = 1;
        while (true) {
            int i8 = i7 + 1;
            char charAt2 = str.charAt(i7);
            if (charAt2 < 55296) {
                this.f8436d = i5 | (charAt2 << i6);
                return;
            } else {
                i5 |= (charAt2 & 8191) << i6;
                i6 += 13;
                i7 = i8;
            }
        }
    }

    public final int a() {
        int i5 = this.f8436d;
        if ((i5 & 1) != 0) {
            return 1;
        }
        return (i5 & 4) == 4 ? 3 : 2;
    }
}
