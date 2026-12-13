package com.google.android.gms.internal.p001authapiphone;

import O6.B;
import android.app.Activity;
import android.content.Context;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.e;
import com.google.android.gms.common.api.h;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.api.internal.AbstractC0562v;
import com.google.android.gms.common.api.internal.InterfaceC0559s;
import com.google.android.gms.common.api.k;
import com.google.android.gms.common.api.l;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import u3.C1285d;

/* loaded from: classes.dex */
public final class zzr extends l {
    private static final h zza;
    private static final a zzb;
    private static final i zzc;

    static {
        h hVar = new h();
        zza = hVar;
        zzn zznVar = new zzn();
        zzb = zznVar;
        zzc = new i("SmsCodeAutofill.API", zznVar, hVar);
    }

    public zzr(Activity activity) {
        super(activity, activity, zzc, e.m, k.f10088c);
    }

    public final Task<Integer> checkPermissionState() {
        B a2 = AbstractC0562v.a();
        a2.f5049e = new C1285d[]{zzac.zza};
        a2.f5048d = new InterfaceC0559s() { // from class: com.google.android.gms.internal.auth-api-phone.zzk
            @Override // com.google.android.gms.common.api.internal.InterfaceC0559s
            public final void accept(Object obj, Object obj2) {
                ((zzh) ((zzw) obj).getService()).zzc(new zzp(zzr.this, (TaskCompletionSource) obj2));
            }
        };
        a2.f5046b = 1564;
        return doRead(a2.a());
    }

    public final Task<Boolean> hasOngoingSmsRequest(final String str) {
        D.g(str);
        D.a("The package name cannot be empty.", !str.isEmpty());
        B a2 = AbstractC0562v.a();
        a2.f5049e = new C1285d[]{zzac.zza};
        a2.f5048d = new InterfaceC0559s() { // from class: com.google.android.gms.internal.auth-api-phone.zzl
            @Override // com.google.android.gms.common.api.internal.InterfaceC0559s
            public final void accept(Object obj, Object obj2) {
                ((zzh) ((zzw) obj).getService()).zzd(str, new zzq(zzr.this, (TaskCompletionSource) obj2));
            }
        };
        a2.f5046b = 1565;
        return doRead(a2.a());
    }

    public final Task<Void> startSmsCodeRetriever() {
        B a2 = AbstractC0562v.a();
        a2.f5049e = new C1285d[]{zzac.zza};
        a2.f5048d = new InterfaceC0559s() { // from class: com.google.android.gms.internal.auth-api-phone.zzm
            @Override // com.google.android.gms.common.api.internal.InterfaceC0559s
            public final void accept(Object obj, Object obj2) {
                ((zzh) ((zzw) obj).getService()).zze(new zzo(zzr.this, (TaskCompletionSource) obj2));
            }
        };
        a2.f5046b = 1563;
        return doWrite(a2.a());
    }

    public zzr(Context context) {
        super(context, null, zzc, e.m, k.f10088c);
    }
}
