package com.google.firebase.crashlytics.internal.common;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public enum q {
    DEVELOPER(1),
    USER_SIDELOAD(2),
    TEST_DISTRIBUTION(3),
    APP_STORE(4);


    /* renamed from: b, reason: collision with root package name */
    private final int f10507b;

    q(int i6) {
        this.f10507b = i6;
    }

    public static q a(String str) {
        if (str != null) {
            return APP_STORE;
        }
        return DEVELOPER;
    }

    public int b() {
        return this.f10507b;
    }

    @Override // java.lang.Enum
    public String toString() {
        return Integer.toString(this.f10507b);
    }
}
