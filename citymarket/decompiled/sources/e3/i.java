package e3;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class i {
    public static h a(b0 b0Var, String str, boolean z10) {
        d e10;
        String c10 = c(str);
        h l10 = b0Var.l(c10);
        if (l10 == null) {
            l10 = d(b0Var.getParent().E(), c10);
        }
        return (l10 == null && z10 && (e10 = u3.g0.f34456a.getDefinition().e(c10)) != null) ? new h(e10) : l10;
    }

    public static h b(List list, String str) {
        return d(list, c(str));
    }

    public static String c(String str) {
        if (str == null) {
            return str;
        }
        String trim = str.trim();
        return trim.startsWith("&") ? trim.substring(1) : trim;
    }

    private static h d(List list, String str) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            h hVar = (h) it.next();
            if (hVar.getName().equalsIgnoreCase(str)) {
                return hVar;
            }
        }
        return null;
    }
}
