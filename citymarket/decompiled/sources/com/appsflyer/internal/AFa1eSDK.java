package com.appsflyer.internal;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* loaded from: classes.dex */
final class AFa1eSDK implements SensorEventListener {
    private final int AFInAppEventType;
    private final String AFKeystoreWrapper;
    private Executor AFLogger;
    private double afDebugLog;
    private long afErrorLog;
    private final int afRDLog;
    private final String values;
    private final float[][] valueOf = new float[2][];
    private final long[] AFInAppEventParameterName = new long[2];

    AFa1eSDK(Sensor sensor) {
        int type = sensor.getType();
        this.AFInAppEventType = type;
        String name = sensor.getName();
        name = name == null ? "" : name;
        this.AFKeystoreWrapper = name;
        String vendor = sensor.getVendor();
        String str = vendor != null ? vendor : "";
        this.values = str;
        this.afRDLog = ((((type + 31) * 31) + name.hashCode()) * 31) + str.hashCode();
    }

    private static List<Float> AFInAppEventParameterName(float[] fArr) {
        ArrayList arrayList = new ArrayList(fArr.length);
        for (float f10 : fArr) {
            arrayList.add(Float.valueOf(f10));
        }
        return arrayList;
    }

    private Map<String, Object> AFInAppEventType() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(7);
        concurrentHashMap.put("sT", Integer.valueOf(this.AFInAppEventType));
        concurrentHashMap.put("sN", this.AFKeystoreWrapper);
        concurrentHashMap.put("sV", this.values);
        float[] fArr = this.valueOf[0];
        if (fArr != null) {
            concurrentHashMap.put("sVS", AFInAppEventParameterName(fArr));
        }
        float[] fArr2 = this.valueOf[1];
        if (fArr2 != null) {
            concurrentHashMap.put("sVE", AFInAppEventParameterName(fArr2));
        }
        return concurrentHashMap;
    }

    private static double AFKeystoreWrapper(float[] fArr, float[] fArr2) {
        int min = Math.min(fArr.length, fArr2.length);
        double d10 = 0.0d;
        for (int i10 = 0; i10 < min; i10++) {
            d10 += StrictMath.pow(fArr[i10] - fArr2[i10], 2.0d);
        }
        return Math.sqrt(d10);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AFa1eSDK)) {
            return false;
        }
        AFa1eSDK aFa1eSDK = (AFa1eSDK) obj;
        return AFInAppEventType(aFa1eSDK.AFInAppEventType, aFa1eSDK.AFKeystoreWrapper, aFa1eSDK.values);
    }

    public final int hashCode() {
        return this.afRDLog;
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i10) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(final SensorEvent sensorEvent) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            AFKeystoreWrapper().execute(new Runnable() { // from class: com.appsflyer.internal.a
                @Override // java.lang.Runnable
                public final void run() {
                    AFa1eSDK.this.AFInAppEventParameterName(sensorEvent);
                }
            });
        } else {
            AFInAppEventParameterName(sensorEvent);
        }
    }

    private boolean AFInAppEventType(int i10, String str, String str2) {
        return this.AFInAppEventType == i10 && this.AFKeystoreWrapper.equals(str) && this.values.equals(str2);
    }

    private synchronized Executor AFKeystoreWrapper() {
        try {
            if (this.AFLogger == null) {
                this.AFLogger = Executors.newSingleThreadExecutor();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.AFLogger;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: AFKeystoreWrapper, reason: merged with bridge method [inline-methods] */
    public void AFInAppEventParameterName(SensorEvent sensorEvent) {
        long j10 = sensorEvent.timestamp;
        float[] fArr = sensorEvent.values;
        long currentTimeMillis = System.currentTimeMillis();
        float[][] fArr2 = this.valueOf;
        float[] fArr3 = fArr2[0];
        if (fArr3 == null) {
            fArr2[0] = Arrays.copyOf(fArr, fArr.length);
            this.AFInAppEventParameterName[0] = currentTimeMillis;
            return;
        }
        float[] fArr4 = fArr2[1];
        if (fArr4 == null) {
            float[] copyOf = Arrays.copyOf(fArr, fArr.length);
            this.valueOf[1] = copyOf;
            this.AFInAppEventParameterName[1] = currentTimeMillis;
            this.afDebugLog = AFKeystoreWrapper(fArr3, copyOf);
            return;
        }
        if (50000000 <= j10 - this.afErrorLog) {
            this.afErrorLog = j10;
            if (Arrays.equals(fArr4, fArr)) {
                this.AFInAppEventParameterName[1] = currentTimeMillis;
                return;
            }
            double AFKeystoreWrapper = AFKeystoreWrapper(fArr3, fArr);
            if (AFKeystoreWrapper > this.afDebugLog) {
                this.valueOf[1] = Arrays.copyOf(fArr, fArr.length);
                this.AFInAppEventParameterName[1] = currentTimeMillis;
                this.afDebugLog = AFKeystoreWrapper;
            }
        }
    }

    final void AFInAppEventParameterName(Map<AFa1eSDK, Map<String, Object>> map, boolean z10) {
        if (!AFInAppEventParameterName()) {
            if (map.containsKey(this)) {
                return;
            }
            map.put(this, AFInAppEventType());
            return;
        }
        map.put(this, AFInAppEventType());
        if (z10) {
            int length = this.valueOf.length;
            for (int i10 = 0; i10 < length; i10++) {
                this.valueOf[i10] = null;
            }
            int length2 = this.AFInAppEventParameterName.length;
            for (int i11 = 0; i11 < length2; i11++) {
                this.AFInAppEventParameterName[i11] = 0;
            }
            this.afDebugLog = 0.0d;
            this.afErrorLog = 0L;
        }
    }

    private boolean AFInAppEventParameterName() {
        return this.valueOf[0] != null;
    }
}
