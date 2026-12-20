package o9;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public abstract class k extends j {
    public static final boolean m(Object[] objArr, Object obj) {
        aa.k.f(objArr, "<this>");
        return r(objArr, obj) >= 0;
    }

    public static List n(Object[] objArr) {
        aa.k.f(objArr, "<this>");
        return (List) o(objArr, new ArrayList());
    }

    public static final Collection o(Object[] objArr, Collection collection) {
        aa.k.f(objArr, "<this>");
        aa.k.f(collection, FirebaseAnalytics.Param.DESTINATION);
        for (Object obj : objArr) {
            if (obj != null) {
                collection.add(obj);
            }
        }
        return collection;
    }

    public static ea.d p(Object[] objArr) {
        int q10;
        aa.k.f(objArr, "<this>");
        q10 = q(objArr);
        return new ea.d(0, q10);
    }

    public static int q(Object[] objArr) {
        aa.k.f(objArr, "<this>");
        return objArr.length - 1;
    }

    public static final int r(Object[] objArr, Object obj) {
        aa.k.f(objArr, "<this>");
        int i10 = 0;
        if (obj == null) {
            int length = objArr.length;
            while (i10 < length) {
                if (objArr[i10] == null) {
                    return i10;
                }
                i10++;
            }
            return -1;
        }
        int length2 = objArr.length;
        while (i10 < length2) {
            if (aa.k.a(obj, objArr[i10])) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public static char s(char[] cArr) {
        aa.k.f(cArr, "<this>");
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return cArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    public static Object t(Object[] objArr) {
        aa.k.f(objArr, "<this>");
        if (objArr.length == 1) {
            return objArr[0];
        }
        return null;
    }

    public static List u(Object[] objArr) {
        List v10;
        aa.k.f(objArr, "<this>");
        int length = objArr.length;
        if (length == 0) {
            return o.h();
        }
        if (length == 1) {
            return n.d(objArr[0]);
        }
        v10 = v(objArr);
        return v10;
    }

    public static List v(Object[] objArr) {
        aa.k.f(objArr, "<this>");
        return new ArrayList(o.e(objArr));
    }
}
