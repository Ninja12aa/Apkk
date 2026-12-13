package com.google.android.gms.internal.p002firebaseauthapi;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.common.api.Status;
import java.util.HashMap;
import x3.C1439a;

/* loaded from: classes.dex */
final class zzafy extends BroadcastReceiver {
    private final String zza;
    private final /* synthetic */ zzafu zzb;

    public zzafy(zzafu zzafuVar, String str) {
        this.zzb = zzafuVar;
        this.zza = str;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        HashMap hashMap;
        C1439a c1439a;
        C1439a c1439a2;
        if ("com.google.android.gms.auth.api.phone.SMS_RETRIEVED".equals(intent.getAction())) {
            Bundle extras = intent.getExtras();
            if (((Status) extras.get("com.google.android.gms.auth.api.phone.EXTRA_STATUS")).f9979a == 0) {
                String str = (String) extras.get("com.google.android.gms.auth.api.phone.EXTRA_SMS_MESSAGE");
                hashMap = this.zzb.zzd;
                zzagb zzagbVar = (zzagb) hashMap.get(this.zza);
                if (zzagbVar == null) {
                    c1439a2 = zzafu.zza;
                    c1439a2.c("Verification code received with no active retrieval session.", new Object[0]);
                } else {
                    String zza = zzafu.zza(str);
                    zzagbVar.zze = zza;
                    if (zza == null) {
                        c1439a = zzafu.zza;
                        c1439a.c("Unable to extract verification code.", new Object[0]);
                    } else if (!zzae.zzc(zzagbVar.zzd)) {
                        zzafu.zzb(this.zzb, this.zza);
                    }
                }
            }
            context.getApplicationContext().unregisterReceiver(this);
        }
    }
}
