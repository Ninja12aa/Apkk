package kotlin.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class k extends j {
    public static final boolean p(Object[] objArr, Object obj) {
        s5.h.f(objArr, "<this>");
        if (u(objArr, obj) >= 0) {
            return true;
        }
        return false;
    }

    public static List q(Object[] objArr) {
        s5.h.f(objArr, "<this>");
        return (List) r(objArr, new ArrayList());
    }

    public static final Collection r(Object[] objArr, Collection collection) {
        s5.h.f(objArr, "<this>");
        s5.h.f(collection, "destination");
        for (Object obj : objArr) {
            if (obj != null) {
                collection.add(obj);
            }
        }
        return collection;
    }

    public static int s(Object[] objArr) {
        s5.h.f(objArr, "<this>");
        return objArr.length - 1;
    }

    public static Object t(Object[] objArr, int i6) {
        s5.h.f(objArr, "<this>");
        if (i6 >= 0 && i6 < objArr.length) {
            return objArr[i6];
        }
        return null;
    }

    public static final int u(Object[] objArr, Object obj) {
        s5.h.f(objArr, "<this>");
        int i6 = 0;
        if (obj == null) {
            int length = objArr.length;
            while (i6 < length) {
                if (objArr[i6] == null) {
                    return i6;
                }
                i6++;
            }
            return -1;
        }
        int length2 = objArr.length;
        while (i6 < length2) {
            if (s5.h.a(obj, objArr[i6])) {
                return i6;
            }
            i6++;
        }
        return -1;
    }

    public static char v(char[] cArr) {
        s5.h.f(cArr, "<this>");
        int length = cArr.length;
        if (length != 0) {
            if (length == 1) {
                return cArr[0];
            }
            throw new IllegalArgumentException("Array has more than one element.");
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static Object w(Object[] objArr) {
        s5.h.f(objArr, "<this>");
        if (objArr.length == 1) {
            return objArr[0];
        }
        return null;
    }

    public static byte[] x(byte[] bArr, v5.c cVar) {
        s5.h.f(bArr, "<this>");
        s5.h.f(cVar, "indices");
        if (cVar.isEmpty()) {
            return new byte[0];
        }
        return j.h(bArr, cVar.g().intValue(), cVar.f().intValue() + 1);
    }

    public static List y(Object[] objArr) {
        s5.h.f(objArr, "<this>");
        int length = objArr.length;
        if (length != 0) {
            if (length != 1) {
                return z(objArr);
            }
            return n.d(objArr[0]);
        }
        return o.j();
    }

    public static List z(Object[] objArr) {
        s5.h.f(objArr, "<this>");
        return new ArrayList(o.g(objArr, false, 1, null));
    }
}
