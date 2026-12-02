package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
final class zzch extends zzat<zzgd, zzga> {
    final /* synthetic */ zzci zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzch(zzci zzciVar, Class cls) {
        super(cls);
        this.zza = zzciVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzat
    public final /* bridge */ /* synthetic */ zzgd zza(zzyu zzyuVar) throws zzaae {
        return zzgd.zzd(zzyuVar, zzzj.zza());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzat
    public final /* bridge */ /* synthetic */ zzga zzc(zzgd zzgdVar) throws GeneralSecurityException {
        zzfz zzb = zzga.zzb();
        zzb.zza(zzyu.zzn(zzlg.zza(zzgdVar.zza())));
        zzb.zzb(0);
        return zzb.zzk();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzat
    public final Map<String, zzas<zzgd>> zzd() throws GeneralSecurityException {
        HashMap hashMap = new HashMap();
        hashMap.put("AES128_GCM_SIV", zzci.zzk(16, 1));
        hashMap.put("AES128_GCM_SIV_RAW", zzci.zzk(16, 3));
        hashMap.put("AES256_GCM_SIV", zzci.zzk(32, 1));
        hashMap.put("AES256_GCM_SIV_RAW", zzci.zzk(32, 3));
        return Collections.unmodifiableMap(hashMap);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzat
    public final /* bridge */ /* synthetic */ void zze(zzgd zzgdVar) throws GeneralSecurityException {
        zzli.zzb(zzgdVar.zza());
    }
}
