package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.k5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1724k5 extends O4 implements InterfaceC1758m5 {
    public C1724k5(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public final void beginAdUnitExposure(String str, long j10) {
        Parcel parcelM3 = M3();
        parcelM3.writeString(str);
        parcelM3.writeLong(j10);
        T3(23, parcelM3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public final void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        Parcel parcelM3 = M3();
        parcelM3.writeString(str);
        parcelM3.writeString(str2);
        Q4.b(parcelM3, bundle);
        T3(9, parcelM3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public final void endAdUnitExposure(String str, long j10) {
        Parcel parcelM3 = M3();
        parcelM3.writeString(str);
        parcelM3.writeLong(j10);
        T3(24, parcelM3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public final void generateEventId(InterfaceC1809p5 interfaceC1809p5) {
        Parcel parcelM3 = M3();
        Q4.c(parcelM3, interfaceC1809p5);
        T3(22, parcelM3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public final void getAppInstanceId(InterfaceC1809p5 interfaceC1809p5) {
        Parcel parcelM3 = M3();
        Q4.c(parcelM3, interfaceC1809p5);
        T3(20, parcelM3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public final void getCachedAppInstanceId(InterfaceC1809p5 interfaceC1809p5) {
        Parcel parcelM3 = M3();
        Q4.c(parcelM3, interfaceC1809p5);
        T3(19, parcelM3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public final void getConditionalUserProperties(String str, String str2, InterfaceC1809p5 interfaceC1809p5) {
        Parcel parcelM3 = M3();
        parcelM3.writeString(str);
        parcelM3.writeString(str2);
        Q4.c(parcelM3, interfaceC1809p5);
        T3(10, parcelM3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public final void getCurrentScreenClass(InterfaceC1809p5 interfaceC1809p5) {
        Parcel parcelM3 = M3();
        Q4.c(parcelM3, interfaceC1809p5);
        T3(17, parcelM3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public final void getCurrentScreenName(InterfaceC1809p5 interfaceC1809p5) {
        Parcel parcelM3 = M3();
        Q4.c(parcelM3, interfaceC1809p5);
        T3(16, parcelM3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public final void getGmpAppId(InterfaceC1809p5 interfaceC1809p5) {
        Parcel parcelM3 = M3();
        Q4.c(parcelM3, interfaceC1809p5);
        T3(21, parcelM3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public final void getMaxUserProperties(String str, InterfaceC1809p5 interfaceC1809p5) {
        Parcel parcelM3 = M3();
        parcelM3.writeString(str);
        Q4.c(parcelM3, interfaceC1809p5);
        T3(6, parcelM3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public final void getSessionId(InterfaceC1809p5 interfaceC1809p5) {
        Parcel parcelM3 = M3();
        Q4.c(parcelM3, interfaceC1809p5);
        T3(46, parcelM3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public final void getUserProperties(String str, String str2, boolean z10, InterfaceC1809p5 interfaceC1809p5) {
        Parcel parcelM3 = M3();
        parcelM3.writeString(str);
        parcelM3.writeString(str2);
        ClassLoader classLoader = Q4.f17647a;
        parcelM3.writeInt(z10 ? 1 : 0);
        Q4.c(parcelM3, interfaceC1809p5);
        T3(5, parcelM3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public final void initialize(A5.b bVar, C1978z5 c1978z5, long j10) {
        Parcel parcelM3 = M3();
        Q4.c(parcelM3, bVar);
        Q4.b(parcelM3, c1978z5);
        parcelM3.writeLong(j10);
        T3(1, parcelM3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public final void initializeWithElapsedTime(A5.b bVar, C1978z5 c1978z5, long j10, long j11) {
        Parcel parcelM3 = M3();
        Q4.c(parcelM3, bVar);
        Q4.b(parcelM3, c1978z5);
        parcelM3.writeLong(j10);
        parcelM3.writeLong(j11);
        T3(60, parcelM3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public final void logEvent(String str, String str2, Bundle bundle, boolean z10, boolean z11, long j10) {
        Parcel parcelM3 = M3();
        parcelM3.writeString(str);
        parcelM3.writeString(str2);
        Q4.b(parcelM3, bundle);
        parcelM3.writeInt(z10 ? 1 : 0);
        parcelM3.writeInt(z11 ? 1 : 0);
        parcelM3.writeLong(j10);
        T3(2, parcelM3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public final void logEventWithElapsedTime(String str, String str2, Bundle bundle, boolean z10, boolean z11, long j10, long j11) {
        Parcel parcelM3 = M3();
        parcelM3.writeString(str);
        parcelM3.writeString(str2);
        Q4.b(parcelM3, bundle);
        parcelM3.writeInt(z10 ? 1 : 0);
        parcelM3.writeInt(z11 ? 1 : 0);
        parcelM3.writeLong(j10);
        parcelM3.writeLong(j11);
        T3(59, parcelM3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public final void logHealthData(int i10, String str, A5.b bVar, A5.b bVar2, A5.b bVar3) {
        Parcel parcelM3 = M3();
        parcelM3.writeInt(5);
        parcelM3.writeString(str);
        Q4.c(parcelM3, bVar);
        Q4.c(parcelM3, bVar2);
        Q4.c(parcelM3, bVar3);
        T3(33, parcelM3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public final void onActivityCreatedByScionActivityInfo(B5 b10, Bundle bundle, long j10) {
        Parcel parcelM3 = M3();
        Q4.b(parcelM3, b10);
        Q4.b(parcelM3, bundle);
        parcelM3.writeLong(j10);
        T3(53, parcelM3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public final void onActivityDestroyedByScionActivityInfo(B5 b10, long j10) {
        Parcel parcelM3 = M3();
        Q4.b(parcelM3, b10);
        parcelM3.writeLong(j10);
        T3(54, parcelM3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public final void onActivityPausedByScionActivityInfo(B5 b10, long j10) {
        Parcel parcelM3 = M3();
        Q4.b(parcelM3, b10);
        parcelM3.writeLong(j10);
        T3(55, parcelM3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public final void onActivityResumedByScionActivityInfo(B5 b10, long j10) {
        Parcel parcelM3 = M3();
        Q4.b(parcelM3, b10);
        parcelM3.writeLong(j10);
        T3(56, parcelM3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public final void onActivitySaveInstanceStateByScionActivityInfo(B5 b10, InterfaceC1809p5 interfaceC1809p5, long j10) {
        Parcel parcelM3 = M3();
        Q4.b(parcelM3, b10);
        Q4.c(parcelM3, interfaceC1809p5);
        parcelM3.writeLong(j10);
        T3(57, parcelM3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public final void onActivityStartedByScionActivityInfo(B5 b10, long j10) {
        Parcel parcelM3 = M3();
        Q4.b(parcelM3, b10);
        parcelM3.writeLong(j10);
        T3(51, parcelM3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public final void onActivityStoppedByScionActivityInfo(B5 b10, long j10) {
        Parcel parcelM3 = M3();
        Q4.b(parcelM3, b10);
        parcelM3.writeLong(j10);
        T3(52, parcelM3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public final void registerOnMeasurementEventListener(InterfaceC1910v5 interfaceC1910v5) {
        Parcel parcelM3 = M3();
        Q4.c(parcelM3, interfaceC1910v5);
        T3(35, parcelM3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public final void resetAnalyticsData(long j10) {
        Parcel parcelM3 = M3();
        parcelM3.writeLong(j10);
        T3(12, parcelM3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public final void resetAnalyticsDataWithElapsedTime(long j10, long j11) {
        Parcel parcelM3 = M3();
        parcelM3.writeLong(j10);
        parcelM3.writeLong(j11);
        T3(61, parcelM3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public final void retrieveAndUploadBatches(InterfaceC1859s5 interfaceC1859s5) {
        Parcel parcelM3 = M3();
        Q4.c(parcelM3, interfaceC1859s5);
        T3(58, parcelM3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public final void setConditionalUserProperty(Bundle bundle, long j10) {
        Parcel parcelM3 = M3();
        Q4.b(parcelM3, bundle);
        parcelM3.writeLong(j10);
        T3(8, parcelM3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public final void setConsentThirdParty(Bundle bundle, long j10) {
        Parcel parcelM3 = M3();
        Q4.b(parcelM3, bundle);
        parcelM3.writeLong(j10);
        T3(45, parcelM3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public final void setCurrentScreenByScionActivityInfo(B5 b10, String str, String str2, long j10) {
        Parcel parcelM3 = M3();
        Q4.b(parcelM3, b10);
        parcelM3.writeString(str);
        parcelM3.writeString(str2);
        parcelM3.writeLong(j10);
        T3(50, parcelM3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public final void setDataCollectionEnabled(boolean z10) {
        Parcel parcelM3 = M3();
        ClassLoader classLoader = Q4.f17647a;
        parcelM3.writeInt(z10 ? 1 : 0);
        T3(39, parcelM3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public final void setDefaultEventParameters(Bundle bundle) {
        Parcel parcelM3 = M3();
        Q4.b(parcelM3, bundle);
        T3(42, parcelM3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public final void setMeasurementEnabled(boolean z10, long j10) {
        Parcel parcelM3 = M3();
        ClassLoader classLoader = Q4.f17647a;
        parcelM3.writeInt(z10 ? 1 : 0);
        parcelM3.writeLong(j10);
        T3(11, parcelM3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public final void setSessionTimeoutDuration(long j10) {
        Parcel parcelM3 = M3();
        parcelM3.writeLong(j10);
        T3(14, parcelM3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public final void setUserId(String str, long j10) {
        Parcel parcelM3 = M3();
        parcelM3.writeString(str);
        parcelM3.writeLong(j10);
        T3(7, parcelM3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1758m5
    public final void setUserProperty(String str, String str2, A5.b bVar, boolean z10, long j10) {
        Parcel parcelM3 = M3();
        parcelM3.writeString(str);
        parcelM3.writeString(str2);
        Q4.c(parcelM3, bVar);
        parcelM3.writeInt(z10 ? 1 : 0);
        parcelM3.writeLong(j10);
        T3(4, parcelM3);
    }
}
