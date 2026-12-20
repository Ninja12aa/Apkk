package com.google.barhopper.deeplearning;

import com.google.android.gms.internal.mlkit_vision_barcode.zzon;
import com.google.android.gms.internal.mlkit_vision_barcode.zzot;
import com.google.android.gms.internal.mlkit_vision_barcode.zzps;

/* loaded from: classes2.dex */
public final class zzf extends zzon<zzf, zze> implements zzps {
    private static final zzf zze;
    private zzot<zzc> zzb = zzon.zzn();

    static {
        zzf zzfVar = new zzf();
        zze = zzfVar;
        zzon.zzj(zzf.class, zzfVar);
    }

    private zzf() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzon
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        return i11 != 2 ? i11 != 3 ? i11 != 4 ? zze : new zze(null) : new zzf() : zzon.zzk(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzb", zzc.class});
    }
}
