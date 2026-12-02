package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
public enum zzs {
    DEBUG(3),
    ERROR(6),
    INFO(4),
    VERBOSE(2),
    WARN(5);

    public static zzs zza(int i) {
        if (i == 2) {
            return VERBOSE;
        }
        if (i == 3) {
            return DEBUG;
        }
        if (i == 5) {
            return WARN;
        }
        if (i == 6) {
            return ERROR;
        }
        return INFO;
    }

    zzs(int i) {
    }
}
