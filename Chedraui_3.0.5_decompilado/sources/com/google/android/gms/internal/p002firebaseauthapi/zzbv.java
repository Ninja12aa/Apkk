package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
final class zzbv extends zzat<zzez, zzew> {
    final /* synthetic */ zzbw zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbv(zzbw zzbwVar, Class cls) {
        super(cls);
        this.zza = zzbwVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzat
    public final /* bridge */ /* synthetic */ zzez zza(zzyu zzyuVar) throws zzaae {
        return zzez.zzc(zzyuVar, zzzj.zza());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzat
    public final /* bridge */ /* synthetic */ zzew zzc(zzez zzezVar) throws GeneralSecurityException {
        zzez zzezVar2 = zzezVar;
        new zzbz();
        zzfc zzg = zzby.zzg(zzezVar2.zzd());
        zzht zzc = new zzef().zza().zzc(zzezVar2.zze());
        zzev zzb = zzew.zzb();
        zzb.zza(zzg);
        zzb.zzb(zzc);
        zzb.zzc(0);
        return zzb.zzk();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzat
    public final Map<String, zzas<zzez>> zzd() throws GeneralSecurityException {
        HashMap hashMap = new HashMap();
        hashMap.put("AES128_CTR_HMAC_SHA256", zzbw.zzj(16, 16, 32, 16, zzhq.SHA256, 1));
        hashMap.put("AES128_CTR_HMAC_SHA256_RAW", zzbw.zzj(16, 16, 32, 16, zzhq.SHA256, 3));
        hashMap.put("AES256_CTR_HMAC_SHA256", zzbw.zzj(32, 16, 32, 32, zzhq.SHA256, 1));
        hashMap.put("AES256_CTR_HMAC_SHA256_RAW", zzbw.zzj(32, 16, 32, 32, zzhq.SHA256, 3));
        return Collections.unmodifiableMap(hashMap);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzat
    public final /* bridge */ /* synthetic */ void zze(zzez zzezVar) throws GeneralSecurityException {
        zzez zzezVar2 = zzezVar;
        ((zzby) new zzbz().zza()).zze(zzezVar2.zzd());
        new zzef().zza().zze(zzezVar2.zze());
        zzli.zzb(zzezVar2.zzd().zza());
    }
}
