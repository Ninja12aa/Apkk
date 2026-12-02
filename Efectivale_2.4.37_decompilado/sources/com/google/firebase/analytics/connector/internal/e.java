package com.google.firebase.analytics.connector.internal;

import android.os.Bundle;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import com.onesignal.outcomes.data.OutcomeEventsTable;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class e implements AppMeasurementSdk.OnEventListener {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ f f10286a;

    public e(f fVar) {
        this.f10286a = fVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzgz
    public final void a(String str, String str2, Bundle bundle, long j6) {
        AnalyticsConnector.AnalyticsConnectorListener analyticsConnectorListener;
        if (str != null && !str.equals("crash") && b.e(str2)) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("name", str2);
            bundle2.putLong("timestampInMillis", j6);
            bundle2.putBundle(OutcomeEventsTable.COLUMN_NAME_PARAMS, bundle);
            analyticsConnectorListener = this.f10286a.f10287a;
            analyticsConnectorListener.a(3, bundle2);
        }
    }
}
