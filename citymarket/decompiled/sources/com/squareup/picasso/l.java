package com.squareup.picasso;

/* loaded from: classes3.dex */
public enum l {
    NO_CACHE(1),
    NO_STORE(2);


    /* renamed from: a, reason: collision with root package name */
    final int f25902a;

    l(int i10) {
        this.f25902a = i10;
    }

    static boolean a(int i10) {
        return (i10 & NO_CACHE.f25902a) == 0;
    }

    static boolean b(int i10) {
        return (i10 & NO_STORE.f25902a) == 0;
    }
}
