package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Arrays;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
final class zzdq implements zzki {
    private final String zza;
    private final int zzb;
    private zzfu zzc;
    private zzew zzd;
    private int zze;
    private zzgg zzf;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzdq(zzij zzijVar) throws GeneralSecurityException {
        String zzf = zzijVar.zzf();
        this.zza = zzf;
        if (zzf.equals(zzbp.zzb)) {
            try {
                zzfx zzd = zzfx.zzd(zzijVar.zze(), zzzj.zza());
                this.zzc = (zzfu) zzbn.zzd(zzijVar);
                this.zzb = zzd.zza();
                return;
            } catch (zzaae e) {
                throw new GeneralSecurityException("invalid KeyFormat protobuf, expected AesGcmKeyFormat", e);
            }
        }
        if (zzf.equals(zzbp.zza)) {
            try {
                zzez zzc = zzez.zzc(zzijVar.zze(), zzzj.zza());
                this.zzd = (zzew) zzbn.zzd(zzijVar);
                this.zze = zzc.zzd().zza();
                this.zzb = this.zze + zzc.zze().zza();
                return;
            } catch (zzaae e2) {
                throw new GeneralSecurityException("invalid KeyFormat protobuf, expected AesCtrHmacAeadKeyFormat", e2);
            }
        }
        if (zzf.equals(zzdb.zza)) {
            try {
                zzgj zzd2 = zzgj.zzd(zzijVar.zze(), zzzj.zza());
                this.zzf = (zzgg) zzbn.zzd(zzijVar);
                this.zzb = zzd2.zza();
                return;
            } catch (zzaae e3) {
                throw new GeneralSecurityException("invalid KeyFormat protobuf, expected AesCtrHmacAeadKeyFormat", e3);
            }
        }
        String valueOf = String.valueOf(zzf);
        throw new GeneralSecurityException(valueOf.length() != 0 ? "unsupported AEAD DEM key type: ".concat(valueOf) : new String("unsupported AEAD DEM key type: "));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzki
    public final int zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzki
    public final zzdr zzb(byte[] bArr) throws GeneralSecurityException {
        if (bArr.length != this.zzb) {
            throw new GeneralSecurityException("Symmetric key has incorrect length");
        }
        if (this.zza.equals(zzbp.zzb)) {
            zzft zzb = zzfu.zzb();
            zzb.zzj(this.zzc);
            zzb.zza(zzyu.zzo(bArr, 0, this.zzb));
            return new zzdr((zzag) zzbn.zzh(this.zza, zzb.zzk(), zzag.class));
        }
        if (this.zza.equals(zzbp.zza)) {
            byte[] copyOfRange = Arrays.copyOfRange(bArr, 0, this.zze);
            byte[] copyOfRange2 = Arrays.copyOfRange(bArr, this.zze, this.zzb);
            zzfb zzb2 = zzfc.zzb();
            zzb2.zzj(this.zzd.zze());
            zzb2.zza(zzyu.zzn(copyOfRange));
            zzfc zzk = zzb2.zzk();
            zzhs zzb3 = zzht.zzb();
            zzb3.zzj(this.zzd.zzf());
            zzb3.zza(zzyu.zzn(copyOfRange2));
            zzht zzk2 = zzb3.zzk();
            zzev zzb4 = zzew.zzb();
            zzb4.zzc(this.zzd.zza());
            zzb4.zza(zzk);
            zzb4.zzb(zzk2);
            return new zzdr((zzag) zzbn.zzh(this.zza, zzb4.zzk(), zzag.class));
        }
        if (this.zza.equals(zzdb.zza)) {
            zzgf zzb5 = zzgg.zzb();
            zzb5.zzj(this.zzf);
            zzb5.zza(zzyu.zzo(bArr, 0, this.zzb));
            return new zzdr((zzak) zzbn.zzh(this.zza, zzb5.zzk(), zzak.class));
        }
        throw new GeneralSecurityException("unknown DEM key type");
    }
}
