package com.google.firebase.analytics.connector;

import android.os.Bundle;

/* compiled from: com.google.firebase:firebase-measurement-connector@@20.0.0 */
/* loaded from: classes.dex */
public interface AnalyticsConnector {

    /* compiled from: com.google.firebase:firebase-measurement-connector@@20.0.0 */
    /* loaded from: classes.dex */
    public interface AnalyticsConnectorHandle {
    }

    /* compiled from: com.google.firebase:firebase-measurement-connector@@20.0.0 */
    /* loaded from: classes.dex */
    public interface AnalyticsConnectorListener {
        void onMessageTriggered(int i, Bundle bundle);
    }

    /* compiled from: com.google.firebase:firebase-measurement-connector@@20.0.0 */
    /* loaded from: classes.dex */
    public static class ConditionalUserProperty {
    }

    void logEvent(String str, String str2, Bundle bundle);

    AnalyticsConnectorHandle registerAnalyticsConnectorListener(String str, AnalyticsConnectorListener analyticsConnectorListener);

    void setUserProperty(String str, String str2, Object obj);
}
