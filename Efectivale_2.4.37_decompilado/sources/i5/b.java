package i5;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class b {
    public static final Object[] d(int i6) {
        if (i6 >= 0) {
            return new Object[i6];
        }
        throw new IllegalArgumentException("capacity must be non-negative.");
    }

    public static final Object[] e(Object[] objArr, int i6) {
        h.f(objArr, "<this>");
        Object[] copyOf = Arrays.copyOf(objArr, i6);
        h.e(copyOf, "copyOf(...)");
        return copyOf;
    }

    public static final void f(Object[] objArr, int i6) {
        h.f(objArr, "<this>");
        objArr[i6] = null;
    }

    public static final void g(Object[] objArr, int i6, int i7) {
        h.f(objArr, "<this>");
        while (i6 < i7) {
            f(objArr, i6);
            i6++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(Object[] objArr, int i6, int i7, List list) {
        if (i7 != list.size()) {
            return false;
        }
        for (int i8 = 0; i8 < i7; i8++) {
            if (!h.a(objArr[i6 + i8], list.get(i8))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int i(Object[] objArr, int i6, int i7) {
        int i8;
        int i9 = 1;
        for (int i10 = 0; i10 < i7; i10++) {
            Object obj = objArr[i6 + i10];
            int i11 = i9 * 31;
            if (obj != null) {
                i8 = obj.hashCode();
            } else {
                i8 = 0;
            }
            i9 = i11 + i8;
        }
        return i9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String j(Object[] objArr, int i6, int i7, Collection collection) {
        StringBuilder sb = new StringBuilder((i7 * 3) + 2);
        sb.append("[");
        for (int i8 = 0; i8 < i7; i8++) {
            if (i8 > 0) {
                sb.append(", ");
            }
            Object obj = objArr[i6 + i8];
            if (obj == collection) {
                sb.append("(this Collection)");
            } else {
                sb.append(obj);
            }
        }
        sb.append("]");
        String sb2 = sb.toString();
        h.e(sb2, "toString(...)");
        return sb2;
    }
}
