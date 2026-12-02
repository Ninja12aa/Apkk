package com.google.android.gms.internal.auth;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: com.google.android.gms.internal.auth.j0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0803j0 {

    /* renamed from: a, reason: collision with root package name */
    public final A f6635a;

    /* renamed from: b, reason: collision with root package name */
    public final Object[] f6636b;

    /* renamed from: c, reason: collision with root package name */
    public final int f6637c;

    public C0803j0(z0 z0Var, Object[] objArr) {
        this.f6635a = z0Var;
        this.f6636b = objArr;
        char charAt = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(0);
        if (charAt < 55296) {
            this.f6637c = charAt;
            return;
        }
        int i6 = charAt & 8191;
        int i7 = 1;
        int i8 = 13;
        while (true) {
            int i9 = i7 + 1;
            char charAt2 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i7);
            if (charAt2 >= 55296) {
                i6 |= (charAt2 & 8191) << i8;
                i8 += 13;
                i7 = i9;
            } else {
                this.f6637c = i6 | (charAt2 << i8);
                return;
            }
        }
    }
}
