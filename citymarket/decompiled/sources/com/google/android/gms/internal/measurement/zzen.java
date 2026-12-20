package com.google.android.gms.internal.measurement;

import android.database.ContentObserver;
import android.os.Handler;

/* loaded from: classes.dex */
final class zzen extends ContentObserver {
    final /* synthetic */ zzeo zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzen(zzeo zzeoVar, Handler handler) {
        super(null);
        this.zza = zzeoVar;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z10) {
        this.zza.zzc();
    }
}
