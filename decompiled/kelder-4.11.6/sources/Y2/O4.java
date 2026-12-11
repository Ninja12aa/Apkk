package Y2;

import java.util.List;
import x1.C1863j;

/* loaded from: classes.dex */
public abstract class O4 {
    public static C1863j a(List list) {
        int i5 = 0;
        Object obj = list.get(0);
        Long valueOf = obj instanceof Integer ? Long.valueOf(((Number) obj).intValue()) : (Long) obj;
        Integer num = (Integer) list.get(1);
        x1.a0 a0Var = null;
        if (num != null) {
            int intValue = num.intValue();
            x1.a0.f12500T.getClass();
            x1.a0[] values = x1.a0.values();
            int length = values.length;
            while (true) {
                if (i5 >= length) {
                    break;
                }
                x1.a0 a0Var2 = values[i5];
                if (a0Var2.f12503S == intValue) {
                    a0Var = a0Var2;
                    break;
                }
                i5++;
            }
        }
        return new C1863j(valueOf, a0Var);
    }
}
