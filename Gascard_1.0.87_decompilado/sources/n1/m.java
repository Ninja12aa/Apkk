package n1;

import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final g f12137a;

    /* renamed from: b, reason: collision with root package name */
    public final long f12138b;

    /* renamed from: c, reason: collision with root package name */
    public final long f12139c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f12140d;

    public m(g gVar, long j, long j6, boolean z3) {
        this.f12137a = gVar;
        this.f12138b = j;
        this.f12139c = j6;
        this.f12140d = z3;
    }

    public static m a(Map map) {
        long j;
        long j6;
        if (map == null) {
            return new m(g.best, 0L, 5000L, false);
        }
        Integer num = (Integer) map.get("accuracy");
        Integer num2 = (Integer) map.get("distanceFilter");
        Integer num3 = (Integer) map.get("timeInterval");
        Boolean bool = (Boolean) map.get("useMSLAltitude");
        g gVar = g.best;
        boolean z3 = true;
        if (num != null) {
            int intValue = num.intValue();
            if (intValue != 0) {
                if (intValue != 1) {
                    if (intValue != 2) {
                        if (intValue != 3) {
                            if (intValue == 5) {
                                gVar = g.bestForNavigation;
                            }
                        } else {
                            gVar = g.high;
                        }
                    } else {
                        gVar = g.medium;
                    }
                } else {
                    gVar = g.low;
                }
            } else {
                gVar = g.lowest;
            }
        }
        g gVar2 = gVar;
        if (num2 != null) {
            j = num2.intValue();
        } else {
            j = 0;
        }
        long j7 = j;
        if (num3 != null) {
            j6 = num3.intValue();
        } else {
            j6 = 5000;
        }
        long j8 = j6;
        if (bool == null || !bool.booleanValue()) {
            z3 = false;
        }
        return new m(gVar2, j7, j8, z3);
    }
}
