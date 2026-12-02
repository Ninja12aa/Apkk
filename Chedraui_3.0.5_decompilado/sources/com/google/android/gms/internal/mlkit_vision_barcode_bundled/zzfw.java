package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* compiled from: com.google.mlkit:barcode-scanning@@16.2.0 */
/* loaded from: classes.dex */
public final class zzfw extends zzbv<zzfw, zzfv> implements zzda {
    private static final zzfw zzb;
    private int zze;
    private boolean zzf;
    private boolean zzg;

    static {
        zzfw zzfwVar = new zzfw();
        zzb = zzfwVar;
        zzbv.zzn(zzfw.class, zzfwVar);
    }

    private zzfw() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzbv
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzm(zzb, "\u0001\u0002\u0000\u0001\u0005\u0006\u0002\u0000\u0000\u0000\u0005ဇ\u0000\u0006ဇ\u0001", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 != 3) {
            return i2 != 4 ? zzb : new zzfv(null);
        }
        return new zzfw();
    }
}
