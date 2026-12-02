package t5;

import O2.T7;
import O2.U7;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.NoSuchElementException;

/* renamed from: t5.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1728g extends T7 {
    public static List a(Object[] objArr) {
        G5.i.f("<this>", objArr);
        List asList = Arrays.asList(objArr);
        G5.i.e("asList(...)", asList);
        return asList;
    }

    public static boolean b(Object[] objArr, Object obj) {
        int i6;
        G5.i.f("<this>", objArr);
        if (obj == null) {
            int length = objArr.length;
            i6 = 0;
            while (i6 < length) {
                if (objArr[i6] == null) {
                    break;
                }
                i6++;
            }
            i6 = -1;
        } else {
            int length2 = objArr.length;
            for (int i7 = 0; i7 < length2; i7++) {
                if (obj.equals(objArr[i7])) {
                    i6 = i7;
                    break;
                }
            }
            i6 = -1;
        }
        if (i6 < 0) {
            return false;
        }
        return true;
    }

    public static void c(int i6, int i7, int i8, int[] iArr, int[] iArr2) {
        G5.i.f("<this>", iArr);
        G5.i.f("destination", iArr2);
        System.arraycopy(iArr, i7, iArr2, i6, i8 - i7);
    }

    public static void d(Object[] objArr, Object[] objArr2, int i6, int i7, int i8) {
        G5.i.f("<this>", objArr);
        G5.i.f("destination", objArr2);
        System.arraycopy(objArr, i7, objArr2, i6, i8 - i7);
    }

    public static /* synthetic */ void e(Object[] objArr, Object[] objArr2, int i6, int i7, int i8) {
        if ((i8 & 4) != 0) {
            i6 = 0;
        }
        d(objArr, objArr2, 0, i6, i7);
    }

    public static ArrayList f(Object[] objArr) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static Object g(Object[] objArr) {
        G5.i.f("<this>", objArr);
        if (objArr.length != 0) {
            return objArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static Object h(int i6, Object[] objArr) {
        G5.i.f("<this>", objArr);
        if (i6 >= 0 && i6 < objArr.length) {
            return objArr[i6];
        }
        return null;
    }

    public static final void i(Object[] objArr, HashSet hashSet) {
        for (Object obj : objArr) {
            hashSet.add(obj);
        }
    }

    public static List j(Object[] objArr) {
        int length = objArr.length;
        if (length != 0) {
            if (length != 1) {
                return new ArrayList(new C1726e(objArr, false));
            }
            return U7.a(objArr[0]);
        }
        return p.f13078H;
    }
}
