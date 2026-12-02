package com.google.android.gms.internal.p002firebaseauthapi;

import android.text.TextUtils;
import com.google.firebase.auth.internal.zzai;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
final class zzoy implements zzuz<zzyb> {
    final /* synthetic */ zzoz zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzoy(zzoz zzozVar) {
        this.zza = zzozVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzuy
    public final void zza(String str) {
        this.zza.zzb.zzh(zzai.zza(str));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzuz
    public final /* bridge */ /* synthetic */ void zzb(zzyb zzybVar) {
        zzyb zzybVar2 = zzybVar;
        if (TextUtils.isEmpty(zzybVar2.zzb()) || TextUtils.isEmpty(zzybVar2.zzc())) {
            this.zza.zzb.zzh(zzai.zza("INTERNAL_SUCCESS_SIGN_OUT"));
            return;
        }
        this.zza.zzc.zzO(new zzwq(zzybVar2.zzc(), zzybVar2.zzb(), Long.valueOf(zzws.zza(zzybVar2.zzb())), "Bearer"), null, null, false, null, this.zza.zzb, this);
    }
}
