package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
public enum zzeg implements zzht {
    UNKNOWN(0),
    STRING(1),
    NUMBER(2),
    BOOLEAN(3),
    STATEMENT(4);

    private static final zzhu<zzeg> zzf = new zzhu<zzeg>() { // from class: com.google.android.gms.internal.measurement.zzee
    };
    private final int zzg;

    zzeg(int i10) {
        this.zzg = i10;
    }

    public static zzeg zza(int i10) {
        if (i10 == 0) {
            return UNKNOWN;
        }
        if (i10 == 1) {
            return STRING;
        }
        if (i10 == 2) {
            return NUMBER;
        }
        if (i10 == 3) {
            return BOOLEAN;
        }
        if (i10 != 4) {
            return null;
        }
        return STATEMENT;
    }

    public static zzhv zzb() {
        return zzef.zza;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + zzeg.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzg + " name=" + name() + '>';
    }
}
