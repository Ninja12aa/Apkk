package y7;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import org.apache.tika.utils.StringUtils;
import r2.AbstractC1198l;

/* loaded from: classes.dex */
public abstract class g extends m {
    public static boolean N(Collection collection, Object obj) {
        kotlin.jvm.internal.k.f(collection, "<this>");
        return collection.contains(obj);
    }

    public static ArrayList O(Collection collection) {
        kotlin.jvm.internal.k.f(collection, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collection) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static Object P(List list) {
        kotlin.jvm.internal.k.f(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(0);
    }

    public static Object Q(List list) {
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public static Object R(Set set) {
        kotlin.jvm.internal.k.f(set, "<this>");
        if (set instanceof List) {
            List list = (List) set;
            if (list.isEmpty()) {
                return null;
            }
            return list.get(0);
        }
        Iterator it = set.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static final void S(Iterable iterable, StringBuilder sb, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, I7.l lVar) {
        kotlin.jvm.internal.k.f(iterable, "<this>");
        sb.append(charSequence2);
        int i9 = 0;
        for (Object obj : iterable) {
            i9++;
            if (i9 > 1) {
                sb.append(charSequence);
            }
            P7.i.b(sb, obj, lVar);
        }
        sb.append(charSequence3);
    }

    public static String T(Iterable iterable, String str, String str2, String str3, I7.l lVar, int i9) {
        if ((i9 & 1) != 0) {
            str = ", ";
        }
        String str4 = str;
        String str5 = (i9 & 2) != 0 ? StringUtils.EMPTY : str2;
        String str6 = (i9 & 4) != 0 ? StringUtils.EMPTY : str3;
        if ((i9 & 32) != 0) {
            lVar = null;
        }
        kotlin.jvm.internal.k.f(iterable, "<this>");
        StringBuilder sb = new StringBuilder();
        S(iterable, sb, str4, str5, str6, "...", lVar);
        return sb.toString();
    }

    public static Object U(List list) {
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(h.J(list));
    }

    public static ArrayList V(ArrayList arrayList, Character ch) {
        ArrayList arrayList2 = new ArrayList(arrayList.size() + 1);
        arrayList2.addAll(arrayList);
        arrayList2.add(ch);
        return arrayList2;
    }

    public static ArrayList W(Collection collection, Iterable iterable) {
        kotlin.jvm.internal.k.f(collection, "<this>");
        if (!(iterable instanceof Collection)) {
            ArrayList arrayList = new ArrayList(collection);
            m.M(arrayList, iterable);
            return arrayList;
        }
        Collection collection2 = (Collection) iterable;
        ArrayList arrayList2 = new ArrayList(collection2.size() + collection.size());
        arrayList2.addAll(collection);
        arrayList2.addAll(collection2);
        return arrayList2;
    }

    public static List X(ArrayList arrayList, Comparator comparator) {
        if (arrayList.size() <= 1) {
            return c0(arrayList);
        }
        Object[] array = arrayList.toArray(new Object[0]);
        kotlin.jvm.internal.k.f(array, "<this>");
        if (array.length > 1) {
            Arrays.sort(array, comparator);
        }
        return f.y(array);
    }

    public static List Y(int i9, List list) {
        kotlin.jvm.internal.k.f(list, "<this>");
        if (i9 < 0) {
            throw new IllegalArgumentException(U4.e.g("Requested element count ", i9, " is less than zero.").toString());
        }
        o oVar = o.f17859a;
        if (i9 == 0) {
            return oVar;
        }
        if (i9 >= list.size()) {
            return c0(list);
        }
        if (i9 == 1) {
            return AbstractC1198l.m(P(list));
        }
        ArrayList arrayList = new ArrayList(i9);
        Iterator it = list.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            arrayList.add(it.next());
            i10++;
            if (i10 == i9) {
                break;
            }
        }
        int size = arrayList.size();
        return size != 0 ? size != 1 ? arrayList : AbstractC1198l.m(arrayList.get(0)) : oVar;
    }

    public static byte[] Z(ArrayList arrayList) {
        byte[] bArr = new byte[arrayList.size()];
        Iterator it = arrayList.iterator();
        int i9 = 0;
        while (it.hasNext()) {
            bArr[i9] = ((Number) it.next()).byteValue();
            i9++;
        }
        return bArr;
    }

    public static final void a0(Iterable iterable, AbstractCollection abstractCollection) {
        kotlin.jvm.internal.k.f(iterable, "<this>");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            abstractCollection.add(it.next());
        }
    }

    public static int[] b0(ArrayList arrayList) {
        int[] iArr = new int[arrayList.size()];
        Iterator it = arrayList.iterator();
        int i9 = 0;
        while (it.hasNext()) {
            iArr[i9] = ((Number) it.next()).intValue();
            i9++;
        }
        return iArr;
    }

    public static List c0(Iterable iterable) {
        kotlin.jvm.internal.k.f(iterable, "<this>");
        boolean z8 = iterable instanceof Collection;
        o oVar = o.f17859a;
        if (!z8) {
            List f02 = f0(iterable);
            ArrayList arrayList = (ArrayList) f02;
            int size = arrayList.size();
            return size != 0 ? size != 1 ? f02 : AbstractC1198l.m(arrayList.get(0)) : oVar;
        }
        Collection collection = (Collection) iterable;
        int size2 = collection.size();
        if (size2 == 0) {
            return oVar;
        }
        if (size2 != 1) {
            return e0(collection);
        }
        return AbstractC1198l.m(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
    }

    public static long[] d0(List list) {
        kotlin.jvm.internal.k.f(list, "<this>");
        long[] jArr = new long[list.size()];
        Iterator it = list.iterator();
        int i9 = 0;
        while (it.hasNext()) {
            jArr[i9] = ((Number) it.next()).longValue();
            i9++;
        }
        return jArr;
    }

    public static ArrayList e0(Collection collection) {
        kotlin.jvm.internal.k.f(collection, "<this>");
        return new ArrayList(collection);
    }

    public static final List f0(Iterable iterable) {
        kotlin.jvm.internal.k.f(iterable, "<this>");
        if (iterable instanceof Collection) {
            return e0((Collection) iterable);
        }
        ArrayList arrayList = new ArrayList();
        a0(iterable, arrayList);
        return arrayList;
    }

    public static Set g0(Collection collection) {
        kotlin.jvm.internal.k.f(collection, "<this>");
        q qVar = q.f17861a;
        int size = collection.size();
        if (size == 0) {
            return qVar;
        }
        if (size != 1) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(s.D(collection.size()));
            a0(collection, linkedHashSet);
            return linkedHashSet;
        }
        Set singleton = Collections.singleton(collection instanceof List ? ((List) collection).get(0) : collection.iterator().next());
        kotlin.jvm.internal.k.e(singleton, "singleton(...)");
        return singleton;
    }
}
