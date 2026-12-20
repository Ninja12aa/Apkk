package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
final class zzis {
    private static final zzir zza;
    private static final zzir zzb;

    static {
        zzir zzirVar;
        try {
            zzirVar = (zzir) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            zzirVar = null;
        }
        zza = zzirVar;
        zzb = new zzir();
    }

    static zzir zza() {
        return zza;
    }

    static zzir zzb() {
        return zzb;
    }
}
