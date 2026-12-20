package com.google.android.gms.measurement.internal;

import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
final class zzkc implements zzep {
    final /* synthetic */ String zza;
    final /* synthetic */ zzki zzb;

    zzkc(zzki zzkiVar, String str) {
        this.zzb = zzkiVar;
        this.zza = str;
    }

    @Override // com.google.android.gms.measurement.internal.zzep
    public final void zza(String str, int i10, Throwable th, byte[] bArr, Map<String, List<String>> map) {
        this.zzb.zzD(i10, th, bArr, this.zza);
    }
}
