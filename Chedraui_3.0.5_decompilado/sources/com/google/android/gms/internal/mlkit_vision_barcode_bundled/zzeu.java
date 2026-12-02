package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* compiled from: com.google.mlkit:barcode-scanning@@16.2.0 */
/* loaded from: classes.dex */
public final class zzeu extends zzbv<zzeu, zzet> implements zzda {
    private static final zzeu zzb;
    private int zze;
    private int zzf = -1;

    static {
        zzeu zzeuVar = new zzeu();
        zzb = zzeuVar;
        zzbv.zzn(zzeu.class, zzeuVar);
    }

    private zzeu() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzbv
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzm(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001င\u0000", new Object[]{"zze", "zzf"});
        }
        if (i2 != 3) {
            return i2 != 4 ? zzb : new zzet(null);
        }
        return new zzeu();
    }
}
