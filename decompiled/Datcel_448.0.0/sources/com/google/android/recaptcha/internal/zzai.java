package com.google.android.recaptcha.internal;

import Q7.C;
import Q7.E;
import java.util.TimerTask;

/* loaded from: classes.dex */
public final class zzai extends TimerTask {
    final /* synthetic */ zzan zza;

    public zzai(zzan zzanVar) {
        this.zza = zzanVar;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        C c3;
        zzan zzanVar = this.zza;
        c3 = zzanVar.zzb;
        E.p(c3, new zzaj(zzanVar, null));
    }
}
