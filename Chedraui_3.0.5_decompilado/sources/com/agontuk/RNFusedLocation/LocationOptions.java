package com.agontuk.RNFusedLocation;

import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.lwansbrough.RCTCamera.RCTCameraModule;

/* loaded from: classes.dex */
public class LocationOptions {
    private static final float DEFAULT_DISTANCE_FILTER = 100.0f;
    private static final long DEFAULT_FASTEST_INTERVAL = 5000;
    private static final long DEFAULT_INTERVAL = 10000;
    private final LocationAccuracy accuracy;
    private final float distanceFilter;
    private final long fastestInterval;
    private final boolean forceLocationManager;
    private final boolean forceRequestLocation;
    private final long interval;
    private final double maximumAge;
    private final boolean showLocationDialog;
    private final long timeout;

    private LocationOptions(LocationAccuracy accuracy, long interval, long fastestInterval, float distanceFilter, long timeout, double maximumAge, boolean showLocationDialog, boolean forceRequestLocation, boolean forceLocationManager) {
        this.accuracy = accuracy;
        this.interval = interval;
        this.fastestInterval = fastestInterval;
        this.distanceFilter = distanceFilter;
        this.timeout = timeout;
        this.maximumAge = maximumAge;
        this.showLocationDialog = showLocationDialog;
        this.forceRequestLocation = forceRequestLocation;
        this.forceLocationManager = forceLocationManager;
    }

    public static LocationOptions fromReadableMap(ReadableMap map) {
        LocationAccuracy accuracy = getAccuracy(map);
        long j = map.hasKey("interval") ? (long) map.getDouble("interval") : DEFAULT_INTERVAL;
        long j2 = map.hasKey("fastestInterval") ? (long) map.getDouble("fastestInterval") : DEFAULT_FASTEST_INTERVAL;
        float f = map.hasKey("distanceFilter") ? (float) map.getDouble("distanceFilter") : DEFAULT_DISTANCE_FILTER;
        long j3 = map.hasKey("timeout") ? (long) map.getDouble("timeout") : Long.MAX_VALUE;
        double d = map.hasKey("maximumAge") ? map.getDouble("maximumAge") : Double.POSITIVE_INFINITY;
        boolean z = false;
        boolean z2 = !map.hasKey("showLocationDialog") || map.getBoolean("showLocationDialog");
        boolean z3 = map.hasKey("forceRequestLocation") && map.getBoolean("forceRequestLocation");
        if (map.hasKey("forceLocationManager") && map.getBoolean("forceLocationManager")) {
            z = true;
        }
        return new LocationOptions(accuracy, j, j2, f, j3, d, z2, z3, z);
    }

    public LocationAccuracy getAccuracy() {
        return this.accuracy;
    }

    public long getInterval() {
        return this.interval;
    }

    public long getFastestInterval() {
        return this.fastestInterval;
    }

    public float getDistanceFilter() {
        return this.distanceFilter;
    }

    public long getTimeout() {
        return this.timeout;
    }

    public double getMaximumAge() {
        return this.maximumAge;
    }

    public boolean isShowLocationDialog() {
        return this.showLocationDialog;
    }

    public boolean isForceRequestLocation() {
        return this.forceRequestLocation;
    }

    public boolean isForceLocationManager() {
        return this.forceLocationManager;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x006b, code lost:
    
        if (r6.equals("passive") == false) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static LocationAccuracy getAccuracy(ReadableMap options) {
        String str;
        ReadableMap map;
        char c = 1;
        boolean z = options.hasKey("enableHighAccuracy") && options.getBoolean("enableHighAccuracy");
        if (!options.hasKey("accuracy") || options.getType("accuracy") != ReadableType.Map || (map = options.getMap("accuracy")) == null || !map.hasKey("android") || map.getType("android") != ReadableType.String || (str = map.getString("android")) == null) {
            str = "";
        }
        str.hashCode();
        switch (str.hashCode()) {
            case -1924829944:
                if (str.equals("balanced")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -792039641:
                break;
            case 107348:
                if (str.equals(RCTCameraModule.RCT_CAMERA_CAPTURE_QUALITY_LOW)) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 3202466:
                if (str.equals(RCTCameraModule.RCT_CAMERA_CAPTURE_QUALITY_HIGH)) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                return LocationAccuracy.balanced;
            case 1:
                return LocationAccuracy.passive;
            case 2:
                return LocationAccuracy.low;
            case 3:
                return LocationAccuracy.high;
            default:
                return z ? LocationAccuracy.high : LocationAccuracy.balanced;
        }
    }
}
