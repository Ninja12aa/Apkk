package com.agontuk.RNFusedLocation;

import android.app.Activity;
import android.content.Intent;
import android.location.Location;
import android.util.Log;
import com.facebook.react.bridge.ActivityEventListener;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public class RNFusedLocationModule extends ReactContextBaseJavaModule implements ActivityEventListener, LocationChangeListener {
    public static final String TAG = "RNFusedLocation";
    private LocationProvider continuousLocationProvider;
    private final HashMap<LocationProvider, PendingLocationRequest> pendingRequests;

    @ReactMethod
    public void addListener(String eventName) {
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return TAG;
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public void onNewIntent(Intent intent) {
    }

    @ReactMethod
    public void removeListeners(Integer count) {
    }

    public RNFusedLocationModule(ReactApplicationContext reactContext) {
        super(reactContext);
        reactContext.addActivityEventListener(this);
        this.pendingRequests = new HashMap<>();
        Log.i(TAG, "RNFusedLocation initialized");
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public void onActivityResult(Activity activity, int requestCode, int resultCode, Intent data) {
        LocationProvider locationProvider = this.continuousLocationProvider;
        if (locationProvider == null || !locationProvider.onActivityResult(requestCode, resultCode)) {
            Iterator<LocationProvider> it = this.pendingRequests.keySet().iterator();
            while (it.hasNext() && !it.next().onActivityResult(requestCode, resultCode)) {
            }
        }
    }

    @Override // com.agontuk.RNFusedLocation.LocationChangeListener
    public void onLocationChange(LocationProvider locationProvider, Location location) {
        WritableMap locationToMap = LocationUtils.locationToMap(location);
        if (locationProvider.equals(this.continuousLocationProvider)) {
            emitEvent("geolocationDidChange", locationToMap);
            return;
        }
        PendingLocationRequest pendingLocationRequest = this.pendingRequests.get(locationProvider);
        if (pendingLocationRequest != null) {
            pendingLocationRequest.successCallback.invoke(locationToMap);
            this.pendingRequests.remove(locationProvider);
        }
    }

    @Override // com.agontuk.RNFusedLocation.LocationChangeListener
    public void onLocationError(LocationProvider locationProvider, LocationError error, String message) {
        WritableMap buildError = LocationUtils.buildError(error, message);
        if (locationProvider.equals(this.continuousLocationProvider)) {
            emitEvent("geolocationError", buildError);
            return;
        }
        PendingLocationRequest pendingLocationRequest = this.pendingRequests.get(locationProvider);
        if (pendingLocationRequest != null) {
            pendingLocationRequest.errorCallback.invoke(buildError);
            this.pendingRequests.remove(locationProvider);
        }
    }

    @ReactMethod
    public void getCurrentPosition(ReadableMap options, final Callback success, final Callback error) {
        if (!LocationUtils.hasLocationPermission(getContext())) {
            error.invoke(LocationUtils.buildError(LocationError.PERMISSION_DENIED, null));
            return;
        }
        LocationOptions fromReadableMap = LocationOptions.fromReadableMap(options);
        LocationProvider createLocationProvider = createLocationProvider(fromReadableMap.isForceLocationManager());
        this.pendingRequests.put(createLocationProvider, new PendingLocationRequest(success, error));
        createLocationProvider.getCurrentLocation(fromReadableMap);
    }

    @ReactMethod
    public void startObserving(ReadableMap options) {
        if (!LocationUtils.hasLocationPermission(getContext())) {
            emitEvent("geolocationError", LocationUtils.buildError(LocationError.PERMISSION_DENIED, null));
            return;
        }
        LocationOptions fromReadableMap = LocationOptions.fromReadableMap(options);
        if (this.continuousLocationProvider == null) {
            this.continuousLocationProvider = createLocationProvider(fromReadableMap.isForceLocationManager());
        }
        this.continuousLocationProvider.requestLocationUpdates(fromReadableMap);
    }

    @ReactMethod
    public void stopObserving() {
        LocationProvider locationProvider = this.continuousLocationProvider;
        if (locationProvider != null) {
            locationProvider.removeLocationUpdates();
            this.continuousLocationProvider = null;
        }
    }

    private LocationProvider createLocationProvider(boolean forceLocationManager) {
        ReactApplicationContext context = getContext();
        boolean isGooglePlayServicesAvailable = LocationUtils.isGooglePlayServicesAvailable(context);
        if (forceLocationManager || !isGooglePlayServicesAvailable) {
            return new LocationManagerProvider(context, this);
        }
        return new FusedLocationProvider(context, this);
    }

    private void emitEvent(String eventName, WritableMap data) {
        ((DeviceEventManagerModule.RCTDeviceEventEmitter) getContext().getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit(eventName, data);
    }

    private ReactApplicationContext getContext() {
        return getReactApplicationContext();
    }

    /* loaded from: classes.dex */
    private static class PendingLocationRequest {
        final Callback errorCallback;
        final Callback successCallback;

        public PendingLocationRequest(Callback success, Callback error) {
            this.successCallback = success;
            this.errorCallback = error;
        }
    }
}
