package D;

import B.C0009c0;
import B.C0033v;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import java.util.LinkedHashSet;

/* loaded from: classes.dex */
public abstract class M {

    /* renamed from: a, reason: collision with root package name */
    public static final C0033v f939a;

    static {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(new C0090k0(2));
        f939a = new C0033v(linkedHashSet);
    }

    public static void a(Context context, C0009c0 c0009c0, C0033v c0033v) {
        Integer b2;
        int i5 = 0;
        IllegalArgumentException illegalArgumentException = null;
        if (Build.VERSION.SDK_INT >= 34 && C.g.f(context) != 0) {
            LinkedHashSet r6 = c0009c0.r();
            if (r6.isEmpty()) {
                throw new L("No cameras available", 0, null);
            }
            B5.a.b("CameraValidator", "Virtual device with ID: " + C.g.f(context) + " has " + r6.size() + " cameras. Skipping validation.");
            return;
        }
        if (c0033v != null) {
            try {
                b2 = c0033v.b();
                if (b2 == null) {
                    B5.a.h("CameraValidator", "No lens facing info in the availableCamerasSelector, don't verify the camera lens facing.");
                    return;
                }
            } catch (IllegalStateException e6) {
                B5.a.d("CameraValidator", "Cannot get lens facing from the availableCamerasSelector don't verify the camera lens facing.", e6);
                return;
            }
        } else {
            b2 = null;
        }
        B5.a.b("CameraValidator", "Verifying camera lens facing on " + Build.DEVICE + ", lensFacingInteger: " + b2);
        PackageManager packageManager = context.getPackageManager();
        try {
            if (packageManager.hasSystemFeature("android.hardware.camera")) {
                if (c0033v != null) {
                    if (b2.intValue() == 1) {
                    }
                }
                C0033v.f287c.c(c0009c0.r());
                i5 = 1;
            }
        } catch (IllegalArgumentException e7) {
            illegalArgumentException = e7;
            B5.a.i("CameraValidator", "Camera LENS_FACING_BACK verification failed", illegalArgumentException);
        }
        try {
            if (packageManager.hasSystemFeature("android.hardware.camera.front")) {
                if (c0033v != null) {
                    if (b2.intValue() == 0) {
                    }
                }
                C0033v.f286b.c(c0009c0.r());
                i5++;
            }
        } catch (IllegalArgumentException e8) {
            illegalArgumentException = e8;
            B5.a.i("CameraValidator", "Camera LENS_FACING_FRONT verification failed", illegalArgumentException);
        }
        try {
            f939a.c(c0009c0.r());
            B5.a.b("CameraValidator", "Found a LENS_FACING_EXTERNAL camera");
            i5++;
        } catch (IllegalArgumentException unused) {
        }
        if (illegalArgumentException == null) {
            return;
        }
        B5.a.c("CameraValidator", "Camera LensFacing verification failed, existing cameras: " + c0009c0.r());
        throw new L("Expected camera missing from device.", i5, illegalArgumentException);
    }
}
