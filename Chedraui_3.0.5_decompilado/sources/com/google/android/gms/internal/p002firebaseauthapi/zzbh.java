package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzaaz;
import java.security.GeneralSecurityException;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
public final class zzbh<PrimitiveT, KeyProtoT extends zzaaz, PublicKeyProtoT extends zzaaz> extends zzap<PrimitiveT, KeyProtoT> implements zzan {
    private final zzbi<KeyProtoT, PublicKeyProtoT> zza;
    private final zzav<PublicKeyProtoT> zzb;

    public zzbh(zzbi<KeyProtoT, PublicKeyProtoT> zzbiVar, zzav<PublicKeyProtoT> zzavVar, Class<PrimitiveT> cls) {
        super(zzbiVar, cls);
        this.zza = zzbiVar;
        this.zzb = zzavVar;
    }

    public final zzie zze(zzyu zzyuVar) throws GeneralSecurityException {
        try {
            zzhd zzd = zzhd.zzd(zzyuVar, zzzj.zza());
            zzdg.zzl(zzd);
            zzhg zze = zzd.zze();
            this.zzb.zzi(zze);
            zzib zza = zzie.zza();
            zza.zzb("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPublicKey");
            zza.zzc(zze.zzo());
            zza.zza(zzid.ASYMMETRIC_PUBLIC);
            return zza.zzk();
        } catch (zzaae e) {
            throw new GeneralSecurityException("expected serialized proto of type ", e);
        }
    }
}
