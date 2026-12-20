package x3;

import e3.t0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import u3.g0;

/* loaded from: classes.dex */
public abstract class m {
    public static String a(List list, String str) {
        if (list != null) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                e3.x xVar = (e3.x) list.get(i10);
                if (xVar.b().equalsIgnoreCase(str)) {
                    return xVar.a();
                }
            }
        }
        return str;
    }

    public static List b(Map map, t0 t0Var) {
        ArrayList arrayList = new ArrayList();
        Iterator it = t0Var.f27214c.o1().iterator();
        while (it.hasNext()) {
            String str = (String) map.get(((e3.h) it.next()).getName());
            if (str != null && str.length() > 0) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    public static String c(String str, String str2) {
        if (str.length() != 0 && str2.length() != 0) {
            for (String str3 : g0.f34473r.c(str, '&')) {
                String[] c10 = g0.f34473r.c(str3, '=');
                if (c10.length > 1 && c10[0].equalsIgnoreCase(str2)) {
                    return g0.f34461f.h(c10[1]);
                }
            }
        }
        return "";
    }
}
