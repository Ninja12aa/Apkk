package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
public enum zzdo implements zzht {
    RADS(1),
    PROVISIONING(2);

    private static final zzhu<zzdo> zzc = new zzhu<zzdo>() { // from class: com.google.android.gms.internal.measurement.zzdm
    };
    private final int zzd;

    zzdo(int i10) {
        this.zzd = i10;
    }

    public static zzdo zza(int i10) {
        if (i10 == 1) {
            return RADS;
        }
        if (i10 != 2) {
            return null;
        }
        return PROVISIONING;
    }

    public static zzhv zzb() {
        return zzdn.zza;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + zzdo.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzd + " name=" + name() + '>';
    }
}
