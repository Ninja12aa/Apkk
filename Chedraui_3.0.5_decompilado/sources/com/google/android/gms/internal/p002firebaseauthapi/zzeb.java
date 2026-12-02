package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
final class zzeb extends zzat<zzeq, zzen> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public zzeb(zzec zzecVar, Class cls) {
        super(cls);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzat
    public final /* bridge */ /* synthetic */ zzeq zza(zzyu zzyuVar) throws zzaae {
        return zzeq.zzd(zzyuVar, zzzj.zza());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzat
    public final /* bridge */ /* synthetic */ zzen zzc(zzeq zzeqVar) throws GeneralSecurityException {
        zzeq zzeqVar2 = zzeqVar;
        zzem zzb = zzen.zzb();
        zzb.zzc(0);
        zzb.zza(zzyu.zzn(zzlg.zza(zzeqVar2.zza())));
        zzb.zzb(zzeqVar2.zze());
        return zzb.zzk();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzat
    public final Map<String, zzas<zzeq>> zzd() throws GeneralSecurityException {
        HashMap hashMap = new HashMap();
        zzep zzb = zzeq.zzb();
        zzb.zza(32);
        zzes zzb2 = zzet.zzb();
        zzb2.zza(16);
        zzb.zzb(zzb2.zzk());
        hashMap.put("AES_CMAC", new zzas(zzb.zzk(), 1));
        zzep zzb3 = zzeq.zzb();
        zzb3.zza(32);
        zzes zzb4 = zzet.zzb();
        zzb4.zza(16);
        zzb3.zzb(zzb4.zzk());
        hashMap.put("AES256_CMAC", new zzas(zzb3.zzk(), 1));
        zzep zzb5 = zzeq.zzb();
        zzb5.zza(32);
        zzes zzb6 = zzet.zzb();
        zzb6.zza(16);
        zzb5.zzb(zzb6.zzk());
        hashMap.put("AES256_CMAC_RAW", new zzas(zzb5.zzk(), 3));
        return Collections.unmodifiableMap(hashMap);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzat
    public final /* bridge */ /* synthetic */ void zze(zzeq zzeqVar) throws GeneralSecurityException {
        zzeq zzeqVar2 = zzeqVar;
        zzec.zzl(zzeqVar2.zze());
        zzec.zzm(zzeqVar2.zza());
    }
}
