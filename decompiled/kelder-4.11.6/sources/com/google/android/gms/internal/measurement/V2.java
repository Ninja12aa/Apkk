package com.google.android.gms.internal.measurement;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import io.flutter.Build;
import java.util.HashMap;

/* loaded from: classes.dex */
public abstract class V2 extends K2 implements W2 {
    public static W2 asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
        return queryLocalInterface instanceof W2 ? (W2) queryLocalInterface : new U2(iBinder, "com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService", 5);
    }

    @Override // com.google.android.gms.internal.measurement.K2
    public final boolean d(int i5, Parcel parcel, Parcel parcel2) {
        boolean z2;
        boolean z6 = false;
        Y2 y22 = null;
        InterfaceC0776a3 interfaceC0776a3 = null;
        Y2 y23 = null;
        Y2 y24 = null;
        Y2 y25 = null;
        Y2 y26 = null;
        InterfaceC0806d3 interfaceC0806d3 = null;
        InterfaceC0806d3 interfaceC0806d32 = null;
        InterfaceC0806d3 interfaceC0806d33 = null;
        Y2 y27 = null;
        Y2 y28 = null;
        Y2 y29 = null;
        Y2 y210 = null;
        Y2 y211 = null;
        Y2 y212 = null;
        InterfaceC0836g3 interfaceC0836g3 = null;
        Y2 y213 = null;
        Y2 y214 = null;
        Y2 y215 = null;
        Y2 y216 = null;
        Y2 y217 = null;
        switch (i5) {
            case 1:
                O2.a M5 = O2.b.M(parcel.readStrongBinder());
                C0846h3 c0846h3 = (C0846h3) L2.a(parcel, C0846h3.CREATOR);
                long readLong = parcel.readLong();
                L2.d(parcel);
                initialize(M5, c0846h3, readLong);
                break;
            case 2:
                String readString = parcel.readString();
                String readString2 = parcel.readString();
                Bundle bundle = (Bundle) L2.a(parcel, Bundle.CREATOR);
                boolean z7 = parcel.readInt() != 0;
                boolean z8 = parcel.readInt() != 0;
                long readLong2 = parcel.readLong();
                L2.d(parcel);
                logEvent(readString, readString2, bundle, z7, z8, readLong2);
                break;
            case 3:
                String readString3 = parcel.readString();
                String readString4 = parcel.readString();
                Bundle bundle2 = (Bundle) L2.a(parcel, Bundle.CREATOR);
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    y22 = queryLocalInterface instanceof Y2 ? (Y2) queryLocalInterface : new X2(readStrongBinder);
                }
                Y2 y218 = y22;
                long readLong3 = parcel.readLong();
                L2.d(parcel);
                logEventAndBundle(readString3, readString4, bundle2, y218, readLong3);
                break;
            case 4:
                String readString5 = parcel.readString();
                String readString6 = parcel.readString();
                O2.a M6 = O2.b.M(parcel.readStrongBinder());
                ClassLoader classLoader = L2.f7020a;
                boolean z9 = parcel.readInt() != 0;
                long readLong4 = parcel.readLong();
                L2.d(parcel);
                setUserProperty(readString5, readString6, M6, z9, readLong4);
                break;
            case 5:
                String readString7 = parcel.readString();
                String readString8 = parcel.readString();
                ClassLoader classLoader2 = L2.f7020a;
                boolean z10 = parcel.readInt() != 0;
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    y217 = queryLocalInterface2 instanceof Y2 ? (Y2) queryLocalInterface2 : new X2(readStrongBinder2);
                }
                L2.d(parcel);
                getUserProperties(readString7, readString8, z10, y217);
                break;
            case 6:
                String readString9 = parcel.readString();
                IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (readStrongBinder3 != null) {
                    IInterface queryLocalInterface3 = readStrongBinder3.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    y216 = queryLocalInterface3 instanceof Y2 ? (Y2) queryLocalInterface3 : new X2(readStrongBinder3);
                }
                L2.d(parcel);
                getMaxUserProperties(readString9, y216);
                break;
            case 7:
                String readString10 = parcel.readString();
                long readLong5 = parcel.readLong();
                L2.d(parcel);
                setUserId(readString10, readLong5);
                break;
            case 8:
                Bundle bundle3 = (Bundle) L2.a(parcel, Bundle.CREATOR);
                long readLong6 = parcel.readLong();
                L2.d(parcel);
                setConditionalUserProperty(bundle3, readLong6);
                break;
            case 9:
                String readString11 = parcel.readString();
                String readString12 = parcel.readString();
                Bundle bundle4 = (Bundle) L2.a(parcel, Bundle.CREATOR);
                L2.d(parcel);
                clearConditionalUserProperty(readString11, readString12, bundle4);
                break;
            case 10:
                String readString13 = parcel.readString();
                String readString14 = parcel.readString();
                IBinder readStrongBinder4 = parcel.readStrongBinder();
                if (readStrongBinder4 != null) {
                    IInterface queryLocalInterface4 = readStrongBinder4.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    y215 = queryLocalInterface4 instanceof Y2 ? (Y2) queryLocalInterface4 : new X2(readStrongBinder4);
                }
                L2.d(parcel);
                getConditionalUserProperties(readString13, readString14, y215);
                break;
            case 11:
                ClassLoader classLoader3 = L2.f7020a;
                boolean z11 = parcel.readInt() != 0;
                long readLong7 = parcel.readLong();
                L2.d(parcel);
                setMeasurementEnabled(z11, readLong7);
                break;
            case 12:
                long readLong8 = parcel.readLong();
                L2.d(parcel);
                resetAnalyticsData(readLong8);
                break;
            case 13:
                long readLong9 = parcel.readLong();
                L2.d(parcel);
                setMinimumSessionDuration(readLong9);
                break;
            case 14:
                long readLong10 = parcel.readLong();
                L2.d(parcel);
                setSessionTimeoutDuration(readLong10);
                break;
            case 15:
                O2.a M7 = O2.b.M(parcel.readStrongBinder());
                String readString15 = parcel.readString();
                String readString16 = parcel.readString();
                long readLong11 = parcel.readLong();
                L2.d(parcel);
                setCurrentScreen(M7, readString15, readString16, readLong11);
                break;
            case 16:
                IBinder readStrongBinder5 = parcel.readStrongBinder();
                if (readStrongBinder5 != null) {
                    IInterface queryLocalInterface5 = readStrongBinder5.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    y214 = queryLocalInterface5 instanceof Y2 ? (Y2) queryLocalInterface5 : new X2(readStrongBinder5);
                }
                L2.d(parcel);
                getCurrentScreenName(y214);
                break;
            case 17:
                IBinder readStrongBinder6 = parcel.readStrongBinder();
                if (readStrongBinder6 != null) {
                    IInterface queryLocalInterface6 = readStrongBinder6.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    y213 = queryLocalInterface6 instanceof Y2 ? (Y2) queryLocalInterface6 : new X2(readStrongBinder6);
                }
                L2.d(parcel);
                getCurrentScreenClass(y213);
                break;
            case IWLAN_VALUE:
                IBinder readStrongBinder7 = parcel.readStrongBinder();
                if (readStrongBinder7 != null) {
                    IInterface queryLocalInterface7 = readStrongBinder7.queryLocalInterface("com.google.android.gms.measurement.api.internal.IStringProvider");
                    interfaceC0836g3 = queryLocalInterface7 instanceof InterfaceC0836g3 ? (InterfaceC0836g3) queryLocalInterface7 : new C0816e3(readStrongBinder7, "com.google.android.gms.measurement.api.internal.IStringProvider", 5);
                }
                L2.d(parcel);
                setInstanceIdProvider(interfaceC0836g3);
                break;
            case LTE_CA_VALUE:
                IBinder readStrongBinder8 = parcel.readStrongBinder();
                if (readStrongBinder8 != null) {
                    IInterface queryLocalInterface8 = readStrongBinder8.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    y212 = queryLocalInterface8 instanceof Y2 ? (Y2) queryLocalInterface8 : new X2(readStrongBinder8);
                }
                L2.d(parcel);
                getCachedAppInstanceId(y212);
                break;
            case 20:
                IBinder readStrongBinder9 = parcel.readStrongBinder();
                if (readStrongBinder9 != null) {
                    IInterface queryLocalInterface9 = readStrongBinder9.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    y211 = queryLocalInterface9 instanceof Y2 ? (Y2) queryLocalInterface9 : new X2(readStrongBinder9);
                }
                L2.d(parcel);
                getAppInstanceId(y211);
                break;
            case Build.API_LEVELS.API_21 /* 21 */:
                IBinder readStrongBinder10 = parcel.readStrongBinder();
                if (readStrongBinder10 != null) {
                    IInterface queryLocalInterface10 = readStrongBinder10.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    y210 = queryLocalInterface10 instanceof Y2 ? (Y2) queryLocalInterface10 : new X2(readStrongBinder10);
                }
                L2.d(parcel);
                getGmpAppId(y210);
                break;
            case Build.API_LEVELS.API_22 /* 22 */:
                IBinder readStrongBinder11 = parcel.readStrongBinder();
                if (readStrongBinder11 != null) {
                    IInterface queryLocalInterface11 = readStrongBinder11.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    y29 = queryLocalInterface11 instanceof Y2 ? (Y2) queryLocalInterface11 : new X2(readStrongBinder11);
                }
                L2.d(parcel);
                generateEventId(y29);
                break;
            case Build.API_LEVELS.API_23 /* 23 */:
                String readString17 = parcel.readString();
                long readLong12 = parcel.readLong();
                L2.d(parcel);
                beginAdUnitExposure(readString17, readLong12);
                break;
            case 24:
                String readString18 = parcel.readString();
                long readLong13 = parcel.readLong();
                L2.d(parcel);
                endAdUnitExposure(readString18, readLong13);
                break;
            case 25:
                O2.a M8 = O2.b.M(parcel.readStrongBinder());
                long readLong14 = parcel.readLong();
                L2.d(parcel);
                onActivityStarted(M8, readLong14);
                break;
            case Build.API_LEVELS.API_26 /* 26 */:
                O2.a M9 = O2.b.M(parcel.readStrongBinder());
                long readLong15 = parcel.readLong();
                L2.d(parcel);
                onActivityStopped(M9, readLong15);
                break;
            case Build.API_LEVELS.API_27 /* 27 */:
                O2.a M10 = O2.b.M(parcel.readStrongBinder());
                Bundle bundle5 = (Bundle) L2.a(parcel, Bundle.CREATOR);
                long readLong16 = parcel.readLong();
                L2.d(parcel);
                onActivityCreated(M10, bundle5, readLong16);
                break;
            case Build.API_LEVELS.API_28 /* 28 */:
                O2.a M11 = O2.b.M(parcel.readStrongBinder());
                long readLong17 = parcel.readLong();
                L2.d(parcel);
                onActivityDestroyed(M11, readLong17);
                break;
            case Build.API_LEVELS.API_29 /* 29 */:
                O2.a M12 = O2.b.M(parcel.readStrongBinder());
                long readLong18 = parcel.readLong();
                L2.d(parcel);
                onActivityPaused(M12, readLong18);
                break;
            case Build.API_LEVELS.API_30 /* 30 */:
                O2.a M13 = O2.b.M(parcel.readStrongBinder());
                long readLong19 = parcel.readLong();
                L2.d(parcel);
                onActivityResumed(M13, readLong19);
                break;
            case Build.API_LEVELS.API_31 /* 31 */:
                O2.a M14 = O2.b.M(parcel.readStrongBinder());
                IBinder readStrongBinder12 = parcel.readStrongBinder();
                if (readStrongBinder12 != null) {
                    IInterface queryLocalInterface12 = readStrongBinder12.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    y28 = queryLocalInterface12 instanceof Y2 ? (Y2) queryLocalInterface12 : new X2(readStrongBinder12);
                }
                long readLong20 = parcel.readLong();
                L2.d(parcel);
                onActivitySaveInstanceState(M14, y28, readLong20);
                break;
            case 32:
                Bundle bundle6 = (Bundle) L2.a(parcel, Bundle.CREATOR);
                IBinder readStrongBinder13 = parcel.readStrongBinder();
                if (readStrongBinder13 != null) {
                    IInterface queryLocalInterface13 = readStrongBinder13.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    y27 = queryLocalInterface13 instanceof Y2 ? (Y2) queryLocalInterface13 : new X2(readStrongBinder13);
                }
                long readLong21 = parcel.readLong();
                L2.d(parcel);
                performAction(bundle6, y27, readLong21);
                break;
            case Build.API_LEVELS.API_33 /* 33 */:
                int readInt = parcel.readInt();
                String readString19 = parcel.readString();
                O2.a M15 = O2.b.M(parcel.readStrongBinder());
                O2.a M16 = O2.b.M(parcel.readStrongBinder());
                O2.a M17 = O2.b.M(parcel.readStrongBinder());
                L2.d(parcel);
                logHealthData(readInt, readString19, M15, M16, M17);
                break;
            case Build.API_LEVELS.API_34 /* 34 */:
                IBinder readStrongBinder14 = parcel.readStrongBinder();
                if (readStrongBinder14 != null) {
                    IInterface queryLocalInterface14 = readStrongBinder14.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    interfaceC0806d33 = queryLocalInterface14 instanceof InterfaceC0806d3 ? (InterfaceC0806d3) queryLocalInterface14 : new C0786b3(readStrongBinder14);
                }
                L2.d(parcel);
                setEventInterceptor(interfaceC0806d33);
                break;
            case Build.API_LEVELS.API_35 /* 35 */:
                IBinder readStrongBinder15 = parcel.readStrongBinder();
                if (readStrongBinder15 != null) {
                    IInterface queryLocalInterface15 = readStrongBinder15.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    interfaceC0806d32 = queryLocalInterface15 instanceof InterfaceC0806d3 ? (InterfaceC0806d3) queryLocalInterface15 : new C0786b3(readStrongBinder15);
                }
                L2.d(parcel);
                registerOnMeasurementEventListener(interfaceC0806d32);
                break;
            case Build.API_LEVELS.API_36 /* 36 */:
                IBinder readStrongBinder16 = parcel.readStrongBinder();
                if (readStrongBinder16 != null) {
                    IInterface queryLocalInterface16 = readStrongBinder16.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    interfaceC0806d3 = queryLocalInterface16 instanceof InterfaceC0806d3 ? (InterfaceC0806d3) queryLocalInterface16 : new C0786b3(readStrongBinder16);
                }
                L2.d(parcel);
                unregisterOnMeasurementEventListener(interfaceC0806d3);
                break;
            case 37:
                HashMap readHashMap = parcel.readHashMap(L2.f7020a);
                L2.d(parcel);
                initForTests(readHashMap);
                break;
            case 38:
                IBinder readStrongBinder17 = parcel.readStrongBinder();
                if (readStrongBinder17 != null) {
                    IInterface queryLocalInterface17 = readStrongBinder17.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    y26 = queryLocalInterface17 instanceof Y2 ? (Y2) queryLocalInterface17 : new X2(readStrongBinder17);
                }
                int readInt2 = parcel.readInt();
                L2.d(parcel);
                getTestFlag(y26, readInt2);
                break;
            case 39:
                ClassLoader classLoader4 = L2.f7020a;
                boolean z12 = parcel.readInt() != 0;
                L2.d(parcel);
                setDataCollectionEnabled(z12);
                break;
            case 40:
                IBinder readStrongBinder18 = parcel.readStrongBinder();
                if (readStrongBinder18 != null) {
                    IInterface queryLocalInterface18 = readStrongBinder18.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    y25 = queryLocalInterface18 instanceof Y2 ? (Y2) queryLocalInterface18 : new X2(readStrongBinder18);
                }
                L2.d(parcel);
                isDataCollectionEnabled(y25);
                break;
            case 41:
            case 47:
            case 49:
            default:
                return false;
            case 42:
                Bundle bundle7 = (Bundle) L2.a(parcel, Bundle.CREATOR);
                L2.d(parcel);
                setDefaultEventParameters(bundle7);
                break;
            case 43:
                long readLong22 = parcel.readLong();
                L2.d(parcel);
                clearMeasurementEnabled(readLong22);
                break;
            case 44:
                Bundle bundle8 = (Bundle) L2.a(parcel, Bundle.CREATOR);
                long readLong23 = parcel.readLong();
                L2.d(parcel);
                setConsent(bundle8, readLong23);
                break;
            case 45:
                Bundle bundle9 = (Bundle) L2.a(parcel, Bundle.CREATOR);
                long readLong24 = parcel.readLong();
                L2.d(parcel);
                setConsentThirdParty(bundle9, readLong24);
                break;
            case 46:
                IBinder readStrongBinder19 = parcel.readStrongBinder();
                if (readStrongBinder19 != null) {
                    IInterface queryLocalInterface19 = readStrongBinder19.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    y24 = queryLocalInterface19 instanceof Y2 ? (Y2) queryLocalInterface19 : new X2(readStrongBinder19);
                }
                L2.d(parcel);
                getSessionId(y24);
                break;
            case 48:
                Intent intent = (Intent) L2.a(parcel, Intent.CREATOR);
                L2.d(parcel);
                setSgtmDebugInfo(intent);
                break;
            case 50:
                C0866j3 c0866j3 = (C0866j3) L2.a(parcel, C0866j3.CREATOR);
                String readString20 = parcel.readString();
                String readString21 = parcel.readString();
                long readLong25 = parcel.readLong();
                L2.d(parcel);
                setCurrentScreenByScionActivityInfo(c0866j3, readString20, readString21, readLong25);
                break;
            case 51:
                C0866j3 c0866j32 = (C0866j3) L2.a(parcel, C0866j3.CREATOR);
                long readLong26 = parcel.readLong();
                L2.d(parcel);
                onActivityStartedByScionActivityInfo(c0866j32, readLong26);
                break;
            case 52:
                C0866j3 c0866j33 = (C0866j3) L2.a(parcel, C0866j3.CREATOR);
                long readLong27 = parcel.readLong();
                L2.d(parcel);
                onActivityStoppedByScionActivityInfo(c0866j33, readLong27);
                break;
            case 53:
                C0866j3 c0866j34 = (C0866j3) L2.a(parcel, C0866j3.CREATOR);
                Bundle bundle10 = (Bundle) L2.a(parcel, Bundle.CREATOR);
                long readLong28 = parcel.readLong();
                L2.d(parcel);
                onActivityCreatedByScionActivityInfo(c0866j34, bundle10, readLong28);
                break;
            case 54:
                C0866j3 c0866j35 = (C0866j3) L2.a(parcel, C0866j3.CREATOR);
                long readLong29 = parcel.readLong();
                L2.d(parcel);
                onActivityDestroyedByScionActivityInfo(c0866j35, readLong29);
                break;
            case 55:
                C0866j3 c0866j36 = (C0866j3) L2.a(parcel, C0866j3.CREATOR);
                long readLong30 = parcel.readLong();
                L2.d(parcel);
                onActivityPausedByScionActivityInfo(c0866j36, readLong30);
                break;
            case 56:
                C0866j3 c0866j37 = (C0866j3) L2.a(parcel, C0866j3.CREATOR);
                long readLong31 = parcel.readLong();
                L2.d(parcel);
                onActivityResumedByScionActivityInfo(c0866j37, readLong31);
                break;
            case 57:
                C0866j3 c0866j38 = (C0866j3) L2.a(parcel, C0866j3.CREATOR);
                IBinder readStrongBinder20 = parcel.readStrongBinder();
                if (readStrongBinder20 != null) {
                    IInterface queryLocalInterface20 = readStrongBinder20.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    y23 = queryLocalInterface20 instanceof Y2 ? (Y2) queryLocalInterface20 : new X2(readStrongBinder20);
                }
                long readLong32 = parcel.readLong();
                L2.d(parcel);
                onActivitySaveInstanceStateByScionActivityInfo(c0866j38, y23, readLong32);
                break;
            case 58:
                IBinder readStrongBinder21 = parcel.readStrongBinder();
                if (readStrongBinder21 != null) {
                    IInterface queryLocalInterface21 = readStrongBinder21.queryLocalInterface("com.google.android.gms.measurement.api.internal.IDynamiteUploadBatchesCallback");
                    interfaceC0776a3 = queryLocalInterface21 instanceof InterfaceC0776a3 ? (InterfaceC0776a3) queryLocalInterface21 : new Z2(readStrongBinder21, "com.google.android.gms.measurement.api.internal.IDynamiteUploadBatchesCallback", 5);
                }
                L2.d(parcel);
                retrieveAndUploadBatches(interfaceC0776a3);
                break;
            case 59:
                String readString22 = parcel.readString();
                String readString23 = parcel.readString();
                Bundle bundle11 = (Bundle) L2.a(parcel, Bundle.CREATOR);
                if (parcel.readInt() != 0) {
                    z2 = false;
                    z6 = true;
                } else {
                    z2 = false;
                }
                boolean z13 = parcel.readInt() != 0 ? true : z2;
                long readLong33 = parcel.readLong();
                long readLong34 = parcel.readLong();
                L2.d(parcel);
                logEventWithElapsedTime(readString22, readString23, bundle11, z6, z13, readLong33, readLong34);
                break;
            case 60:
                O2.a M18 = O2.b.M(parcel.readStrongBinder());
                C0846h3 c0846h32 = (C0846h3) L2.a(parcel, C0846h3.CREATOR);
                long readLong35 = parcel.readLong();
                long readLong36 = parcel.readLong();
                L2.d(parcel);
                initializeWithElapsedTime(M18, c0846h32, readLong35, readLong36);
                break;
            case 61:
                long readLong37 = parcel.readLong();
                long readLong38 = parcel.readLong();
                L2.d(parcel);
                resetAnalyticsDataWithElapsedTime(readLong37, readLong38);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
