package o9;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public abstract class w extends v {

    public static final class a implements ga.d {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Iterable f32182a;

        public a(Iterable iterable) {
            this.f32182a = iterable;
        }

        @Override // ga.d
        public Iterator iterator() {
            return this.f32182a.iterator();
        }
    }

    public static List A(List list, int i10) {
        int b10;
        aa.k.f(list, "<this>");
        if (i10 >= 0) {
            List list2 = list;
            b10 = ea.g.b(list.size() - i10, 0);
            return R(list2, b10);
        }
        throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
    }

    public static final Object B(Iterable iterable) {
        aa.k.f(iterable, "<this>");
        if (iterable instanceof List) {
            return C((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    public static Object C(List list) {
        aa.k.f(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(0);
    }

    public static Object D(List list) {
        aa.k.f(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public static final Appendable E(Iterable iterable, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, z9.l lVar) {
        aa.k.f(iterable, "<this>");
        aa.k.f(appendable, "buffer");
        aa.k.f(charSequence, "separator");
        aa.k.f(charSequence2, "prefix");
        aa.k.f(charSequence3, "postfix");
        aa.k.f(charSequence4, "truncated");
        appendable.append(charSequence2);
        int i11 = 0;
        for (Object obj : iterable) {
            i11++;
            if (i11 > 1) {
                appendable.append(charSequence);
            }
            if (i10 >= 0 && i11 > i10) {
                break;
            }
            ha.i.a(appendable, obj, lVar);
        }
        if (i10 >= 0 && i11 > i10) {
            appendable.append(charSequence4);
        }
        appendable.append(charSequence3);
        return appendable;
    }

    public static final String G(Iterable iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, z9.l lVar) {
        aa.k.f(iterable, "<this>");
        aa.k.f(charSequence, "separator");
        aa.k.f(charSequence2, "prefix");
        aa.k.f(charSequence3, "postfix");
        aa.k.f(charSequence4, "truncated");
        String sb2 = ((StringBuilder) E(iterable, new StringBuilder(), charSequence, charSequence2, charSequence3, i10, charSequence4, lVar)).toString();
        aa.k.e(sb2, "joinTo(StringBuilder(), …ed, transform).toString()");
        return sb2;
    }

    public static /* synthetic */ String H(Iterable iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, z9.l lVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = (i11 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence6 = (i11 & 4) == 0 ? charSequence3 : "";
        int i12 = (i11 & 8) != 0 ? -1 : i10;
        if ((i11 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i11 & 32) != 0) {
            lVar = null;
        }
        return G(iterable, charSequence, charSequence5, charSequence6, i12, charSequence7, lVar);
    }

    public static Object I(List list) {
        aa.k.f(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(o.i(list));
    }

    public static final Object J(Iterable iterable, Comparator comparator) {
        aa.k.f(iterable, "<this>");
        aa.k.f(comparator, "comparator");
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Object next = it.next();
        while (it.hasNext()) {
            Object next2 = it.next();
            if (comparator.compare(next, next2) < 0) {
                next = next2;
            }
        }
        return next;
    }

    public static List K(Collection collection, Iterable iterable) {
        aa.k.f(collection, "<this>");
        aa.k.f(iterable, "elements");
        if (!(iterable instanceof Collection)) {
            ArrayList arrayList = new ArrayList(collection);
            t.s(arrayList, iterable);
            return arrayList;
        }
        Collection collection2 = (Collection) iterable;
        ArrayList arrayList2 = new ArrayList(collection.size() + collection2.size());
        arrayList2.addAll(collection);
        arrayList2.addAll(collection2);
        return arrayList2;
    }

    public static List L(Collection collection, Object obj) {
        aa.k.f(collection, "<this>");
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(obj);
        return arrayList;
    }

    public static List M(Iterable iterable) {
        aa.k.f(iterable, "<this>");
        if ((iterable instanceof Collection) && ((Collection) iterable).size() <= 1) {
            return U(iterable);
        }
        List V = V(iterable);
        v.y(V);
        return V;
    }

    public static Object N(Iterable iterable) {
        aa.k.f(iterable, "<this>");
        if (iterable instanceof List) {
            return O((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        Object next = it.next();
        if (it.hasNext()) {
            throw new IllegalArgumentException("Collection has more than one element.");
        }
        return next;
    }

    public static final Object O(List list) {
        aa.k.f(list, "<this>");
        int size = list.size();
        if (size == 0) {
            throw new NoSuchElementException("List is empty.");
        }
        if (size == 1) {
            return list.get(0);
        }
        throw new IllegalArgumentException("List has more than one element.");
    }

    public static List P(Iterable iterable) {
        List b10;
        aa.k.f(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            List V = V(iterable);
            s.q(V);
            return V;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return U(iterable);
        }
        Object[] array = collection.toArray(new Comparable[0]);
        j.k((Comparable[]) array);
        b10 = j.b(array);
        return b10;
    }

    public static List Q(Iterable iterable, Comparator comparator) {
        List b10;
        aa.k.f(iterable, "<this>");
        aa.k.f(comparator, "comparator");
        if (!(iterable instanceof Collection)) {
            List V = V(iterable);
            s.r(V, comparator);
            return V;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return U(iterable);
        }
        Object[] array = collection.toArray(new Object[0]);
        j.l(array, comparator);
        b10 = j.b(array);
        return b10;
    }

    public static final List R(Iterable iterable, int i10) {
        aa.k.f(iterable, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
        }
        if (i10 == 0) {
            return o.h();
        }
        if (iterable instanceof Collection) {
            if (i10 >= ((Collection) iterable).size()) {
                return U(iterable);
            }
            if (i10 == 1) {
                return n.d(B(iterable));
            }
        }
        ArrayList arrayList = new ArrayList(i10);
        Iterator it = iterable.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            arrayList.add(it.next());
            i11++;
            if (i11 == i10) {
                break;
            }
        }
        return o.m(arrayList);
    }

    public static final Collection S(Iterable iterable, Collection collection) {
        aa.k.f(iterable, "<this>");
        aa.k.f(collection, FirebaseAnalytics.Param.DESTINATION);
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            collection.add(it.next());
        }
        return collection;
    }

    public static int[] T(Collection collection) {
        aa.k.f(collection, "<this>");
        int[] iArr = new int[collection.size()];
        Iterator it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            iArr[i10] = ((Number) it.next()).intValue();
            i10++;
        }
        return iArr;
    }

    public static List U(Iterable iterable) {
        aa.k.f(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return o.m(V(iterable));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return o.h();
        }
        if (size != 1) {
            return W(collection);
        }
        return n.d(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
    }

    public static final List V(Iterable iterable) {
        aa.k.f(iterable, "<this>");
        return iterable instanceof Collection ? W((Collection) iterable) : (List) S(iterable, new ArrayList());
    }

    public static List W(Collection collection) {
        aa.k.f(collection, "<this>");
        return new ArrayList(collection);
    }

    public static Set X(Iterable iterable) {
        Set b10;
        int a10;
        aa.k.f(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return k0.c((Set) S(iterable, new LinkedHashSet()));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            b10 = k0.b();
            return b10;
        }
        if (size == 1) {
            return j0.a(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
        }
        a10 = e0.a(collection.size());
        return (Set) S(iterable, new LinkedHashSet(a10));
    }

    public static List Y(Iterable iterable, Iterable iterable2) {
        aa.k.f(iterable, "<this>");
        aa.k.f(iterable2, "other");
        Iterator it = iterable.iterator();
        Iterator it2 = iterable2.iterator();
        ArrayList arrayList = new ArrayList(Math.min(p.p(iterable, 10), p.p(iterable2, 10)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList.add(n9.q.a(it.next(), it2.next()));
        }
        return arrayList;
    }

    public static ga.d z(Iterable iterable) {
        aa.k.f(iterable, "<this>");
        return new a(iterable);
    }
}
