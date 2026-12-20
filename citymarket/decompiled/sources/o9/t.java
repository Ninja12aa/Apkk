package o9;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public abstract class t extends s {
    public static boolean s(Collection collection, Iterable iterable) {
        aa.k.f(collection, "<this>");
        aa.k.f(iterable, "elements");
        if (iterable instanceof Collection) {
            return collection.addAll((Collection) iterable);
        }
        Iterator it = iterable.iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            if (collection.add(it.next())) {
                z10 = true;
            }
        }
        return z10;
    }

    public static boolean t(Collection collection, Object[] objArr) {
        List b10;
        aa.k.f(collection, "<this>");
        aa.k.f(objArr, "elements");
        b10 = j.b(objArr);
        return collection.addAll(b10);
    }

    private static final boolean u(Iterable iterable, z9.l lVar, boolean z10) {
        Iterator it = iterable.iterator();
        boolean z11 = false;
        while (it.hasNext()) {
            if (((Boolean) lVar.j(it.next())).booleanValue() == z10) {
                it.remove();
                z11 = true;
            }
        }
        return z11;
    }

    private static final boolean v(List list, z9.l lVar, boolean z10) {
        if (!(list instanceof RandomAccess)) {
            aa.k.d(list, "null cannot be cast to non-null type kotlin.collections.MutableIterable<T of kotlin.collections.CollectionsKt__MutableCollectionsKt.filterInPlace>");
            return u(aa.y.a(list), lVar, z10);
        }
        b0 it = new ea.d(0, o.i(list)).iterator();
        int i10 = 0;
        while (it.hasNext()) {
            int a10 = it.a();
            Object obj = list.get(a10);
            if (((Boolean) lVar.j(obj)).booleanValue() != z10) {
                if (i10 != a10) {
                    list.set(i10, obj);
                }
                i10++;
            }
        }
        if (i10 >= list.size()) {
            return false;
        }
        int i11 = o.i(list);
        if (i10 > i11) {
            return true;
        }
        while (true) {
            list.remove(i11);
            if (i11 == i10) {
                return true;
            }
            i11--;
        }
    }

    public static boolean w(List list, z9.l lVar) {
        aa.k.f(list, "<this>");
        aa.k.f(lVar, "predicate");
        return v(list, lVar, true);
    }
}
