package com.google.android.gms.internal.play_billing;

/* compiled from: com.android.billingclient:billing@@9.0.0 */
/* loaded from: classes3.dex */
final class zzhd {
    private static final zzhk zza = new zzhb();
    private final zzhk zzb;

    public zzhd() {
        zzhk zzhkVar = zza;
        int i = zzet.zza;
        this.zzb = new zzhc(zzgb.zza(), zzhkVar);
    }

    public final zzhw zza(Class cls) {
        int i = zzhx.zza;
        if (!zzgg.class.isAssignableFrom(cls)) {
            int i2 = zzet.zza;
        }
        zzhj zzb = this.zzb.zzb(cls);
        if (!zzb.zzb()) {
            int i3 = zzet.zza;
            return zzhp.zzl(cls, zzb, zzhs.zza(), zzgw.zza(), zzhx.zzm(), zzb.zzc() + (-1) != 1 ? zzfw.zza() : null, zzhi.zza());
        }
        int i4 = zzet.zza;
        return zzhq.zzc(zzhx.zzm(), zzfw.zza(), zzb.zza());
    }
}
