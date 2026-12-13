package com.google.android.gms.internal.p001authapiphone;

import O6.B;
import android.app.Activity;
import android.content.Context;
import com.google.android.gms.common.api.internal.AbstractC0562v;
import com.google.android.gms.common.api.internal.InterfaceC0559s;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import p3.AbstractC1060a;
import u3.C1285d;

/* loaded from: classes.dex */
public final class zzab extends AbstractC1060a {
    public zzab(Activity activity) {
        super(activity);
    }

    public final Task<Void> startSmsRetriever() {
        B a2 = AbstractC0562v.a();
        a2.f5048d = new InterfaceC0559s() { // from class: com.google.android.gms.internal.auth-api-phone.zzx
            @Override // com.google.android.gms.common.api.internal.InterfaceC0559s
            public final void accept(Object obj, Object obj2) {
                ((zzh) ((zzw) obj).getService()).zzg(new zzz(zzab.this, (TaskCompletionSource) obj2));
            }
        };
        a2.f5049e = new C1285d[]{zzac.zzc};
        a2.f5046b = 1567;
        return doWrite(a2.a());
    }

    public final Task<Void> startSmsUserConsent(final String str) {
        B a2 = AbstractC0562v.a();
        a2.f5048d = new InterfaceC0559s() { // from class: com.google.android.gms.internal.auth-api-phone.zzy
            @Override // com.google.android.gms.common.api.internal.InterfaceC0559s
            public final void accept(Object obj, Object obj2) {
                ((zzh) ((zzw) obj).getService()).zzh(str, new zzaa(zzab.this, (TaskCompletionSource) obj2));
            }
        };
        a2.f5049e = new C1285d[]{zzac.zzd};
        a2.f5046b = 1568;
        return doWrite(a2.a());
    }

    public zzab(Context context) {
        super(context);
    }
}
