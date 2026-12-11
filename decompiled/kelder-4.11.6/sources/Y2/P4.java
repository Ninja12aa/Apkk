package Y2;

import B.C0033v;
import B.C0036y;
import X2.AbstractC0239e4;
import android.hardware.camera2.CameraCharacteristics;
import android.os.Trace;
import java.util.ArrayList;
import java.util.Iterator;
import u.C1751C;

/* loaded from: classes.dex */
public abstract class P4 {
    public static int a(C0033v c0033v, U.h cameraProvider) {
        J3.c x6;
        kotlin.jvm.internal.l.f(cameraProvider, "cameraProvider");
        Trace.beginSection(AbstractC0239e4.d("CX:getAvailableCameraInfos"));
        try {
            ArrayList arrayList = new ArrayList();
            C0036y c0036y = cameraProvider.f3128e;
            kotlin.jvm.internal.l.c(c0036y);
            Iterator it = c0036y.f309a.r().iterator();
            while (it.hasNext()) {
                D.D k6 = ((D.F) it.next()).k();
                kotlin.jvm.internal.l.e(k6, "camera.cameraInfo");
                arrayList.add(k6);
            }
            Trace.endSection();
            D.D d4 = (D.D) G4.k.n(c0033v.a(arrayList));
            if (d4 == null || (x6 = J3.c.x(d4)) == null) {
                return 0;
            }
            Integer num = (Integer) ((C1751C) x6.f2167T).f11849b.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
            if (num != null) {
                return num.intValue();
            }
            return 0;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }
}
