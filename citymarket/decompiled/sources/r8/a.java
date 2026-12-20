package r8;

import aa.k;
import android.hardware.Camera;
import ha.f;
import java.util.Iterator;
import java.util.List;
import o9.o;

/* loaded from: classes3.dex */
public abstract class a {
    public static final List a(Camera.Parameters parameters, List list) {
        k.g(parameters, "receiver$0");
        k.g(list, "keys");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            List b10 = b(parameters, (String) it.next());
            if (b10 != null) {
                return b10;
            }
        }
        return o.h();
    }

    private static final List b(Camera.Parameters parameters, String str) {
        String str2 = parameters.get(str);
        if (str2 != null) {
            return new f(",").c(str2, 0);
        }
        return null;
    }
}
