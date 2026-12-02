package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
public final class zzef extends zzav<zzht> {
    public zzef() {
        super(zzht.class, new zzed(zzbb.class));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ zzas zzk(int i, int i2, zzhq zzhqVar, int i3) {
        zzhv zzb = zzhw.zzb();
        zzhy zzc = zzhz.zzc();
        zzc.zza(zzhqVar);
        zzc.zzb(i2);
        zzb.zzb(zzc.zzk());
        zzb.zza(i);
        return new zzas(zzb.zzk(), i3);
    }

    public static final void zzl(zzht zzhtVar) throws GeneralSecurityException {
        zzli.zzc(zzhtVar.zza(), 0);
        if (zzhtVar.zzg().zzd() < 16) {
            throw new GeneralSecurityException("key too short");
        }
        zzm(zzhtVar.zzf());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zzm(zzhz zzhzVar) throws GeneralSecurityException {
        if (zzhzVar.zza() < 10) {
            throw new GeneralSecurityException("tag size too small");
        }
        zzhq zzhqVar = zzhq.UNKNOWN_HASH;
        int ordinal = zzhzVar.zzb().ordinal();
        if (ordinal == 1) {
            if (zzhzVar.zza() > 20) {
                throw new GeneralSecurityException("tag size too big");
            }
            return;
        }
        if (ordinal == 2) {
            if (zzhzVar.zza() > 48) {
                throw new GeneralSecurityException("tag size too big");
            }
            return;
        }
        if (ordinal == 3) {
            if (zzhzVar.zza() > 32) {
                throw new GeneralSecurityException("tag size too big");
            }
        } else if (ordinal == 4) {
            if (zzhzVar.zza() > 64) {
                throw new GeneralSecurityException("tag size too big");
            }
        } else {
            if (ordinal == 5) {
                if (zzhzVar.zza() > 28) {
                    throw new GeneralSecurityException("tag size too big");
                }
                return;
            }
            throw new GeneralSecurityException("unknown hash type");
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzav
    public final zzat<?, zzht> zza() {
        return new zzee(this, zzhw.class);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzav
    public final zzid zzb() {
        return zzid.SYMMETRIC;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzav
    public final /* bridge */ /* synthetic */ zzht zzc(zzyu zzyuVar) throws zzaae {
        return zzht.zze(zzyuVar, zzzj.zza());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzav
    public final String zzg() {
        return "type.googleapis.com/google.crypto.tink.HmacKey";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzav
    public final /* bridge */ /* synthetic */ void zzi(zzht zzhtVar) throws GeneralSecurityException {
        zzl(zzhtVar);
    }
}
