package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
public enum zzcd implements zzht {
    UNKNOWN_COMPARISON_TYPE(0),
    LESS_THAN(1),
    GREATER_THAN(2),
    EQUAL(3),
    BETWEEN(4);

    private static final zzhu<zzcd> zzf = new zzhu<zzcd>() { // from class: com.google.android.gms.internal.measurement.zzcb
    };
    private final int zzg;

    zzcd(int i10) {
        this.zzg = i10;
    }

    public static zzcd zza(int i10) {
        if (i10 == 0) {
            return UNKNOWN_COMPARISON_TYPE;
        }
        if (i10 == 1) {
            return LESS_THAN;
        }
        if (i10 == 2) {
            return GREATER_THAN;
        }
        if (i10 == 3) {
            return EQUAL;
        }
        if (i10 != 4) {
            return null;
        }
        return BETWEEN;
    }

    public static zzhv zzb() {
        return zzcc.zza;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + zzcd.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzg + " name=" + name() + '>';
    }
}
