package com.google.firebase.crashlytics.internal.common;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class o {
    public static o a(CrashlyticsReport crashlyticsReport, String str) {
        return new b(crashlyticsReport, str);
    }

    public abstract CrashlyticsReport b();

    public abstract String c();
}
