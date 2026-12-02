package N;

import A.j;
import B.w0;
import H.C0090n0;
import H.C0099s0;
import H.C0111y0;
import H.S;
import H.Y;
import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.internal.compat.quirk.Preview3AThreadCrashQuirk;
import androidx.camera.camera2.internal.compat.quirk.StillCaptureFlashStopRepeatingQuirk;
import androidx.camera.camera2.internal.compat.quirk.TorchIsClosedAfterImageCapturingQuirk;
import androidx.camera.core.internal.compat.quirk.SurfaceOrderQuirk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import t.C1688a;
import x.AbstractC1880a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f2191a;

    public b(C0111y0 c0111y0) {
        this.f2191a = c0111y0.a(Preview3AThreadCrashQuirk.class);
    }

    public static S a(S s6) {
        w0 w0Var = new w0();
        w0Var.f325H = s6.f1221c;
        Iterator it = Collections.unmodifiableList(s6.f1219a).iterator();
        while (it.hasNext()) {
            ((HashSet) w0Var.f327M).add((Y) it.next());
        }
        w0Var.c(s6.f1220b);
        C0090n0 k6 = C0090n0.k();
        k6.r(C1688a.Y(CaptureRequest.FLASH_MODE), 0);
        w0Var.c(new j(0, C0099s0.c(k6)));
        return w0Var.d();
    }

    public boolean b(ArrayList arrayList, boolean z3) {
        if (this.f2191a && z3) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Integer num = (Integer) ((CaptureRequest) it.next()).get(CaptureRequest.FLASH_MODE);
                if (num != null && num.intValue() == 2) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public boolean c(ArrayList arrayList, boolean z3) {
        if (this.f2191a && z3) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                int intValue = ((Integer) ((CaptureRequest) it.next()).get(CaptureRequest.CONTROL_AE_MODE)).intValue();
                if (intValue == 2 || intValue == 3) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public b(int i6) {
        switch (i6) {
            case 2:
                this.f2191a = ((StillCaptureFlashStopRepeatingQuirk) AbstractC1880a.f13997a.b(StillCaptureFlashStopRepeatingQuirk.class)) != null;
                return;
            case 3:
                this.f2191a = AbstractC1880a.f13997a.b(TorchIsClosedAfterImageCapturingQuirk.class) != null;
                return;
            default:
                this.f2191a = M.a.f1955a.b(SurfaceOrderQuirk.class) != null;
                return;
        }
    }
}
