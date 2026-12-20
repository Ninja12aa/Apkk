package com.google.android.gms.internal.mlkit_vision_barcode;

/* loaded from: classes.dex */
final class zzoj implements zzpp {
    private static final zzoj zza = new zzoj();

    private zzoj() {
    }

    public static zzoj zza() {
        return zza;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzpp
    public final boolean zzb(Class<?> cls) {
        return zzon.class.isAssignableFrom(cls);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzpp
    public final zzpo zzc(Class<?> cls) {
        if (!zzon.class.isAssignableFrom(cls)) {
            String name = cls.getName();
            throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
        }
        try {
            return (zzpo) zzon.zzh(cls.asSubclass(zzon.class)).zzb(3, null, null);
        } catch (Exception e10) {
            String name2 = cls.getName();
            throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e10);
        }
    }
}
