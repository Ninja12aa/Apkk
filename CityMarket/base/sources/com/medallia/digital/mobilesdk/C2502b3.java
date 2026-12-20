package com.medallia.digital.mobilesdk;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.b3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2502b3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f24581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f24582b;

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.b3$a */
    public enum a {
        NO_CONNECTION,
        TIMEOUT,
        OTHER;

        public static a a(int i10) {
            if (i10 == 408 || i10 == 504 || i10 == -46) {
                return TIMEOUT;
            }
            return i10 == -45 ? NO_CONNECTION : OTHER;
        }
    }

    public C2502b3(int i10) {
        this.f24581a = i10;
        this.f24582b = a.a(i10);
    }

    public a a() {
        return this.f24582b;
    }

    public int b() {
        return this.f24581a;
    }
}
