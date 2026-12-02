package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* compiled from: com.google.mlkit:barcode-scanning@@16.2.0 */
/* loaded from: classes.dex */
public final class zzfh extends zzbv<zzfh, zzfd> implements zzda {
    private static final zzfh zzb;
    private int zze;
    private int zzf;
    private int zzg;
    private zzcb<String> zzh = zzbv.zzj();
    private int zzi;

    static {
        zzfh zzfhVar = new zzfh();
        zzb = zzfhVar;
        zzbv.zzn(zzfh.class, zzfhVar);
    }

    private zzfh() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzbv
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzm(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ဌ\u0000\u0002င\u0001\u0003\u001a\u0004င\u0002", new Object[]{"zze", "zzf", zzfg.zza(), "zzg", "zzh", "zzi"});
        }
        if (i2 != 3) {
            return i2 != 4 ? zzb : new zzfd(null);
        }
        return new zzfh();
    }
}
