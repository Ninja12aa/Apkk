package com.google.android.gms.internal.auth;

/* loaded from: classes.dex */
final class zzfj extends zzfl {
    public /* synthetic */ zzfj(zzfi zzfiVar) {
        super(null);
    }

    @Override // com.google.android.gms.internal.auth.zzfl
    public final void zza(Object obj, long j9) {
        ((zzez) zzhj.zzf(obj, j9)).zzb();
    }

    @Override // com.google.android.gms.internal.auth.zzfl
    public final void zzb(Object obj, Object obj2, long j9) {
        zzez zzezVar = (zzez) zzhj.zzf(obj, j9);
        zzez zzezVar2 = (zzez) zzhj.zzf(obj2, j9);
        int size = zzezVar.size();
        int size2 = zzezVar2.size();
        if (size > 0 && size2 > 0) {
            if (!zzezVar.zzc()) {
                zzezVar = zzezVar.zzd(size2 + size);
            }
            zzezVar.addAll(zzezVar2);
        }
        if (size > 0) {
            zzezVar2 = zzezVar;
        }
        zzhj.zzp(obj, j9, zzezVar2);
    }

    private zzfj() {
        super(null);
    }
}
