package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
final class zzck extends zzat<zzgp, zzgm> {
    final /* synthetic */ zzcl zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzck(zzcl zzclVar, Class cls) {
        super(cls);
        this.zza = zzclVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzat
    public final /* bridge */ /* synthetic */ zzgp zza(zzyu zzyuVar) throws zzaae {
        return zzgp.zzc(zzyuVar, zzzj.zza());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzat
    public final /* bridge */ /* synthetic */ zzgm zzc(zzgp zzgpVar) throws GeneralSecurityException {
        zzgl zzb = zzgm.zzb();
        zzb.zzb(0);
        zzb.zza(zzyu.zzn(zzlg.zza(32)));
        return zzb.zzk();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzat
    public final Map<String, zzas<zzgp>> zzd() throws GeneralSecurityException {
        HashMap hashMap = new HashMap();
        hashMap.put("CHACHA20_POLY1305", new zzas(zzgp.zzb(), 1));
        hashMap.put("CHACHA20_POLY1305_RAW", new zzas(zzgp.zzb(), 3));
        return Collections.unmodifiableMap(hashMap);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzat
    public final /* bridge */ /* synthetic */ void zze(zzgp zzgpVar) throws GeneralSecurityException {
    }
}
