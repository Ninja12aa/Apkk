package Y2;

import java.util.List;

/* loaded from: classes.dex */
public abstract class R4 {
    public static x1.K a(List list) {
        x1.J j;
        int i5 = 0;
        Integer num = (Integer) list.get(0);
        x1.I i6 = null;
        if (num != null) {
            int intValue = num.intValue();
            x1.J.f12444T.getClass();
            x1.J[] values = x1.J.values();
            int length = values.length;
            for (int i7 = 0; i7 < length; i7++) {
                j = values[i7];
                if (j.f12446S == intValue) {
                    break;
                }
            }
        }
        j = null;
        Integer num2 = (Integer) list.get(1);
        if (num2 != null) {
            int intValue2 = num2.intValue();
            x1.I.f12441T.getClass();
            x1.I[] values2 = x1.I.values();
            int length2 = values2.length;
            while (true) {
                if (i5 >= length2) {
                    break;
                }
                x1.I i8 = values2[i5];
                if (i8.f12443S == intValue2) {
                    i6 = i8;
                    break;
                }
                i5++;
            }
        }
        Object obj = list.get(2);
        return new x1.K(j, i6, obj instanceof Integer ? Long.valueOf(((Number) obj).intValue()) : (Long) obj);
    }
}
