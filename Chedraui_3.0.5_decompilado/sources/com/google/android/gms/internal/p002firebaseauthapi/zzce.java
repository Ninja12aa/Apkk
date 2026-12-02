package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
final class zzce extends zzat<zzfx, zzfu> {
    final /* synthetic */ zzcf zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzce(zzcf zzcfVar, Class cls) {
        super(cls);
        this.zza = zzcfVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzat
    public final /* bridge */ /* synthetic */ zzfx zza(zzyu zzyuVar) throws zzaae {
        return zzfx.zzd(zzyuVar, zzzj.zza());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzat
    public final /* bridge */ /* synthetic */ zzfu zzc(zzfx zzfxVar) throws GeneralSecurityException {
        zzft zzb = zzfu.zzb();
        zzb.zza(zzyu.zzn(zzlg.zza(zzfxVar.zza())));
        zzb.zzb(0);
        return zzb.zzk();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzat
    public final Map<String, zzas<zzfx>> zzd() throws GeneralSecurityException {
        HashMap hashMap = new HashMap();
        hashMap.put("AES128_GCM", zzcf.zzj(16, 1));
        hashMap.put("AES128_GCM_RAW", zzcf.zzj(16, 3));
        hashMap.put("AES256_GCM", zzcf.zzj(32, 1));
        hashMap.put("AES256_GCM_RAW", zzcf.zzj(32, 3));
        return Collections.unmodifiableMap(hashMap);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzat
    public final /* bridge */ /* synthetic */ void zze(zzfx zzfxVar) throws GeneralSecurityException {
        zzli.zzb(zzfxVar.zza());
    }
}
