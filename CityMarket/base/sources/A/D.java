package A;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.compat.quirk.StillCaptureFlashStopRepeatingQuirk;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StillCaptureFlow.kt */
/* JADX INFO: loaded from: classes.dex */
public final class D {
    public static final boolean a(@NotNull List<androidx.camera.camera2.pipe.t> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        p396z.c.f38130a.getClass();
        if (((StillCaptureFlashStopRepeatingQuirk) p396z.c.a(StillCaptureFlashStopRepeatingQuirk.class)) == null) {
            return false;
        }
        boolean z10 = false;
        boolean z11 = false;
        for (androidx.camera.camera2.pipe.t tVar : list) {
            E.N n10 = tVar.f13406e;
            if (n10 != null && n10.f1348a == 2) {
                z10 = true;
            }
            CaptureRequest.Key key = CaptureRequest.CONTROL_AE_MODE;
            Intrinsics.checkNotNullExpressionValue(key, "CONTROL_AE_MODE");
            Intrinsics.checkNotNullParameter(key, "key");
            Integer num = (Integer) tVar.f13403b.get(key);
            if ((num != null && num.intValue() == 2) || (num != null && num.intValue() == 3)) {
                z11 = true;
            }
        }
        return z10 && z11;
    }
}
