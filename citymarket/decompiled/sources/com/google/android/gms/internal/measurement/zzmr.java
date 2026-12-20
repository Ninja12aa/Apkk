package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
public final class zzmr implements zzmq {
    public static final zzfh<Boolean> zza;
    public static final zzfh<Boolean> zzb;

    static {
        zzff zzffVar = new zzff(zzey.zza("com.google.android.gms.measurement"));
        zza = zzffVar.zzb("measurement.sdk.screen.manual_screen_view_logging", true);
        zzb = zzffVar.zzb("measurement.sdk.screen.disabling_automatic_reporting", true);
    }

    @Override // com.google.android.gms.internal.measurement.zzmq
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zzmq
    public final boolean zzb() {
        return zza.zze().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzmq
    public final boolean zzc() {
        return zzb.zze().booleanValue();
    }
}
