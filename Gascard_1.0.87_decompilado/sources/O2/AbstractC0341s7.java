package O2;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.s7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0341s7 {
    public static boolean a(Object obj, Object obj2) {
        int nextInt;
        int nextInt2;
        if ((obj instanceof byte[]) && (obj2 instanceof byte[])) {
            return Arrays.equals((byte[]) obj, (byte[]) obj2);
        }
        if ((obj instanceof int[]) && (obj2 instanceof int[])) {
            return Arrays.equals((int[]) obj, (int[]) obj2);
        }
        if ((obj instanceof long[]) && (obj2 instanceof long[])) {
            return Arrays.equals((long[]) obj, (long[]) obj2);
        }
        if ((obj instanceof double[]) && (obj2 instanceof double[])) {
            return Arrays.equals((double[]) obj, (double[]) obj2);
        }
        if ((obj instanceof Object[]) && (obj2 instanceof Object[])) {
            Object[] objArr = (Object[]) obj;
            Object[] objArr2 = (Object[]) obj2;
            if (objArr.length == objArr2.length) {
                Iterable dVar = new L5.d(0, objArr.length - 1, 1);
                if (!(dVar instanceof Collection) || !((Collection) dVar).isEmpty()) {
                    Iterator it = dVar.iterator();
                    do {
                        L5.b bVar = (L5.b) it;
                        if (bVar.f1941Q) {
                            nextInt2 = bVar.nextInt();
                        }
                    } while (a(objArr[nextInt2], objArr2[nextInt2]));
                }
                return true;
            }
            return false;
        }
        if ((obj instanceof List) && (obj2 instanceof List)) {
            List list = (List) obj;
            List list2 = (List) obj2;
            if (list.size() == list2.size()) {
                Iterable dVar2 = new L5.d(0, ((Collection) obj).size() - 1, 1);
                if (!(dVar2 instanceof Collection) || !((Collection) dVar2).isEmpty()) {
                    Iterator it2 = dVar2.iterator();
                    do {
                        L5.b bVar2 = (L5.b) it2;
                        if (bVar2.f1941Q) {
                            nextInt = bVar2.nextInt();
                        }
                    } while (a(list.get(nextInt), list2.get(nextInt)));
                }
                return true;
            }
            return false;
        }
        if ((obj instanceof Map) && (obj2 instanceof Map)) {
            Map map = (Map) obj;
            Map map2 = (Map) obj2;
            if (map.size() == map2.size()) {
                if (!map.isEmpty()) {
                    for (Map.Entry entry : map.entrySet()) {
                        if (map2.containsKey(entry.getKey()) && a(entry.getValue(), map2.get(entry.getKey()))) {
                        }
                    }
                }
                return true;
            }
            return false;
        }
        return G5.i.a(obj, obj2);
    }
}
