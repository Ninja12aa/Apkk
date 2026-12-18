package com.google.android.gms.internal.play_billing;

/* compiled from: com.android.billingclient:billing@@9.0.0 */
/* loaded from: classes3.dex */
final class zzgb implements zzhk {
    private static final zzgb zza = new zzgb();

    private zzgb() {
    }

    public static zzgb zza() {
        return zza;
    }

    @Override // com.google.android.gms.internal.play_billing.zzhk
    public final zzhj zzb(Class cls) {
        if (!zzgg.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(String.valueOf(cls.getName())));
        }
        try {
            return (zzhj) zzgg.zzr(cls.asSubclass(zzgg.class)).zzd(3, null, null);
        } catch (Exception e) {
            throw new RuntimeException("Unable to get message info for ".concat(String.valueOf(cls.getName())), e);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzhk
    public final boolean zzc(Class cls) {
        return zzgg.class.isAssignableFrom(cls);
    }
}
