package com.huawei.location.vdr.data;

import android.location.GnssClock;
import android.location.GnssMeasurement;
import android.location.GnssMeasurementsEvent;
import android.location.GnssMeasurementsEvent$Callback;
import android.location.LocationManager;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import com.facebook.AuthenticationTokenClaims;
import com.huawei.location.lite.common.android.context.ContextUtil;
import com.huawei.location.lite.common.log.LogLocation;
import com.huawei.location.lite.common.util.CollectionsUtils;
import com.huawei.location.lite.common.util.PermissionUtil;
import com.huawei.location.sdm.Sdm$$ExternalSyntheticApiModelOutline0;
import com.huawei.riemann.gnsslocation.core.bean.obs.GnssClock;
import com.huawei.riemann.gnsslocation.core.bean.obs.GnssRawObservation;
import com.huawei.riemann.gnsslocation.core.bean.obs.SatelliteMeasurement;
import com.onesignal.location.internal.common.LocationConstants;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;

/* loaded from: classes5.dex */
public class yn {
    private final GnssMeasurementsEvent$Callback E5 = new C0121yn();
    LocationManager FB;
    private com.huawei.location.vdr.listener.yn LW;
    Handler Vw;
    private long dC;
    HandlerThread yn;

    /* renamed from: com.huawei.location.vdr.data.yn$yn, reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    class C0121yn extends GnssMeasurementsEvent$Callback {
        C0121yn() {
        }

        public void onGnssMeasurementsReceived(GnssMeasurementsEvent gnssMeasurementsEvent) {
            yn.yn(yn.this, gnssMeasurementsEvent);
        }

        public void onStatusChanged(int i) {
            LogLocation.i("GnssMeasurementsProvider", "GnssMeasurementsEvent onStatusChanged :" + i);
            super.onStatusChanged(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0296  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static void yn(yn ynVar, GnssMeasurementsEvent gnssMeasurementsEvent) {
        Collection measurements;
        GnssRawObservation[] gnssRawObservationArr;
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
        double d6;
        boolean hasFullInterSignalBiasNanos;
        boolean hasFullInterSignalBiasUncertaintyNanos;
        boolean hasSatelliteInterSignalBiasNanos;
        boolean hasSatelliteInterSignalBiasUncertaintyNanos;
        boolean hasAutomaticGainControlLevelDb;
        GnssClock clock11;
        GnssClock clock12;
        GnssClock clock13;
        GnssClock clock14;
        GnssClock clock15;
        GnssClock clock16;
        GnssClock clock17;
        ynVar.getClass();
        long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        if (elapsedRealtimeNanos - ynVar.dC < AuthenticationTokenClaims.MAX_TIME_SINCE_TOKEN_ISSUED) {
            LogLocation.d("GnssMeasurementsProvider", "The interval does not meet requirements,dropping this gnssRaw");
            return;
        }
        ynVar.dC = elapsedRealtimeNanos;
        long millis = TimeUnit.NANOSECONDS.toMillis(elapsedRealtimeNanos);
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
                com.huawei.riemann.gnsslocation.core.bean.obs.GnssClock build = withTimeUncertaintyNanos.withElapsedRealtimeMillis(j).build();
                measurements2 = gnssMeasurementsEvent.getMeasurements();
                GnssRawObservation[] gnssRawObservationArr2 = new GnssRawObservation[measurements2.size()];
                measurements3 = gnssMeasurementsEvent.getMeasurements();
                Iterator it = measurements3.iterator();
                while (it.hasNext()) {
                    GnssMeasurement m = Sdm$$ExternalSyntheticApiModelOutline0.m(it.next());
                    SatelliteMeasurement.Builder withBootTime = SatelliteMeasurement.Builder.aSatelliteMeasurement().withBootTime(millis);
                    accumulatedDeltaRangeMeters = m.getAccumulatedDeltaRangeMeters();
                    SatelliteMeasurement.Builder withAccumulatedDeltaRangeMeters = withBootTime.withAccumulatedDeltaRangeMeters(accumulatedDeltaRangeMeters);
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
                            d6 = m.getAutomaticGainControlLevelDb();
                            withSvid.withAutomaticGainControlLevelInDb(d6);
                            if (i3 < 30) {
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
                            gnssRawObservationArr2[i2] = GnssRawObservation.Builder.aGnssRawObservation().withSatelliteMeasurement(withSvid.build()).withGnssClock(build).build();
                            i2++;
                        }
                    }
                    d6 = 0.0d;
                    withSvid.withAutomaticGainControlLevelInDb(d6);
                    if (i3 < 30) {
                    }
                    gnssRawObservationArr2[i2] = GnssRawObservation.Builder.aGnssRawObservation().withSatelliteMeasurement(withSvid.build()).withGnssClock(build).build();
                    i2++;
                }
                gnssRawObservationArr = gnssRawObservationArr2;
                if (gnssRawObservationArr.length >= 10) {
                    LogLocation.i("GnssMeasurementsProvider", "gnssRawObservations not enough, drop here. length is : " + gnssRawObservationArr.length);
                    return;
                } else {
                    com.huawei.location.vdr.listener.yn ynVar2 = ynVar.LW;
                    if (ynVar2 != null) {
                        ((LW) ynVar2).Vw(gnssRawObservationArr, elapsedRealtimeNanos);
                        return;
                    } else {
                        LogLocation.e("GnssMeasurementsProvider", "gnss listener is null!");
                        return;
                    }
                }
            }
        }
        gnssRawObservationArr = new GnssRawObservation[0];
        if (gnssRawObservationArr.length >= 10) {
        }
    }

    public void Vw() {
        LocationManager locationManager = this.FB;
        if (locationManager != null) {
            locationManager.unregisterGnssMeasurementsCallback(this.E5);
        }
        this.LW = null;
        HandlerThread handlerThread = this.yn;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
        this.Vw = null;
    }

    public void yn() {
        boolean z;
        HandlerThread handlerThread = new HandlerThread("Loc-Vdr-gnssMeasure");
        this.yn = handlerThread;
        handlerThread.start();
        this.Vw = new Handler(this.yn.getLooper());
        try {
            Object systemService = ContextUtil.getContext().getSystemService("location");
            if (systemService instanceof LocationManager) {
                this.FB = (LocationManager) systemService;
                if (!PermissionUtil.checkSelfPermission(ContextUtil.getContext(), LocationConstants.ANDROID_FINE_LOCATION_PERMISSION_STRING)) {
                    LogLocation.e("GnssMeasurementsProvider", "init fail because of checkSelfPermission fail");
                    return;
                }
                z = this.FB.registerGnssMeasurementsCallback(this.E5, this.Vw);
            } else {
                z = false;
            }
            LogLocation.i("GnssMeasurementsProvider", "RegisterMeasurements:" + z);
        } catch (Exception unused) {
            LogLocation.e("GnssMeasurementsProvider", "registerGnssMeasurements error.");
        }
    }

    public void yn(com.huawei.location.vdr.listener.yn ynVar) {
        this.LW = ynVar;
    }
}
