package v;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import java.util.HashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: b, reason: collision with root package name */
    public final io.flutter.plugins.googlemaps.r f13660b;

    /* renamed from: c, reason: collision with root package name */
    public final String f13661c;

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f13659a = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public u f13662d = null;

    public i(CameraCharacteristics cameraCharacteristics, String str) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f13660b = new io.flutter.plugins.googlemaps.r(cameraCharacteristics);
        } else {
            this.f13660b = new io.flutter.plugins.googlemaps.r(cameraCharacteristics);
        }
        this.f13661c = str;
    }

    public final Object a(CameraCharacteristics.Key key) {
        if (key.equals(CameraCharacteristics.SENSOR_ORIENTATION)) {
            return ((CameraCharacteristics) this.f13660b.f8262H).get(key);
        }
        synchronized (this) {
            try {
                Object obj = this.f13659a.get(key);
                if (obj != null) {
                    return obj;
                }
                Object obj2 = ((CameraCharacteristics) this.f13660b.f8262H).get(key);
                if (obj2 != null) {
                    this.f13659a.put(key, obj2);
                }
                return obj2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int b() {
        Integer num;
        if (d() && Build.VERSION.SDK_INT >= 35) {
            num = (Integer) a(CameraCharacteristics.FLASH_TORCH_STRENGTH_DEFAULT_LEVEL);
        } else {
            num = null;
        }
        if (num == null) {
            return 1;
        }
        return num.intValue();
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, v.u] */
    public final u c() {
        if (this.f13662d == null) {
            try {
                StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
                if (streamConfigurationMap != null) {
                    io.sentry.util.q qVar = new io.sentry.util.q(this.f13661c);
                    ?? obj = new Object();
                    obj.f13682c = new HashMap();
                    new HashMap();
                    new HashMap();
                    obj.f13680a = new io.flutter.plugin.editing.a(19, streamConfigurationMap);
                    obj.f13681b = qVar;
                    this.f13662d = obj;
                } else {
                    throw new IllegalArgumentException("StreamConfigurationMap is null!");
                }
            } catch (AssertionError | NullPointerException e5) {
                throw new IllegalArgumentException(e5.getMessage());
            }
        }
        return this.f13662d;
    }

    public final boolean d() {
        Boolean bool = (Boolean) a(CameraCharacteristics.FLASH_INFO_AVAILABLE);
        if (bool != null && bool.booleanValue()) {
            return true;
        }
        return false;
    }

    public final boolean e() {
        int i6;
        Integer num;
        int intValue;
        if (d() && (i6 = Build.VERSION.SDK_INT) >= 35) {
            if (d() && i6 >= 35) {
                num = (Integer) a(CameraCharacteristics.FLASH_TORCH_STRENGTH_MAX_LEVEL);
            } else {
                num = null;
            }
            if (num == null) {
                intValue = 1;
            } else {
                intValue = num.intValue();
            }
            if (intValue > 1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean f() {
        if (Build.VERSION.SDK_INT >= 34) {
            int[] iArr = (int[]) ((CameraCharacteristics) this.f13660b.f8262H).get(CameraCharacteristics.CONTROL_AVAILABLE_SETTINGS_OVERRIDES);
            if (iArr != null) {
                for (int i6 : iArr) {
                    if (i6 == 1) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
