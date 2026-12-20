package com.google.android.gms.internal.mlkit_vision_barcode;

/* loaded from: classes.dex */
final class zzpx {
    private static final zzpw zza;
    private static final zzpw zzb;

    static {
        zzpw zzpwVar;
        try {
            zzpwVar = (zzpw) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            zzpwVar = null;
        }
        zza = zzpwVar;
        zzb = new zzpw();
    }

    static zzpw zza() {
        return zza;
    }

    static zzpw zzb() {
        return zzb;
    }
}
