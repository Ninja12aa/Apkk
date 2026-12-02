package com.huawei.location.activity;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.google.android.material.internal.ViewUtils;
import com.huawei.hms.location.entity.activity.ActivityRecognitionResult;
import com.huawei.hms.location.entity.activity.ActivityTransition;
import com.huawei.hms.location.entity.activity.ActivityTransitionRequest;
import com.huawei.hms.location.entity.activity.DetectedActivity;
import com.huawei.location.activity.model.FB;
import com.huawei.location.activity.model.LW;
import com.huawei.location.activity.util.JniUtils;
import com.huawei.location.base.activity.AbstractARServiceManager;
import com.huawei.location.base.activity.ActivityRecognitionConstantsMapping;
import com.huawei.location.base.activity.ActivityRecognitionMappingManager;
import com.huawei.location.base.activity.ActivityTransitionMappingManager;
import com.huawei.location.base.activity.callback.ARCallback;
import com.huawei.location.base.activity.callback.ATCallback;
import com.huawei.location.base.activity.constant.ActivityErrorCode;
import com.huawei.location.base.activity.entity.ClientInfo;
import com.huawei.location.base.activity.entity.MovementEvent;
import com.huawei.location.lite.common.android.context.ContextUtil;
import com.huawei.location.lite.common.exception.LocationServiceException;
import com.huawei.location.lite.common.log.LogLocation;
import com.huawei.location.lite.common.util.ObjectCheckUtils;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes5.dex */
public class RiemannSoftArService extends AbstractARServiceManager implements SensorEventListener, com.huawei.location.activity.callback.yn {
    private static final int ACQUISITION_FREQUENCY = 10000;
    public static final long ACTIVITY_TRANSITION_UPDATETIMNE = 1000;
    private static final int BASE_CONFIDENCE = 50;
    private static final int FULL_CONFIDENCE = 100;
    private static final long INIT_VALUE = -1;
    private static final int JUDGE_INVALID_TIME = 100000000;
    private static final int MAX_INVALID_TIME = 10000;
    private static final int ONE = 1;
    private static final int SAMPLE_LIST_SIZE = 100;
    private static final int SAMPLE_SIZE = 4;
    private static final int SENSOR_LIST_ALL = 656;
    private static final int SENSOR_LIST_SIZE = 256;
    private static final String TAG = "RiemannSoftArService";
    private static final int ZERO = 0;
    private static volatile RiemannSoftArService instance;
    private Sensor acc;
    private List<LW> accRecordList;
    private boolean alreadyRegister;
    private boolean alreadyRequestAR;
    private com.huawei.location.activity.model.yn atProvider;
    private Context context;
    private long delay;
    private boolean needToWait;
    private Sensor ori;
    private List<LW> oriRecordList;
    private SensorManager sensorManager;
    private long updatTime;
    private static final byte[] SYNC_LOCK = new byte[0];
    private static final byte[] SYNC_LIST_LOCK = new byte[0];

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public class Vw implements Runnable {
        private Vw() {
        }

        /* synthetic */ Vw(RiemannSoftArService riemannSoftArService, yn ynVar) {
            this();
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Thread.currentThread().setName("Location-ACTIVITY-RiemannSoftArService");
                LogLocation.i(RiemannSoftArService.TAG, "start to get result when data is enough!");
                ((AbstractARServiceManager) RiemannSoftArService.this).recognitionMappingManager.send(RiemannSoftArService.this.getDetectedActivities());
                LogLocation.i(RiemannSoftArService.TAG, "RiemannSoftArService Task run end");
            } catch (LocationServiceException e) {
                throw e;
            } catch (Exception unused) {
                LogLocation.e(RiemannSoftArService.TAG, "RiemannSoftArService Task run exception", true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public class yn implements Comparator<DetectedActivity> {
        yn(RiemannSoftArService riemannSoftArService) {
        }

        @Override // java.util.Comparator
        public int compare(DetectedActivity detectedActivity, DetectedActivity detectedActivity2) {
            return detectedActivity2.getConfidence() - detectedActivity.getConfidence();
        }
    }

    private RiemannSoftArService() {
        super(new ActivityTransitionMappingManager(), new ActivityRecognitionMappingManager());
        this.accRecordList = new CopyOnWriteArrayList();
        this.oriRecordList = new CopyOnWriteArrayList();
        this.context = ContextUtil.getHMSContext();
        this.needToWait = false;
        this.updatTime = System.currentTimeMillis();
        this.alreadyRegister = false;
        this.alreadyRequestAR = false;
        Object systemService = this.context.getSystemService("sensor");
        if (!(systemService instanceof SensorManager)) {
            LogLocation.d(TAG, "no sensorManager service");
            return;
        }
        SensorManager sensorManager = (SensorManager) systemService;
        this.sensorManager = sensorManager;
        this.acc = sensorManager.getDefaultSensor(1);
        this.ori = this.sensorManager.getDefaultSensor(3);
        this.atProvider = new com.huawei.location.activity.model.yn();
    }

    private boolean checkDateVilid(List<LW> list, List<LW> list2) {
        String str;
        if (Math.abs(list.get(0).yn() - list2.get(0).yn()) > 100000000) {
            str = "difference time  is : " + (list.get(0).yn() - list2.get(0).yn());
        } else {
            int size = list.size() - 1;
            if (Math.abs(list.get(size).yn() - list2.get(size).yn()) <= 100000000) {
                return true;
            }
            str = "difference time  is : " + (list.get(size).yn() - list2.get(size).yn());
        }
        LogLocation.i(TAG, str);
        return false;
    }

    private void checkIfValid() {
        long currentTimeMillis = System.currentTimeMillis();
        synchronized (SYNC_LIST_LOCK) {
            if (currentTimeMillis - this.updatTime > 10000) {
                LogLocation.i(TAG, "sensor data is not valid !");
                this.oriRecordList.clear();
                this.accRecordList.clear();
            }
        }
    }

    private List<DetectedActivity> dealWithDatas() {
        CopyOnWriteArrayList copyOnWriteArrayList;
        CopyOnWriteArrayList copyOnWriteArrayList2;
        List<DetectedActivity> list;
        int i;
        int i2;
        boolean z;
        int i3;
        int i4;
        int i5;
        RiemannSoftArService riemannSoftArService = this;
        List<DetectedActivity> copyOnWriteArrayList3 = new CopyOnWriteArrayList<>();
        CopyOnWriteArrayList copyOnWriteArrayList4 = new CopyOnWriteArrayList(riemannSoftArService.accRecordList);
        CopyOnWriteArrayList copyOnWriteArrayList5 = new CopyOnWriteArrayList(riemannSoftArService.oriRecordList);
        int i6 = 256;
        int i7 = 256;
        int i8 = 0;
        int i9 = 0;
        boolean z2 = false;
        int i10 = 0;
        while (i8 <= 4 && copyOnWriteArrayList4.size() >= i7 && copyOnWriteArrayList5.size() >= i7) {
            if (riemannSoftArService.checkDateVilid(copyOnWriteArrayList4.subList(i9, i7), copyOnWriteArrayList5.subList(i9, i7))) {
                int i11 = i10 + 1;
                List subList = copyOnWriteArrayList4.subList(i9, i7);
                List subList2 = copyOnWriteArrayList5.subList(i9, i7);
                LogLocation.i("ResultPredict", "predict...");
                ArrayList arrayList = new ArrayList(i6);
                ArrayList arrayList2 = new ArrayList(i6);
                int i12 = 0;
                while (i12 < i6) {
                    float[] fArr = {((LW) subList.get(i12)).Vw(), ((LW) subList.get(i12)).FB(), ((LW) subList.get(i12)).LW()};
                    CopyOnWriteArrayList copyOnWriteArrayList6 = copyOnWriteArrayList4;
                    float[] fArr2 = {((LW) subList2.get(i12)).Vw(), ((LW) subList2.get(i12)).FB(), ((LW) subList2.get(i12)).LW()};
                    arrayList.add(fArr);
                    arrayList2.add(fArr2);
                    i12++;
                    copyOnWriteArrayList4 = copyOnWriteArrayList6;
                    copyOnWriteArrayList5 = copyOnWriteArrayList5;
                    i6 = 256;
                }
                copyOnWriteArrayList = copyOnWriteArrayList4;
                copyOnWriteArrayList2 = copyOnWriteArrayList5;
                int i13 = i6;
                ArrayList<float[]> yn2 = com.huawei.location.activity.model.Vw.yn((ArrayList<float[]>) arrayList, i13);
                ArrayList<float[]> yn3 = com.huawei.location.activity.model.Vw.yn((ArrayList<float[]>) arrayList2, i13);
                float[][] fArr3 = (float[][]) Array.newInstance((Class<?>) Float.TYPE, yn2.size(), yn2.get(0).length);
                float[][] fArr4 = (float[][]) Array.newInstance((Class<?>) Float.TYPE, yn3.size(), yn3.get(0).length);
                for (int i14 = 0; i14 < yn2.size(); i14++) {
                    System.arraycopy(yn2.get(i14), 0, fArr3[i14], 0, yn2.get(i14).length);
                }
                for (int i15 = 0; i15 < yn3.size(); i15++) {
                    System.arraycopy(yn3.get(i15), 0, fArr4[i15], 0, yn3.get(i15).length);
                }
                char c = 0;
                char c2 = 1;
                if (fArr3.length < 1) {
                    list = copyOnWriteArrayList3;
                    i = i8;
                    i2 = i7;
                    z = z2;
                    i3 = i11;
                } else {
                    float[][] fArr5 = (float[][]) Array.newInstance((Class<?>) Float.TYPE, fArr3.length, fArr3[0].length);
                    int i16 = 0;
                    while (i16 < fArr3.length) {
                        float[] fArr6 = fArr4[i16];
                        float f = fArr6[c];
                        float f2 = fArr6[c2];
                        float f3 = fArr6[2];
                        float[][] fArr7 = fArr4;
                        float[] fArr8 = new float[3];
                        fArr8[c] = f;
                        fArr8[1] = f2;
                        fArr8[2] = f3;
                        float[] fArr9 = fArr3[i16];
                        float[][] fArr10 = fArr3;
                        float[] fArr11 = new float[1];
                        fArr11[c] = fArr9[c];
                        int i17 = i11;
                        float[] fArr12 = new float[1];
                        fArr12[c] = fArr9[1];
                        float[] fArr13 = new float[1];
                        fArr13[c] = fArr9[2];
                        boolean z3 = z2;
                        float[][] fArr14 = new float[3];
                        fArr14[c] = fArr11;
                        fArr14[1] = fArr12;
                        fArr14[2] = fArr13;
                        float f4 = fArr8[c];
                        float f5 = fArr8[1];
                        float f6 = fArr8[2] * 0.017453292f;
                        double d = f4 * 0.017453292f;
                        float cos = (float) Math.cos(d);
                        float sin = (float) Math.sin(d);
                        double d2 = f6;
                        int i18 = i8;
                        int i19 = i7;
                        float cos2 = (float) Math.cos(d2);
                        float sin2 = (float) Math.sin(d2);
                        double d3 = f5 * 0.017453292f;
                        List<DetectedActivity> list2 = copyOnWriteArrayList3;
                        float cos3 = (float) Math.cos(d3);
                        float sin3 = (float) Math.sin(d3);
                        float[][] fArr15 = {new float[]{cos, sin * (-1.0f), 0.0f}, new float[]{sin, cos, 0.0f}, new float[]{0.0f, 0.0f, 1.0f}};
                        float[][] fArr16 = {new float[]{cos2, 0.0f, sin2}, new float[]{0.0f, 1.0f, 0.0f}, new float[]{sin2 * (-1.0f), 0.0f, cos2}};
                        float[][] fArr17 = {new float[]{1.0f, 0.0f, 0.0f}, new float[]{0.0f, cos3, sin3 * (-1.0f)}, new float[]{0.0f, sin3, cos3}};
                        ArrayList arrayList3 = new ArrayList(3);
                        for (int i20 = 0; i20 < 3; i20++) {
                            arrayList3.add(fArr17[i20]);
                        }
                        ArrayList arrayList4 = new ArrayList(3);
                        for (int i21 = 0; i21 < 3; i21++) {
                            arrayList4.add(fArr16[i21]);
                        }
                        ArrayList arrayList5 = new ArrayList(3);
                        for (int i22 = 0; i22 < 3; i22++) {
                            arrayList5.add(fArr15[i22]);
                        }
                        ArrayList<float[]> yn4 = com.huawei.location.activity.model.Vw.yn((ArrayList<float[]>) arrayList3, (ArrayList<float[]>) arrayList4, arrayList3.size());
                        ArrayList<float[]> yn5 = com.huawei.location.activity.model.Vw.yn(yn4, (ArrayList<float[]>) arrayList5, yn4.size());
                        new ArrayList(3);
                        float[][] fArr18 = (float[][]) Array.newInstance((Class<?>) Float.TYPE, yn5.size(), yn5.get(0).length);
                        for (int i23 = 0; i23 < yn5.size(); i23++) {
                            System.arraycopy(yn5.get(i23), 0, fArr18[i23], 0, yn5.get(i23).length);
                        }
                        int length = fArr18.length;
                        int length2 = fArr18[0].length;
                        float[][] fArr19 = (float[][]) Array.newInstance((Class<?>) Float.TYPE, length2, length);
                        for (int i24 = 0; i24 < length; i24++) {
                            for (int i25 = 0; i25 < length2; i25++) {
                                fArr19[i25][i24] = fArr18[i24][i25];
                            }
                        }
                        ArrayList arrayList6 = new ArrayList(length);
                        for (float[] fArr20 : fArr19) {
                            arrayList6.add(fArr20);
                        }
                        ArrayList arrayList7 = new ArrayList(3);
                        int i26 = 0;
                        for (int i27 = 3; i26 < i27; i27 = 3) {
                            arrayList7.add(fArr14[i26]);
                            i26++;
                        }
                        float[][] fArr21 = (float[][]) Array.newInstance((Class<?>) Float.TYPE, arrayList6.size(), ((float[]) arrayList6.get(0)).length);
                        for (int i28 = 0; i28 < arrayList6.size(); i28++) {
                            System.arraycopy(arrayList6.get(i28), 0, fArr21[i28], 0, ((float[]) arrayList6.get(i28)).length);
                        }
                        float[][] fArr22 = (float[][]) Array.newInstance((Class<?>) Float.TYPE, arrayList7.size(), ((float[]) arrayList7.get(0)).length);
                        for (int i29 = 0; i29 < arrayList7.size(); i29++) {
                            System.arraycopy(arrayList7.get(i29), 0, fArr22[i29], 0, ((float[]) arrayList7.get(i29)).length);
                        }
                        int i30 = 0;
                        float[][] fArr23 = (float[][]) Array.newInstance((Class<?>) Float.TYPE, fArr21.length, fArr22[0].length);
                        int i31 = 0;
                        while (i31 < fArr21.length) {
                            int i32 = i30;
                            while (i32 < fArr22[i30].length) {
                                float f7 = 0.0f;
                                for (int i33 = 0; i33 < fArr22.length; i33++) {
                                    f7 += fArr21[i31][i33] * fArr22[i33][i32];
                                }
                                fArr23[i31][i32] = f7;
                                i32++;
                                i30 = 0;
                            }
                            i31++;
                            i30 = 0;
                        }
                        float[] fArr24 = fArr5[i16];
                        fArr24[0] = fArr23[0][0];
                        fArr24[1] = fArr23[1][0];
                        fArr24[2] = fArr23[2][0];
                        i16++;
                        i7 = i19;
                        copyOnWriteArrayList3 = list2;
                        fArr4 = fArr7;
                        fArr3 = fArr10;
                        i11 = i17;
                        z2 = z3;
                        i8 = i18;
                        c2 = 1;
                        c = 0;
                    }
                    list = copyOnWriteArrayList3;
                    i = i8;
                    i2 = i7;
                    z = z2;
                    i3 = i11;
                    ArrayList<float[]> arrayList8 = new ArrayList<>(yn2.size());
                    for (float[] fArr25 : fArr5) {
                        arrayList8.add(fArr25);
                    }
                    yn2 = arrayList8;
                }
                for (int i34 = 0; i34 < 256; i34++) {
                    yn2.get(i34)[2] = (float) (yn2.get(i34)[2] - 9.81d);
                }
                float[][] fArr26 = (float[][]) Array.newInstance((Class<?>) Float.TYPE, yn2.size(), yn2.get(0).length);
                for (int i35 = 0; i35 < yn2.size(); i35++) {
                    System.arraycopy(yn2.get(i35), 0, fArr26[i35], 0, yn2.get(i35).length);
                }
                if (fArr26.length != 0) {
                    float[][] fArr27 = (float[][]) Array.newInstance((Class<?>) Float.TYPE, fArr26.length, fArr26[0].length);
                    int i36 = 0;
                    for (int i37 = 0; i36 < fArr26[i37].length; i37 = 0) {
                        int size = yn2.size();
                        int[] iArr = new int[2];
                        iArr[1] = yn2.get(i37).length;
                        iArr[i37] = size;
                        float[][] fArr28 = (float[][]) Array.newInstance((Class<?>) Float.TYPE, iArr);
                        for (int i38 = 0; i38 < yn2.size(); i38++) {
                            System.arraycopy(yn2.get(i38), 0, fArr28[i38], 0, yn2.get(i38).length);
                        }
                        ArrayList arrayList9 = new ArrayList();
                        for (float[] fArr29 : fArr28) {
                            if (i36 >= 0) {
                                if (i36 < fArr29.length) {
                                    arrayList9.add(Float.valueOf(fArr29[i36]));
                                }
                            }
                        }
                        Double valueOf = Double.valueOf(10.0d);
                        valueOf.getClass();
                        int i39 = (int) 40.5d;
                        Integer valueOf2 = Integer.valueOf(i39);
                        valueOf.getClass();
                        valueOf.getClass();
                        ArrayList arrayList10 = new ArrayList();
                        valueOf2.getClass();
                        int i40 = -i39;
                        while (true) {
                            valueOf2.getClass();
                            if (i40 >= i39 + 1) {
                                break;
                            }
                            arrayList10.add(Float.valueOf((float) Math.exp((-0.005d) * i40 * i40)));
                            i40++;
                        }
                        int size2 = (arrayList10.size() - 1) / 2;
                        int size3 = arrayList9.size();
                        int i41 = (size2 * 2) + size3;
                        ArrayList arrayList11 = new ArrayList(i41);
                        for (int i42 = 0; i42 < i41; i42++) {
                            if (i42 < size2) {
                                i5 = size2 - i42;
                            } else {
                                int i43 = size3 + size2;
                                if (i42 < i43) {
                                    i5 = i42 - size2;
                                } else if (i42 >= i43) {
                                    i5 = (((i43 - 1) * 2) - i42) - size2;
                                }
                            }
                            arrayList11.add(arrayList9.get(i5));
                        }
                        ArrayList arrayList12 = new ArrayList();
                        for (int i44 = 0; i44 < size3; i44++) {
                            int i45 = i44 + size2;
                            ArrayList arrayList13 = new ArrayList(arrayList11.subList(i45 - size2, i45 + size2 + 1));
                            double d4 = 0.0d;
                            double d5 = 0.0d;
                            int i46 = 0;
                            while (i46 < arrayList10.size()) {
                                d4 += ((Float) arrayList13.get(i46)).floatValue() * ((Float) arrayList10.get(i46)).floatValue();
                                d5 += ((Float) arrayList10.get(i46)).floatValue();
                                i46++;
                                arrayList13 = arrayList13;
                            }
                            arrayList12.add(Float.valueOf((float) (d4 / d5)));
                        }
                        for (int i47 = 0; i47 < fArr26.length; i47++) {
                            fArr27[i47][i36] = ((Float) arrayList12.get(i47)).floatValue();
                        }
                        i36++;
                    }
                    ArrayList<float[]> arrayList14 = new ArrayList<>(yn2.size());
                    for (float[] fArr30 : fArr27) {
                        arrayList14.add(fArr30);
                    }
                    yn2 = arrayList14;
                }
                for (int i48 = 0; i48 < 3; i48++) {
                    float[][] fArr31 = (float[][]) Array.newInstance((Class<?>) Float.TYPE, yn2.size(), yn2.get(0).length);
                    for (int i49 = 0; i49 < yn2.size(); i49++) {
                        System.arraycopy(yn2.get(i49), 0, fArr31[i49], 0, yn2.get(i49).length);
                    }
                    int length3 = fArr31.length;
                    float[] fArr32 = new float[length3];
                    for (int i50 = 0; i50 < fArr31.length; i50++) {
                        if (i48 >= 0) {
                            float[] fArr33 = fArr31[i50];
                            if (i48 < fArr33.length) {
                                fArr32[i50] = fArr33[i48];
                            }
                        }
                    }
                    float f8 = 0.0f;
                    for (int i51 = 0; i51 < length3; i51++) {
                        f8 += fArr32[i51];
                    }
                    float f9 = f8 / length3;
                    for (int i52 = 0; i52 < 256; i52++) {
                        yn2.get(i52)[i48] = yn2.get(i52)[i48] - f9;
                    }
                }
                i4 = 256;
                float[] fArr34 = new float[ViewUtils.EDGE_TO_EDGE_FLAGS];
                float[][] fArr35 = (float[][]) Array.newInstance((Class<?>) Float.TYPE, yn2.size(), yn2.get(0).length);
                for (int i53 = 0; i53 < yn2.size(); i53++) {
                    System.arraycopy(yn2.get(i53), 0, fArr35[i53], 0, yn2.get(i53).length);
                }
                int i54 = 0;
                int length4 = fArr35.length;
                int i55 = 0;
                int i56 = 0;
                while (i55 < length4) {
                    float[] fArr36 = fArr35[i55];
                    int i57 = i54;
                    int i58 = i56;
                    while (i57 < fArr35[i54].length) {
                        fArr34[i58] = fArr36[i57];
                        i57++;
                        i58++;
                        i54 = 0;
                    }
                    i55++;
                    i56 = i58;
                    i54 = 0;
                }
                float[][] fArr37 = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 1, 5);
                if (JniUtils.analysisData(fArr34, fArr37) == 0) {
                    float[] fArr38 = fArr37[0];
                    FB.yn = new CopyOnWriteArrayList();
                    for (int i59 = 0; i59 < fArr38.length; i59++) {
                        DetectedActivity detectedActivity = new DetectedActivity();
                        if (i59 == 0) {
                            detectedActivity.setConfidence((int) (fArr38[i59] * 100.0f));
                            detectedActivity.setType(3);
                        }
                        if (i59 == 1) {
                            detectedActivity.setConfidence((int) (fArr38[i59] * 100.0f));
                            detectedActivity.setType(7);
                        }
                        if (i59 == 2) {
                            detectedActivity.setConfidence((int) (fArr38[i59] * 100.0f));
                            detectedActivity.setType(8);
                        }
                        if (i59 == 3) {
                            detectedActivity.setConfidence((int) (fArr38[i59] * 100.0f));
                            detectedActivity.setType(1);
                        }
                        if (i59 == 4) {
                            detectedActivity.setConfidence((int) (fArr38[i59] * 100.0f));
                            detectedActivity.setType(0);
                        }
                        FB.yn.add(detectedActivity);
                    }
                    FB.yn.add(new DetectedActivity(2, (int) ((fArr38[1] + fArr38[2]) * 100.0f)));
                    riemannSoftArService = this;
                    copyOnWriteArrayList3 = riemannSoftArService.mergeList(list, FB.yn);
                    i9 += 100;
                    i7 = i2 + 100;
                    i10 = i3;
                    z2 = z;
                } else {
                    LogLocation.e("ResultPredict", "analysis result fail");
                    throw new LocationServiceException(10301, ActivityErrorCode.getErrorCodeMessage(10301) + ":end request.");
                }
            } else {
                LogLocation.i(TAG, "data not valid ! drop it ");
                i9 += 100;
                i7 += 100;
                copyOnWriteArrayList = copyOnWriteArrayList4;
                copyOnWriteArrayList2 = copyOnWriteArrayList5;
                i4 = i6;
                i = i8;
                z2 = true;
            }
            i6 = i4;
            i8 = i + 1;
            copyOnWriteArrayList4 = copyOnWriteArrayList;
            copyOnWriteArrayList5 = copyOnWriteArrayList2;
        }
        List<DetectedActivity> list3 = copyOnWriteArrayList3;
        boolean z4 = z2;
        synchronized (SYNC_LIST_LOCK) {
            if (z4) {
                riemannSoftArService.oriRecordList.clear();
                riemannSoftArService.accRecordList.clear();
            }
        }
        for (int i60 = 0; i60 < list3.size(); i60++) {
            list3.get(i60).setConfidence(list3.get(i60).getConfidence() / i10);
        }
        Iterator<DetectedActivity> it = list3.iterator();
        while (it.hasNext()) {
            if (it.next().getConfidence() >= 50) {
                return list3;
            }
        }
        list3.add(new DetectedActivity(4, 100));
        return list3;
    }

    private LW event2Acc(SensorEvent sensorEvent) {
        LW lw = new LW(0.0f, 0.0f, 0.0f);
        lw.yn(sensorEvent.timestamp);
        lw.yn(sensorEvent.values[0]);
        lw.Vw(sensorEvent.values[1]);
        lw.FB(sensorEvent.values[2]);
        return lw;
    }

    private static void freeAssets() {
        JniUtils.freeBuffer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<DetectedActivity> getDetectedActivities() {
        checkIfValid();
        try {
            if (this.accRecordList.size() < 256 || this.oriRecordList.size() < 256) {
                LogLocation.i(TAG, "need to wait for data !");
                this.needToWait = true;
                byte[] bArr = SYNC_LOCK;
                synchronized (bArr) {
                    bArr.wait();
                }
                LogLocation.i(TAG, "wait end!");
                this.needToWait = false;
            }
        } catch (InterruptedException unused) {
            LogLocation.d(TAG, "InterruptedException ");
        }
        ArrayList arrayList = new ArrayList(dealWithDatas());
        Collections.sort(arrayList, new yn(this));
        return arrayList;
    }

    public static RiemannSoftArService getInstance() {
        if (instance == null) {
            synchronized (SYNC_LOCK) {
                if (instance == null) {
                    instance = new RiemannSoftArService();
                }
            }
        }
        return instance;
    }

    private List<DetectedActivity> mergeList(List<DetectedActivity> list, List<DetectedActivity> list2) {
        if (list2 == null || list2.size() == 0) {
            LogLocation.e(TAG, "ResultPredict.predict result is null !");
            return list;
        }
        if (list == null || list.size() == 0) {
            return list2;
        }
        for (int i = 0; i < list.size(); i++) {
            list.get(i).setConfidence(list.get(i).getConfidence() + list2.get(i).getConfidence());
        }
        return list;
    }

    private void register() {
        if (this.alreadyRegister) {
            LogLocation.i(TAG, " already registered");
        } else {
            new com.huawei.location.activity.yn().yn(this);
        }
    }

    private void unregister() {
        try {
            if (this.alreadyRegister) {
                freeAssets();
                SensorManager sensorManager = this.sensorManager;
                if (sensorManager != null) {
                    sensorManager.unregisterListener(this, this.acc);
                    this.sensorManager.unregisterListener(this, this.ori);
                    this.alreadyRegister = false;
                    LogLocation.i(TAG, "unregister acc & ori success");
                }
            }
        } catch (LocationServiceException e) {
            throw e;
        } catch (Exception unused) {
            LogLocation.e(TAG, "unregister sensor listener failed");
        }
    }

    @Override // com.huawei.location.base.activity.AbstractARServiceManager
    public boolean connectService() {
        return false;
    }

    @Override // com.huawei.location.base.activity.AbstractARServiceManager
    public boolean disConnectService() {
        return false;
    }

    @Override // com.huawei.location.base.activity.AbstractARServiceManager
    public ActivityRecognitionResult getDetectedActivity(int i, int i2) {
        LogLocation.i(TAG, "getDetectedActivity");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.huawei.location.base.activity.AbstractARServiceManager
    public Vw getTask() {
        return new Vw(this, null);
    }

    @Override // com.huawei.location.base.activity.AbstractARServiceManager
    public boolean isConnected() {
        return false;
    }

    public void modelFileLoadFail(int i) {
    }

    @Override // com.huawei.location.activity.callback.yn
    public void modelFileLoadSuccess() {
        try {
            SensorManager sensorManager = this.sensorManager;
            if (sensorManager == null) {
                LogLocation.i(TAG, "sensorManager is null");
                throw new LocationServiceException(10301, ActivityErrorCode.getErrorCodeMessage(10301) + ":end request.");
            }
            boolean registerListener = sensorManager.registerListener(this, this.acc, 10000);
            boolean registerListener2 = this.sensorManager.registerListener(this, this.ori, 10000);
            LogLocation.i(TAG, "register accResult: " + registerListener + " register oriResult: " + registerListener2);
            if (!registerListener || !registerListener2) {
                throw new LocationServiceException(10301, ActivityErrorCode.getErrorCodeMessage(10301) + ":end request.");
            }
            this.alreadyRegister = true;
            if (this.scheduledExecutorService == null) {
                this.scheduledExecutorService = Executors.newScheduledThreadPool(1);
            }
            this.scheduledFuture = this.scheduledExecutorService.scheduleWithFixedDelay(getTask(), 0L, this.delay, TimeUnit.MILLISECONDS);
            LogLocation.i(TAG, "startScheduled exit");
        } catch (LocationServiceException e) {
            throw e;
        } catch (Exception unused) {
            LogLocation.e(TAG, "register sensor listener failed");
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent.sensor.getType() == 1 || sensorEvent.sensor.getType() == 3) {
            checkIfValid();
            this.updatTime = System.currentTimeMillis();
            if (sensorEvent.sensor.getType() == 1) {
                this.accRecordList.add(event2Acc(sensorEvent));
                synchronized (SYNC_LIST_LOCK) {
                    if (this.accRecordList.size() > 656) {
                        this.accRecordList.remove(0);
                    }
                }
            } else {
                this.oriRecordList.add(event2Acc(sensorEvent));
                synchronized (SYNC_LIST_LOCK) {
                    if (this.oriRecordList.size() > 656) {
                        this.oriRecordList.remove(0);
                    }
                }
            }
            if (!this.needToWait || this.oriRecordList.size() < 256 || this.accRecordList.size() < 256) {
                return;
            }
            byte[] bArr = SYNC_LOCK;
            synchronized (bArr) {
                bArr.notifyAll();
            }
        }
    }

    public void onStatusChanged(int i, int i2) {
        MovementEvent movementEvent = new MovementEvent(ActivityRecognitionConstantsMapping.getActivityType(Integer.valueOf(i)), i2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(movementEvent);
        if (i == 7 || i == 8) {
            arrayList.add(new MovementEvent(ActivityRecognitionConstantsMapping.getActivityType(2), i2));
        }
        this.transitionMappingManager.sendActivityTransitionMappingInfo(arrayList, this.mContext);
    }

    @Override // com.huawei.location.base.activity.AbstractARServiceManager
    public void removeActivityTransitionUpdates(ATCallback aTCallback, ClientInfo clientInfo) {
        com.huawei.location.activity.model.yn ynVar;
        LogLocation.i(TAG, "removeActivityTransitionUpdates");
        this.transitionMappingManager.removeActivityTransitionMappingInfo(aTCallback);
        if (this.transitionMappingManager.getInfos().size() != 0 || (ynVar = this.atProvider) == null) {
            return;
        }
        this.recognitionMappingManager.removeActivityUpdatesMappingInfo(ynVar.yn());
        scheduleTimer();
        this.atProvider.Vw();
        this.alreadyRequestAR = false;
        LogLocation.i(TAG, "no activity transition request ");
    }

    @Override // com.huawei.location.base.activity.AbstractARServiceManager
    public synchronized void removeActivityUpdates(ARCallback aRCallback, ClientInfo clientInfo) {
        LogLocation.i(TAG, "removeActivityUpdates");
        this.recognitionMappingManager.removeActivityUpdatesMappingInfo(aRCallback);
        scheduleTimer();
    }

    @Override // com.huawei.location.base.activity.AbstractARServiceManager
    public void requestActivityTransitionUpdates(ActivityTransitionRequest activityTransitionRequest, ATCallback aTCallback, ClientInfo clientInfo) {
        com.huawei.location.activity.model.yn ynVar;
        ObjectCheckUtils.checkNullObject(TAG, activityTransitionRequest, ActivityTransitionRequest.class);
        List<ActivityTransition> transitions = activityTransitionRequest.getTransitions();
        if (transitions == null || transitions.size() < 1) {
            LogLocation.i(TAG, "requestActivityTransitionUpdates ,null == transitions || transitions.size() < 1");
            return;
        }
        LogLocation.i(TAG, "requestActivityTransitionUpdates");
        this.transitionMappingManager.addActivityTransitionMappingInfo(transitions, aTCallback, clientInfo);
        if (!this.alreadyRequestAR && (ynVar = this.atProvider) != null) {
            this.recognitionMappingManager.addActivityUpdatesMappingInfo(1000L, ynVar.yn(), clientInfo);
            this.alreadyRequestAR = true;
        }
        scheduleTimer();
    }

    @Override // com.huawei.location.base.activity.AbstractARServiceManager
    public synchronized void requestActivityUpdates(long j, ARCallback aRCallback, ClientInfo clientInfo) {
        LogLocation.i(TAG, "requestActivityUpdates");
        this.recognitionMappingManager.addActivityUpdatesMappingInfo(j, aRCallback, clientInfo);
        scheduleTimer();
    }

    @Override // com.huawei.location.base.activity.AbstractARServiceManager
    public synchronized void scheduleTimer() {
        long minTime;
        try {
            minTime = this.recognitionMappingManager.getMinTime();
        } catch (LocationServiceException e) {
            throw e;
        } catch (Exception unused) {
            LogLocation.e(TAG, "scheduleTimer exception", true);
        }
        if (-1 == minTime) {
            LogLocation.i(TAG, "scheduleTimer return time is " + minTime);
            this.lastTimeByTimer = -1L;
            stopScheduled();
            return;
        }
        long j = this.lastTimeByTimer;
        if (j == -1) {
            LogLocation.i(TAG, "scheduleTimer begin time is " + minTime);
            this.lastTimeByTimer = minTime;
            startScheduled(minTime);
        } else if (minTime != j) {
            LogLocation.i(TAG, "scheduleTimer begin again time is " + minTime);
            this.lastTimeByTimer = minTime;
            restartScheduled(minTime);
        } else {
            register();
        }
    }

    @Override // com.huawei.location.base.activity.AbstractARServiceManager
    protected void startScheduled(long j) {
        this.delay = j;
        LogLocation.i(TAG, "startScheduled enter");
        register();
    }

    @Override // com.huawei.location.base.activity.AbstractARServiceManager
    protected void stopScheduled() {
        LogLocation.i(TAG, "stopScheduled enter");
        unregister();
        try {
            ScheduledFuture scheduledFuture = this.scheduledFuture;
            if (scheduledFuture != null && !scheduledFuture.isCancelled()) {
                LogLocation.i(TAG, "stopScheduled exit:" + this.scheduledFuture.cancel(true));
                return;
            }
            LogLocation.i(TAG, "scheduled not init or cancelled");
        } catch (LocationServiceException e) {
            throw e;
        } catch (Exception unused) {
            LogLocation.e(TAG, "stopScheduled exit exception", true);
        }
    }
}
