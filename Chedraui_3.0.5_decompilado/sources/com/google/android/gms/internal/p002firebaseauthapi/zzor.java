package com.google.android.gms.internal.p002firebaseauthapi;

import android.text.TextUtils;
import com.google.android.gms.common.api.Status;
import com.google.firebase.FirebaseError;
import com.google.firebase.auth.PhoneAuthCredential;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
final class zzor implements zzuz<zzxz> {
    final /* synthetic */ zzuz zza;
    final /* synthetic */ zzos zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzor(zzos zzosVar, zzuz zzuzVar) {
        this.zzb = zzosVar;
        this.zza = zzuzVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzuy
    public final void zza(String str) {
        this.zza.zza(str);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzuz
    public final /* bridge */ /* synthetic */ void zzb(zzxz zzxzVar) {
        zzxz zzxzVar2 = zzxzVar;
        if (!TextUtils.isEmpty(zzxzVar2.zzf())) {
            this.zzb.zzb.zzg(new Status(FirebaseError.ERROR_CREDENTIAL_ALREADY_IN_USE), PhoneAuthCredential.zzd(zzxzVar2.zzd(), zzxzVar2.zzf()));
        } else {
            this.zzb.zzc.zzO(new zzwq(zzxzVar2.zze(), zzxzVar2.zzc(), Long.valueOf(zzxzVar2.zzb()), "Bearer"), null, "phone", Boolean.valueOf(zzxzVar2.zzg()), null, this.zzb.zzb, this.zza);
        }
    }
}
