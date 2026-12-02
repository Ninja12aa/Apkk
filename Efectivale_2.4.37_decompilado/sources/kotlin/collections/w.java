package kotlin.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.Sequence;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class w extends v {

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a implements Sequence {

        /* renamed from: a */
        final /* synthetic */ Iterable f13332a;

        public a(Iterable iterable) {
            this.f13332a = iterable;
        }

        @Override // kotlin.sequences.Sequence
        public Iterator iterator() {
            return this.f13332a.iterator();
        }
    }

    public static Sequence C(Iterable iterable) {
        s5.h.f(iterable, "<this>");
        return new a(iterable);
    }

    public static boolean D(Iterable iterable, Object obj) {
        s5.h.f(iterable, "<this>");
        if (iterable instanceof Collection) {
            return ((Collection) iterable).contains(obj);
        }
        if (H(iterable, obj) >= 0) {
            return true;
        }
        return false;
    }

    public static List E(List list, int i6) {
        s5.h.f(list, "<this>");
        if (i6 >= 0) {
            return R(list, v5.d.b(list.size() - i6, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i6 + " is less than zero.").toString());
    }

    public static final Object F(Iterable iterable) {
        s5.h.f(iterable, "<this>");
        if (iterable instanceof List) {
            return G((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    public static Object G(List list) {
        s5.h.f(list, "<this>");
        if (!list.isEmpty()) {
            return list.get(0);
        }
        throw new NoSuchElementException("List is empty.");
    }

    public static final int H(Iterable iterable, Object obj) {
        s5.h.f(iterable, "<this>");
        if (iterable instanceof List) {
            return ((List) iterable).indexOf(obj);
        }
        int i6 = 0;
        for (Object obj2 : iterable) {
            if (i6 < 0) {
                o.s();
            }
            if (s5.h.a(obj, obj2)) {
                return i6;
            }
            i6++;
        }
        return -1;
    }

    public static final Appendable I(Iterable iterable, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i6, CharSequence charSequence4, Function1 function1) {
        s5.h.f(iterable, "<this>");
        s5.h.f(appendable, "buffer");
        s5.h.f(charSequence, "separator");
        s5.h.f(charSequence2, "prefix");
        s5.h.f(charSequence3, "postfix");
        s5.h.f(charSequence4, "truncated");
        appendable.append(charSequence2);
        int i7 = 0;
        for (Object obj : iterable) {
            i7++;
            if (i7 > 1) {
                appendable.append(charSequence);
            }
            if (i6 >= 0 && i7 > i6) {
                break;
            }
            kotlin.text.l.a(appendable, obj, function1);
        }
        if (i6 >= 0 && i7 > i6) {
            appendable.append(charSequence4);
        }
        appendable.append(charSequence3);
        return appendable;
    }

    public static /* synthetic */ Appendable J(Iterable iterable, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i6, CharSequence charSequence4, Function1 function1, int i7, Object obj) {
        CharSequence charSequence5;
        CharSequence charSequence6;
        int i8;
        CharSequence charSequence7;
        Function1 function12;
        if ((i7 & 2) != 0) {
            charSequence5 = ", ";
        } else {
            charSequence5 = charSequence;
        }
        CharSequence charSequence8 = "";
        if ((i7 & 4) != 0) {
            charSequence6 = "";
        } else {
            charSequence6 = charSequence2;
        }
        if ((i7 & 8) == 0) {
            charSequence8 = charSequence3;
        }
        if ((i7 & 16) != 0) {
            i8 = -1;
        } else {
            i8 = i6;
        }
        if ((i7 & 32) != 0) {
            charSequence7 = "...";
        } else {
            charSequence7 = charSequence4;
        }
        if ((i7 & 64) != 0) {
            function12 = null;
        } else {
            function12 = function1;
        }
        return I(iterable, appendable, charSequence5, charSequence6, charSequence8, i8, charSequence7, function12);
    }

    public static final String K(Iterable iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i6, CharSequence charSequence4, Function1 function1) {
        s5.h.f(iterable, "<this>");
        s5.h.f(charSequence, "separator");
        s5.h.f(charSequence2, "prefix");
        s5.h.f(charSequence3, "postfix");
        s5.h.f(charSequence4, "truncated");
        return ((StringBuilder) I(iterable, new StringBuilder(), charSequence, charSequence2, charSequence3, i6, charSequence4, function1)).toString();
    }

    public static /* synthetic */ String L(Iterable iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i6, CharSequence charSequence4, Function1 function1, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i7 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i7 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i7 & 8) != 0) {
            i6 = -1;
        }
        if ((i7 & 16) != 0) {
            charSequence4 = "...";
        }
        if ((i7 & 32) != 0) {
            function1 = null;
        }
        CharSequence charSequence5 = charSequence4;
        Function1 function12 = function1;
        return K(iterable, charSequence, charSequence2, charSequence3, i6, charSequence5, function12);
    }

    public static Object M(List list) {
        s5.h.f(list, "<this>");
        if (!list.isEmpty()) {
            return list.get(o.l(list));
        }
        throw new NoSuchElementException("List is empty.");
    }

    public static List N(Collection collection, Iterable iterable) {
        s5.h.f(collection, "<this>");
        s5.h.f(iterable, "elements");
        if (iterable instanceof Collection) {
            Collection collection2 = (Collection) iterable;
            ArrayList arrayList = new ArrayList(collection.size() + collection2.size());
            arrayList.addAll(collection);
            arrayList.addAll(collection2);
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList(collection);
        t.w(arrayList2, iterable);
        return arrayList2;
    }

    public static List O(Collection collection, Object obj) {
        s5.h.f(collection, "<this>");
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(obj);
        return arrayList;
    }

    public static List P(Iterable iterable) {
        s5.h.f(iterable, "<this>");
        if ((iterable instanceof Collection) && ((Collection) iterable).size() <= 1) {
            return T(iterable);
        }
        List U = U(iterable);
        v.B(U);
        return U;
    }

    public static List Q(Iterable iterable, Comparator comparator) {
        s5.h.f(iterable, "<this>");
        s5.h.f(comparator, "comparator");
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            if (collection.size() <= 1) {
                return T(iterable);
            }
            Object[] array = collection.toArray(new Object[0]);
            j.o(array, comparator);
            return j.c(array);
        }
        List U = U(iterable);
        s.v(U, comparator);
        return U;
    }

    public static final List R(Iterable iterable, int i6) {
        s5.h.f(iterable, "<this>");
        if (i6 >= 0) {
            if (i6 == 0) {
                return o.j();
            }
            if (iterable instanceof Collection) {
                if (i6 >= ((Collection) iterable).size()) {
                    return T(iterable);
                }
                if (i6 == 1) {
                    return n.d(F(iterable));
                }
            }
            ArrayList arrayList = new ArrayList(i6);
            Iterator it = iterable.iterator();
            int i7 = 0;
            while (it.hasNext()) {
                arrayList.add(it.next());
                i7++;
                if (i7 == i6) {
                    break;
                }
            }
            return o.p(arrayList);
        }
        throw new IllegalArgumentException(("Requested element count " + i6 + " is less than zero.").toString());
    }

    public static final Collection S(Iterable iterable, Collection collection) {
        s5.h.f(iterable, "<this>");
        s5.h.f(collection, "destination");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            collection.add(it.next());
        }
        return collection;
    }

    public static List T(Iterable iterable) {
        Object next;
        s5.h.f(iterable, "<this>");
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size != 0) {
                if (size != 1) {
                    return V(collection);
                }
                if (iterable instanceof List) {
                    next = ((List) iterable).get(0);
                } else {
                    next = collection.iterator().next();
                }
                return n.d(next);
            }
            return o.j();
        }
        return o.p(U(iterable));
    }

    public static final List U(Iterable iterable) {
        s5.h.f(iterable, "<this>");
        if (iterable instanceof Collection) {
            return V((Collection) iterable);
        }
        return (List) S(iterable, new ArrayList());
    }

    public static List V(Collection collection) {
        s5.h.f(collection, "<this>");
        return new ArrayList(collection);
    }

    public static Set W(Iterable iterable) {
        s5.h.f(iterable, "<this>");
        if (iterable instanceof Collection) {
            return new LinkedHashSet((Collection) iterable);
        }
        return (Set) S(iterable, new LinkedHashSet());
    }

    public static Set X(Iterable iterable) {
        Object next;
        s5.h.f(iterable, "<this>");
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size != 0) {
                if (size != 1) {
                    return (Set) S(iterable, new LinkedHashSet(e0.a(collection.size())));
                }
                if (iterable instanceof List) {
                    next = ((List) iterable).get(0);
                } else {
                    next = collection.iterator().next();
                }
                return j0.a(next);
            }
            return k0.b();
        }
        return k0.c((Set) S(iterable, new LinkedHashSet()));
    }

    public static List Y(Iterable iterable, Iterable iterable2) {
        s5.h.f(iterable, "<this>");
        s5.h.f(iterable2, "other");
        Iterator it = iterable.iterator();
        Iterator it2 = iterable2.iterator();
        ArrayList arrayList = new ArrayList(Math.min(p.t(iterable, 10), p.t(iterable2, 10)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList.add(g5.o.a(it.next(), it2.next()));
        }
        return arrayList;
    }
}
