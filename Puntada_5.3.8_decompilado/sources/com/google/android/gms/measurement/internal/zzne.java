package com.google.android.gms.measurement.internal;

import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzne implements zzgc {
    private final /* synthetic */ String zza;
    private final /* synthetic */ zznc zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzne(zznc zzncVar, String str) {
        this.zza = str;
        this.zzb = zzncVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzgc
    public final void zza(String str, int i, Throwable th, byte[] bArr, Map map) {
        this.zzb.zza(true, i, th, bArr, this.zza);
    }
}
