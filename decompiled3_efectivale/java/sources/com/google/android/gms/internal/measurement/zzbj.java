package com.google.android.gms.internal.measurement;

import java.util.List;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class zzbj extends zzaw {
    @Override // com.google.android.gms.internal.measurement.zzaw
    public final zzap zza(String str, zzg zzgVar, List list) {
        if (str != null && !str.isEmpty() && zzgVar.zzh(str)) {
            zzap zzd = zzgVar.zzd(str);
            if (zzd instanceof zzai) {
                return ((zzai) zzd).zza(zzgVar, list);
            }
            throw new IllegalArgumentException(String.format("Function %s is not defined", str));
        }
        throw new IllegalArgumentException(String.format("Command not found: %s", str));
    }
}
