package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.api.AppMeasurementSdk;

/* loaded from: classes2.dex */
final class zzhc implements Runnable {
    final /* synthetic */ Bundle zza;
    final /* synthetic */ zzhr zzb;

    zzhc(zzhr zzhrVar, Bundle bundle) {
        this.zzb = zzhrVar;
        this.zza = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzhr zzhrVar = this.zzb;
        Bundle bundle = this.zza;
        zzhrVar.zzg();
        zzhrVar.zzb();
        Preconditions.checkNotNull(bundle);
        Preconditions.checkNotEmpty(bundle.getString(AppMeasurementSdk.ConditionalUserProperty.NAME));
        if (!zzhrVar.zzs.zzF()) {
            zzhrVar.zzs.zzau().zzk().zza("Conditional property not cleared since app measurement is disabled");
        } else {
            try {
                zzhrVar.zzs.zzy().zzm(new zzaa(bundle.getString("app_id"), bundle.getString("origin"), zzhrVar.zzs.zzc().zzn(null, zzea.zzaA) ? new zzkl(bundle.getString(AppMeasurementSdk.ConditionalUserProperty.NAME), 0L, null, "") : new zzkl(bundle.getString(AppMeasurementSdk.ConditionalUserProperty.NAME), 0L, null, null), bundle.getLong(AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP), bundle.getBoolean(AppMeasurementSdk.ConditionalUserProperty.ACTIVE), bundle.getString(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_EVENT_NAME), null, bundle.getLong(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_TIMEOUT), null, bundle.getLong(AppMeasurementSdk.ConditionalUserProperty.TIME_TO_LIVE), zzhrVar.zzs.zzl().zzV(bundle.getString("app_id"), bundle.getString(AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_NAME), bundle.getBundle(AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_PARAMS), bundle.getString("origin"), bundle.getLong(AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP), true, false)));
            } catch (IllegalArgumentException unused) {
            }
        }
    }
}
