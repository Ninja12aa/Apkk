package com.dynatrace.android.lifecycle;

import android.app.Application;
import com.dynatrace.android.agent.TimeLineProvider;
import com.dynatrace.android.agent.events.lifecycle.FinishedActionObserver;
import com.dynatrace.android.agent.events.lifecycle.StoreActionObserver;
import com.dynatrace.android.agent.measurement.MeasurementProviderImpl;
import com.dynatrace.android.lifecycle.action.LifecycleActionFactoryImpl;
import com.dynatrace.android.lifecycle.callback.ActivityComponentIdentifier;
import com.dynatrace.android.lifecycle.callback.ActivityLifecycleListener;
import com.dynatrace.android.useraction.ActionAggregatorImpl;
import com.dynatrace.android.useraction.LoadingActionNameGenerator;

/* loaded from: classes.dex */
public class ActivityLifecycleMonitor {
    private Application.ActivityLifecycleCallbacks lifecycleCallbacks;

    public void startMonitoring(Application application, TimeLineProvider timeLineProvider) {
        ActionAggregatorImpl actionAggregatorImpl = new ActionAggregatorImpl(new LoadingActionNameGenerator());
        ActivityLifecycleListener activityLifecycleListener = new ActivityLifecycleListener(new LifecycleController(new LifecycleActionFactoryImpl(), new FinishedActionObserver(), new StoreActionObserver(), new MeasurementProviderImpl(timeLineProvider), actionAggregatorImpl), new ActivityComponentIdentifier());
        this.lifecycleCallbacks = activityLifecycleListener;
        application.registerActivityLifecycleCallbacks(activityLifecycleListener);
    }

    public void stopMonitoring(Application application) {
        Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = this.lifecycleCallbacks;
        if (activityLifecycleCallbacks != null) {
            application.unregisterActivityLifecycleCallbacks(activityLifecycleCallbacks);
            this.lifecycleCallbacks = null;
        }
    }
}
