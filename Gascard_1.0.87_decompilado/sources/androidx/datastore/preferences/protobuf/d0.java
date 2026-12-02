package androidx.datastore.preferences.protobuf;

import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class d0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Class f5890a;

    /* renamed from: b, reason: collision with root package name */
    public static final i0 f5891b;

    /* renamed from: c, reason: collision with root package name */
    public static final k0 f5892c;

    /* JADX WARN: Type inference failed for: r0v3, types: [androidx.datastore.preferences.protobuf.k0, java.lang.Object] */
    static {
        Class<?> cls;
        Class<?> cls2;
        Z z3 = Z.f5873c;
        i0 i0Var = null;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        f5890a = cls;
        try {
            Z z4 = Z.f5873c;
            try {
                cls2 = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                i0Var = (i0) cls2.getConstructor(null).newInstance(null);
            }
        } catch (Throwable unused3) {
        }
        f5891b = i0Var;
        f5892c = new Object();
    }

    public static void A(int i6, List list, K k6, boolean z3) {
        if (list != null && !list.isEmpty()) {
            C0691n c0691n = (C0691n) k6.f5844a;
            int i7 = 0;
            if (z3) {
                c0691n.B(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    long longValue = ((Long) list.get(i9)).longValue();
                    i8 += C0691n.k((longValue >> 63) ^ (longValue << 1));
                }
                c0691n.D(i8);
                while (i7 < list.size()) {
                    long longValue2 = ((Long) list.get(i7)).longValue();
                    c0691n.F((longValue2 >> 63) ^ (longValue2 << 1));
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                long longValue3 = ((Long) list.get(i7)).longValue();
                c0691n.E((longValue3 >> 63) ^ (longValue3 << 1), i6);
                i7++;
            }
        }
    }

    public static void B(int i6, List list, K k6) {
        if (list != null && !list.isEmpty()) {
            k6.getClass();
            for (int i7 = 0; i7 < list.size(); i7++) {
                ((C0691n) k6.f5844a).z(i6, (String) list.get(i7));
            }
        }
    }

    public static void C(int i6, List list, K k6, boolean z3) {
        if (list != null && !list.isEmpty()) {
            C0691n c0691n = (C0691n) k6.f5844a;
            int i7 = 0;
            if (z3) {
                c0691n.B(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    i8 += C0691n.j(((Integer) list.get(i9)).intValue());
                }
                c0691n.D(i8);
                while (i7 < list.size()) {
                    c0691n.D(((Integer) list.get(i7)).intValue());
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                c0691n.C(i6, ((Integer) list.get(i7)).intValue());
                i7++;
            }
        }
    }

    public static void D(int i6, List list, K k6, boolean z3) {
        if (list != null && !list.isEmpty()) {
            C0691n c0691n = (C0691n) k6.f5844a;
            int i7 = 0;
            if (z3) {
                c0691n.B(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    i8 += C0691n.k(((Long) list.get(i9)).longValue());
                }
                c0691n.D(i8);
                while (i7 < list.size()) {
                    c0691n.F(((Long) list.get(i7)).longValue());
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                c0691n.E(((Long) list.get(i7)).longValue(), i6);
                i7++;
            }
        }
    }

    public static int a(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            i6 += C0691n.k(((Integer) list.get(i7)).intValue());
        }
        return i6;
    }

    public static int b(int i6, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0691n.i(i6) + 4) * size;
    }

    public static int c(int i6, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0691n.i(i6) + 8) * size;
    }

    public static int d(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            i6 += C0691n.k(((Integer) list.get(i7)).intValue());
        }
        return i6;
    }

    public static int e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            i6 += C0691n.k(((Long) list.get(i7)).longValue());
        }
        return i6;
    }

    public static int f(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            int intValue = ((Integer) list.get(i7)).intValue();
            i6 += C0691n.j((intValue >> 31) ^ (intValue << 1));
        }
        return i6;
    }

    public static int g(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            long longValue = ((Long) list.get(i7)).longValue();
            i6 += C0691n.k((longValue >> 63) ^ (longValue << 1));
        }
        return i6;
    }

    public static int h(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            i6 += C0691n.j(((Integer) list.get(i7)).intValue());
        }
        return i6;
    }

    public static int i(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            i6 += C0691n.k(((Long) list.get(i7)).longValue());
        }
        return i6;
    }

    public static void k(i0 i0Var, Object obj, Object obj2) {
        ((k0) i0Var).getClass();
        B b6 = (B) obj;
        j0 j0Var = b6.unknownFields;
        j0 j0Var2 = ((B) obj2).unknownFields;
        j0 j0Var3 = j0.f5930f;
        if (!j0Var3.equals(j0Var2)) {
            if (j0Var3.equals(j0Var)) {
                int i6 = j0Var.f5931a + j0Var2.f5931a;
                int[] copyOf = Arrays.copyOf(j0Var.f5932b, i6);
                System.arraycopy(j0Var2.f5932b, 0, copyOf, j0Var.f5931a, j0Var2.f5931a);
                Object[] copyOf2 = Arrays.copyOf(j0Var.f5933c, i6);
                System.arraycopy(j0Var2.f5933c, 0, copyOf2, j0Var.f5931a, j0Var2.f5931a);
                j0Var = new j0(i6, copyOf, copyOf2, true);
            } else {
                j0Var.getClass();
                if (!j0Var2.equals(j0Var3)) {
                    if (j0Var.f5935e) {
                        int i7 = j0Var.f5931a + j0Var2.f5931a;
                        j0Var.a(i7);
                        System.arraycopy(j0Var2.f5932b, 0, j0Var.f5932b, j0Var.f5931a, j0Var2.f5931a);
                        System.arraycopy(j0Var2.f5933c, 0, j0Var.f5933c, j0Var.f5931a, j0Var2.f5931a);
                        j0Var.f5931a = i7;
                    } else {
                        throw new UnsupportedOperationException();
                    }
                }
            }
        }
        b6.unknownFields = j0Var;
    }

    public static boolean l(Object obj, Object obj2) {
        if (obj != obj2) {
            if (obj == null || !obj.equals(obj2)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static void m(int i6, List list, K k6, boolean z3) {
        if (list != null && !list.isEmpty()) {
            C0691n c0691n = (C0691n) k6.f5844a;
            int i7 = 0;
            if (z3) {
                c0691n.B(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    ((Boolean) list.get(i9)).getClass();
                    Logger logger = C0691n.f5942f;
                    i8++;
                }
                c0691n.D(i8);
                while (i7 < list.size()) {
                    c0691n.n(((Boolean) list.get(i7)).booleanValue() ? (byte) 1 : (byte) 0);
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                c0691n.p(i6, ((Boolean) list.get(i7)).booleanValue());
                i7++;
            }
        }
    }

    public static void n(int i6, List list, K k6) {
        if (list != null && !list.isEmpty()) {
            k6.getClass();
            for (int i7 = 0; i7 < list.size(); i7++) {
                ((C0691n) k6.f5844a).q(i6, (C0684g) list.get(i7));
            }
        }
    }

    public static void o(int i6, List list, K k6, boolean z3) {
        if (list != null && !list.isEmpty()) {
            C0691n c0691n = (C0691n) k6.f5844a;
            int i7 = 0;
            if (z3) {
                c0691n.B(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    ((Double) list.get(i9)).getClass();
                    Logger logger = C0691n.f5942f;
                    i8 += 8;
                }
                c0691n.D(i8);
                while (i7 < list.size()) {
                    c0691n.v(Double.doubleToRawLongBits(((Double) list.get(i7)).doubleValue()));
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                double doubleValue = ((Double) list.get(i7)).doubleValue();
                c0691n.getClass();
                c0691n.u(Double.doubleToRawLongBits(doubleValue), i6);
                i7++;
            }
        }
    }

    public static void p(int i6, List list, K k6, boolean z3) {
        if (list != null && !list.isEmpty()) {
            C0691n c0691n = (C0691n) k6.f5844a;
            int i7 = 0;
            if (z3) {
                c0691n.B(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    i8 += C0691n.k(((Integer) list.get(i9)).intValue());
                }
                c0691n.D(i8);
                while (i7 < list.size()) {
                    c0691n.x(((Integer) list.get(i7)).intValue());
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                c0691n.w(i6, ((Integer) list.get(i7)).intValue());
                i7++;
            }
        }
    }

    public static void q(int i6, List list, K k6, boolean z3) {
        if (list != null && !list.isEmpty()) {
            C0691n c0691n = (C0691n) k6.f5844a;
            int i7 = 0;
            if (z3) {
                c0691n.B(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    ((Integer) list.get(i9)).getClass();
                    Logger logger = C0691n.f5942f;
                    i8 += 4;
                }
                c0691n.D(i8);
                while (i7 < list.size()) {
                    c0691n.t(((Integer) list.get(i7)).intValue());
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                c0691n.s(i6, ((Integer) list.get(i7)).intValue());
                i7++;
            }
        }
    }

    public static void r(int i6, List list, K k6, boolean z3) {
        if (list != null && !list.isEmpty()) {
            C0691n c0691n = (C0691n) k6.f5844a;
            int i7 = 0;
            if (z3) {
                c0691n.B(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    ((Long) list.get(i9)).getClass();
                    Logger logger = C0691n.f5942f;
                    i8 += 8;
                }
                c0691n.D(i8);
                while (i7 < list.size()) {
                    c0691n.v(((Long) list.get(i7)).longValue());
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                c0691n.u(((Long) list.get(i7)).longValue(), i6);
                i7++;
            }
        }
    }

    public static void s(int i6, List list, K k6, boolean z3) {
        if (list != null && !list.isEmpty()) {
            C0691n c0691n = (C0691n) k6.f5844a;
            int i7 = 0;
            if (z3) {
                c0691n.B(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    ((Float) list.get(i9)).getClass();
                    Logger logger = C0691n.f5942f;
                    i8 += 4;
                }
                c0691n.D(i8);
                while (i7 < list.size()) {
                    c0691n.t(Float.floatToRawIntBits(((Float) list.get(i7)).floatValue()));
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                float floatValue = ((Float) list.get(i7)).floatValue();
                c0691n.getClass();
                c0691n.s(i6, Float.floatToRawIntBits(floatValue));
                i7++;
            }
        }
    }

    public static void t(int i6, List list, K k6, c0 c0Var) {
        if (list != null && !list.isEmpty()) {
            k6.getClass();
            for (int i7 = 0; i7 < list.size(); i7++) {
                k6.b(i6, list.get(i7), c0Var);
            }
        }
    }

    public static void u(int i6, List list, K k6, boolean z3) {
        if (list != null && !list.isEmpty()) {
            C0691n c0691n = (C0691n) k6.f5844a;
            int i7 = 0;
            if (z3) {
                c0691n.B(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    i8 += C0691n.k(((Integer) list.get(i9)).intValue());
                }
                c0691n.D(i8);
                while (i7 < list.size()) {
                    c0691n.x(((Integer) list.get(i7)).intValue());
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                c0691n.w(i6, ((Integer) list.get(i7)).intValue());
                i7++;
            }
        }
    }

    public static void v(int i6, List list, K k6, boolean z3) {
        if (list != null && !list.isEmpty()) {
            C0691n c0691n = (C0691n) k6.f5844a;
            int i7 = 0;
            if (z3) {
                c0691n.B(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    i8 += C0691n.k(((Long) list.get(i9)).longValue());
                }
                c0691n.D(i8);
                while (i7 < list.size()) {
                    c0691n.F(((Long) list.get(i7)).longValue());
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                c0691n.E(((Long) list.get(i7)).longValue(), i6);
                i7++;
            }
        }
    }

    public static void w(int i6, List list, K k6, c0 c0Var) {
        if (list != null && !list.isEmpty()) {
            k6.getClass();
            for (int i7 = 0; i7 < list.size(); i7++) {
                ((C0691n) k6.f5844a).y(i6, (AbstractC0678a) list.get(i7), c0Var);
            }
        }
    }

    public static void x(int i6, List list, K k6, boolean z3) {
        if (list != null && !list.isEmpty()) {
            C0691n c0691n = (C0691n) k6.f5844a;
            int i7 = 0;
            if (z3) {
                c0691n.B(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    ((Integer) list.get(i9)).getClass();
                    Logger logger = C0691n.f5942f;
                    i8 += 4;
                }
                c0691n.D(i8);
                while (i7 < list.size()) {
                    c0691n.t(((Integer) list.get(i7)).intValue());
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                c0691n.s(i6, ((Integer) list.get(i7)).intValue());
                i7++;
            }
        }
    }

    public static void y(int i6, List list, K k6, boolean z3) {
        if (list != null && !list.isEmpty()) {
            C0691n c0691n = (C0691n) k6.f5844a;
            int i7 = 0;
            if (z3) {
                c0691n.B(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    ((Long) list.get(i9)).getClass();
                    Logger logger = C0691n.f5942f;
                    i8 += 8;
                }
                c0691n.D(i8);
                while (i7 < list.size()) {
                    c0691n.v(((Long) list.get(i7)).longValue());
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                c0691n.u(((Long) list.get(i7)).longValue(), i6);
                i7++;
            }
        }
    }

    public static void z(int i6, List list, K k6, boolean z3) {
        if (list != null && !list.isEmpty()) {
            C0691n c0691n = (C0691n) k6.f5844a;
            int i7 = 0;
            if (z3) {
                c0691n.B(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    int intValue = ((Integer) list.get(i9)).intValue();
                    i8 += C0691n.j((intValue >> 31) ^ (intValue << 1));
                }
                c0691n.D(i8);
                while (i7 < list.size()) {
                    int intValue2 = ((Integer) list.get(i7)).intValue();
                    c0691n.D((intValue2 >> 31) ^ (intValue2 << 1));
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                int intValue3 = ((Integer) list.get(i7)).intValue();
                c0691n.C(i6, (intValue3 >> 31) ^ (intValue3 << 1));
                i7++;
            }
        }
    }

    public static Object j(Object obj, int i6, C c6, Object obj2, i0 i0Var) {
        return obj2;
    }
}
