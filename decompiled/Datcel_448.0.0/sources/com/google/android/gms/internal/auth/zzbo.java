package com.google.android.gms.internal.auth;

import O6.B;
import android.app.Activity;
import android.content.Context;
import com.google.android.gms.common.api.internal.AbstractC0562v;
import com.google.android.gms.common.api.internal.InterfaceC0559s;
import com.google.android.gms.common.api.k;
import com.google.android.gms.common.api.l;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import m3.AbstractC0988b;
import m3.C0989c;
import q3.C1165a;
import q3.C1166b;

/* loaded from: classes.dex */
public final class zzbo extends l {
    public zzbo(Activity activity, C0989c c0989c) {
        super(activity, activity, AbstractC0988b.f14249a, c0989c == null ? C0989c.f14250b : c0989c, k.f10088c);
    }

    public final Task<String> getSpatulaHeader() {
        B a2 = AbstractC0562v.a();
        a2.f5048d = new InterfaceC0559s() { // from class: com.google.android.gms.internal.auth.zzbk
            @Override // com.google.android.gms.common.api.internal.InterfaceC0559s
            public final void accept(Object obj, Object obj2) {
                ((zzbh) ((zzbe) obj).getService()).zzd(new zzbn(zzbo.this, (TaskCompletionSource) obj2));
            }
        };
        a2.f5046b = 1520;
        return doRead(a2.a());
    }

    public final Task<C1166b> performProxyRequest(final C1165a c1165a) {
        B a2 = AbstractC0562v.a();
        a2.f5048d = new InterfaceC0559s() { // from class: com.google.android.gms.internal.auth.zzbl
            @Override // com.google.android.gms.common.api.internal.InterfaceC0559s
            public final void accept(Object obj, Object obj2) {
                zzbo zzboVar = zzbo.this;
                C1165a c1165a2 = c1165a;
                ((zzbh) ((zzbe) obj).getService()).zze(new zzbm(zzboVar, (TaskCompletionSource) obj2), c1165a2);
            }
        };
        a2.f5046b = 1518;
        return doWrite(a2.a());
    }

    public zzbo(Context context, C0989c c0989c) {
        super(context, null, AbstractC0988b.f14249a, c0989c == null ? C0989c.f14250b : c0989c, k.f10088c);
    }
}
