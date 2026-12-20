package com.google.android.gms.internal.mlkit_vision_barcode;

/* loaded from: classes.dex */
final class zzoe {
    private static final zzoc<?> zza = new zzod();
    private static final zzoc<?> zzb;

    static {
        zzoc<?> zzocVar;
        try {
            zzocVar = (zzoc) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            zzocVar = null;
        }
        zzb = zzocVar;
    }

    static zzoc<?> zza() {
        return zza;
    }

    static zzoc<?> zzb() {
        zzoc<?> zzocVar = zzb;
        if (zzocVar != null) {
            return zzocVar;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }
}
