package com.dynatrace.android.lifecycle.activitytracking.metrics;

import android.app.Activity;

/* loaded from: classes.dex */
public interface ScreenMetricsCollector {
    ScreenMetrics collectMetrics(Activity activity);
}
