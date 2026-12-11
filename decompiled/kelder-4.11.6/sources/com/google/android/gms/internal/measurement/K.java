package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
public enum K implements InterfaceC0883l0 {
    UNKNOWN(0),
    SHARED_PREFS(1),
    CONTENT_PROVIDER(2),
    FILE(6),
    TIKTOK(4),
    DEVICE_CONFIG(5),
    PROCESS_STABLE_CONTENT_PROVIDER(3);


    /* renamed from: S, reason: collision with root package name */
    public final int f7000S;

    K(int i5) {
        this.f7000S = i5;
    }

    public static K a(int i5) {
        switch (i5) {
            case 0:
                return UNKNOWN;
            case 1:
                return SHARED_PREFS;
            case 2:
                return CONTENT_PROVIDER;
            case 3:
                return PROCESS_STABLE_CONTENT_PROVIDER;
            case 4:
                return TIKTOK;
            case 5:
                return DEVICE_CONFIG;
            case 6:
                return FILE;
            default:
                return null;
        }
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f7000S);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0883l0
    public final int zza() {
        return this.f7000S;
    }
}
