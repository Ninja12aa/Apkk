package o9;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public abstract class o extends n {
    public static final Collection e(Object[] objArr) {
        aa.k.f(objArr, "<this>");
        return new e(objArr, false);
    }

    public static final int f(List list, Comparable comparable, int i10, int i11) {
        int a10;
        aa.k.f(list, "<this>");
        n(list.size(), i10, i11);
        int i12 = i11 - 1;
        while (i10 <= i12) {
            int i13 = (i10 + i12) >>> 1;
            a10 = q9.b.a((Comparable) list.get(i13), comparable);
            if (a10 < 0) {
                i10 = i13 + 1;
            } else {
                if (a10 <= 0) {
                    return i13;
                }
                i12 = i13 - 1;
            }
        }
        return -(i10 + 1);
    }

    public static /* synthetic */ int g(List list, Comparable comparable, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = list.size();
        }
        return f(list, comparable, i10, i11);
    }

    public static List h() {
        return y.f32184a;
    }

    public static int i(List list) {
        aa.k.f(list, "<this>");
        return list.size() - 1;
    }

    public static List j(Object... objArr) {
        List b10;
        aa.k.f(objArr, "elements");
        if (objArr.length <= 0) {
            return h();
        }
        b10 = j.b(objArr);
        return b10;
    }

    public static List k(Object... objArr) {
        List n10;
        aa.k.f(objArr, "elements");
        n10 = k.n(objArr);
        return n10;
    }

    public static List l(Object... objArr) {
        aa.k.f(objArr, "elements");
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new e(objArr, true));
    }

    public static List m(List list) {
        aa.k.f(list, "<this>");
        int size = list.size();
        return size != 0 ? size != 1 ? list : n.d(list.get(0)) : h();
    }

    private static final void n(int i10, int i11, int i12) {
        if (i11 > i12) {
            throw new IllegalArgumentException("fromIndex (" + i11 + ") is greater than toIndex (" + i12 + ").");
        }
        if (i11 < 0) {
            throw new IndexOutOfBoundsException("fromIndex (" + i11 + ") is less than zero.");
        }
        if (i12 <= i10) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i12 + ") is greater than size (" + i10 + ").");
    }

    public static void o() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
