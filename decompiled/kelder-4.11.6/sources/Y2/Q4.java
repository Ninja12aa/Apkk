package Y2;

import java.util.List;

/* loaded from: classes.dex */
public abstract class Q4 {
    public static x1.H a(List list) {
        long longValue;
        long longValue2;
        long longValue3;
        long longValue4;
        Object obj = list.get(0);
        if (obj instanceof Integer) {
            longValue = ((Number) obj).intValue();
        } else {
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlin.Long");
            longValue = ((Long) obj).longValue();
        }
        long j = longValue;
        Object obj2 = list.get(1);
        if (obj2 instanceof Integer) {
            longValue2 = ((Number) obj2).intValue();
        } else {
            kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.Long");
            longValue2 = ((Long) obj2).longValue();
        }
        long j6 = longValue2;
        Object obj3 = list.get(2);
        if (obj3 instanceof Integer) {
            longValue3 = ((Number) obj3).intValue();
        } else {
            kotlin.jvm.internal.l.d(obj3, "null cannot be cast to non-null type kotlin.Long");
            longValue3 = ((Long) obj3).longValue();
        }
        long j7 = longValue3;
        Object obj4 = list.get(3);
        if (obj4 instanceof Integer) {
            longValue4 = ((Number) obj4).intValue();
        } else {
            kotlin.jvm.internal.l.d(obj4, "null cannot be cast to non-null type kotlin.Long");
            longValue4 = ((Long) obj4).longValue();
        }
        return new x1.H(j, j6, j7, longValue4);
    }
}
