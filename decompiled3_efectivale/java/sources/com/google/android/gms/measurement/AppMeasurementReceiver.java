package com.google.android.gms.measurement;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.measurement.internal.f4;
import com.google.android.gms.measurement.internal.zzfh$zza;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class AppMeasurementReceiver extends x.a implements zzfh$zza {

    /* renamed from: a, reason: collision with root package name */
    private f4 f8014a;

    @Override // com.google.android.gms.measurement.internal.zzfh$zza
    public void a(Context context, Intent intent) {
        x.a.startWakefulService(context, intent);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (this.f8014a == null) {
            this.f8014a = new f4(this);
        }
        this.f8014a.a(context, intent);
    }
}
