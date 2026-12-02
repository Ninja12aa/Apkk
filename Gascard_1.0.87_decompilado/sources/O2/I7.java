package O2;

import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import s5.AbstractC1675c;
import s5.C1677e;
import s5.C1682j;
import s5.C1684l;
import s5.EnumC1676d;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class I7 {
    /* JADX WARN: Type inference failed for: r2v4, types: [s5.i, java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r2v6, types: [s5.o, java.lang.Object, kotlin.Lazy] */
    public static Lazy a(EnumC1676d enumC1676d, Function0 function0) {
        C1684l c1684l = C1684l.f12851a;
        G5.i.f("mode", enumC1676d);
        G5.i.f("initializer", function0);
        int i6 = AbstractC1675c.f12838a[enumC1676d.ordinal()];
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 == 3) {
                    ?? obj = new Object();
                    obj.f12853H = function0;
                    obj.f12854L = c1684l;
                    return obj;
                }
                throw new C1677e();
            }
            ?? obj2 = new Object();
            obj2.f12843H = function0;
            obj2.f12844L = c1684l;
            return obj2;
        }
        return new C1682j(function0);
    }

    public static C1682j b(Function0 function0) {
        G5.i.f("initializer", function0);
        return new C1682j(function0);
    }
}
