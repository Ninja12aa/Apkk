package com.google.android.gms.internal.p002firebaseauthapi;

import B2.x;
import com.google.android.gms.common.api.Status;
import h.e;
import java.util.HashMap;
import java.util.Iterator;
import org.apache.tika.utils.StringUtils;
import x3.C1439a;

/* loaded from: classes.dex */
final class zzafz extends zzaeg {
    private final String zza;
    private final /* synthetic */ zzafu zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzafz(zzafu zzafuVar, zzaeg zzaegVar, String str) {
        super(zzaegVar);
        this.zzb = zzafuVar;
        this.zza = str;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaeg
    public final void zza(Status status) {
        C1439a c1439a;
        HashMap hashMap;
        c1439a = zzafu.zza;
        StringBuilder l = e.l("SMS verification code request failed: ", x.o(status.f9979a), StringUtils.SPACE);
        l.append(status.f9980b);
        c1439a.c(l.toString(), new Object[0]);
        hashMap = this.zzb.zzd;
        zzagb zzagbVar = (zzagb) hashMap.get(this.zza);
        if (zzagbVar == null) {
            return;
        }
        Iterator<zzaeg> it = zzagbVar.zzb.iterator();
        while (it.hasNext()) {
            it.next().zza(status);
        }
        this.zzb.zzb(this.zza);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaeg
    public final void zzb(String str) {
        C1439a c1439a;
        HashMap hashMap;
        c1439a = zzafu.zza;
        c1439a.a("onCodeSent", new Object[0]);
        hashMap = this.zzb.zzd;
        zzagb zzagbVar = (zzagb) hashMap.get(this.zza);
        if (zzagbVar == null) {
            return;
        }
        Iterator<zzaeg> it = zzagbVar.zzb.iterator();
        while (it.hasNext()) {
            it.next().zzb(str);
        }
        zzagbVar.zzg = true;
        zzagbVar.zzd = str;
        if (zzagbVar.zza <= 0) {
            this.zzb.zze(this.zza);
        } else if (!zzagbVar.zzc) {
            this.zzb.zzd(this.zza);
        } else {
            if (zzae.zzc(zzagbVar.zze)) {
                return;
            }
            zzafu.zzb(this.zzb, this.zza);
        }
    }
}
