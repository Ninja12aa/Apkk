package v;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class q extends io.sentry.util.q {
    public static boolean E(RuntimeException runtimeException) {
        boolean z3;
        StackTraceElement[] stackTrace;
        if (Build.VERSION.SDK_INT == 28) {
            if (runtimeException.getClass().equals(RuntimeException.class) && (stackTrace = runtimeException.getStackTrace()) != null && stackTrace.length >= 0) {
                z3 = "_enableShutterSound".equals(stackTrace[0].getMethodName());
            } else {
                z3 = false;
            }
            if (z3) {
                return true;
            }
        }
        return false;
    }

    @Override // io.sentry.util.q
    public final void A(CameraManager.AvailabilityCallback availabilityCallback) {
        ((CameraManager) this.f10417L).unregisterAvailabilityCallback(availabilityCallback);
    }

    @Override // io.sentry.util.q
    public CameraCharacteristics s(String str) {
        try {
            return super.s(str);
        } catch (RuntimeException e5) {
            if (E(e5)) {
                throw new C1821a(e5);
            }
            throw e5;
        }
    }

    @Override // io.sentry.util.q
    public void w(String str, Executor executor, CameraDevice.StateCallback stateCallback) {
        try {
            ((CameraManager) this.f10417L).openCamera(str, executor, stateCallback);
        } catch (CameraAccessException e5) {
            throw new C1821a(e5);
        } catch (IllegalArgumentException e6) {
        } catch (SecurityException e7) {
            throw e7;
        } catch (RuntimeException e8) {
            if (E(e8)) {
                throw new C1821a(e8);
            }
            throw e8;
        }
    }

    @Override // io.sentry.util.q
    public final void x(Executor executor, CameraManager.AvailabilityCallback availabilityCallback) {
        ((CameraManager) this.f10417L).registerAvailabilityCallback(executor, availabilityCallback);
    }
}
