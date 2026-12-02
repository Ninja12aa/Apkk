package O2;

import f5.EnumC0992o;
import s5.C1677e;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class E5 {
    public static final String a(EnumC0992o enumC0992o) {
        G5.i.f("<this>", enumC0992o);
        int i6 = T4.a.f4260a[enumC0992o.ordinal()];
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    if (i6 == 4) {
                        return "LANDSCAPE_RIGHT";
                    }
                    throw new C1677e();
                }
                return "LANDSCAPE_LEFT";
            }
            return "PORTRAIT_DOWN";
        }
        return "PORTRAIT_UP";
    }
}
