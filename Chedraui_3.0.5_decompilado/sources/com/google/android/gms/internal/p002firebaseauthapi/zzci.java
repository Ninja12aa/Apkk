package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
public final class zzci extends zzav<zzga> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public zzci() {
        super(zzga.class, new zzcg(zzag.class));
    }

    public static void zzj(boolean z) throws GeneralSecurityException {
        if (zzl()) {
            zzbn.zzm(new zzci(), true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ zzas zzk(int i, int i2) {
        zzgc zzb = zzgd.zzb();
        zzb.zza(i);
        return new zzas(zzb.zzk(), i2);
    }

    private static boolean zzl() {
        try {
            Cipher.getInstance("AES/GCM-SIV/NoPadding");
            return true;
        } catch (NoSuchAlgorithmException | NoSuchPaddingException unused) {
            return false;
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzav
    public final zzat<?, zzga> zza() {
        return new zzch(this, zzgd.class);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzav
    public final zzid zzb() {
        return zzid.SYMMETRIC;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzav
    public final /* bridge */ /* synthetic */ zzga zzc(zzyu zzyuVar) throws zzaae {
        return zzga.zzd(zzyuVar, zzzj.zza());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzav
    public final String zzg() {
        return "type.googleapis.com/google.crypto.tink.AesGcmSivKey";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzav
    public final /* bridge */ /* synthetic */ void zzi(zzga zzgaVar) throws GeneralSecurityException {
        zzga zzgaVar2 = zzgaVar;
        zzli.zzc(zzgaVar2.zza(), 0);
        zzli.zzb(zzgaVar2.zze().zzd());
    }
}
