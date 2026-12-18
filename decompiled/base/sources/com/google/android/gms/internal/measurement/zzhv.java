package com.google.android.gms.internal.measurement;

import android.util.Log;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@21.3.0 */
/* loaded from: classes.dex */
public final class zzhv extends zzib {
    /* JADX INFO: Access modifiers changed from: package-private */
    public zzhv(zzhy zzhyVar, String str, Boolean bool, boolean z) {
        super(zzhyVar, str, bool, true, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.zzib
    final /* synthetic */ Object zza(Object obj) {
        if (zzha.zzc.matcher(obj).matches()) {
            return Boolean.TRUE;
        }
        if (!zzha.zzd.matcher(obj).matches()) {
            Log.e("PhenotypeFlag", "Invalid boolean value for " + this.zzb + ": " + ((String) obj));
            return null;
        }
        return Boolean.FALSE;
    }
}
