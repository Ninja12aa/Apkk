package com.medallia.digital.mobilesdk;

/* loaded from: classes3.dex */
class h6 {

    /* renamed from: a, reason: collision with root package name */
    private final int f23588a;

    /* renamed from: b, reason: collision with root package name */
    private final a f23589b;

    enum a {
        NO_CONNECTION,
        TIMEOUT,
        OTHER;

        public static a a(int i10) {
            return (i10 == 408 || i10 == 504 || i10 == -46) ? TIMEOUT : i10 == -45 ? NO_CONNECTION : OTHER;
        }
    }

    protected h6(int i10) {
        this.f23588a = i10;
        this.f23589b = a.a(i10);
    }

    protected a a() {
        return this.f23589b;
    }

    protected int b() {
        return this.f23588a;
    }
}
