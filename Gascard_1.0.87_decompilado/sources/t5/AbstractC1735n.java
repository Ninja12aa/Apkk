package t5;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: t5.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1735n extends AbstractC1734m {
    public static void h(Iterable iterable, AbstractCollection abstractCollection) {
        G5.i.f("<this>", abstractCollection);
        G5.i.f("elements", iterable);
        if (iterable instanceof Collection) {
            abstractCollection.addAll((Collection) iterable);
            return;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            abstractCollection.add(it.next());
        }
    }

    public static void i(List list, Function1 function1) {
        int c6;
        G5.i.f("<this>", list);
        if (!(list instanceof RandomAccess)) {
            if ((list instanceof H5.a) && !(list instanceof H5.b)) {
                G5.t.d("kotlin.collections.MutableIterable", list);
                throw null;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((Boolean) function1.invoke(it.next())).booleanValue()) {
                    it.remove();
                }
            }
            return;
        }
        int c7 = AbstractC1730i.c(list);
        int i6 = 0;
        if (c7 >= 0) {
            int i7 = 0;
            while (true) {
                Object obj = list.get(i6);
                if (!((Boolean) function1.invoke(obj)).booleanValue()) {
                    if (i7 != i6) {
                        list.set(i7, obj);
                    }
                    i7++;
                }
                if (i6 == c7) {
                    break;
                } else {
                    i6++;
                }
            }
            i6 = i7;
        }
        if (i6 >= list.size() || i6 > (c6 = AbstractC1730i.c(list))) {
            return;
        }
        while (true) {
            list.remove(c6);
            if (c6 != i6) {
                c6--;
            } else {
                return;
            }
        }
    }
}
