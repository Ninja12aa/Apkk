package kotlin.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class o extends n {
    public static final Collection f(Object[] objArr, boolean z6) {
        s5.h.f(objArr, "<this>");
        return new e(objArr, z6);
    }

    public static /* synthetic */ Collection g(Object[] objArr, boolean z6, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            z6 = false;
        }
        return f(objArr, z6);
    }

    public static final int h(List list, Comparable comparable, int i6, int i7) {
        s5.h.f(list, "<this>");
        q(list.size(), i6, i7);
        int i8 = i7 - 1;
        while (i6 <= i8) {
            int i9 = (i6 + i8) >>> 1;
            int a7 = j5.a.a((Comparable) list.get(i9), comparable);
            if (a7 < 0) {
                i6 = i9 + 1;
            } else if (a7 > 0) {
                i8 = i9 - 1;
            } else {
                return i9;
            }
        }
        return -(i6 + 1);
    }

    public static /* synthetic */ int i(List list, Comparable comparable, int i6, int i7, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            i6 = 0;
        }
        if ((i8 & 4) != 0) {
            i7 = list.size();
        }
        return h(list, comparable, i6, i7);
    }

    public static List j() {
        return y.f13334b;
    }

    public static v5.c k(Collection collection) {
        s5.h.f(collection, "<this>");
        return new v5.c(0, collection.size() - 1);
    }

    public static int l(List list) {
        s5.h.f(list, "<this>");
        return list.size() - 1;
    }

    public static List m(Object... objArr) {
        s5.h.f(objArr, "elements");
        if (objArr.length > 0) {
            return j.c(objArr);
        }
        return j();
    }

    public static List n(Object... objArr) {
        s5.h.f(objArr, "elements");
        return k.q(objArr);
    }

    public static List o(Object... objArr) {
        s5.h.f(objArr, "elements");
        if (objArr.length == 0) {
            return new ArrayList();
        }
        return new ArrayList(f(objArr, true));
    }

    public static final List p(List list) {
        s5.h.f(list, "<this>");
        int size = list.size();
        if (size != 0) {
            if (size != 1) {
                return list;
            }
            return n.d(list.get(0));
        }
        return j();
    }

    private static final void q(int i6, int i7, int i8) {
        if (i7 <= i8) {
            if (i7 >= 0) {
                if (i8 <= i6) {
                    return;
                }
                throw new IndexOutOfBoundsException("toIndex (" + i8 + ") is greater than size (" + i6 + ").");
            }
            throw new IndexOutOfBoundsException("fromIndex (" + i7 + ") is less than zero.");
        }
        throw new IllegalArgumentException("fromIndex (" + i7 + ") is greater than toIndex (" + i8 + ").");
    }

    public static void r() {
        throw new ArithmeticException("Count overflow has happened.");
    }

    public static void s() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
