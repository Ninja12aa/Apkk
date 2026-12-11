package com.google.android.gms.internal.measurement;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;

/* loaded from: classes.dex */
public final class U2 extends R2.a implements W2 {
    @Override // com.google.android.gms.internal.measurement.W2
    public final void beginAdUnitExposure(String str, long j) {
        Parcel K5 = K();
        K5.writeString(str);
        K5.writeLong(j);
        M(K5, 23);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public final void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        Parcel K5 = K();
        K5.writeString(str);
        K5.writeString(str2);
        L2.b(K5, bundle);
        M(K5, 9);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public final void endAdUnitExposure(String str, long j) {
        Parcel K5 = K();
        K5.writeString(str);
        K5.writeLong(j);
        M(K5, 24);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public final void generateEventId(Y2 y22) {
        Parcel K5 = K();
        L2.c(K5, y22);
        M(K5, 22);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public final void getAppInstanceId(Y2 y22) {
        Parcel K5 = K();
        L2.c(K5, y22);
        M(K5, 20);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public final void getCachedAppInstanceId(Y2 y22) {
        Parcel K5 = K();
        L2.c(K5, y22);
        M(K5, 19);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public final void getConditionalUserProperties(String str, String str2, Y2 y22) {
        Parcel K5 = K();
        K5.writeString(str);
        K5.writeString(str2);
        L2.c(K5, y22);
        M(K5, 10);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public final void getCurrentScreenClass(Y2 y22) {
        Parcel K5 = K();
        L2.c(K5, y22);
        M(K5, 17);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public final void getCurrentScreenName(Y2 y22) {
        Parcel K5 = K();
        L2.c(K5, y22);
        M(K5, 16);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public final void getGmpAppId(Y2 y22) {
        Parcel K5 = K();
        L2.c(K5, y22);
        M(K5, 21);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public final void getMaxUserProperties(String str, Y2 y22) {
        Parcel K5 = K();
        K5.writeString(str);
        L2.c(K5, y22);
        M(K5, 6);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public final void getSessionId(Y2 y22) {
        Parcel K5 = K();
        L2.c(K5, y22);
        M(K5, 46);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public final void getTestFlag(Y2 y22, int i5) {
        Parcel K5 = K();
        L2.c(K5, y22);
        K5.writeInt(i5);
        M(K5, 38);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public final void getUserProperties(String str, String str2, boolean z2, Y2 y22) {
        Parcel K5 = K();
        K5.writeString(str);
        K5.writeString(str2);
        ClassLoader classLoader = L2.f7020a;
        K5.writeInt(z2 ? 1 : 0);
        L2.c(K5, y22);
        M(K5, 5);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public final void initialize(O2.a aVar, C0846h3 c0846h3, long j) {
        Parcel K5 = K();
        L2.c(K5, aVar);
        L2.b(K5, c0846h3);
        K5.writeLong(j);
        M(K5, 1);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public final void initializeWithElapsedTime(O2.a aVar, C0846h3 c0846h3, long j, long j6) {
        Parcel K5 = K();
        L2.c(K5, aVar);
        L2.b(K5, c0846h3);
        K5.writeLong(j);
        K5.writeLong(j6);
        M(K5, 60);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public final void logEventWithElapsedTime(String str, String str2, Bundle bundle, boolean z2, boolean z6, long j, long j6) {
        Parcel K5 = K();
        K5.writeString(str);
        K5.writeString(str2);
        L2.b(K5, bundle);
        K5.writeInt(z2 ? 1 : 0);
        K5.writeInt(z6 ? 1 : 0);
        K5.writeLong(j);
        K5.writeLong(j6);
        M(K5, 59);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public final void logHealthData(int i5, String str, O2.a aVar, O2.a aVar2, O2.a aVar3) {
        Parcel K5 = K();
        K5.writeInt(5);
        K5.writeString(str);
        L2.c(K5, aVar);
        L2.c(K5, aVar2);
        L2.c(K5, aVar3);
        M(K5, 33);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public final void onActivityCreatedByScionActivityInfo(C0866j3 c0866j3, Bundle bundle, long j) {
        Parcel K5 = K();
        L2.b(K5, c0866j3);
        L2.b(K5, bundle);
        K5.writeLong(j);
        M(K5, 53);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public final void onActivityDestroyedByScionActivityInfo(C0866j3 c0866j3, long j) {
        Parcel K5 = K();
        L2.b(K5, c0866j3);
        K5.writeLong(j);
        M(K5, 54);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public final void onActivityPausedByScionActivityInfo(C0866j3 c0866j3, long j) {
        Parcel K5 = K();
        L2.b(K5, c0866j3);
        K5.writeLong(j);
        M(K5, 55);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public final void onActivityResumedByScionActivityInfo(C0866j3 c0866j3, long j) {
        Parcel K5 = K();
        L2.b(K5, c0866j3);
        K5.writeLong(j);
        M(K5, 56);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public final void onActivitySaveInstanceStateByScionActivityInfo(C0866j3 c0866j3, Y2 y22, long j) {
        Parcel K5 = K();
        L2.b(K5, c0866j3);
        L2.c(K5, y22);
        K5.writeLong(j);
        M(K5, 57);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public final void onActivityStartedByScionActivityInfo(C0866j3 c0866j3, long j) {
        Parcel K5 = K();
        L2.b(K5, c0866j3);
        K5.writeLong(j);
        M(K5, 51);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public final void onActivityStoppedByScionActivityInfo(C0866j3 c0866j3, long j) {
        Parcel K5 = K();
        L2.b(K5, c0866j3);
        K5.writeLong(j);
        M(K5, 52);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public final void registerOnMeasurementEventListener(InterfaceC0806d3 interfaceC0806d3) {
        Parcel K5 = K();
        L2.c(K5, interfaceC0806d3);
        M(K5, 35);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public final void resetAnalyticsData(long j) {
        Parcel K5 = K();
        K5.writeLong(j);
        M(K5, 12);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public final void resetAnalyticsDataWithElapsedTime(long j, long j6) {
        Parcel K5 = K();
        K5.writeLong(j);
        K5.writeLong(j6);
        M(K5, 61);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public final void retrieveAndUploadBatches(InterfaceC0776a3 interfaceC0776a3) {
        Parcel K5 = K();
        L2.c(K5, interfaceC0776a3);
        M(K5, 58);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public final void setConditionalUserProperty(Bundle bundle, long j) {
        Parcel K5 = K();
        L2.b(K5, bundle);
        K5.writeLong(j);
        M(K5, 8);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public final void setConsentThirdParty(Bundle bundle, long j) {
        Parcel K5 = K();
        L2.b(K5, bundle);
        K5.writeLong(j);
        M(K5, 45);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public final void setCurrentScreenByScionActivityInfo(C0866j3 c0866j3, String str, String str2, long j) {
        Parcel K5 = K();
        L2.b(K5, c0866j3);
        K5.writeString(str);
        K5.writeString(str2);
        K5.writeLong(j);
        M(K5, 50);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public final void setDataCollectionEnabled(boolean z2) {
        Parcel K5 = K();
        ClassLoader classLoader = L2.f7020a;
        K5.writeInt(z2 ? 1 : 0);
        M(K5, 39);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public final void setDefaultEventParameters(Bundle bundle) {
        Parcel K5 = K();
        L2.b(K5, bundle);
        M(K5, 42);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public final void setEventInterceptor(InterfaceC0806d3 interfaceC0806d3) {
        Parcel K5 = K();
        L2.c(K5, interfaceC0806d3);
        M(K5, 34);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public final void setMeasurementEnabled(boolean z2, long j) {
        Parcel K5 = K();
        ClassLoader classLoader = L2.f7020a;
        K5.writeInt(z2 ? 1 : 0);
        K5.writeLong(j);
        M(K5, 11);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public final void setSessionTimeoutDuration(long j) {
        Parcel K5 = K();
        K5.writeLong(j);
        M(K5, 14);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public final void setSgtmDebugInfo(Intent intent) {
        Parcel K5 = K();
        L2.b(K5, intent);
        M(K5, 48);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public final void setUserId(String str, long j) {
        Parcel K5 = K();
        K5.writeString(str);
        K5.writeLong(j);
        M(K5, 7);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public final void setUserProperty(String str, String str2, O2.a aVar, boolean z2, long j) {
        Parcel K5 = K();
        K5.writeString(str);
        K5.writeString(str2);
        L2.c(K5, aVar);
        K5.writeInt(z2 ? 1 : 0);
        K5.writeLong(j);
        M(K5, 4);
    }

    @Override // com.google.android.gms.internal.measurement.W2
    public final void unregisterOnMeasurementEventListener(InterfaceC0806d3 interfaceC0806d3) {
        Parcel K5 = K();
        L2.c(K5, interfaceC0806d3);
        M(K5, 36);
    }
}
