package A;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.util.Log;
import androidx.camera.camera2.compat.quirk.FlashAvailabilityBufferUnderflowQuirk;
import androidx.camera.camera2.impl.C1306c;
import androidx.camera.camera2.impl.InterfaceC1334q;
import androidx.camera.core.h0;
import java.nio.BufferUnderflowException;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: A.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FlashAvailabilityChecker.kt */
/* JADX INFO: loaded from: classes.dex */
public final class C0528m {
    public static boolean a(InterfaceC1334q interfaceC1334q) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(interfaceC1334q, "<this>");
        try {
            androidx.camera.camera2.pipe.g f12302c = interfaceC1334q.getF12302c();
            CameraCharacteristics.Key FLASH_INFO_AVAILABLE = CameraCharacteristics.FLASH_INFO_AVAILABLE;
            Intrinsics.checkNotNullExpressionValue(FLASH_INFO_AVAILABLE, "FLASH_INFO_AVAILABLE");
            bool = (Boolean) f12302c.l0(FLASH_INFO_AVAILABLE);
        } catch (BufferUnderflowException e10) {
            p396z.c.f38130a.getClass();
            if (p396z.c.a(FlashAvailabilityBufferUnderflowQuirk.class) != null) {
                String str = C1306c.f12063a;
                if (h0.e(3, "CXCP")) {
                    Log.d(C1306c.f12063a, "Device is known to throw an exception while checking flash availability. Flash is not available. [Manufacturer: " + Build.MANUFACTURER + ", Model: " + Build.MODEL + ", API Level: " + Build.VERSION.SDK_INT + "].");
                }
            } else {
                String str2 = C1306c.f12063a;
                if (h0.e(6, "CXCP")) {
                    Log.e(C1306c.f12063a, "Exception thrown while checking for flash availability on device not known to throw exceptions during this check. Please file an issue at https://issuetracker.google.com/issues/new?component=618491&template=1257717 with this error message [Manufacturer: " + Build.MANUFACTURER + ", Model: " + Build.MODEL + ", API Level: " + Build.VERSION.SDK_INT + "]. Flash is not available.", e10);
                }
            }
            bool = Boolean.FALSE;
        }
        if (bool == null) {
            String str3 = C1306c.f12063a;
            if (h0.e(5, "CXCP")) {
                Log.w(C1306c.f12063a, "Characteristics did not contain key FLASH_INFO_AVAILABLE. Flash is not available.");
            }
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }
}
