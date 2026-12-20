package com.medallia.digital.mobilesdk;

/* JADX INFO: loaded from: classes3.dex */
abstract class A extends D {

    public enum a {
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

    public abstract a getDataTableObjectType();
}
