package com.dynatrace.agent.storage.preference;

import androidx.datastore.preferences.core.MutablePreferences;
import com.dynatrace.agent.metrics.AppVersion;
import com.dynatrace.agent.storage.preference.MetricsDiskDataSource;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MetricsDiskDataSource.kt */
/* loaded from: classes.dex */
public final class MetricsDiskDataSource$setMetrics$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ MetricsData $metrics;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ MetricsDiskDataSource this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MetricsDiskDataSource$setMetrics$2(MetricsData metricsData, MetricsDiskDataSource metricsDiskDataSource, Continuation continuation) {
        super(2, continuation);
        this.$metrics = metricsData;
        this.this$0 = metricsDiskDataSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MetricsDiskDataSource$setMetrics$2 metricsDiskDataSource$setMetrics$2 = new MetricsDiskDataSource$setMetrics$2(this.$metrics, this.this$0, continuation);
        metricsDiskDataSource$setMetrics$2.L$0 = obj;
        return metricsDiskDataSource$setMetrics$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(MutablePreferences mutablePreferences, Continuation continuation) {
        return ((MetricsDiskDataSource$setMetrics$2) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        MutablePreferences mutablePreferences = (MutablePreferences) this.L$0;
        MetricsData metricsData = this.$metrics;
        MetricsDiskDataSource metricsDiskDataSource = this.this$0;
        MetricsDiskDataSource.Keys keys = MetricsDiskDataSource.Keys.INSTANCE;
        mutablePreferences.set(keys.getDEVICE_SCREEN_WIDTH(), Boxing.boxInt(metricsData.getDeviceScreenWidth()));
        mutablePreferences.set(keys.getDEVICE_SCREEN_HEIGHT(), Boxing.boxInt(metricsData.getDeviceScreenHeight()));
        mutablePreferences.set(keys.getDEVICE_ORIENTATION(), Boxing.boxInt(metricsData.getDeviceOrientation()));
        mutablePreferences.set(keys.getDEVICE_BATTERY_LEVEL(), Boxing.boxInt(metricsData.getDeviceBatteryLevel()));
        mutablePreferences.set(keys.getDEVICE_IS_ROOTED(), Boxing.boxBoolean(metricsData.getDeviceIsRooted()));
        mutablePreferences.set(keys.getOS_NAME(), metricsData.getOsName());
        mutablePreferences.set(keys.getINSTANCE_ID(), metricsData.getInstanceId());
        mutablePreferences.set(keys.getSESSION_ID(), metricsData.getSessionId());
        mutablePreferences.set(keys.getSESSION_ACTIVE(), Boxing.boxBoolean(metricsData.getSessionActive()));
        mutablePreferences.set(keys.getCRASH_REPORTING(), Boxing.boxBoolean(metricsData.getCrashReportingOptIn()));
        mutablePreferences.set(keys.getNETWORK_TYPE(), metricsData.getNetworkType());
        metricsDiskDataSource.setOrRemove(mutablePreferences, keys.getDEVICE_MANUFACTURER(), metricsData.getDeviceManufacturer());
        metricsDiskDataSource.setOrRemove(mutablePreferences, keys.getDEVICE_MODEL_IDENTIFIER(), metricsData.getDeviceModelIdentifier());
        metricsDiskDataSource.setOrRemove(mutablePreferences, keys.getLOCATION_LATITUDE(), metricsData.getLocationLatitude());
        metricsDiskDataSource.setOrRemove(mutablePreferences, keys.getLOCATION_LONGITUDE(), metricsData.getLocationLongitude());
        metricsDiskDataSource.setOrRemove(mutablePreferences, keys.getOS_VERSION(), metricsData.getOsVersion());
        metricsDiskDataSource.setOrRemove(mutablePreferences, keys.getBUNDLE(), metricsData.getBundle());
        AppVersion appVersion = metricsData.getAppVersion();
        if (appVersion != null) {
            mutablePreferences.set(keys.getAPP_VERSION_CODE(), Boxing.boxLong(appVersion.getVersionCode()));
            metricsDiskDataSource.setOrRemove(mutablePreferences, keys.getAPP_VERSION_NAME(), appVersion.getVersionName());
        } else {
            mutablePreferences.remove(keys.getAPP_VERSION_CODE());
            mutablePreferences.remove(keys.getAPP_VERSION_NAME());
        }
        return Unit.INSTANCE;
    }
}
