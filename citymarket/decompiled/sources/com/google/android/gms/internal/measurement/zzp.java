package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.location.places.Place;

/* loaded from: classes.dex */
public abstract class zzp extends zzb implements zzq {
    public zzp() {
        super("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    public static zzq asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
        return queryLocalInterface instanceof zzq ? (zzq) queryLocalInterface : new zzo(iBinder);
    }

    @Override // com.google.android.gms.internal.measurement.zzb
    protected final boolean zza(int i10, Parcel parcel, Parcel parcel2, int i11) {
        zzt zzrVar;
        zzt zztVar = null;
        zzt zztVar2 = null;
        zzt zztVar3 = null;
        zzw zzwVar = null;
        zzw zzwVar2 = null;
        zzw zzwVar3 = null;
        zzt zztVar4 = null;
        zzt zztVar5 = null;
        zzt zztVar6 = null;
        zzt zztVar7 = null;
        zzt zztVar8 = null;
        zzt zztVar9 = null;
        zzy zzyVar = null;
        zzt zztVar10 = null;
        zzt zztVar11 = null;
        zzt zztVar12 = null;
        zzt zztVar13 = null;
        switch (i10) {
            case 1:
                initialize(IObjectWrapper.Stub.asInterface(parcel.readStrongBinder()), (zzz) zzc.zzc(parcel, zzz.CREATOR), parcel.readLong());
                break;
            case 2:
                logEvent(parcel.readString(), parcel.readString(), (Bundle) zzc.zzc(parcel, Bundle.CREATOR), zzc.zza(parcel), zzc.zza(parcel), parcel.readLong());
                break;
            case 3:
                String readString = parcel.readString();
                String readString2 = parcel.readString();
                Bundle bundle = (Bundle) zzc.zzc(parcel, Bundle.CREATOR);
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder == null) {
                    zzrVar = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    zzrVar = queryLocalInterface instanceof zzt ? (zzt) queryLocalInterface : new zzr(readStrongBinder);
                }
                logEventAndBundle(readString, readString2, bundle, zzrVar, parcel.readLong());
                break;
            case 4:
                setUserProperty(parcel.readString(), parcel.readString(), IObjectWrapper.Stub.asInterface(parcel.readStrongBinder()), zzc.zza(parcel), parcel.readLong());
                break;
            case 5:
                String readString3 = parcel.readString();
                String readString4 = parcel.readString();
                boolean zza = zzc.zza(parcel);
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    zztVar = queryLocalInterface2 instanceof zzt ? (zzt) queryLocalInterface2 : new zzr(readStrongBinder2);
                }
                getUserProperties(readString3, readString4, zza, zztVar);
                break;
            case 6:
                String readString5 = parcel.readString();
                IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (readStrongBinder3 != null) {
                    IInterface queryLocalInterface3 = readStrongBinder3.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    zztVar13 = queryLocalInterface3 instanceof zzt ? (zzt) queryLocalInterface3 : new zzr(readStrongBinder3);
                }
                getMaxUserProperties(readString5, zztVar13);
                break;
            case 7:
                setUserId(parcel.readString(), parcel.readLong());
                break;
            case 8:
                setConditionalUserProperty((Bundle) zzc.zzc(parcel, Bundle.CREATOR), parcel.readLong());
                break;
            case 9:
                clearConditionalUserProperty(parcel.readString(), parcel.readString(), (Bundle) zzc.zzc(parcel, Bundle.CREATOR));
                break;
            case 10:
                String readString6 = parcel.readString();
                String readString7 = parcel.readString();
                IBinder readStrongBinder4 = parcel.readStrongBinder();
                if (readStrongBinder4 != null) {
                    IInterface queryLocalInterface4 = readStrongBinder4.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    zztVar12 = queryLocalInterface4 instanceof zzt ? (zzt) queryLocalInterface4 : new zzr(readStrongBinder4);
                }
                getConditionalUserProperties(readString6, readString7, zztVar12);
                break;
            case 11:
                setMeasurementEnabled(zzc.zza(parcel), parcel.readLong());
                break;
            case 12:
                resetAnalyticsData(parcel.readLong());
                break;
            case 13:
                setMinimumSessionDuration(parcel.readLong());
                break;
            case 14:
                setSessionTimeoutDuration(parcel.readLong());
                break;
            case 15:
                setCurrentScreen(IObjectWrapper.Stub.asInterface(parcel.readStrongBinder()), parcel.readString(), parcel.readString(), parcel.readLong());
                break;
            case 16:
                IBinder readStrongBinder5 = parcel.readStrongBinder();
                if (readStrongBinder5 != null) {
                    IInterface queryLocalInterface5 = readStrongBinder5.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    zztVar11 = queryLocalInterface5 instanceof zzt ? (zzt) queryLocalInterface5 : new zzr(readStrongBinder5);
                }
                getCurrentScreenName(zztVar11);
                break;
            case 17:
                IBinder readStrongBinder6 = parcel.readStrongBinder();
                if (readStrongBinder6 != null) {
                    IInterface queryLocalInterface6 = readStrongBinder6.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    zztVar10 = queryLocalInterface6 instanceof zzt ? (zzt) queryLocalInterface6 : new zzr(readStrongBinder6);
                }
                getCurrentScreenClass(zztVar10);
                break;
            case 18:
                IBinder readStrongBinder7 = parcel.readStrongBinder();
                if (readStrongBinder7 != null) {
                    IInterface queryLocalInterface7 = readStrongBinder7.queryLocalInterface("com.google.android.gms.measurement.api.internal.IStringProvider");
                    zzyVar = queryLocalInterface7 instanceof zzy ? (zzy) queryLocalInterface7 : new zzx(readStrongBinder7);
                }
                setInstanceIdProvider(zzyVar);
                break;
            case 19:
                IBinder readStrongBinder8 = parcel.readStrongBinder();
                if (readStrongBinder8 != null) {
                    IInterface queryLocalInterface8 = readStrongBinder8.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    zztVar9 = queryLocalInterface8 instanceof zzt ? (zzt) queryLocalInterface8 : new zzr(readStrongBinder8);
                }
                getCachedAppInstanceId(zztVar9);
                break;
            case 20:
                IBinder readStrongBinder9 = parcel.readStrongBinder();
                if (readStrongBinder9 != null) {
                    IInterface queryLocalInterface9 = readStrongBinder9.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    zztVar8 = queryLocalInterface9 instanceof zzt ? (zzt) queryLocalInterface9 : new zzr(readStrongBinder9);
                }
                getAppInstanceId(zztVar8);
                break;
            case 21:
                IBinder readStrongBinder10 = parcel.readStrongBinder();
                if (readStrongBinder10 != null) {
                    IInterface queryLocalInterface10 = readStrongBinder10.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    zztVar7 = queryLocalInterface10 instanceof zzt ? (zzt) queryLocalInterface10 : new zzr(readStrongBinder10);
                }
                getGmpAppId(zztVar7);
                break;
            case 22:
                IBinder readStrongBinder11 = parcel.readStrongBinder();
                if (readStrongBinder11 != null) {
                    IInterface queryLocalInterface11 = readStrongBinder11.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    zztVar6 = queryLocalInterface11 instanceof zzt ? (zzt) queryLocalInterface11 : new zzr(readStrongBinder11);
                }
                generateEventId(zztVar6);
                break;
            case 23:
                beginAdUnitExposure(parcel.readString(), parcel.readLong());
                break;
            case 24:
                endAdUnitExposure(parcel.readString(), parcel.readLong());
                break;
            case Place.TYPE_CLOTHING_STORE /* 25 */:
                onActivityStarted(IObjectWrapper.Stub.asInterface(parcel.readStrongBinder()), parcel.readLong());
                break;
            case Place.TYPE_CONVENIENCE_STORE /* 26 */:
                onActivityStopped(IObjectWrapper.Stub.asInterface(parcel.readStrongBinder()), parcel.readLong());
                break;
            case Place.TYPE_COURTHOUSE /* 27 */:
                onActivityCreated(IObjectWrapper.Stub.asInterface(parcel.readStrongBinder()), (Bundle) zzc.zzc(parcel, Bundle.CREATOR), parcel.readLong());
                break;
            case Place.TYPE_DENTIST /* 28 */:
                onActivityDestroyed(IObjectWrapper.Stub.asInterface(parcel.readStrongBinder()), parcel.readLong());
                break;
            case Place.TYPE_DEPARTMENT_STORE /* 29 */:
                onActivityPaused(IObjectWrapper.Stub.asInterface(parcel.readStrongBinder()), parcel.readLong());
                break;
            case Place.TYPE_DOCTOR /* 30 */:
                onActivityResumed(IObjectWrapper.Stub.asInterface(parcel.readStrongBinder()), parcel.readLong());
                break;
            case Place.TYPE_ELECTRICIAN /* 31 */:
                IObjectWrapper asInterface = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                IBinder readStrongBinder12 = parcel.readStrongBinder();
                if (readStrongBinder12 != null) {
                    IInterface queryLocalInterface12 = readStrongBinder12.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    zztVar5 = queryLocalInterface12 instanceof zzt ? (zzt) queryLocalInterface12 : new zzr(readStrongBinder12);
                }
                onActivitySaveInstanceState(asInterface, zztVar5, parcel.readLong());
                break;
            case 32:
                Bundle bundle2 = (Bundle) zzc.zzc(parcel, Bundle.CREATOR);
                IBinder readStrongBinder13 = parcel.readStrongBinder();
                if (readStrongBinder13 != null) {
                    IInterface queryLocalInterface13 = readStrongBinder13.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    zztVar4 = queryLocalInterface13 instanceof zzt ? (zzt) queryLocalInterface13 : new zzr(readStrongBinder13);
                }
                performAction(bundle2, zztVar4, parcel.readLong());
                break;
            case 33:
                logHealthData(parcel.readInt(), parcel.readString(), IObjectWrapper.Stub.asInterface(parcel.readStrongBinder()), IObjectWrapper.Stub.asInterface(parcel.readStrongBinder()), IObjectWrapper.Stub.asInterface(parcel.readStrongBinder()));
                break;
            case 34:
                IBinder readStrongBinder14 = parcel.readStrongBinder();
                if (readStrongBinder14 != null) {
                    IInterface queryLocalInterface14 = readStrongBinder14.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    zzwVar3 = queryLocalInterface14 instanceof zzw ? (zzw) queryLocalInterface14 : new zzu(readStrongBinder14);
                }
                setEventInterceptor(zzwVar3);
                break;
            case 35:
                IBinder readStrongBinder15 = parcel.readStrongBinder();
                if (readStrongBinder15 != null) {
                    IInterface queryLocalInterface15 = readStrongBinder15.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    zzwVar2 = queryLocalInterface15 instanceof zzw ? (zzw) queryLocalInterface15 : new zzu(readStrongBinder15);
                }
                registerOnMeasurementEventListener(zzwVar2);
                break;
            case Place.TYPE_FIRE_STATION /* 36 */:
                IBinder readStrongBinder16 = parcel.readStrongBinder();
                if (readStrongBinder16 != null) {
                    IInterface queryLocalInterface16 = readStrongBinder16.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    zzwVar = queryLocalInterface16 instanceof zzw ? (zzw) queryLocalInterface16 : new zzu(readStrongBinder16);
                }
                unregisterOnMeasurementEventListener(zzwVar);
                break;
            case Place.TYPE_FLORIST /* 37 */:
                initForTests(zzc.zzf(parcel));
                break;
            case Place.TYPE_FOOD /* 38 */:
                IBinder readStrongBinder17 = parcel.readStrongBinder();
                if (readStrongBinder17 != null) {
                    IInterface queryLocalInterface17 = readStrongBinder17.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    zztVar3 = queryLocalInterface17 instanceof zzt ? (zzt) queryLocalInterface17 : new zzr(readStrongBinder17);
                }
                getTestFlag(zztVar3, parcel.readInt());
                break;
            case Place.TYPE_FUNERAL_HOME /* 39 */:
                setDataCollectionEnabled(zzc.zza(parcel));
                break;
            case Place.TYPE_FURNITURE_STORE /* 40 */:
                IBinder readStrongBinder18 = parcel.readStrongBinder();
                if (readStrongBinder18 != null) {
                    IInterface queryLocalInterface18 = readStrongBinder18.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    zztVar2 = queryLocalInterface18 instanceof zzt ? (zzt) queryLocalInterface18 : new zzr(readStrongBinder18);
                }
                isDataCollectionEnabled(zztVar2);
                break;
            case Place.TYPE_GAS_STATION /* 41 */:
            default:
                return false;
            case Place.TYPE_GENERAL_CONTRACTOR /* 42 */:
                setDefaultEventParameters((Bundle) zzc.zzc(parcel, Bundle.CREATOR));
                break;
            case Place.TYPE_GROCERY_OR_SUPERMARKET /* 43 */:
                clearMeasurementEnabled(parcel.readLong());
                break;
            case Place.TYPE_GYM /* 44 */:
                setConsent((Bundle) zzc.zzc(parcel, Bundle.CREATOR), parcel.readLong());
                break;
            case Place.TYPE_HAIR_CARE /* 45 */:
                setConsentThirdParty((Bundle) zzc.zzc(parcel, Bundle.CREATOR), parcel.readLong());
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
