package v;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import u.C1778s;

/* renamed from: v.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1807p extends n2.g {
    public static boolean w(RuntimeException runtimeException) {
        StackTraceElement[] stackTrace;
        if (Build.VERSION.SDK_INT == 28) {
            if ((!runtimeException.getClass().equals(RuntimeException.class) || (stackTrace = runtimeException.getStackTrace()) == null || stackTrace.length < 0) ? false : "_enableShutterSound".equals(stackTrace[0].getMethodName())) {
                return true;
            }
        }
        return false;
    }

    @Override // n2.g
    public CameraCharacteristics h(String str) {
        try {
            return super.h(str);
        } catch (RuntimeException e6) {
            if (w(e6)) {
                throw new C1792a(e6);
            }
            throw e6;
        }
    }

    @Override // n2.g
    public void r(String str, G.k kVar, CameraDevice.StateCallback stateCallback) {
        try {
            ((CameraManager) this.f11324T).openCamera(str, kVar, stateCallback);
        } catch (CameraAccessException e6) {
            throw new C1792a(e6);
        } catch (IllegalArgumentException e7) {
        } catch (SecurityException e8) {
            throw e8;
        } catch (RuntimeException e9) {
            if (!w(e9)) {
                throw e9;
            }
            throw new C1792a(e9);
        }
    }

    @Override // n2.g
    public final void s(G.k kVar, C1778s c1778s) {
        ((CameraManager) this.f11324T).registerAvailabilityCallback(kVar, c1778s);
    }

    @Override // n2.g
    public final void v(CameraManager.AvailabilityCallback availabilityCallback) {
        ((CameraManager) this.f11324T).unregisterAvailabilityCallback(availabilityCallback);
    }
}
