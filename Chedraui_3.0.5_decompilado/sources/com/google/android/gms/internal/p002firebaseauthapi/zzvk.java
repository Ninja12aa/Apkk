package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.api.CommonStatusCodes;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.logging.Logger;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
final class zzvk extends zztl {
    final /* synthetic */ zzvn zza;
    private final String zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzvk(zzvn zzvnVar, zztl zztlVar, String str) {
        super(zztlVar);
        this.zza = zzvnVar;
        this.zzb = str;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zztl
    public final void zzb(String str) {
        Logger logger;
        HashMap hashMap;
        logger = zzvn.zza;
        logger.d("onCodeSent", new Object[0]);
        hashMap = this.zza.zzd;
        zzvm zzvmVar = (zzvm) hashMap.get(this.zzb);
        if (zzvmVar == null) {
            return;
        }
        Iterator<zztl> it = zzvmVar.zzb.iterator();
        while (it.hasNext()) {
            it.next().zzb(str);
        }
        zzvmVar.zzg = true;
        zzvmVar.zzd = str;
        if (zzvmVar.zza <= 0) {
            this.zza.zzh(this.zzb);
        } else if (!zzvmVar.zzc) {
            this.zza.zzn(this.zzb);
        } else {
            if (zzaf.zzd(zzvmVar.zze)) {
                return;
            }
            zzvn.zze(this.zza, this.zzb);
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zztl
    public final void zzh(Status status) {
        Logger logger;
        HashMap hashMap;
        logger = zzvn.zza;
        String statusCodeString = CommonStatusCodes.getStatusCodeString(status.getStatusCode());
        String statusMessage = status.getStatusMessage();
        StringBuilder sb = new StringBuilder(String.valueOf(statusCodeString).length() + 39 + String.valueOf(statusMessage).length());
        sb.append("SMS verification code request failed: ");
        sb.append(statusCodeString);
        sb.append(" ");
        sb.append(statusMessage);
        logger.e(sb.toString(), new Object[0]);
        hashMap = this.zza.zzd;
        zzvm zzvmVar = (zzvm) hashMap.get(this.zzb);
        if (zzvmVar == null) {
            return;
        }
        Iterator<zztl> it = zzvmVar.zzb.iterator();
        while (it.hasNext()) {
            it.next().zzh(status);
        }
        this.zza.zzj(this.zzb);
    }
}
