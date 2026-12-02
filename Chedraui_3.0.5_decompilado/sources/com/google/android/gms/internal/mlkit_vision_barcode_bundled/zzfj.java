package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* compiled from: com.google.mlkit:barcode-scanning@@16.2.0 */
/* loaded from: classes.dex */
public final class zzfj extends zzbv<zzfj, zzfi> implements zzda {
    private static final zzfj zzb;
    private int zze;
    private int zzf;
    private long zzg;

    static {
        zzfj zzfjVar = new zzfj();
        zzb = zzfjVar;
        zzbv.zzn(zzfj.class, zzfjVar);
    }

    private zzfj() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzbv
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzm(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဂ\u0001", new Object[]{"zze", "zzf", zzfm.zza(), "zzg"});
        }
        if (i2 != 3) {
            return i2 != 4 ? zzb : new zzfi(null);
        }
        return new zzfj();
    }
}
