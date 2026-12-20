package c8;

import aa.k;
import android.hardware.Camera;
import c8.c;
import ea.g;
import java.util.Iterator;

/* loaded from: classes3.dex */
public abstract class d {
    public static final int a(c cVar) {
        ea.d i10;
        Object obj;
        k.g(cVar, "receiver$0");
        i10 = g.i(0, Camera.getNumberOfCameras());
        Iterator it = i10.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (k.a(cVar, a.a(((Number) obj).intValue()).c())) {
                break;
            }
        }
        Integer num = (Integer) obj;
        if (num != null) {
            return num.intValue();
        }
        throw new h8.a("Device has no camera for the desired lens position(s).", null, 2, null);
    }

    public static final c b(int i10) {
        if (i10 == 0) {
            return c.a.f5793a;
        }
        if (i10 == 1) {
            return c.C0103c.f5795a;
        }
        if (i10 == 2) {
            return c.b.f5794a;
        }
        throw new IllegalArgumentException("Lens position " + i10 + " is not supported.");
    }
}
