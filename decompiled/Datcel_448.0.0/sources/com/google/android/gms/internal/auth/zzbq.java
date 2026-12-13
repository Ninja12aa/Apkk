package com.google.android.gms.internal.auth;

import android.content.Context;
import com.google.android.gms.common.api.o;
import q3.C1165a;

/* loaded from: classes.dex */
final class zzbq extends zzbi {
    final /* synthetic */ C1165a zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbq(zzbt zzbtVar, o oVar, C1165a c1165a) {
        super(oVar);
        this.zza = c1165a;
    }

    @Override // com.google.android.gms.internal.auth.zzbi
    public final void zza(Context context, zzbh zzbhVar) {
        zzbhVar.zze(new zzbp(this), this.zza);
    }
}
