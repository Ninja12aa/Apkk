package com.google.firebase.analytics.connector;

import android.os.Bundle;

/* loaded from: classes2.dex */
public interface AnalyticsConnector {

    /* loaded from: classes2.dex */
    public interface AnalyticsConnectorHandle {
    }

    /* loaded from: classes2.dex */
    public interface AnalyticsConnectorListener {
        void onMessageTriggered(int i, Bundle bundle);
    }

    /* loaded from: classes2.dex */
    public static class ConditionalUserProperty {
    }

    void logEvent(String str, String str2, Bundle bundle);

    AnalyticsConnectorHandle registerAnalyticsConnectorListener(String str, AnalyticsConnectorListener analyticsConnectorListener);

    void setUserProperty(String str, String str2, Object obj);
}
