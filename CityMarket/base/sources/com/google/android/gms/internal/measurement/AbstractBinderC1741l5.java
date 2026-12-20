package com.google.android.gms.internal.measurement;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.appsflyer.attribution.RequestError;
import com.huawei.hms.api.ConnectionResult;
import com.mastercard.gateway.android.sdk.AuthenticationHandler;
import com.medallia.digital.mobilesdk.AbstractActivityC2525f2;
import io.flutter.Build;
import java.util.HashMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.l5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC1741l5 extends P4 implements InterfaceC1758m5 {
    public AbstractBinderC1741l5() {
        super("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    public static InterfaceC1758m5 asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
        return iInterfaceQueryLocalInterface instanceof InterfaceC1758m5 ? (InterfaceC1758m5) iInterfaceQueryLocalInterface : new C1724k5(iBinder);
    }

    @Override // com.google.android.gms.internal.measurement.P4
    public final boolean l(int i10, Parcel parcel, Parcel parcel2) {
        boolean z10;
        InterfaceC1809p5 c1775n5 = null;
        InterfaceC1859s5 c1826q5 = null;
        InterfaceC1809p5 c1775n6 = null;
        InterfaceC1809p5 c1775n7 = null;
        InterfaceC1809p5 c1775n8 = null;
        InterfaceC1809p5 c1775n9 = null;
        InterfaceC1910v5 c1876t5 = null;
        InterfaceC1910v5 c1876t6 = null;
        InterfaceC1910v5 c1876t7 = null;
        InterfaceC1809p5 c1775n10 = null;
        InterfaceC1809p5 c1775n11 = null;
        InterfaceC1809p5 c1775n12 = null;
        InterfaceC1809p5 c1775n13 = null;
        InterfaceC1809p5 c1775n14 = null;
        InterfaceC1809p5 c1775n15 = null;
        InterfaceC1961y5 c1927w5 = null;
        InterfaceC1809p5 c1775n16 = null;
        InterfaceC1809p5 c1775n17 = null;
        InterfaceC1809p5 c1775n18 = null;
        InterfaceC1809p5 c1775n19 = null;
        InterfaceC1809p5 c1775n20 = null;
        switch (i10) {
            case 1:
                A5.b bVarM3 = A5.b.a.M3(parcel.readStrongBinder());
                C1978z5 c1978z5 = (C1978z5) Q4.a(parcel, C1978z5.CREATOR);
                long j10 = parcel.readLong();
                Q4.d(parcel);
                initialize(bVarM3, c1978z5, j10);
                break;
            case 2:
                String string = parcel.readString();
                String string2 = parcel.readString();
                Bundle bundle = (Bundle) Q4.a(parcel, Bundle.CREATOR);
                boolean z11 = parcel.readInt() != 0;
                boolean z12 = parcel.readInt() != 0;
                long j11 = parcel.readLong();
                Q4.d(parcel);
                logEvent(string, string2, bundle, z11, z12, j11);
                break;
            case 3:
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                Bundle bundle2 = (Bundle) Q4.a(parcel, Bundle.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c1775n5 = iInterfaceQueryLocalInterface instanceof InterfaceC1809p5 ? (InterfaceC1809p5) iInterfaceQueryLocalInterface : new C1775n5(strongBinder);
                }
                long j12 = parcel.readLong();
                Q4.d(parcel);
                logEventAndBundle(string3, string4, bundle2, c1775n5, j12);
                break;
            case 4:
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                A5.b bVarM4 = A5.b.a.M3(parcel.readStrongBinder());
                ClassLoader classLoader = Q4.f17647a;
                boolean z13 = parcel.readInt() != 0;
                long j13 = parcel.readLong();
                Q4.d(parcel);
                setUserProperty(string5, string6, bVarM4, z13, j13);
                break;
            case 5:
                String string7 = parcel.readString();
                String string8 = parcel.readString();
                ClassLoader classLoader2 = Q4.f17647a;
                z10 = parcel.readInt() != 0;
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c1775n20 = iInterfaceQueryLocalInterface2 instanceof InterfaceC1809p5 ? (InterfaceC1809p5) iInterfaceQueryLocalInterface2 : new C1775n5(strongBinder2);
                }
                Q4.d(parcel);
                getUserProperties(string7, string8, z10, c1775n20);
                break;
            case 6:
                String string9 = parcel.readString();
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c1775n19 = iInterfaceQueryLocalInterface3 instanceof InterfaceC1809p5 ? (InterfaceC1809p5) iInterfaceQueryLocalInterface3 : new C1775n5(strongBinder3);
                }
                Q4.d(parcel);
                getMaxUserProperties(string9, c1775n19);
                break;
            case 7:
                String string10 = parcel.readString();
                long j14 = parcel.readLong();
                Q4.d(parcel);
                setUserId(string10, j14);
                break;
            case 8:
                Bundle bundle3 = (Bundle) Q4.a(parcel, Bundle.CREATOR);
                long j15 = parcel.readLong();
                Q4.d(parcel);
                setConditionalUserProperty(bundle3, j15);
                break;
            case 9:
                String string11 = parcel.readString();
                String string12 = parcel.readString();
                Bundle bundle4 = (Bundle) Q4.a(parcel, Bundle.CREATOR);
                Q4.d(parcel);
                clearConditionalUserProperty(string11, string12, bundle4);
                break;
            case 10:
                String string13 = parcel.readString();
                String string14 = parcel.readString();
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 != null) {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c1775n18 = iInterfaceQueryLocalInterface4 instanceof InterfaceC1809p5 ? (InterfaceC1809p5) iInterfaceQueryLocalInterface4 : new C1775n5(strongBinder4);
                }
                Q4.d(parcel);
                getConditionalUserProperties(string13, string14, c1775n18);
                break;
            case 11:
                ClassLoader classLoader3 = Q4.f17647a;
                z10 = parcel.readInt() != 0;
                long j16 = parcel.readLong();
                Q4.d(parcel);
                setMeasurementEnabled(z10, j16);
                break;
            case 12:
                long j17 = parcel.readLong();
                Q4.d(parcel);
                resetAnalyticsData(j17);
                break;
            case 13:
                long j18 = parcel.readLong();
                Q4.d(parcel);
                setMinimumSessionDuration(j18);
                break;
            case 14:
                long j19 = parcel.readLong();
                Q4.d(parcel);
                setSessionTimeoutDuration(j19);
                break;
            case 15:
                A5.b bVarM5 = A5.b.a.M3(parcel.readStrongBinder());
                String string15 = parcel.readString();
                String string16 = parcel.readString();
                long j20 = parcel.readLong();
                Q4.d(parcel);
                setCurrentScreen(bVarM5, string15, string16, j20);
                break;
            case 16:
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c1775n17 = iInterfaceQueryLocalInterface5 instanceof InterfaceC1809p5 ? (InterfaceC1809p5) iInterfaceQueryLocalInterface5 : new C1775n5(strongBinder5);
                }
                Q4.d(parcel);
                getCurrentScreenName(c1775n17);
                break;
            case 17:
                IBinder strongBinder6 = parcel.readStrongBinder();
                if (strongBinder6 != null) {
                    IInterface iInterfaceQueryLocalInterface6 = strongBinder6.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c1775n16 = iInterfaceQueryLocalInterface6 instanceof InterfaceC1809p5 ? (InterfaceC1809p5) iInterfaceQueryLocalInterface6 : new C1775n5(strongBinder6);
                }
                Q4.d(parcel);
                getCurrentScreenClass(c1775n16);
                break;
            case 18:
                IBinder strongBinder7 = parcel.readStrongBinder();
                if (strongBinder7 != null) {
                    IInterface iInterfaceQueryLocalInterface7 = strongBinder7.queryLocalInterface("com.google.android.gms.measurement.api.internal.IStringProvider");
                    c1927w5 = iInterfaceQueryLocalInterface7 instanceof InterfaceC1961y5 ? (InterfaceC1961y5) iInterfaceQueryLocalInterface7 : new C1927w5(strongBinder7);
                }
                Q4.d(parcel);
                setInstanceIdProvider(c1927w5);
                break;
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                IBinder strongBinder8 = parcel.readStrongBinder();
                if (strongBinder8 != null) {
                    IInterface iInterfaceQueryLocalInterface8 = strongBinder8.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c1775n15 = iInterfaceQueryLocalInterface8 instanceof InterfaceC1809p5 ? (InterfaceC1809p5) iInterfaceQueryLocalInterface8 : new C1775n5(strongBinder8);
                }
                Q4.d(parcel);
                getCachedAppInstanceId(c1775n15);
                break;
            case 20:
                IBinder strongBinder9 = parcel.readStrongBinder();
                if (strongBinder9 != null) {
                    IInterface iInterfaceQueryLocalInterface9 = strongBinder9.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c1775n14 = iInterfaceQueryLocalInterface9 instanceof InterfaceC1809p5 ? (InterfaceC1809p5) iInterfaceQueryLocalInterface9 : new C1775n5(strongBinder9);
                }
                Q4.d(parcel);
                getAppInstanceId(c1775n14);
                break;
            case 21:
                IBinder strongBinder10 = parcel.readStrongBinder();
                if (strongBinder10 != null) {
                    IInterface iInterfaceQueryLocalInterface10 = strongBinder10.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c1775n13 = iInterfaceQueryLocalInterface10 instanceof InterfaceC1809p5 ? (InterfaceC1809p5) iInterfaceQueryLocalInterface10 : new C1775n5(strongBinder10);
                }
                Q4.d(parcel);
                getGmpAppId(c1775n13);
                break;
            case Build.API_LEVELS.API_22 /* 22 */:
                IBinder strongBinder11 = parcel.readStrongBinder();
                if (strongBinder11 != null) {
                    IInterface iInterfaceQueryLocalInterface11 = strongBinder11.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c1775n12 = iInterfaceQueryLocalInterface11 instanceof InterfaceC1809p5 ? (InterfaceC1809p5) iInterfaceQueryLocalInterface11 : new C1775n5(strongBinder11);
                }
                Q4.d(parcel);
                generateEventId(c1775n12);
                break;
            case Build.API_LEVELS.API_23 /* 23 */:
                String string17 = parcel.readString();
                long j21 = parcel.readLong();
                Q4.d(parcel);
                beginAdUnitExposure(string17, j21);
                break;
            case 24:
                String string18 = parcel.readString();
                long j22 = parcel.readLong();
                Q4.d(parcel);
                endAdUnitExposure(string18, j22);
                break;
            case 25:
                A5.b bVarM6 = A5.b.a.M3(parcel.readStrongBinder());
                long j23 = parcel.readLong();
                Q4.d(parcel);
                onActivityStarted(bVarM6, j23);
                break;
            case 26:
                A5.b bVarM7 = A5.b.a.M3(parcel.readStrongBinder());
                long j24 = parcel.readLong();
                Q4.d(parcel);
                onActivityStopped(bVarM7, j24);
                break;
            case 27:
                A5.b bVarM8 = A5.b.a.M3(parcel.readStrongBinder());
                Bundle bundle5 = (Bundle) Q4.a(parcel, Bundle.CREATOR);
                long j25 = parcel.readLong();
                Q4.d(parcel);
                onActivityCreated(bVarM8, bundle5, j25);
                break;
            case 28:
                A5.b bVarM9 = A5.b.a.M3(parcel.readStrongBinder());
                long j26 = parcel.readLong();
                Q4.d(parcel);
                onActivityDestroyed(bVarM9, j26);
                break;
            case 29:
                A5.b bVarM10 = A5.b.a.M3(parcel.readStrongBinder());
                long j27 = parcel.readLong();
                Q4.d(parcel);
                onActivityPaused(bVarM10, j27);
                break;
            case 30:
                A5.b bVarM11 = A5.b.a.M3(parcel.readStrongBinder());
                long j28 = parcel.readLong();
                Q4.d(parcel);
                onActivityResumed(bVarM11, j28);
                break;
            case 31:
                A5.b bVarM12 = A5.b.a.M3(parcel.readStrongBinder());
                IBinder strongBinder12 = parcel.readStrongBinder();
                if (strongBinder12 != null) {
                    IInterface iInterfaceQueryLocalInterface12 = strongBinder12.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c1775n11 = iInterfaceQueryLocalInterface12 instanceof InterfaceC1809p5 ? (InterfaceC1809p5) iInterfaceQueryLocalInterface12 : new C1775n5(strongBinder12);
                }
                long j29 = parcel.readLong();
                Q4.d(parcel);
                onActivitySaveInstanceState(bVarM12, c1775n11, j29);
                break;
            case 32:
                Bundle bundle6 = (Bundle) Q4.a(parcel, Bundle.CREATOR);
                IBinder strongBinder13 = parcel.readStrongBinder();
                if (strongBinder13 != null) {
                    IInterface iInterfaceQueryLocalInterface13 = strongBinder13.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c1775n10 = iInterfaceQueryLocalInterface13 instanceof InterfaceC1809p5 ? (InterfaceC1809p5) iInterfaceQueryLocalInterface13 : new C1775n5(strongBinder13);
                }
                long j30 = parcel.readLong();
                Q4.d(parcel);
                performAction(bundle6, c1775n10, j30);
                break;
            case Build.API_LEVELS.API_33 /* 33 */:
                int i11 = parcel.readInt();
                String string19 = parcel.readString();
                A5.b bVarM13 = A5.b.a.M3(parcel.readStrongBinder());
                A5.b bVarM14 = A5.b.a.M3(parcel.readStrongBinder());
                A5.b bVarM15 = A5.b.a.M3(parcel.readStrongBinder());
                Q4.d(parcel);
                logHealthData(i11, string19, bVarM13, bVarM14, bVarM15);
                break;
            case Build.API_LEVELS.API_34 /* 34 */:
                IBinder strongBinder14 = parcel.readStrongBinder();
                if (strongBinder14 != null) {
                    IInterface iInterfaceQueryLocalInterface14 = strongBinder14.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    c1876t7 = iInterfaceQueryLocalInterface14 instanceof InterfaceC1910v5 ? (InterfaceC1910v5) iInterfaceQueryLocalInterface14 : new C1876t5(strongBinder14);
                }
                Q4.d(parcel);
                setEventInterceptor(c1876t7);
                break;
            case 35:
                IBinder strongBinder15 = parcel.readStrongBinder();
                if (strongBinder15 != null) {
                    IInterface iInterfaceQueryLocalInterface15 = strongBinder15.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    c1876t6 = iInterfaceQueryLocalInterface15 instanceof InterfaceC1910v5 ? (InterfaceC1910v5) iInterfaceQueryLocalInterface15 : new C1876t5(strongBinder15);
                }
                Q4.d(parcel);
                registerOnMeasurementEventListener(c1876t6);
                break;
            case Build.API_LEVELS.API_36 /* 36 */:
                IBinder strongBinder16 = parcel.readStrongBinder();
                if (strongBinder16 != null) {
                    IInterface iInterfaceQueryLocalInterface16 = strongBinder16.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    c1876t5 = iInterfaceQueryLocalInterface16 instanceof InterfaceC1910v5 ? (InterfaceC1910v5) iInterfaceQueryLocalInterface16 : new C1876t5(strongBinder16);
                }
                Q4.d(parcel);
                unregisterOnMeasurementEventListener(c1876t5);
                break;
            case 37:
                HashMap hashMap = parcel.readHashMap(Q4.f17647a);
                Q4.d(parcel);
                initForTests(hashMap);
                break;
            case 38:
                IBinder strongBinder17 = parcel.readStrongBinder();
                if (strongBinder17 != null) {
                    IInterface iInterfaceQueryLocalInterface17 = strongBinder17.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c1775n9 = iInterfaceQueryLocalInterface17 instanceof InterfaceC1809p5 ? (InterfaceC1809p5) iInterfaceQueryLocalInterface17 : new C1775n5(strongBinder17);
                }
                int i12 = parcel.readInt();
                Q4.d(parcel);
                getTestFlag(c1775n9, i12);
                break;
            case 39:
                ClassLoader classLoader4 = Q4.f17647a;
                z10 = parcel.readInt() != 0;
                Q4.d(parcel);
                setDataCollectionEnabled(z10);
                break;
            case RequestError.NETWORK_FAILURE /* 40 */:
                IBinder strongBinder18 = parcel.readStrongBinder();
                if (strongBinder18 != null) {
                    IInterface iInterfaceQueryLocalInterface18 = strongBinder18.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c1775n8 = iInterfaceQueryLocalInterface18 instanceof InterfaceC1809p5 ? (InterfaceC1809p5) iInterfaceQueryLocalInterface18 : new C1775n5(strongBinder18);
                }
                Q4.d(parcel);
                isDataCollectionEnabled(c1775n8);
                break;
            case RequestError.NO_DEV_KEY /* 41 */:
            case 47:
            case 49:
            default:
                return false;
            case 42:
                Bundle bundle7 = (Bundle) Q4.a(parcel, Bundle.CREATOR);
                Q4.d(parcel);
                setDefaultEventParameters(bundle7);
                break;
            case 43:
                long j31 = parcel.readLong();
                Q4.d(parcel);
                clearMeasurementEnabled(j31);
                break;
            case 44:
                Bundle bundle8 = (Bundle) Q4.a(parcel, Bundle.CREATOR);
                long j32 = parcel.readLong();
                Q4.d(parcel);
                setConsent(bundle8, j32);
                break;
            case 45:
                Bundle bundle9 = (Bundle) Q4.a(parcel, Bundle.CREATOR);
                long j33 = parcel.readLong();
                Q4.d(parcel);
                setConsentThirdParty(bundle9, j33);
                break;
            case 46:
                IBinder strongBinder19 = parcel.readStrongBinder();
                if (strongBinder19 != null) {
                    IInterface iInterfaceQueryLocalInterface19 = strongBinder19.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c1775n7 = iInterfaceQueryLocalInterface19 instanceof InterfaceC1809p5 ? (InterfaceC1809p5) iInterfaceQueryLocalInterface19 : new C1775n5(strongBinder19);
                }
                Q4.d(parcel);
                getSessionId(c1775n7);
                break;
            case 48:
                Intent intent = (Intent) Q4.a(parcel, Intent.CREATOR);
                Q4.d(parcel);
                setSgtmDebugInfo(intent);
                break;
            case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                B5 b10 = (B5) Q4.a(parcel, B5.CREATOR);
                String string20 = parcel.readString();
                String string21 = parcel.readString();
                long j34 = parcel.readLong();
                Q4.d(parcel);
                setCurrentScreenByScionActivityInfo(b10, string20, string21, j34);
                break;
            case 51:
                B5 b11 = (B5) Q4.a(parcel, B5.CREATOR);
                long j35 = parcel.readLong();
                Q4.d(parcel);
                onActivityStartedByScionActivityInfo(b11, j35);
                break;
            case 52:
                B5 b12 = (B5) Q4.a(parcel, B5.CREATOR);
                long j36 = parcel.readLong();
                Q4.d(parcel);
                onActivityStoppedByScionActivityInfo(b12, j36);
                break;
            case 53:
                B5 b13 = (B5) Q4.a(parcel, B5.CREATOR);
                Bundle bundle10 = (Bundle) Q4.a(parcel, Bundle.CREATOR);
                long j37 = parcel.readLong();
                Q4.d(parcel);
                onActivityCreatedByScionActivityInfo(b13, bundle10, j37);
                break;
            case 54:
                B5 b14 = (B5) Q4.a(parcel, B5.CREATOR);
                long j38 = parcel.readLong();
                Q4.d(parcel);
                onActivityDestroyedByScionActivityInfo(b14, j38);
                break;
            case 55:
                B5 b15 = (B5) Q4.a(parcel, B5.CREATOR);
                long j39 = parcel.readLong();
                Q4.d(parcel);
                onActivityPausedByScionActivityInfo(b15, j39);
                break;
            case 56:
                B5 b16 = (B5) Q4.a(parcel, B5.CREATOR);
                long j40 = parcel.readLong();
                Q4.d(parcel);
                onActivityResumedByScionActivityInfo(b16, j40);
                break;
            case 57:
                B5 b17 = (B5) Q4.a(parcel, B5.CREATOR);
                IBinder strongBinder20 = parcel.readStrongBinder();
                if (strongBinder20 != null) {
                    IInterface iInterfaceQueryLocalInterface20 = strongBinder20.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c1775n6 = iInterfaceQueryLocalInterface20 instanceof InterfaceC1809p5 ? (InterfaceC1809p5) iInterfaceQueryLocalInterface20 : new C1775n5(strongBinder20);
                }
                long j41 = parcel.readLong();
                Q4.d(parcel);
                onActivitySaveInstanceStateByScionActivityInfo(b17, c1775n6, j41);
                break;
            case 58:
                IBinder strongBinder21 = parcel.readStrongBinder();
                if (strongBinder21 != null) {
                    IInterface iInterfaceQueryLocalInterface21 = strongBinder21.queryLocalInterface("com.google.android.gms.measurement.api.internal.IDynamiteUploadBatchesCallback");
                    c1826q5 = iInterfaceQueryLocalInterface21 instanceof InterfaceC1859s5 ? (InterfaceC1859s5) iInterfaceQueryLocalInterface21 : new C1826q5(strongBinder21);
                }
                Q4.d(parcel);
                retrieveAndUploadBatches(c1826q5);
                break;
            case 59:
                String string22 = parcel.readString();
                String string23 = parcel.readString();
                Bundle bundle11 = (Bundle) Q4.a(parcel, Bundle.CREATOR);
                boolean z14 = parcel.readInt() != 0;
                boolean z15 = parcel.readInt() != 0;
                long j42 = parcel.readLong();
                long j43 = parcel.readLong();
                Q4.d(parcel);
                logEventWithElapsedTime(string22, string23, bundle11, z14, z15, j42, j43);
                break;
            case AbstractActivityC2525f2.f24701q /* 60 */:
                A5.b bVarM16 = A5.b.a.M3(parcel.readStrongBinder());
                C1978z5 c1978z6 = (C1978z5) Q4.a(parcel, C1978z5.CREATOR);
                long j44 = parcel.readLong();
                long j45 = parcel.readLong();
                Q4.d(parcel);
                initializeWithElapsedTime(bVarM16, c1978z6, j44, j45);
                break;
            case AuthenticationHandler.MIN_API_VERSION /* 61 */:
                long j46 = parcel.readLong();
                long j47 = parcel.readLong();
                Q4.d(parcel);
                resetAnalyticsDataWithElapsedTime(j46, j47);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
