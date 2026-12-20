package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IInterface;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.Map;

/* loaded from: classes.dex */
public interface zzq extends IInterface {
    void beginAdUnitExposure(String str, long j10);

    void clearConditionalUserProperty(String str, String str2, Bundle bundle);

    void clearMeasurementEnabled(long j10);

    void endAdUnitExposure(String str, long j10);

    void generateEventId(zzt zztVar);

    void getAppInstanceId(zzt zztVar);

    void getCachedAppInstanceId(zzt zztVar);

    void getConditionalUserProperties(String str, String str2, zzt zztVar);

    void getCurrentScreenClass(zzt zztVar);

    void getCurrentScreenName(zzt zztVar);

    void getGmpAppId(zzt zztVar);

    void getMaxUserProperties(String str, zzt zztVar);

    void getTestFlag(zzt zztVar, int i10);

    void getUserProperties(String str, String str2, boolean z10, zzt zztVar);

    void initForTests(Map map);

    void initialize(IObjectWrapper iObjectWrapper, zzz zzzVar, long j10);

    void isDataCollectionEnabled(zzt zztVar);

    void logEvent(String str, String str2, Bundle bundle, boolean z10, boolean z11, long j10);

    void logEventAndBundle(String str, String str2, Bundle bundle, zzt zztVar, long j10);

    void logHealthData(int i10, String str, IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2, IObjectWrapper iObjectWrapper3);

    void onActivityCreated(IObjectWrapper iObjectWrapper, Bundle bundle, long j10);

    void onActivityDestroyed(IObjectWrapper iObjectWrapper, long j10);

    void onActivityPaused(IObjectWrapper iObjectWrapper, long j10);

    void onActivityResumed(IObjectWrapper iObjectWrapper, long j10);

    void onActivitySaveInstanceState(IObjectWrapper iObjectWrapper, zzt zztVar, long j10);

    void onActivityStarted(IObjectWrapper iObjectWrapper, long j10);

    void onActivityStopped(IObjectWrapper iObjectWrapper, long j10);

    void performAction(Bundle bundle, zzt zztVar, long j10);

    void registerOnMeasurementEventListener(zzw zzwVar);

    void resetAnalyticsData(long j10);

    void setConditionalUserProperty(Bundle bundle, long j10);

    void setConsent(Bundle bundle, long j10);

    void setConsentThirdParty(Bundle bundle, long j10);

    void setCurrentScreen(IObjectWrapper iObjectWrapper, String str, String str2, long j10);

    void setDataCollectionEnabled(boolean z10);

    void setDefaultEventParameters(Bundle bundle);

    void setEventInterceptor(zzw zzwVar);

    void setInstanceIdProvider(zzy zzyVar);

    void setMeasurementEnabled(boolean z10, long j10);

    void setMinimumSessionDuration(long j10);

    void setSessionTimeoutDuration(long j10);

    void setUserId(String str, long j10);

    void setUserProperty(String str, String str2, IObjectWrapper iObjectWrapper, boolean z10, long j10);

    void unregisterOnMeasurementEventListener(zzw zzwVar);
}
