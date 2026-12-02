package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
final class zzdf extends zzat<zzgx, zzhd> {
    final /* synthetic */ zzdg zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdf(zzdg zzdgVar, Class cls) {
        super(cls);
        this.zza = zzdgVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzat
    public final /* bridge */ /* synthetic */ zzgx zza(zzyu zzyuVar) throws zzaae {
        return zzgx.zzc(zzyuVar, zzzj.zza());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzat
    public final /* bridge */ /* synthetic */ zzhd zzc(zzgx zzgxVar) throws GeneralSecurityException {
        zzgx zzgxVar2 = zzgxVar;
        ECParameterSpec zzf = zzkn.zzf(zzdp.zzc(zzgxVar2.zzd().zzf().zzd()));
        KeyPairGenerator zza = zzkp.zzf.zza("EC");
        zza.initialize(zzf);
        KeyPair generateKeyPair = zza.generateKeyPair();
        ECPublicKey eCPublicKey = (ECPublicKey) generateKeyPair.getPublic();
        ECPrivateKey eCPrivateKey = (ECPrivateKey) generateKeyPair.getPrivate();
        ECPoint w = eCPublicKey.getW();
        zzhf zzc = zzhg.zzc();
        zzc.zzb(0);
        zzc.zza(zzgxVar2.zzd());
        zzc.zzc(zzyu.zzn(w.getAffineX().toByteArray()));
        zzc.zzd(zzyu.zzn(w.getAffineY().toByteArray()));
        zzhg zzk = zzc.zzk();
        zzhc zzb = zzhd.zzb();
        zzb.zzc(0);
        zzb.zzb(zzk);
        zzb.zza(zzyu.zzn(eCPrivateKey.getS().toByteArray()));
        return zzb.zzk();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzat
    public final Map<String, zzas<zzgx>> zzd() throws GeneralSecurityException {
        byte[] bArr;
        byte[] bArr2;
        byte[] bArr3;
        byte[] bArr4;
        byte[] bArr5;
        byte[] bArr6;
        byte[] bArr7;
        byte[] bArr8;
        byte[] bArr9;
        HashMap hashMap = new HashMap();
        zzhl zzhlVar = zzhl.NIST_P256;
        zzhq zzhqVar = zzhq.SHA256;
        zzgr zzgrVar = zzgr.UNCOMPRESSED;
        zzaq zza = zzar.zza("AES128_GCM");
        bArr = zzdg.zza;
        hashMap.put("ECIES_P256_HKDF_HMAC_SHA256_AES128_GCM", zzdg.zzk(zzhlVar, zzhqVar, zzgrVar, zza, bArr, 1));
        zzhl zzhlVar2 = zzhl.NIST_P256;
        zzhq zzhqVar2 = zzhq.SHA256;
        zzgr zzgrVar2 = zzgr.UNCOMPRESSED;
        zzaq zza2 = zzar.zza("AES128_GCM");
        bArr2 = zzdg.zza;
        hashMap.put("ECIES_P256_HKDF_HMAC_SHA256_AES128_GCM_RAW", zzdg.zzk(zzhlVar2, zzhqVar2, zzgrVar2, zza2, bArr2, 3));
        zzhl zzhlVar3 = zzhl.NIST_P256;
        zzhq zzhqVar3 = zzhq.SHA256;
        zzgr zzgrVar3 = zzgr.COMPRESSED;
        zzaq zza3 = zzar.zza("AES128_GCM");
        bArr3 = zzdg.zza;
        hashMap.put("ECIES_P256_COMPRESSED_HKDF_HMAC_SHA256_AES128_GCM", zzdg.zzk(zzhlVar3, zzhqVar3, zzgrVar3, zza3, bArr3, 1));
        zzhl zzhlVar4 = zzhl.NIST_P256;
        zzhq zzhqVar4 = zzhq.SHA256;
        zzgr zzgrVar4 = zzgr.COMPRESSED;
        zzaq zza4 = zzar.zza("AES128_GCM");
        bArr4 = zzdg.zza;
        hashMap.put("ECIES_P256_COMPRESSED_HKDF_HMAC_SHA256_AES128_GCM_RAW", zzdg.zzk(zzhlVar4, zzhqVar4, zzgrVar4, zza4, bArr4, 3));
        zzhl zzhlVar5 = zzhl.NIST_P256;
        zzhq zzhqVar5 = zzhq.SHA256;
        zzgr zzgrVar5 = zzgr.COMPRESSED;
        zzaq zza5 = zzar.zza("AES128_GCM");
        bArr5 = zzdg.zza;
        hashMap.put("ECIES_P256_HKDF_HMAC_SHA256_AES128_GCM_COMPRESSED_WITHOUT_PREFIX", zzdg.zzk(zzhlVar5, zzhqVar5, zzgrVar5, zza5, bArr5, 3));
        zzhl zzhlVar6 = zzhl.NIST_P256;
        zzhq zzhqVar6 = zzhq.SHA256;
        zzgr zzgrVar6 = zzgr.UNCOMPRESSED;
        zzaq zza6 = zzar.zza("AES128_CTR_HMAC_SHA256");
        bArr6 = zzdg.zza;
        hashMap.put("ECIES_P256_HKDF_HMAC_SHA256_AES128_CTR_HMAC_SHA256", zzdg.zzk(zzhlVar6, zzhqVar6, zzgrVar6, zza6, bArr6, 1));
        zzhl zzhlVar7 = zzhl.NIST_P256;
        zzhq zzhqVar7 = zzhq.SHA256;
        zzgr zzgrVar7 = zzgr.UNCOMPRESSED;
        zzaq zza7 = zzar.zza("AES128_CTR_HMAC_SHA256");
        bArr7 = zzdg.zza;
        hashMap.put("ECIES_P256_HKDF_HMAC_SHA256_AES128_CTR_HMAC_SHA256_RAW", zzdg.zzk(zzhlVar7, zzhqVar7, zzgrVar7, zza7, bArr7, 3));
        zzhl zzhlVar8 = zzhl.NIST_P256;
        zzhq zzhqVar8 = zzhq.SHA256;
        zzgr zzgrVar8 = zzgr.COMPRESSED;
        zzaq zza8 = zzar.zza("AES128_CTR_HMAC_SHA256");
        bArr8 = zzdg.zza;
        hashMap.put("ECIES_P256_COMPRESSED_HKDF_HMAC_SHA256_AES128_CTR_HMAC_SHA256", zzdg.zzk(zzhlVar8, zzhqVar8, zzgrVar8, zza8, bArr8, 1));
        zzhl zzhlVar9 = zzhl.NIST_P256;
        zzhq zzhqVar9 = zzhq.SHA256;
        zzgr zzgrVar9 = zzgr.COMPRESSED;
        zzaq zza9 = zzar.zza("AES128_CTR_HMAC_SHA256");
        bArr9 = zzdg.zza;
        hashMap.put("ECIES_P256_COMPRESSED_HKDF_HMAC_SHA256_AES128_CTR_HMAC_SHA256_RAW", zzdg.zzk(zzhlVar9, zzhqVar9, zzgrVar9, zza9, bArr9, 3));
        return Collections.unmodifiableMap(hashMap);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzat
    public final /* bridge */ /* synthetic */ void zze(zzgx zzgxVar) throws GeneralSecurityException {
        zzdp.zzb(zzgxVar.zzd());
    }
}
