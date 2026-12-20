package com.medallia.digital.mobilesdk;

/* loaded from: classes3.dex */
abstract class a0 extends d0 {

    protected enum a {
        UserJourneyData,
        FormData,
        Template,
        Resource,
        Feedback,
        AnalyticsData,
        MediaFeedback,
        WorkerManager,
        LocalNotification,
        QuarantineRule
    }

    a0() {
    }

    protected abstract a getDataTableObjectType();
}
