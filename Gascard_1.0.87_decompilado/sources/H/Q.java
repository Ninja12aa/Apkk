package H;

import B.C0032u;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class Q {

    /* renamed from: a, reason: collision with root package name */
    public static final C0032u f1211a;

    static {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(new C0084k0(2));
        f1211a = new C0032u(linkedHashSet);
    }

    public static void a(Context context, K k6, C0032u c0032u) {
        Integer b6;
        if (Build.VERSION.SDK_INT >= 34 && O.f(context) != 0) {
            E1.x.a("CameraValidator", "Virtual device with ID: " + O.f(context) + " has " + k6.c().size() + " cameras. Skipping validation.");
            return;
        }
        IllegalArgumentException e5 = null;
        if (c0032u != null) {
            try {
                b6 = c0032u.b();
                if (b6 == null) {
                    E1.x.m("CameraValidator", "No lens facing info in the availableCamerasSelector, don't verify the camera lens facing.");
                    return;
                }
            } catch (IllegalStateException e6) {
                E1.x.d("CameraValidator", "Cannot get lens facing from the availableCamerasSelector don't verify the camera lens facing.", e6);
                return;
            }
        } else {
            b6 = null;
        }
        E1.x.a("CameraValidator", "Verifying camera lens facing on " + Build.DEVICE + ", lensFacingInteger: " + b6);
        PackageManager packageManager = context.getPackageManager();
        int i6 = 0;
        try {
            if (packageManager.hasSystemFeature("android.hardware.camera")) {
                if (c0032u != null) {
                    if (b6.intValue() == 1) {
                    }
                }
                C0032u.f316c.c(k6.c());
                i6 = 1;
            }
        } catch (IllegalArgumentException e7) {
            e5 = e7;
            E1.x.n("CameraValidator", "Camera LENS_FACING_BACK verification failed", e5);
        }
        try {
            if (packageManager.hasSystemFeature("android.hardware.camera.front")) {
                if (c0032u != null) {
                    if (b6.intValue() == 0) {
                    }
                }
                C0032u.f315b.c(k6.c());
                i6++;
            }
        } catch (IllegalArgumentException e8) {
            e5 = e8;
            E1.x.n("CameraValidator", "Camera LENS_FACING_FRONT verification failed", e5);
        }
        try {
            f1211a.c(k6.c());
            E1.x.a("CameraValidator", "Found a LENS_FACING_EXTERNAL camera");
            i6++;
        } catch (IllegalArgumentException unused) {
        }
        if (e5 == null) {
            return;
        }
        E1.x.c("CameraValidator", "Camera LensFacing verification failed, existing cameras: " + k6.c());
        throw new P(i6, e5);
    }
}
