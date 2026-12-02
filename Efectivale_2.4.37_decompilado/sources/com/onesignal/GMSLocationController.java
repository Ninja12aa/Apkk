package com.onesignal;

import android.location.Location;
import android.os.Bundle;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.location.LocationListener;
import com.google.android.gms.location.LocationRequest;
import com.onesignal.OneSignal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class GMSLocationController extends LocationController {
    static final int API_FALLBACK_TIME = 30000;
    private static GoogleApiClientCompatProxy googleApiClient;
    static LocationUpdateListener locationUpdateListener;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class FusedLocationApiWrapper {
        FusedLocationApiWrapper() {
        }

        static Location getLastLocation(GoogleApiClient googleApiClient) {
            synchronized (LocationController.syncLock) {
                try {
                    if (googleApiClient.h()) {
                        return m2.a.f13666b.a(googleApiClient);
                    }
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        static void requestLocationUpdates(GoogleApiClient googleApiClient, LocationRequest locationRequest, LocationListener locationListener) {
            try {
                synchronized (LocationController.syncLock) {
                    try {
                        if (Looper.myLooper() == null) {
                            Looper.prepare();
                        }
                        if (googleApiClient.h()) {
                            m2.a.f13666b.c(googleApiClient, locationRequest, locationListener);
                        }
                    } finally {
                    }
                }
            } catch (Throwable th) {
                OneSignal.Log(OneSignal.LOG_LEVEL.WARN, "FusedLocationApi.requestLocationUpdates failed!", th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class GoogleApiClientListener implements GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener {
        private GoogleApiClientListener() {
        }

        @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
        public void onConnected(Bundle bundle) {
            synchronized (LocationController.syncLock) {
                try {
                    if (GMSLocationController.googleApiClient != null && GMSLocationController.googleApiClient.realInstance() != null) {
                        OneSignal.LOG_LEVEL log_level = OneSignal.LOG_LEVEL.DEBUG;
                        OneSignal.Log(log_level, "GMSLocationController GoogleApiClientListener onConnected lastLocation: " + LocationController.lastLocation);
                        if (LocationController.lastLocation == null) {
                            LocationController.lastLocation = FusedLocationApiWrapper.getLastLocation(GMSLocationController.googleApiClient.realInstance());
                            OneSignal.Log(log_level, "GMSLocationController GoogleApiClientListener lastLocation: " + LocationController.lastLocation);
                            Location location = LocationController.lastLocation;
                            if (location != null) {
                                LocationController.fireCompleteForLocation(location);
                            }
                        }
                        GMSLocationController.locationUpdateListener = new LocationUpdateListener(GMSLocationController.googleApiClient.realInstance());
                        return;
                    }
                    OneSignal.Log(OneSignal.LOG_LEVEL.DEBUG, "GMSLocationController GoogleApiClientListener onConnected googleApiClient not available, returning");
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.android.gms.common.api.internal.OnConnectionFailedListener
        public void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
            OneSignal.Log(OneSignal.LOG_LEVEL.DEBUG, "GMSLocationController GoogleApiClientListener onConnectionSuspended connectionResult: " + connectionResult);
            GMSLocationController.fireFailedComplete();
        }

        @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
        public void onConnectionSuspended(int i6) {
            OneSignal.Log(OneSignal.LOG_LEVEL.DEBUG, "GMSLocationController GoogleApiClientListener onConnectionSuspended i: " + i6);
            GMSLocationController.fireFailedComplete();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class LocationUpdateListener implements LocationListener {
        private GoogleApiClient googleApiClient;

        LocationUpdateListener(GoogleApiClient googleApiClient) {
            this.googleApiClient = googleApiClient;
            init();
        }

        private void init() {
            long j6;
            if (OneSignal.isInForeground()) {
                j6 = 270000;
            } else {
                j6 = 570000;
            }
            if (this.googleApiClient != null) {
                LocationRequest J0 = LocationRequest.t0().G0(j6).H0(j6).I0((long) (j6 * 1.5d)).J0(102);
                OneSignal.Log(OneSignal.LOG_LEVEL.DEBUG, "GMSLocationController GoogleApiClient requestLocationUpdates!");
                FusedLocationApiWrapper.requestLocationUpdates(this.googleApiClient, J0, this);
            }
        }

        @Override // com.google.android.gms.location.LocationListener
        public void onLocationChanged(Location location) {
            OneSignal.Log(OneSignal.LOG_LEVEL.DEBUG, "GMSLocationController onLocationChanged: " + location);
            LocationController.lastLocation = location;
        }
    }

    GMSLocationController() {
    }

    static /* synthetic */ int access$100() {
        return getApiFallbackWait();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void fireFailedComplete() {
        synchronized (LocationController.syncLock) {
            try {
                GoogleApiClientCompatProxy googleApiClientCompatProxy = googleApiClient;
                if (googleApiClientCompatProxy != null) {
                    googleApiClientCompatProxy.disconnect();
                }
                googleApiClient = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static int getApiFallbackWait() {
        return API_FALLBACK_TIME;
    }

    private static void initGoogleLocation() {
        Location location;
        if (LocationController.fallbackFailThread != null) {
            return;
        }
        synchronized (LocationController.syncLock) {
            try {
                startFallBackThread();
                if (googleApiClient != null && (location = LocationController.lastLocation) != null) {
                    LocationController.fireCompleteForLocation(location);
                }
                GoogleApiClientListener googleApiClientListener = new GoogleApiClientListener();
                GoogleApiClientCompatProxy googleApiClientCompatProxy = new GoogleApiClientCompatProxy(new GoogleApiClient.a(LocationController.classContext).a(m2.a.f13665a).b(googleApiClientListener).c(googleApiClientListener).e(LocationController.getLocationHandlerThread().mHandler).d());
                googleApiClient = googleApiClientCompatProxy;
                googleApiClientCompatProxy.connect();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void onFocusChange() {
        synchronized (LocationController.syncLock) {
            try {
                OneSignal.Log(OneSignal.LOG_LEVEL.DEBUG, "GMSLocationController onFocusChange!");
                GoogleApiClientCompatProxy googleApiClientCompatProxy = googleApiClient;
                if (googleApiClientCompatProxy != null && googleApiClientCompatProxy.realInstance().h()) {
                    GoogleApiClientCompatProxy googleApiClientCompatProxy2 = googleApiClient;
                    if (googleApiClientCompatProxy2 != null) {
                        GoogleApiClient realInstance = googleApiClientCompatProxy2.realInstance();
                        if (locationUpdateListener != null) {
                            m2.a.f13666b.b(realInstance, locationUpdateListener);
                        }
                        locationUpdateListener = new LocationUpdateListener(realInstance);
                    }
                }
            } finally {
            }
        }
    }

    private static void startFallBackThread() {
        Thread thread = new Thread(new Runnable() { // from class: com.onesignal.GMSLocationController.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Thread.sleep(GMSLocationController.access$100());
                    OneSignal.Log(OneSignal.LOG_LEVEL.WARN, "Location permission exists but GoogleApiClient timed out. Maybe related to mismatch google-play aar versions.");
                    LocationController.fireFailedComplete();
                    LocationController.scheduleUpdate(LocationController.classContext);
                } catch (InterruptedException unused) {
                }
            }
        }, "OS_GMS_LOCATION_FALLBACK");
        LocationController.fallbackFailThread = thread;
        thread.start();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void startGetLocation() {
        initGoogleLocation();
    }
}
