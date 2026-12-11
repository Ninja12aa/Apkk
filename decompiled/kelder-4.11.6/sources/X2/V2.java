package X2;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1106l;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.E5;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class V2 {
    public static String a(E5 e52) {
        Iterator it = e52.iterator();
        float f6 = 0.0f;
        String str = "und";
        while (it.hasNext()) {
            C1106l c1106l = (C1106l) it.next();
            if (f6 < c1106l.o()) {
                f6 = c1106l.o();
                str = c1106l.p();
            }
        }
        return str;
    }
}
