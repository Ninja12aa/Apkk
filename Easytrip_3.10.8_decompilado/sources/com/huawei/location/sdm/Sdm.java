package com.huawei.location.sdm;

import android.location.GnssClock;
import android.location.GnssMeasurement;
import android.location.GnssMeasurementsEvent;
import android.location.GnssMeasurementsEvent$Callback;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.freshchat.consumer.sdk.beans.config.DefaultUserEventsConfig;
import com.huawei.hms.support.api.location.common.CollectionsUtil;
import com.huawei.location.lite.common.android.context.ContextUtil;
import com.huawei.location.lite.common.log.LogLocation;
import com.huawei.location.lite.common.util.CollectionsUtils;
import com.huawei.location.lite.common.util.ROMUtil;
import com.huawei.location.lite.common.util.SystemPropertiesUtil;
import com.huawei.riemann.common.api.location.SdmLocationClient;
import com.huawei.riemann.location.bean.DeviceInfo;
import com.huawei.riemann.location.bean.obs.GnssClock;
import com.huawei.riemann.location.bean.obs.GnssRawObservation;
import com.huawei.riemann.location.bean.obs.Pvt;
import com.huawei.riemann.location.bean.obs.SatelliteMeasurement;
import com.huawei.secure.android.common.intent.SafeBundle;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class Sdm {
    private HandlerThread E5;
    private com.huawei.location.sdm.utils.yn EF;
    private FB FB;
    private com.huawei.location.sdm.yn LW;
    private com.huawei.location.tiles.callback.yn OB;
    private DeviceInfo Ot;
    private com.huawei.location.ephemeris.yn SI;
    private LocationManager Vw;
    private com.huawei.location.support.yn Wf;
    private HandlerThread d2;
    private Location dC;
    private SdmLocationClient ut;
    private Vw zp;
    private long yn = -1;
    private Config oc = null;
    private int G3 = 1;
    private Boolean Yx = Boolean.FALSE;
    private long h1 = 0;
    private long dW = 0;
    private GnssMeasurementsEvent$Callback Eu = new yn();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public class FB extends Handler {
        public static final /* synthetic */ int yn = 0;

        FB(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            String str;
            String str2;
            int i = message.what;
            if (i == 1) {
                LogLocation.i("Sdm", "handleMessage: LOCATION_CHANGED");
                Object obj = message.obj;
                if (obj instanceof Location) {
                    Sdm.yn(Sdm.this, (Location) obj);
                    return;
                }
                str2 = "handleMessage not location obj";
            } else {
                if (i != 3) {
                    yn ynVar = null;
                    if (i == 2) {
                        LogLocation.i("Sdm", "stop begin");
                        Object obj2 = message.obj;
                        if (!(obj2 instanceof com.huawei.location.sdm.yn)) {
                            LogLocation.e("Sdm", "handleMessage not SdmListener obj");
                            return;
                        }
                        if (((com.huawei.location.sdm.yn) obj2).equals(Sdm.this.LW)) {
                            Sdm.this.LW = null;
                            Sdm.this.Wf.Vw();
                            if (Sdm.this.ut != null) {
                                Sdm.this.ut.stopLocation();
                            }
                            LogLocation.i("Sdm", "The algorithm is disabled");
                            if (Sdm.this.zp != null) {
                                Vw vw = Sdm.this.zp;
                                Sdm.this.Vw.removeUpdates(vw);
                            }
                            Sdm.Vw(Sdm.this);
                            Sdm.this.G3 = 1;
                            Sdm.this.Yx = Boolean.FALSE;
                            Sdm.this.h1 = 0L;
                            Sdm.this.dW = 0L;
                        }
                        LogLocation.i("Sdm", "stop end");
                        return;
                    }
                    if (i != 4) {
                        LogLocation.e("Sdm", "unknown msg:" + message.what);
                        return;
                    }
                    LogLocation.i("Sdm", "add listener");
                    Object obj3 = message.obj;
                    if (!(obj3 instanceof com.huawei.location.sdm.yn)) {
                        LogLocation.e("Sdm", "handleMessage not SdmListener obj");
                        return;
                    }
                    com.huawei.location.sdm.yn ynVar2 = (com.huawei.location.sdm.yn) obj3;
                    if (Sdm.this.LW == null) {
                        Sdm sdm = Sdm.this;
                        sdm.zp = new Vw(sdm, ynVar);
                        Vw vw2 = Sdm.this.zp;
                        Looper looper = getLooper();
                        vw2.getClass();
                        try {
                            Sdm.this.Vw.requestLocationUpdates("gps", 1000L, 0.0f, vw2, looper);
                            LogLocation.i("Sdm", "location listener register success");
                        } catch (IllegalArgumentException unused) {
                            str = "LocationManager requestLocationUpdates throw IllegalArgumentException";
                            LogLocation.e("Sdm", str);
                            Sdm.FB(Sdm.this);
                            Sdm.this.LW = ynVar2;
                            LogLocation.i("Sdm", "add listener success");
                            return;
                        } catch (SecurityException unused2) {
                            str = "LocationManager requestLocationUpdates throw SecurityException";
                            LogLocation.e("Sdm", str);
                            Sdm.FB(Sdm.this);
                            Sdm.this.LW = ynVar2;
                            LogLocation.i("Sdm", "add listener success");
                            return;
                        } catch (Exception unused3) {
                            str = "LocationManager requestLocationUpdates throw other exception";
                            LogLocation.e("Sdm", str);
                            Sdm.FB(Sdm.this);
                            Sdm.this.LW = ynVar2;
                            LogLocation.i("Sdm", "add listener success");
                            return;
                        }
                        Sdm.FB(Sdm.this);
                        Sdm.this.LW = ynVar2;
                        LogLocation.i("Sdm", "add listener success");
                        return;
                    }
                    return;
                }
                LogLocation.i("Sdm", "handleMessage: LOCATION_PROCESS");
                Object obj4 = message.obj;
                if (Sdm$$ExternalSyntheticApiModelOutline0.m$2(obj4)) {
                    Sdm.yn(Sdm.this, Sdm$$ExternalSyntheticApiModelOutline0.m4454m(obj4));
                    return;
                }
                str2 = "handleMessage not GnssMeasurementsEvent obj";
            }
            LogLocation.e("Sdm", str2);
        }
    }

    /* loaded from: classes5.dex */
    private class Vw implements LocationListener {
        private Vw() {
        }

        /* synthetic */ Vw(Sdm sdm, yn ynVar) {
            this();
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
            if (location == null) {
                LogLocation.e("Sdm", "location null");
                return;
            }
            if (Sdm.this.FB == null || Sdm.this.d2 == null || !Sdm.this.d2.isAlive()) {
                Sdm.this.d2 = new HandlerThread("Sdm");
                Sdm.this.d2.start();
                Sdm sdm = Sdm.this;
                Sdm sdm2 = Sdm.this;
                sdm.FB = new FB(sdm2.d2.getLooper());
            }
            Sdm.this.FB.obtainMessage(1, location).sendToTarget();
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(String str) {
            LogLocation.d("Sdm", "onProviderDisabled");
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(String str) {
            LogLocation.d("Sdm", "onProviderEnabled");
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String str, int i, Bundle bundle) {
            LogLocation.d("Sdm", "onStatusChanged");
        }
    }

    /* loaded from: classes5.dex */
    class yn extends GnssMeasurementsEvent$Callback {
        yn() {
        }

        public void onGnssMeasurementsReceived(GnssMeasurementsEvent gnssMeasurementsEvent) {
            if (System.currentTimeMillis() - Sdm.this.yn < 900) {
                LogLocation.i("Sdm", "do nothing because MeasurementsEvent is too fast");
                return;
            }
            Sdm.this.yn = System.currentTimeMillis();
            if (Sdm.this.FB == null || Sdm.this.d2 == null || !Sdm.this.d2.isAlive()) {
                Sdm.this.d2 = new HandlerThread("Sdm");
                Sdm.this.d2.start();
                Sdm sdm = Sdm.this;
                Sdm sdm2 = Sdm.this;
                sdm.FB = new FB(sdm2.d2.getLooper());
            }
            Sdm.this.FB.obtainMessage(3, gnssMeasurementsEvent).sendToTarget();
        }

        public void onStatusChanged(int i) {
            LogLocation.i("Sdm", "GnssMeasurementsEvent onStatusChanged :" + i);
            super.onStatusChanged(i);
        }
    }

    public Sdm() {
        yn();
    }

    static void FB(Sdm sdm) {
        boolean registerGnssMeasurementsCallback;
        sdm.getClass();
        try {
            registerGnssMeasurementsCallback = sdm.Vw.registerGnssMeasurementsCallback(sdm.Eu);
            LogLocation.i("Sdm", "RegisterMeasurements:" + registerGnssMeasurementsCallback);
        } catch (Exception unused) {
            LogLocation.e("Sdm", "registerGnssMeasurements error.");
        }
    }

    static void Vw(Sdm sdm) {
        LocationManager locationManager = sdm.Vw;
        if (locationManager != null) {
            locationManager.unregisterGnssMeasurementsCallback(sdm.Eu);
        }
    }

    private void yn() {
        Config config = new Config();
        this.oc = config;
        if (config.E5()) {
            return;
        }
        this.oc = null;
    }

    static void yn(Sdm sdm, Location location) {
        sdm.getClass();
        if (location == null) {
            LogLocation.i("Sdm", "location is null");
            return;
        }
        if (sdm.dC == null || SystemClock.elapsedRealtime() - sdm.dW > 2000 || !sdm.Yx.booleanValue()) {
            com.huawei.location.sdm.yn ynVar = sdm.LW;
            if (ynVar != null) {
                ynVar.onLocationChanged(location);
            }
        } else {
            com.huawei.location.sdm.yn ynVar2 = sdm.LW;
            if (ynVar2 != null) {
                ynVar2.onLocationChanged(sdm.dC);
            }
        }
        sdm.dC = location;
        sdm.dW = SystemClock.elapsedRealtime();
        sdm.Yx = Boolean.FALSE;
    }

    public void remove(com.huawei.location.sdm.yn ynVar) {
        HandlerThread handlerThread;
        if (ynVar == null) {
            LogLocation.w("Sdm", "no has listener");
            return;
        }
        if (this.FB != null && (handlerThread = this.d2) != null && handlerThread.isAlive()) {
            FB fb = this.FB;
            int i = FB.yn;
            fb.obtainMessage(2, ynVar).sendToTarget();
        }
        this.E5.quitSafely();
        this.E5 = null;
    }

    public void request(com.huawei.location.sdm.yn ynVar) {
        HandlerThread handlerThread;
        if (ynVar == null) {
            LogLocation.w("Sdm", "no has listener");
            return;
        }
        if (this.LW == null) {
            if (this.OB == null) {
                this.OB = new com.huawei.location.tiles.callback.yn(this.oc.FB(), this.oc.LW());
            }
            Object systemService = ContextUtil.getContext().getSystemService("location");
            if (systemService instanceof LocationManager) {
                this.Vw = (LocationManager) systemService;
            }
            if (this.SI == null) {
                this.SI = new com.huawei.location.ephemeris.yn();
            }
            if (this.Wf == null) {
                this.Wf = new com.huawei.location.support.yn();
            }
            if (this.EF == null) {
                this.EF = new com.huawei.location.sdm.utils.yn();
            }
            if (this.Ot == null) {
                DeviceInfo.Builder aDeviceInfo = DeviceInfo.Builder.aDeviceInfo();
                aDeviceInfo.withChipName(com.huawei.location.sdm.constant.yn.Vw(SystemPropertiesUtil.getPlatform()));
                aDeviceInfo.withManufacturer(Build.MANUFACTURER);
                aDeviceInfo.withSdkLevel(Build.VERSION.SDK_INT);
                this.Ot = aDeviceInfo.build();
            }
            this.EF.yn();
            HandlerThread handlerThread2 = this.E5;
            if (handlerThread2 == null || !handlerThread2.isAlive()) {
                HandlerThread handlerThread3 = new HandlerThread("Location-SDM-SUPPORT");
                this.E5 = handlerThread3;
                handlerThread3.start();
            }
            this.Wf.yn(this.E5.getLooper(), this.SI, this.oc);
            if (this.FB == null || (handlerThread = this.d2) == null || !handlerThread.isAlive()) {
                HandlerThread handlerThread4 = new HandlerThread("Sdm");
                this.d2 = handlerThread4;
                handlerThread4.start();
                this.FB = new FB(this.d2.getLooper());
            }
            this.FB.obtainMessage(4, ynVar).sendToTarget();
        }
    }

    public boolean support(long j, float f) {
        if (this.oc == null) {
            LogLocation.w("Sdm", "no config");
            return false;
        }
        if (j > 10000 || f > 10.0f) {
            LogLocation.i("Sdm", "not support sdm, minTime:" + j + ",minDistance:" + f);
            return false;
        }
        String yn2 = com.huawei.location.sdm.constant.yn.yn(SystemPropertiesUtil.getPlatform());
        boolean z = ROMUtil.getHuaweiPlatformROMType() != 3 ? !"".equals(yn2) && this.oc.yn(yn2, com.huawei.location.sdm.constant.Vw.yn(Build.VERSION.SDK_INT)) : false;
        LogLocation.i("Sdm", "SDM support:" + z + ",The phone ChipType:" + yn2 + ",The phone OsVersion:" + com.huawei.location.sdm.constant.Vw.yn(Build.VERSION.SDK_INT));
        return z;
    }

    static void yn(Sdm sdm, GnssMeasurementsEvent gnssMeasurementsEvent) {
        Location location = sdm.dC;
        if (location == null) {
            LogLocation.e("Sdm", "location is null");
            return;
        }
        if (SystemClock.elapsedRealtime() - sdm.dW > DefaultUserEventsConfig.MAX_DELAY_IN_MILLIS_UNTIL_UPLOAD) {
            LogLocation.e("Sdm", "location is invalidation");
            sdm.dC = null;
            sdm.dW = 0L;
            return;
        }
        if (!sdm.Wf.yn(location.getLongitude(), location.getLatitude(), location.getSpeed())) {
            int i = sdm.G3 + 1;
            sdm.G3 = i;
            if (i != 1) {
                sdm.G3 = 2;
                return;
            }
            SdmLocationClient sdmLocationClient = sdm.ut;
            if (sdmLocationClient != null) {
                sdmLocationClient.stopLocation();
                sdm.h1 = 0L;
                return;
            }
            return;
        }
        if (sdm.ut == null && sdm.EF.Vw()) {
            sdm.ut = new SdmLocationClient(ContextUtil.getContext(), com.huawei.location.sdm.constant.FB.Vw);
        }
        SdmLocationClient sdmLocationClient2 = sdm.ut;
        if (sdmLocationClient2 == null) {
            LogLocation.i("Sdm", "SdmLocationClient init failed");
            return;
        }
        if (sdm.G3 == 0) {
            long j = sdm.h1;
            if (j == 0 || j != sdm.SI.FB()) {
                sdm.h1 = sdm.SI.FB();
                sdm.ut.updateEphemeris(sdm.SI.Vw());
            }
        } else {
            if (sdmLocationClient2.startLocation(sdm.Ot, sdm.OB) != 0) {
                return;
            }
            LogLocation.i("Sdm", "The algorithm is enabled");
            long j2 = sdm.h1;
            if (j2 == 0 || j2 != sdm.SI.FB()) {
                sdm.h1 = sdm.SI.FB();
                sdm.ut.updateEphemeris(sdm.SI.Vw());
            }
            sdm.G3 = 0;
        }
        sdm.dC = sdm.yn(gnssMeasurementsEvent, location);
        sdm.dW = SystemClock.elapsedRealtime();
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Location yn(GnssMeasurementsEvent gnssMeasurementsEvent, Location location) {
        Collection measurements;
        GnssRawObservation[] gnssRawObservationArr;
        Pvt process;
        GnssClock clock;
        GnssClock clock2;
        boolean hasBiasNanos;
        double d;
        GnssClock clock3;
        boolean hasBiasUncertaintyNanos;
        double d2;
        GnssClock clock4;
        boolean hasDriftNanosPerSecond;
        double d3;
        GnssClock clock5;
        boolean hasDriftUncertaintyNanosPerSecond;
        double d4;
        GnssClock clock6;
        long fullBiasNanos;
        GnssClock clock7;
        int hardwareClockDiscontinuityCount;
        GnssClock clock8;
        boolean hasLeapSecond;
        int i;
        GnssClock clock9;
        long timeNanos;
        GnssClock clock10;
        boolean hasTimeUncertaintyNanos;
        double d5;
        long j;
        Collection measurements2;
        Collection measurements3;
        double accumulatedDeltaRangeMeters;
        int accumulatedDeltaRangeState;
        double accumulatedDeltaRangeUncertaintyMeters;
        boolean hasCarrierCycles;
        boolean hasCarrierFrequencyHz;
        boolean hasCarrierPhase;
        boolean hasCarrierPhaseUncertainty;
        double cn0DbHz;
        int constellationType;
        boolean hasSnrInDb;
        int multipathIndicator;
        double timeOffsetNanos;
        double pseudorangeRateMetersPerSecond;
        double pseudorangeRateUncertaintyMetersPerSecond;
        long receivedSvTimeNanos;
        long receivedSvTimeUncertaintyNanos;
        int state;
        int svid;
        boolean hasFullInterSignalBiasNanos;
        boolean hasFullInterSignalBiasUncertaintyNanos;
        boolean hasSatelliteInterSignalBiasNanos;
        boolean hasSatelliteInterSignalBiasUncertaintyNanos;
        boolean hasAutomaticGainControlLevelDb;
        double d6;
        double automaticGainControlLevelDb;
        GnssClock clock11;
        GnssClock clock12;
        GnssClock clock13;
        GnssClock clock14;
        GnssClock clock15;
        GnssClock clock16;
        GnssClock clock17;
        Pvt.Builder.aPvt();
        Pvt build = Pvt.Builder.aPvt().withAccuracy(location.getAccuracy()).withAltitude(location.getAltitude()).withLatitude(location.getLatitude()).withBearing(location.getBearing()).withLongitude(location.getLongitude()).withSpeed(location.getSpeed()).withTime(location.getTime()).build();
        measurements = gnssMeasurementsEvent.getMeasurements();
        int i2 = 0;
        if (!CollectionsUtils.isEmpty((Collection<?>) measurements)) {
            clock = gnssMeasurementsEvent.getClock();
            if (clock != null) {
                GnssClock.Builder aGnssClock = GnssClock.Builder.aGnssClock();
                clock2 = gnssMeasurementsEvent.getClock();
                hasBiasNanos = clock2.hasBiasNanos();
                if (hasBiasNanos) {
                    clock17 = gnssMeasurementsEvent.getClock();
                    d = clock17.getBiasNanos();
                } else {
                    d = 0.0d;
                }
                GnssClock.Builder withBiasNanos = aGnssClock.withBiasNanos(d);
                clock3 = gnssMeasurementsEvent.getClock();
                hasBiasUncertaintyNanos = clock3.hasBiasUncertaintyNanos();
                if (hasBiasUncertaintyNanos) {
                    clock16 = gnssMeasurementsEvent.getClock();
                    d2 = clock16.getBiasUncertaintyNanos();
                } else {
                    d2 = 0.0d;
                }
                GnssClock.Builder withBiasUncertaintyNanos = withBiasNanos.withBiasUncertaintyNanos(d2);
                clock4 = gnssMeasurementsEvent.getClock();
                hasDriftNanosPerSecond = clock4.hasDriftNanosPerSecond();
                if (hasDriftNanosPerSecond) {
                    clock15 = gnssMeasurementsEvent.getClock();
                    d3 = clock15.getDriftNanosPerSecond();
                } else {
                    d3 = 0.0d;
                }
                GnssClock.Builder withDriftNanosPerSecond = withBiasUncertaintyNanos.withDriftNanosPerSecond(d3);
                clock5 = gnssMeasurementsEvent.getClock();
                hasDriftUncertaintyNanosPerSecond = clock5.hasDriftUncertaintyNanosPerSecond();
                if (hasDriftUncertaintyNanosPerSecond) {
                    clock14 = gnssMeasurementsEvent.getClock();
                    d4 = clock14.getDriftUncertaintyNanosPerSecond();
                } else {
                    d4 = 0.0d;
                }
                GnssClock.Builder withDriftUncertaintyNanosPerSecond = withDriftNanosPerSecond.withDriftUncertaintyNanosPerSecond(d4);
                clock6 = gnssMeasurementsEvent.getClock();
                fullBiasNanos = clock6.getFullBiasNanos();
                GnssClock.Builder withFullBiasNanos = withDriftUncertaintyNanosPerSecond.withFullBiasNanos(fullBiasNanos);
                clock7 = gnssMeasurementsEvent.getClock();
                hardwareClockDiscontinuityCount = clock7.getHardwareClockDiscontinuityCount();
                GnssClock.Builder withHardwareClockDiscontinuityCount = withFullBiasNanos.withHardwareClockDiscontinuityCount(hardwareClockDiscontinuityCount);
                clock8 = gnssMeasurementsEvent.getClock();
                hasLeapSecond = clock8.hasLeapSecond();
                if (hasLeapSecond) {
                    clock13 = gnssMeasurementsEvent.getClock();
                    i = clock13.getLeapSecond();
                } else {
                    i = 0;
                }
                GnssClock.Builder withLeapSecond = withHardwareClockDiscontinuityCount.withLeapSecond(i);
                clock9 = gnssMeasurementsEvent.getClock();
                timeNanos = clock9.getTimeNanos();
                GnssClock.Builder withTimeNanos = withLeapSecond.withTimeNanos(timeNanos);
                clock10 = gnssMeasurementsEvent.getClock();
                hasTimeUncertaintyNanos = clock10.hasTimeUncertaintyNanos();
                if (hasTimeUncertaintyNanos) {
                    clock12 = gnssMeasurementsEvent.getClock();
                    d5 = clock12.getTimeUncertaintyNanos();
                } else {
                    d5 = 0.0d;
                }
                GnssClock.Builder withTimeUncertaintyNanos = withTimeNanos.withTimeUncertaintyNanos(d5);
                if (Build.VERSION.SDK_INT >= 29) {
                    clock11 = gnssMeasurementsEvent.getClock();
                    j = clock11.getElapsedRealtimeNanos();
                } else {
                    j = 0;
                }
                com.huawei.riemann.location.bean.obs.GnssClock build2 = withTimeUncertaintyNanos.withElapsedRealtimeMillis(j).build();
                measurements2 = gnssMeasurementsEvent.getMeasurements();
                GnssRawObservation[] gnssRawObservationArr2 = new GnssRawObservation[measurements2.size()];
                measurements3 = gnssMeasurementsEvent.getMeasurements();
                Iterator it = measurements3.iterator();
                while (it.hasNext()) {
                    GnssMeasurement m = Sdm$$ExternalSyntheticApiModelOutline0.m(it.next());
                    SatelliteMeasurement.Builder aSatelliteMeasurement = SatelliteMeasurement.Builder.aSatelliteMeasurement();
                    accumulatedDeltaRangeMeters = m.getAccumulatedDeltaRangeMeters();
                    SatelliteMeasurement.Builder withAccumulatedDeltaRangeMeters = aSatelliteMeasurement.withAccumulatedDeltaRangeMeters(accumulatedDeltaRangeMeters);
                    accumulatedDeltaRangeState = m.getAccumulatedDeltaRangeState();
                    SatelliteMeasurement.Builder withAccumulatedDeltaRangeState = withAccumulatedDeltaRangeMeters.withAccumulatedDeltaRangeState(accumulatedDeltaRangeState);
                    accumulatedDeltaRangeUncertaintyMeters = m.getAccumulatedDeltaRangeUncertaintyMeters();
                    SatelliteMeasurement.Builder withAccumulatedDeltaRangeUncertaintyMeters = withAccumulatedDeltaRangeState.withAccumulatedDeltaRangeUncertaintyMeters(accumulatedDeltaRangeUncertaintyMeters);
                    hasCarrierCycles = m.hasCarrierCycles();
                    SatelliteMeasurement.Builder withCarrierCycles = withAccumulatedDeltaRangeUncertaintyMeters.withCarrierCycles(hasCarrierCycles ? m.getCarrierCycles() : 0L);
                    hasCarrierFrequencyHz = m.hasCarrierFrequencyHz();
                    SatelliteMeasurement.Builder withCarrierFrequencyHz = withCarrierCycles.withCarrierFrequencyHz(hasCarrierFrequencyHz ? m.getCarrierFrequencyHz() : 0.0f);
                    hasCarrierPhase = m.hasCarrierPhase();
                    SatelliteMeasurement.Builder withCarrierPhase = withCarrierFrequencyHz.withCarrierPhase(hasCarrierPhase ? m.getCarrierPhase() : 0.0d);
                    hasCarrierPhaseUncertainty = m.hasCarrierPhaseUncertainty();
                    SatelliteMeasurement.Builder withCarrierPhaseUncertainty = withCarrierPhase.withCarrierPhaseUncertainty(hasCarrierPhaseUncertainty ? m.getCarrierPhaseUncertainty() : 0.0d);
                    cn0DbHz = m.getCn0DbHz();
                    SatelliteMeasurement.Builder withCn0DbHz = withCarrierPhaseUncertainty.withCn0DbHz(cn0DbHz);
                    constellationType = m.getConstellationType();
                    SatelliteMeasurement.Builder withConstellationType = withCn0DbHz.withConstellationType(constellationType);
                    hasSnrInDb = m.hasSnrInDb();
                    SatelliteMeasurement.Builder withSnrInDb = withConstellationType.withSnrInDb(hasSnrInDb ? m.getSnrInDb() : 0.0d);
                    multipathIndicator = m.getMultipathIndicator();
                    SatelliteMeasurement.Builder withMultipathIndicator = withSnrInDb.withMultipathIndicator(multipathIndicator);
                    timeOffsetNanos = m.getTimeOffsetNanos();
                    SatelliteMeasurement.Builder withTimeOffsetNanos = withMultipathIndicator.withTimeOffsetNanos(timeOffsetNanos);
                    pseudorangeRateMetersPerSecond = m.getPseudorangeRateMetersPerSecond();
                    SatelliteMeasurement.Builder withPseudorangeRateMetersPerSecond = withTimeOffsetNanos.withPseudorangeRateMetersPerSecond(pseudorangeRateMetersPerSecond);
                    pseudorangeRateUncertaintyMetersPerSecond = m.getPseudorangeRateUncertaintyMetersPerSecond();
                    SatelliteMeasurement.Builder withPseudorangeRateUncertaintyMetersPerSecond = withPseudorangeRateMetersPerSecond.withPseudorangeRateUncertaintyMetersPerSecond(pseudorangeRateUncertaintyMetersPerSecond);
                    receivedSvTimeNanos = m.getReceivedSvTimeNanos();
                    SatelliteMeasurement.Builder withReceivedSvTimeNanos = withPseudorangeRateUncertaintyMetersPerSecond.withReceivedSvTimeNanos(receivedSvTimeNanos);
                    receivedSvTimeUncertaintyNanos = m.getReceivedSvTimeUncertaintyNanos();
                    SatelliteMeasurement.Builder withReceivedSvTimeUncertaintyNanos = withReceivedSvTimeNanos.withReceivedSvTimeUncertaintyNanos(receivedSvTimeUncertaintyNanos);
                    state = m.getState();
                    SatelliteMeasurement.Builder withState = withReceivedSvTimeUncertaintyNanos.withState(state);
                    svid = m.getSvid();
                    SatelliteMeasurement.Builder withSvid = withState.withSvid(svid);
                    int i3 = Build.VERSION.SDK_INT;
                    if (i3 >= 26) {
                        hasAutomaticGainControlLevelDb = m.hasAutomaticGainControlLevelDb();
                        if (hasAutomaticGainControlLevelDb) {
                            automaticGainControlLevelDb = m.getAutomaticGainControlLevelDb();
                            d6 = automaticGainControlLevelDb;
                        } else {
                            d6 = 0.0d;
                        }
                        withSvid.withAutomaticGainControlLevelInDb(d6);
                    } else {
                        withSvid.withAutomaticGainControlLevelInDb(0.0d);
                    }
                    if (i3 >= 30) {
                        hasFullInterSignalBiasNanos = m.hasFullInterSignalBiasNanos();
                        withSvid.withFullInterSignalBiasNanos(hasFullInterSignalBiasNanos ? m.getFullInterSignalBiasNanos() : 0.0d);
                        hasFullInterSignalBiasUncertaintyNanos = m.hasFullInterSignalBiasUncertaintyNanos();
                        withSvid.withFullInterSignalBiasUncertaintyNanos(hasFullInterSignalBiasUncertaintyNanos ? m.getFullInterSignalBiasUncertaintyNanos() : 0.0d);
                        hasSatelliteInterSignalBiasNanos = m.hasSatelliteInterSignalBiasNanos();
                        withSvid.withSatelliteInterSignalBiasNanos(hasSatelliteInterSignalBiasNanos ? m.getSatelliteInterSignalBiasNanos() : 0.0d);
                        hasSatelliteInterSignalBiasUncertaintyNanos = m.hasSatelliteInterSignalBiasUncertaintyNanos();
                        withSvid.withSatelliteInterSignalBiasUncertaintyNanos(hasSatelliteInterSignalBiasUncertaintyNanos ? m.getSatelliteInterSignalBiasUncertaintyNanos() : 0.0d);
                    } else {
                        withSvid.withFullInterSignalBiasNanos(0.0d);
                        withSvid.withFullInterSignalBiasUncertaintyNanos(0.0d);
                        withSvid.withSatelliteInterSignalBiasNanos(0.0d);
                        withSvid.withSatelliteInterSignalBiasUncertaintyNanos(0.0d);
                    }
                    gnssRawObservationArr2[i2] = GnssRawObservation.Builder.aGnssRawObservation().withSatelliteMeasurement(withSvid.build()).withGnssClock(build2).build();
                    i2++;
                }
                gnssRawObservationArr = gnssRawObservationArr2;
                if (!CollectionsUtil.isEmpty(gnssRawObservationArr) && gnssRawObservationArr.length >= 10) {
                    process = this.ut.process(build, gnssRawObservationArr);
                    if (process.getErrCode() == 0) {
                        this.Yx = Boolean.FALSE;
                        LogLocation.i("Sdm", "pvt handle error,errorCode is :" + process.getErrCode());
                        return location;
                    }
                    this.Yx = Boolean.TRUE;
                    location.setLongitude(process.getLongitude());
                    location.setLatitude(process.getLatitude());
                    location.setAccuracy(process.getAccuracy());
                    location.setBearing(process.getBearing());
                    location.setAltitude(process.getAltitude());
                    location.setSpeed(process.getSpeed());
                    Bundle extras = location.getExtras();
                    SafeBundle safeBundle = new SafeBundle(extras);
                    if (safeBundle.containsKey("LocationSource")) {
                        safeBundle.putInt("LocationSource", extras.getInt("LocationSource") | 1);
                    } else {
                        safeBundle.putInt("LocationSource", 1);
                    }
                    location.setExtras(safeBundle.getBundle());
                    LogLocation.i("Sdm", "processLocation success here, the location has been deflected");
                }
                return location;
            }
        }
        gnssRawObservationArr = new GnssRawObservation[0];
        if (!CollectionsUtil.isEmpty(gnssRawObservationArr)) {
            process = this.ut.process(build, gnssRawObservationArr);
            if (process.getErrCode() == 0) {
            }
        }
        return location;
    }
}
