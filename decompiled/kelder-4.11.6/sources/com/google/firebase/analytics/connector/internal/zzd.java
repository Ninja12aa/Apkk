package com.google.firebase.analytics.connector.internal;

import android.os.Bundle;
import g3.D0;
import g3.F0;
import java.util.Objects;

/* loaded from: classes.dex */
final class zzd implements F0 {
    final /* synthetic */ zze zza;

    public zzd(zze zzeVar) {
        Objects.requireNonNull(zzeVar);
        this.zza = zzeVar;
    }

    @Override // g3.F0
    public final void onEvent(String str, String str2, Bundle bundle, long j) {
        zze zzeVar = this.zza;
        if (zzeVar.zza.contains(str2)) {
            Bundle bundle2 = new Bundle();
            int i5 = zzc.zza;
            String g2 = D0.g(str2, D0.f9037f, D0.f9032a);
            if (g2 != null) {
                str2 = g2;
            }
            bundle2.putString("events", str2);
            zzeVar.zzd().onMessageTriggered(2, bundle2);
        }
    }
}
