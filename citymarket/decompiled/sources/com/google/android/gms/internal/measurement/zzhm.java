package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
final class zzhm implements zziu {
    private static final zzhm zza = new zzhm();

    private zzhm() {
    }

    public static zzhm zza() {
        return zza;
    }

    @Override // com.google.android.gms.internal.measurement.zziu
    public final boolean zzb(Class<?> cls) {
        return zzhr.class.isAssignableFrom(cls);
    }

    @Override // com.google.android.gms.internal.measurement.zziu
    public final zzit zzc(Class<?> cls) {
        if (!zzhr.class.isAssignableFrom(cls)) {
            String name = cls.getName();
            throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
        }
        try {
            return (zzit) zzhr.zzbx(cls.asSubclass(zzhr.class)).zzl(3, null, null);
        } catch (Exception e10) {
            String name2 = cls.getName();
            throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e10);
        }
    }
}
