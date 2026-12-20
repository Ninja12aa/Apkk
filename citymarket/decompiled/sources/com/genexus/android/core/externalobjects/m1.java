package com.genexus.android.core.externalobjects;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
abstract class m1 {
    public static String a(x2.b bVar, List list) {
        String str = (String) list.get(0);
        String[] strArr = new String[9];
        Arrays.fill(strArr, "");
        for (int i10 = 1; i10 < bVar.p().c().size() && i10 < list.size(); i10++) {
            strArr[i10 - 1] = c(bVar.p().a1(i10), (String) list.get(i10));
        }
        return h2.d0.format(str, strArr[0], strArr[1], strArr[2], strArr[3], strArr[4], strArr[5], strArr[6], strArr[7], strArr[8]);
    }

    public static String b(x2.b bVar, String str, Integer num, Integer num2) {
        BigDecimal d10;
        if (num == null || (d10 = u3.g0.f34473r.d(str)) == null) {
            return c(bVar.p().a1(0), str);
        }
        if (num2 == null) {
            num2 = 0;
        }
        return h2.d0.str(d10, num.intValue(), num2.intValue());
    }

    private static String c(e3.b bVar, String str) {
        e3.h d10 = bVar.d();
        return (d10 == null || str == null) ? str : y3.l0.d(str, d10).toString();
    }
}
