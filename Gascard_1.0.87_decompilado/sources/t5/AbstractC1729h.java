package t5;

import B.AbstractC0025m0;
import O2.AbstractC0359u5;
import O2.U7;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* renamed from: t5.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1729h extends AbstractC1735n {
    public static Set A(Iterable iterable) {
        Object next;
        G5.i.f("<this>", iterable);
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size != 0) {
                if (size != 1) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet(s.c(collection.size()));
                    w(iterable, linkedHashSet);
                    return linkedHashSet;
                }
                if (iterable instanceof List) {
                    next = ((List) iterable).get(0);
                } else {
                    next = collection.iterator().next();
                }
                Set singleton = Collections.singleton(next);
                G5.i.e("singleton(...)", singleton);
                return singleton;
            }
        } else {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            w(iterable, linkedHashSet2);
            int size2 = linkedHashSet2.size();
            if (size2 != 0) {
                if (size2 != 1) {
                    return linkedHashSet2;
                }
                Set singleton2 = Collections.singleton(linkedHashSet2.iterator().next());
                G5.i.e("singleton(...)", singleton2);
                return singleton2;
            }
        }
        return r.f13080H;
    }

    public static final int j(u uVar, int i6) {
        if (i6 >= 0 && i6 <= AbstractC1730i.c(uVar)) {
            return AbstractC1730i.c(uVar) - i6;
        }
        StringBuilder p6 = AbstractC0025m0.p("Element index ", i6, " must be in range [");
        p6.append(new L5.d(0, AbstractC1730i.c(uVar), 1));
        p6.append("].");
        throw new IndexOutOfBoundsException(p6.toString());
    }

    public static final int k(u uVar, int i6) {
        if (i6 >= 0 && i6 <= uVar.d()) {
            return uVar.d() - i6;
        }
        StringBuilder p6 = AbstractC0025m0.p("Position index ", i6, " must be in range [");
        p6.append(new L5.d(0, uVar.d(), 1));
        p6.append("].");
        throw new IndexOutOfBoundsException(p6.toString());
    }

    public static boolean l(Collection collection, Object obj) {
        G5.i.f("<this>", collection);
        return collection.contains(obj);
    }

    public static List m(Iterable iterable, int i6) {
        ArrayList arrayList;
        Object obj;
        G5.i.f("<this>", iterable);
        if (i6 >= 0) {
            if (i6 == 0) {
                return x(iterable);
            }
            boolean z3 = iterable instanceof Collection;
            p pVar = p.f13078H;
            if (z3) {
                int size = ((Collection) iterable).size() - i6;
                if (size <= 0) {
                    return pVar;
                }
                if (size == 1) {
                    if (iterable instanceof List) {
                        obj = r((List) iterable);
                    } else {
                        Iterator it = iterable.iterator();
                        if (it.hasNext()) {
                            Object next = it.next();
                            while (it.hasNext()) {
                                next = it.next();
                            }
                            obj = next;
                        } else {
                            throw new NoSuchElementException("Collection is empty.");
                        }
                    }
                    return U7.a(obj);
                }
                arrayList = new ArrayList(size);
                if (iterable instanceof List) {
                    if (iterable instanceof RandomAccess) {
                        List list = (List) iterable;
                        int size2 = list.size();
                        while (i6 < size2) {
                            arrayList.add(list.get(i6));
                            i6++;
                        }
                    } else {
                        ListIterator listIterator = ((List) iterable).listIterator(i6);
                        while (listIterator.hasNext()) {
                            arrayList.add(listIterator.next());
                        }
                    }
                    return arrayList;
                }
            } else {
                arrayList = new ArrayList();
            }
            int i7 = 0;
            for (Object obj2 : iterable) {
                if (i7 >= i6) {
                    arrayList.add(obj2);
                } else {
                    i7++;
                }
            }
            int size3 = arrayList.size();
            if (size3 != 0) {
                if (size3 != 1) {
                    return arrayList;
                }
                return U7.a(arrayList.get(0));
            }
            return pVar;
        }
        throw new IllegalArgumentException(AbstractC0025m0.k("Requested element count ", i6, " is less than zero.").toString());
    }

    public static Object n(List list) {
        G5.i.f("<this>", list);
        if (!list.isEmpty()) {
            return list.get(0);
        }
        throw new NoSuchElementException("List is empty.");
    }

    public static Object o(List list) {
        G5.i.f("<this>", list);
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public static final void p(Iterable iterable, StringBuilder sb, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, Function1 function1) {
        G5.i.f("<this>", iterable);
        sb.append(charSequence2);
        int i6 = 0;
        for (Object obj : iterable) {
            i6++;
            if (i6 > 1) {
                sb.append(charSequence);
            }
            AbstractC0359u5.a(sb, obj, function1);
        }
        sb.append(charSequence3);
    }

    public static String q(Collection collection, String str, String str2, String str3, Function1 function1, int i6) {
        String str4;
        String str5;
        if ((i6 & 1) != 0) {
            str = ", ";
        }
        String str6 = str;
        if ((i6 & 2) != 0) {
            str4 = "";
        } else {
            str4 = str2;
        }
        if ((i6 & 4) != 0) {
            str5 = "";
        } else {
            str5 = str3;
        }
        if ((i6 & 32) != 0) {
            function1 = null;
        }
        G5.i.f("<this>", collection);
        StringBuilder sb = new StringBuilder();
        p(collection, sb, str6, str4, str5, "...", function1);
        return sb.toString();
    }

    public static Object r(List list) {
        G5.i.f("<this>", list);
        if (!list.isEmpty()) {
            return list.get(AbstractC1730i.c(list));
        }
        throw new NoSuchElementException("List is empty.");
    }

    public static Object s(ArrayList arrayList) {
        G5.i.f("<this>", arrayList);
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList.get(arrayList.size() - 1);
    }

    public static ArrayList t(Collection collection, Iterable iterable) {
        if (iterable instanceof Collection) {
            Collection collection2 = (Collection) iterable;
            ArrayList arrayList = new ArrayList(collection2.size() + collection.size());
            arrayList.addAll(collection);
            arrayList.addAll(collection2);
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList(collection);
        AbstractC1735n.h(iterable, arrayList2);
        return arrayList2;
    }

    public static ArrayList u(List list, Object obj) {
        G5.i.f("<this>", list);
        ArrayList arrayList = new ArrayList(list.size() + 1);
        arrayList.addAll(list);
        arrayList.add(obj);
        return arrayList;
    }

    public static List v(Iterable iterable, Comparator comparator) {
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return x(iterable);
        }
        Object[] array = collection.toArray(new Object[0]);
        G5.i.f("<this>", array);
        if (array.length > 1) {
            Arrays.sort(array, comparator);
        }
        return AbstractC1728g.a(array);
    }

    public static final void w(Iterable iterable, AbstractCollection abstractCollection) {
        G5.i.f("<this>", iterable);
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            abstractCollection.add(it.next());
        }
    }

    public static List x(Iterable iterable) {
        ArrayList arrayList;
        Object next;
        G5.i.f("<this>", iterable);
        boolean z3 = iterable instanceof Collection;
        p pVar = p.f13078H;
        if (z3) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size != 0) {
                if (size != 1) {
                    return y(collection);
                }
                if (iterable instanceof List) {
                    next = ((List) iterable).get(0);
                } else {
                    next = collection.iterator().next();
                }
                return U7.a(next);
            }
            return pVar;
        }
        if (z3) {
            arrayList = y((Collection) iterable);
        } else {
            ArrayList arrayList2 = new ArrayList();
            w(iterable, arrayList2);
            arrayList = arrayList2;
        }
        int size2 = arrayList.size();
        if (size2 != 0) {
            if (size2 != 1) {
                return arrayList;
            }
            return U7.a(arrayList.get(0));
        }
        return pVar;
    }

    public static ArrayList y(Collection collection) {
        G5.i.f("<this>", collection);
        return new ArrayList(collection);
    }

    public static Set z(Iterable iterable) {
        G5.i.f("<this>", iterable);
        if (iterable instanceof Collection) {
            return new LinkedHashSet((Collection) iterable);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        w(iterable, linkedHashSet);
        return linkedHashSet;
    }
}
