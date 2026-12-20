package com.google.android.gms.internal.measurement;

import android.content.Intent;
import android.os.Bundle;
import android.os.IInterface;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.m5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1758m5 extends IInterface {
    void beginAdUnitExposure(String str, long j10);

    void clearConditionalUserProperty(String str, String str2, Bundle bundle);

    void clearMeasurementEnabled(long j10);

    void endAdUnitExposure(String str, long j10);

    void generateEventId(InterfaceC1809p5 interfaceC1809p5);

    void getAppInstanceId(InterfaceC1809p5 interfaceC1809p5);

    void getCachedAppInstanceId(InterfaceC1809p5 interfaceC1809p5);

    void getConditionalUserProperties(String str, String str2, InterfaceC1809p5 interfaceC1809p5);

    void getCurrentScreenClass(InterfaceC1809p5 interfaceC1809p5);

    void getCurrentScreenName(InterfaceC1809p5 interfaceC1809p5);

    void getGmpAppId(InterfaceC1809p5 interfaceC1809p5);

    void getMaxUserProperties(String str, InterfaceC1809p5 interfaceC1809p5);

    void getSessionId(InterfaceC1809p5 interfaceC1809p5);

    void getTestFlag(InterfaceC1809p5 interfaceC1809p5, int i10);

    void getUserProperties(String str, String str2, boolean z10, InterfaceC1809p5 interfaceC1809p5);

    void initForTests(Map map);

    void initialize(A5.b bVar, C1978z5 c1978z5, long j10);

    void initializeWithElapsedTime(A5.b bVar, C1978z5 c1978z5, long j10, long j11);

    void isDataCollectionEnabled(InterfaceC1809p5 interfaceC1809p5);

    void logEvent(String str, String str2, Bundle bundle, boolean z10, boolean z11, long j10);

    void logEventAndBundle(String str, String str2, Bundle bundle, InterfaceC1809p5 interfaceC1809p5, long j10);

    void logEventWithElapsedTime(String str, String str2, Bundle bundle, boolean z10, boolean z11, long j10, long j11);

    void logHealthData(int i10, String str, A5.b bVar, A5.b bVar2, A5.b bVar3);

    void onActivityCreated(A5.b bVar, Bundle bundle, long j10);

    void onActivityCreatedByScionActivityInfo(B5 b10, Bundle bundle, long j10);

    void onActivityDestroyed(A5.b bVar, long j10);

    void onActivityDestroyedByScionActivityInfo(B5 b10, long j10);

    void onActivityPaused(A5.b bVar, long j10);

    void onActivityPausedByScionActivityInfo(B5 b10, long j10);

    void onActivityResumed(A5.b bVar, long j10);

    void onActivityResumedByScionActivityInfo(B5 b10, long j10);

    void onActivitySaveInstanceState(A5.b bVar, InterfaceC1809p5 interfaceC1809p5, long j10);

    void onActivitySaveInstanceStateByScionActivityInfo(B5 b10, InterfaceC1809p5 interfaceC1809p5, long j10);

    void onActivityStarted(A5.b bVar, long j10);

    void onActivityStartedByScionActivityInfo(B5 b10, long j10);

    void onActivityStopped(A5.b bVar, long j10);

    void onActivityStoppedByScionActivityInfo(B5 b10, long j10);

    void performAction(Bundle bundle, InterfaceC1809p5 interfaceC1809p5, long j10);

    void registerOnMeasurementEventListener(InterfaceC1910v5 interfaceC1910v5);

    void resetAnalyticsData(long j10);

    void resetAnalyticsDataWithElapsedTime(long j10, long j11);

    void retrieveAndUploadBatches(InterfaceC1859s5 interfaceC1859s5);

    void setConditionalUserProperty(Bundle bundle, long j10);

    void setConsent(Bundle bundle, long j10);

    void setConsentThirdParty(Bundle bundle, long j10);

    void setCurrentScreen(A5.b bVar, String str, String str2, long j10);

    void setCurrentScreenByScionActivityInfo(B5 b10, String str, String str2, long j10);

    void setDataCollectionEnabled(boolean z10);

    void setDefaultEventParameters(Bundle bundle);

    void setEventInterceptor(InterfaceC1910v5 interfaceC1910v5);

    void setInstanceIdProvider(InterfaceC1961y5 interfaceC1961y5);

    void setMeasurementEnabled(boolean z10, long j10);

    void setMinimumSessionDuration(long j10);

    void setSessionTimeoutDuration(long j10);

    void setSgtmDebugInfo(Intent intent);

    void setUserId(String str, long j10);

    void setUserProperty(String str, String str2, A5.b bVar, boolean z10, long j10);

    void unregisterOnMeasurementEventListener(InterfaceC1910v5 interfaceC1910v5);
}
