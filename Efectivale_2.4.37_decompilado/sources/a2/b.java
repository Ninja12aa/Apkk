package a2;

import java.lang.reflect.Array;
import java.util.Arrays;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class b {
    public static Object[] a(Object[]... objArr) {
        if (objArr.length != 0) {
            int i6 = 0;
            for (Object[] objArr2 : objArr) {
                i6 += objArr2.length;
            }
            Object[] copyOf = Arrays.copyOf(objArr[0], i6);
            int length = objArr[0].length;
            for (int i7 = 1; i7 < objArr.length; i7++) {
                Object[] objArr3 = objArr[i7];
                int length2 = objArr3.length;
                System.arraycopy(objArr3, 0, copyOf, length, length2);
                length += length2;
            }
            return copyOf;
        }
        return (Object[]) Array.newInstance(objArr.getClass(), 0);
    }

    public static boolean b(int[] iArr, int i6) {
        if (iArr != null) {
            for (int i7 : iArr) {
                if (i7 == i6) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean c(Object[] objArr, Object obj) {
        int i6;
        if (objArr != null) {
            i6 = objArr.length;
        } else {
            i6 = 0;
        }
        int i7 = 0;
        while (true) {
            if (i7 >= i6) {
                break;
            }
            if (t1.d.a(objArr[i7], obj)) {
                if (i7 >= 0) {
                    return true;
                }
            } else {
                i7++;
            }
        }
        return false;
    }

    public static void d(StringBuilder sb, double[] dArr) {
        int length = dArr.length;
        for (int i6 = 0; i6 < length; i6++) {
            if (i6 != 0) {
                sb.append(",");
            }
            sb.append(dArr[i6]);
        }
    }

    public static void e(StringBuilder sb, float[] fArr) {
        int length = fArr.length;
        for (int i6 = 0; i6 < length; i6++) {
            if (i6 != 0) {
                sb.append(",");
            }
            sb.append(fArr[i6]);
        }
    }

    public static void f(StringBuilder sb, int[] iArr) {
        int length = iArr.length;
        for (int i6 = 0; i6 < length; i6++) {
            if (i6 != 0) {
                sb.append(",");
            }
            sb.append(iArr[i6]);
        }
    }

    public static void g(StringBuilder sb, long[] jArr) {
        int length = jArr.length;
        for (int i6 = 0; i6 < length; i6++) {
            if (i6 != 0) {
                sb.append(",");
            }
            sb.append(jArr[i6]);
        }
    }

    public static void h(StringBuilder sb, Object[] objArr) {
        int length = objArr.length;
        for (int i6 = 0; i6 < length; i6++) {
            if (i6 != 0) {
                sb.append(",");
            }
            sb.append(objArr[i6]);
        }
    }

    public static void i(StringBuilder sb, boolean[] zArr) {
        int length = zArr.length;
        for (int i6 = 0; i6 < length; i6++) {
            if (i6 != 0) {
                sb.append(",");
            }
            sb.append(zArr[i6]);
        }
    }

    public static void j(StringBuilder sb, String[] strArr) {
        int length = strArr.length;
        for (int i6 = 0; i6 < length; i6++) {
            if (i6 != 0) {
                sb.append(",");
            }
            sb.append("\"");
            sb.append(strArr[i6]);
            sb.append("\"");
        }
    }
}
