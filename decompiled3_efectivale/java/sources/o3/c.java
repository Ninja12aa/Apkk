package o3;

import android.os.Bundle;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import com.google.firebase.crashlytics.internal.analytics.AnalyticsEventLogger;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class c implements AnalyticsEventLogger {

    /* renamed from: a, reason: collision with root package name */
    private final AnalyticsConnector f14024a;

    public c(AnalyticsConnector analyticsConnector) {
        this.f14024a = analyticsConnector;
    }

    @Override // com.google.firebase.crashlytics.internal.analytics.AnalyticsEventLogger
    public void a(String str, Bundle bundle) {
        this.f14024a.a("clx", str, bundle);
    }
}
