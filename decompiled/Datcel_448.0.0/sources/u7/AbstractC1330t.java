package u7;

import java.util.HashMap;
import x7.C1498g;
import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* renamed from: u7.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC1330t {
    public static int a(int i9, int i10, String str) {
        return (str.hashCode() + i9) * i10;
    }

    public static String b(String str, int i9, String str2, int i10, String str3) {
        return str + i9 + str2 + i10 + str3;
    }

    public static String c(String str, String str2) {
        return str + str2;
    }

    public static String d(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String e(String str, String str2, String str3, String str4) {
        return str + str2 + str3 + str4;
    }

    public static StringBuilder f(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        sb.append(str5);
        return sb;
    }

    public static void g(int i9, int i10, int i11, int i12, int i13) {
        AbstractC1527v.F(i9);
        AbstractC1527v.F(i10);
        AbstractC1527v.F(i11);
        AbstractC1527v.F(i12);
        AbstractC1527v.F(i13);
    }

    public static void h(int i9, HashMap hashMap, String str, int i10, String str2) {
        hashMap.put(str, Integer.valueOf(i9));
        hashMap.put(str2, Integer.valueOf(i10));
    }

    public static void i(String str, int i9, String str2) {
        AbstractC1506a.A(str2, str + i9);
    }

    public static void j(String str, String str2, String str3) {
        AbstractC1506a.A(str3, str + str2);
    }

    public static void k(String str, String str2, String str3, String str4, Object obj) {
        C1317g.l(str4, obj, C1498g.a(p8.a.e(new C1311a(str, str2, str3))));
    }
}
