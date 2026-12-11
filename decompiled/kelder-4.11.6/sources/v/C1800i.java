package v;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import g3.J1;
import java.util.HashMap;

/* renamed from: v.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1800i {

    /* renamed from: b, reason: collision with root package name */
    public final i1.n f12219b;

    /* renamed from: c, reason: collision with root package name */
    public final String f12220c;

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f12218a = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public J1 f12221d = null;

    public C1800i(CameraCharacteristics cameraCharacteristics, String str) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f12219b = new C1799h(17, cameraCharacteristics);
        } else {
            this.f12219b = new i1.n(17, cameraCharacteristics);
        }
        this.f12220c = str;
    }

    public final Object a(CameraCharacteristics.Key key) {
        if (key.equals(CameraCharacteristics.SENSOR_ORIENTATION)) {
            return ((CameraCharacteristics) this.f12219b.f9994T).get(key);
        }
        synchronized (this) {
            try {
                Object obj = this.f12218a.get(key);
                if (obj != null) {
                    return obj;
                }
                Object obj2 = ((CameraCharacteristics) this.f12219b.f9994T).get(key);
                if (obj2 != null) {
                    this.f12218a.put(key, obj2);
                }
                return obj2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final J1 b() {
        if (this.f12221d == null) {
            try {
                StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
                if (streamConfigurationMap == null) {
                    throw new IllegalArgumentException("StreamConfigurationMap is null!");
                }
                this.f12221d = new J1(streamConfigurationMap, new n2.g(this.f12220c));
            } catch (AssertionError | NullPointerException e6) {
                throw new IllegalArgumentException(e6.getMessage());
            }
        }
        return this.f12221d;
    }
}
