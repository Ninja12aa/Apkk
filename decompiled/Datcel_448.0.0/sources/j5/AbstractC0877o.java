package j5;

import B2.v;
import g5.C0764g;
import g5.I;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.regex.Pattern;
import o5.s;
import org.apache.tika.utils.StringUtils;
import r2.AbstractC1195i;
import r2.AbstractC1198l;

/* renamed from: j5.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0877o {

    /* renamed from: a, reason: collision with root package name */
    public static final Pattern f13404a = Pattern.compile("[\\[\\]\\.#$]");

    /* renamed from: b, reason: collision with root package name */
    public static final Pattern f13405b = Pattern.compile("[\\[\\]\\.#\\$\\/\\u0000-\\u001F\\u007F]");

    public static TreeMap a(C0764g c0764g, Map map) {
        TreeMap treeMap = new TreeMap();
        for (Map.Entry entry : map.entrySet()) {
            C0764g c0764g2 = new C0764g((String) entry.getKey());
            Object value = entry.getValue();
            new I(c0764g.k(c0764g2)).g(value);
            String str = !c0764g2.isEmpty() ? c0764g2.y().f14664a : StringUtils.EMPTY;
            if (str.equals(".sv") || str.equals(".value")) {
                throw new b5.d("Path '" + c0764g2 + "' contains disallowed child name: " + str);
            }
            s u6 = str.equals(".priority") ? AbstractC1198l.u(c0764g2, value) : AbstractC1195i.a(value, o5.k.f14683e);
            e(value);
            treeMap.put(c0764g2, u6);
        }
        C0764g c0764g3 = null;
        for (C0764g c0764g4 : treeMap.keySet()) {
            AbstractC0876n.c(c0764g3 == null || c0764g3.compareTo(c0764g4) < 0);
            if (c0764g3 != null && c0764g3.x(c0764g4)) {
                throw new b5.d("Path '" + c0764g3 + "' is an ancestor of '" + c0764g4 + "' in an update.");
            }
            c0764g3 = c0764g4;
        }
        return treeMap;
    }

    public static void b(String str) {
        if (str != null && !str.equals(".info") && f13405b.matcher(str).find() && !str.equals("[MAX_KEY]") && !str.equals("[MIN_NAME]")) {
            throw new b5.d(v.k("Invalid key: ", str, ". Keys must not contain '/', '.', '#', '$', '[', or ']'"));
        }
    }

    public static void c(String str) {
        if (f13404a.matcher(str).find()) {
            throw new b5.d(v.k("Invalid Firebase Database path: ", str, ". Firebase Database paths must not contain '.', '#', '$', '[', or ']'"));
        }
    }

    public static void d(String str) {
        if (str.startsWith(".info")) {
            c(str.substring(5));
        } else if (str.startsWith("/.info")) {
            c(str.substring(6));
        } else {
            c(str);
        }
    }

    public static void e(Object obj) {
        if (!(obj instanceof Map)) {
            if (obj instanceof List) {
                Iterator it = ((List) obj).iterator();
                while (it.hasNext()) {
                    e(it.next());
                }
                return;
            } else {
                if ((obj instanceof Double) || (obj instanceof Float)) {
                    double doubleValue = ((Double) obj).doubleValue();
                    if (Double.isInfinite(doubleValue) || Double.isNaN(doubleValue)) {
                        throw new b5.d("Invalid value: Value cannot be NaN, Inf or -Inf.");
                    }
                    return;
                }
                return;
            }
        }
        Map map = (Map) obj;
        if (map.containsKey(".sv")) {
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (str == null || str.length() <= 0 || !(str.equals(".value") || str.equals(".priority") || (!str.startsWith(".") && !f13405b.matcher(str).find()))) {
                throw new b5.d(v.k("Invalid key: ", str, ". Keys must not contain '/', '.', '#', '$', '[', or ']'"));
            }
            e(entry.getValue());
        }
    }

    public static void f(C0764g c0764g) {
        o5.c z8 = c0764g.z();
        if (z8 == null || !z8.f14664a.startsWith(".")) {
            return;
        }
        throw new b5.d("Invalid write location: " + c0764g.toString());
    }
}
