package com.google.android.gms.internal.measurement;

import android.content.Intent;
import android.os.Bundle;
import android.os.IInterface;
import java.util.Map;

/* loaded from: classes.dex */
public interface W2 extends IInterface {
    void beginAdUnitExposure(String str, long j);

    void clearConditionalUserProperty(String str, String str2, Bundle bundle);

    void clearMeasurementEnabled(long j);

    void endAdUnitExposure(String str, long j);

    void generateEventId(Y2 y22);

    void getAppInstanceId(Y2 y22);

    void getCachedAppInstanceId(Y2 y22);

    void getConditionalUserProperties(String str, String str2, Y2 y22);

    void getCurrentScreenClass(Y2 y22);

    void getCurrentScreenName(Y2 y22);

    void getGmpAppId(Y2 y22);

    void getMaxUserProperties(String str, Y2 y22);

    void getSessionId(Y2 y22);

    void getTestFlag(Y2 y22, int i5);

    void getUserProperties(String str, String str2, boolean z2, Y2 y22);

    void initForTests(Map map);

    void initialize(O2.a aVar, C0846h3 c0846h3, long j);

    void initializeWithElapsedTime(O2.a aVar, C0846h3 c0846h3, long j, long j6);

    void isDataCollectionEnabled(Y2 y22);

    void logEvent(String str, String str2, Bundle bundle, boolean z2, boolean z6, long j);

    void logEventAndBundle(String str, String str2, Bundle bundle, Y2 y22, long j);

    void logEventWithElapsedTime(String str, String str2, Bundle bundle, boolean z2, boolean z6, long j, long j6);

    void logHealthData(int i5, String str, O2.a aVar, O2.a aVar2, O2.a aVar3);

    void onActivityCreated(O2.a aVar, Bundle bundle, long j);

    void onActivityCreatedByScionActivityInfo(C0866j3 c0866j3, Bundle bundle, long j);

    void onActivityDestroyed(O2.a aVar, long j);

    void onActivityDestroyedByScionActivityInfo(C0866j3 c0866j3, long j);

    void onActivityPaused(O2.a aVar, long j);

    void onActivityPausedByScionActivityInfo(C0866j3 c0866j3, long j);

    void onActivityResumed(O2.a aVar, long j);

    void onActivityResumedByScionActivityInfo(C0866j3 c0866j3, long j);

    void onActivitySaveInstanceState(O2.a aVar, Y2 y22, long j);

    void onActivitySaveInstanceStateByScionActivityInfo(C0866j3 c0866j3, Y2 y22, long j);

    void onActivityStarted(O2.a aVar, long j);

    void onActivityStartedByScionActivityInfo(C0866j3 c0866j3, long j);

    void onActivityStopped(O2.a aVar, long j);

    void onActivityStoppedByScionActivityInfo(C0866j3 c0866j3, long j);

    void performAction(Bundle bundle, Y2 y22, long j);

    void registerOnMeasurementEventListener(InterfaceC0806d3 interfaceC0806d3);

    void resetAnalyticsData(long j);

    void resetAnalyticsDataWithElapsedTime(long j, long j6);

    void retrieveAndUploadBatches(InterfaceC0776a3 interfaceC0776a3);

    void setConditionalUserProperty(Bundle bundle, long j);

    void setConsent(Bundle bundle, long j);

    void setConsentThirdParty(Bundle bundle, long j);

    void setCurrentScreen(O2.a aVar, String str, String str2, long j);

    void setCurrentScreenByScionActivityInfo(C0866j3 c0866j3, String str, String str2, long j);

    void setDataCollectionEnabled(boolean z2);

    void setDefaultEventParameters(Bundle bundle);

    void setEventInterceptor(InterfaceC0806d3 interfaceC0806d3);

    void setInstanceIdProvider(InterfaceC0836g3 interfaceC0836g3);

    void setMeasurementEnabled(boolean z2, long j);

    void setMinimumSessionDuration(long j);

    void setSessionTimeoutDuration(long j);

    void setSgtmDebugInfo(Intent intent);

    void setUserId(String str, long j);

    void setUserProperty(String str, String str2, O2.a aVar, boolean z2, long j);

    void unregisterOnMeasurementEventListener(InterfaceC0806d3 interfaceC0806d3);
}
