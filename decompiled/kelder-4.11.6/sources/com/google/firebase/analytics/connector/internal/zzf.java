package com.google.firebase.analytics.connector.internal;

import android.os.Bundle;
import g3.F0;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.Objects;

/* loaded from: classes.dex */
final class zzf implements F0 {
    final /* synthetic */ zzg zza;

    public zzf(zzg zzgVar) {
        Objects.requireNonNull(zzgVar);
        this.zza = zzgVar;
    }

    @Override // g3.F0
    public final void onEvent(String str, String str2, Bundle bundle, long j) {
        if (str == null || !zzc.zzc(str2)) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString(Constants.NAME, str2);
        bundle2.putLong("timestampInMillis", j);
        bundle2.putBundle("params", bundle);
        this.zza.zzd().onMessageTriggered(3, bundle2);
    }
}
