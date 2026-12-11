package androidx.datastore.preferences.protobuf;

import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public abstract class Z {

    /* renamed from: a, reason: collision with root package name */
    public static final Class f5701a;

    /* renamed from: b, reason: collision with root package name */
    public static final g0 f5702b;

    /* renamed from: c, reason: collision with root package name */
    public static final g0 f5703c;

    static {
        Class<?> cls;
        Class<?> cls2;
        V v3 = V.f5691c;
        g0 g0Var = null;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        f5701a = cls;
        try {
            V v4 = V.f5691c;
            try {
                cls2 = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                g0Var = (g0) cls2.getConstructor(new Class[0]).newInstance(new Object[0]);
            }
        } catch (Throwable unused3) {
        }
        f5702b = g0Var;
        f5703c = new g0();
    }

    public static int a(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            i5 += C0632o.k(((Integer) list.get(i6)).intValue());
        }
        return i5;
    }

    public static int b(List list, int i5) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0632o.i(i5) + 4) * size;
    }

    public static int c(List list, int i5) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0632o.i(i5) + 8) * size;
    }

    public static int d(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            i5 += C0632o.k(((Integer) list.get(i6)).intValue());
        }
        return i5;
    }

    public static int e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            i5 += C0632o.k(((Long) list.get(i6)).longValue());
        }
        return i5;
    }

    public static int f(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            int intValue = ((Integer) list.get(i6)).intValue();
            i5 += C0632o.j((intValue >> 31) ^ (intValue << 1));
        }
        return i5;
    }

    public static int g(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            long longValue = ((Long) list.get(i6)).longValue();
            i5 += C0632o.k((longValue >> 63) ^ (longValue << 1));
        }
        return i5;
    }

    public static int h(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            i5 += C0632o.j(((Integer) list.get(i6)).intValue());
        }
        return i5;
    }

    public static int i(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            i5 += C0632o.k(((Long) list.get(i6)).longValue());
        }
        return i5;
    }

    public static void k(g0 g0Var, Object obj, Object obj2) {
        g0Var.getClass();
        AbstractC0641y abstractC0641y = (AbstractC0641y) obj;
        f0 f0Var = abstractC0641y.unknownFields;
        f0 f0Var2 = ((AbstractC0641y) obj2).unknownFields;
        f0 f0Var3 = f0.f5730f;
        if (!f0Var3.equals(f0Var2)) {
            if (f0Var3.equals(f0Var)) {
                int i5 = f0Var.f5731a + f0Var2.f5731a;
                int[] copyOf = Arrays.copyOf(f0Var.f5732b, i5);
                System.arraycopy(f0Var2.f5732b, 0, copyOf, f0Var.f5731a, f0Var2.f5731a);
                Object[] copyOf2 = Arrays.copyOf(f0Var.f5733c, i5);
                System.arraycopy(f0Var2.f5733c, 0, copyOf2, f0Var.f5731a, f0Var2.f5731a);
                f0Var = new f0(i5, copyOf, copyOf2, true);
            } else {
                f0Var.getClass();
                if (!f0Var2.equals(f0Var3)) {
                    if (!f0Var.f5735e) {
                        throw new UnsupportedOperationException();
                    }
                    int i6 = f0Var.f5731a + f0Var2.f5731a;
                    f0Var.a(i6);
                    System.arraycopy(f0Var2.f5732b, 0, f0Var.f5732b, f0Var.f5731a, f0Var2.f5731a);
                    System.arraycopy(f0Var2.f5733c, 0, f0Var.f5733c, f0Var.f5731a, f0Var2.f5731a);
                    f0Var.f5731a = i6;
                }
            }
        }
        abstractC0641y.unknownFields = f0Var;
    }

    public static boolean l(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static void m(int i5, List list, H h6, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0632o c0632o = (C0632o) h6.f5662a;
        int i6 = 0;
        if (!z2) {
            while (i6 < list.size()) {
                c0632o.p(i5, ((Boolean) list.get(i6)).booleanValue());
                i6++;
            }
            return;
        }
        c0632o.B(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            ((Boolean) list.get(i8)).getClass();
            Logger logger = C0632o.f5771f;
            i7++;
        }
        c0632o.D(i7);
        while (i6 < list.size()) {
            c0632o.n(((Boolean) list.get(i6)).booleanValue() ? (byte) 1 : (byte) 0);
            i6++;
        }
    }

    public static void n(int i5, List list, H h6, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0632o c0632o = (C0632o) h6.f5662a;
        int i6 = 0;
        if (!z2) {
            while (i6 < list.size()) {
                double doubleValue = ((Double) list.get(i6)).doubleValue();
                c0632o.getClass();
                c0632o.u(i5, Double.doubleToRawLongBits(doubleValue));
                i6++;
            }
            return;
        }
        c0632o.B(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            ((Double) list.get(i8)).getClass();
            Logger logger = C0632o.f5771f;
            i7 += 8;
        }
        c0632o.D(i7);
        while (i6 < list.size()) {
            c0632o.v(Double.doubleToRawLongBits(((Double) list.get(i6)).doubleValue()));
            i6++;
        }
    }

    public static void o(int i5, List list, H h6, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0632o c0632o = (C0632o) h6.f5662a;
        int i6 = 0;
        if (!z2) {
            while (i6 < list.size()) {
                c0632o.w(i5, ((Integer) list.get(i6)).intValue());
                i6++;
            }
            return;
        }
        c0632o.B(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            i7 += C0632o.k(((Integer) list.get(i8)).intValue());
        }
        c0632o.D(i7);
        while (i6 < list.size()) {
            c0632o.x(((Integer) list.get(i6)).intValue());
            i6++;
        }
    }

    public static void p(int i5, List list, H h6, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0632o c0632o = (C0632o) h6.f5662a;
        int i6 = 0;
        if (!z2) {
            while (i6 < list.size()) {
                c0632o.s(i5, ((Integer) list.get(i6)).intValue());
                i6++;
            }
            return;
        }
        c0632o.B(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            ((Integer) list.get(i8)).getClass();
            Logger logger = C0632o.f5771f;
            i7 += 4;
        }
        c0632o.D(i7);
        while (i6 < list.size()) {
            c0632o.t(((Integer) list.get(i6)).intValue());
            i6++;
        }
    }

    public static void q(int i5, List list, H h6, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0632o c0632o = (C0632o) h6.f5662a;
        int i6 = 0;
        if (!z2) {
            while (i6 < list.size()) {
                c0632o.u(i5, ((Long) list.get(i6)).longValue());
                i6++;
            }
            return;
        }
        c0632o.B(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            ((Long) list.get(i8)).getClass();
            Logger logger = C0632o.f5771f;
            i7 += 8;
        }
        c0632o.D(i7);
        while (i6 < list.size()) {
            c0632o.v(((Long) list.get(i6)).longValue());
            i6++;
        }
    }

    public static void r(int i5, List list, H h6, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0632o c0632o = (C0632o) h6.f5662a;
        int i6 = 0;
        if (!z2) {
            while (i6 < list.size()) {
                float floatValue = ((Float) list.get(i6)).floatValue();
                c0632o.getClass();
                c0632o.s(i5, Float.floatToRawIntBits(floatValue));
                i6++;
            }
            return;
        }
        c0632o.B(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            ((Float) list.get(i8)).getClass();
            Logger logger = C0632o.f5771f;
            i7 += 4;
        }
        c0632o.D(i7);
        while (i6 < list.size()) {
            c0632o.t(Float.floatToRawIntBits(((Float) list.get(i6)).floatValue()));
            i6++;
        }
    }

    public static void s(int i5, List list, H h6, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0632o c0632o = (C0632o) h6.f5662a;
        int i6 = 0;
        if (!z2) {
            while (i6 < list.size()) {
                c0632o.w(i5, ((Integer) list.get(i6)).intValue());
                i6++;
            }
            return;
        }
        c0632o.B(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            i7 += C0632o.k(((Integer) list.get(i8)).intValue());
        }
        c0632o.D(i7);
        while (i6 < list.size()) {
            c0632o.x(((Integer) list.get(i6)).intValue());
            i6++;
        }
    }

    public static void t(int i5, List list, H h6, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0632o c0632o = (C0632o) h6.f5662a;
        int i6 = 0;
        if (!z2) {
            while (i6 < list.size()) {
                c0632o.E(i5, ((Long) list.get(i6)).longValue());
                i6++;
            }
            return;
        }
        c0632o.B(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            i7 += C0632o.k(((Long) list.get(i8)).longValue());
        }
        c0632o.D(i7);
        while (i6 < list.size()) {
            c0632o.F(((Long) list.get(i6)).longValue());
            i6++;
        }
    }

    public static void u(int i5, List list, H h6, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0632o c0632o = (C0632o) h6.f5662a;
        int i6 = 0;
        if (!z2) {
            while (i6 < list.size()) {
                c0632o.s(i5, ((Integer) list.get(i6)).intValue());
                i6++;
            }
            return;
        }
        c0632o.B(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            ((Integer) list.get(i8)).getClass();
            Logger logger = C0632o.f5771f;
            i7 += 4;
        }
        c0632o.D(i7);
        while (i6 < list.size()) {
            c0632o.t(((Integer) list.get(i6)).intValue());
            i6++;
        }
    }

    public static void v(int i5, List list, H h6, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0632o c0632o = (C0632o) h6.f5662a;
        int i6 = 0;
        if (!z2) {
            while (i6 < list.size()) {
                c0632o.u(i5, ((Long) list.get(i6)).longValue());
                i6++;
            }
            return;
        }
        c0632o.B(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            ((Long) list.get(i8)).getClass();
            Logger logger = C0632o.f5771f;
            i7 += 8;
        }
        c0632o.D(i7);
        while (i6 < list.size()) {
            c0632o.v(((Long) list.get(i6)).longValue());
            i6++;
        }
    }

    public static void w(int i5, List list, H h6, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0632o c0632o = (C0632o) h6.f5662a;
        int i6 = 0;
        if (!z2) {
            while (i6 < list.size()) {
                int intValue = ((Integer) list.get(i6)).intValue();
                c0632o.C(i5, (intValue >> 31) ^ (intValue << 1));
                i6++;
            }
            return;
        }
        c0632o.B(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            int intValue2 = ((Integer) list.get(i8)).intValue();
            i7 += C0632o.j((intValue2 >> 31) ^ (intValue2 << 1));
        }
        c0632o.D(i7);
        while (i6 < list.size()) {
            int intValue3 = ((Integer) list.get(i6)).intValue();
            c0632o.D((intValue3 >> 31) ^ (intValue3 << 1));
            i6++;
        }
    }

    public static void x(int i5, List list, H h6, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0632o c0632o = (C0632o) h6.f5662a;
        int i6 = 0;
        if (!z2) {
            while (i6 < list.size()) {
                long longValue = ((Long) list.get(i6)).longValue();
                c0632o.E(i5, (longValue >> 63) ^ (longValue << 1));
                i6++;
            }
            return;
        }
        c0632o.B(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            long longValue2 = ((Long) list.get(i8)).longValue();
            i7 += C0632o.k((longValue2 >> 63) ^ (longValue2 << 1));
        }
        c0632o.D(i7);
        while (i6 < list.size()) {
            long longValue3 = ((Long) list.get(i6)).longValue();
            c0632o.F((longValue3 >> 63) ^ (longValue3 << 1));
            i6++;
        }
    }

    public static void y(int i5, List list, H h6, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0632o c0632o = (C0632o) h6.f5662a;
        int i6 = 0;
        if (!z2) {
            while (i6 < list.size()) {
                c0632o.C(i5, ((Integer) list.get(i6)).intValue());
                i6++;
            }
            return;
        }
        c0632o.B(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            i7 += C0632o.j(((Integer) list.get(i8)).intValue());
        }
        c0632o.D(i7);
        while (i6 < list.size()) {
            c0632o.D(((Integer) list.get(i6)).intValue());
            i6++;
        }
    }

    public static void z(int i5, List list, H h6, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0632o c0632o = (C0632o) h6.f5662a;
        int i6 = 0;
        if (!z2) {
            while (i6 < list.size()) {
                c0632o.E(i5, ((Long) list.get(i6)).longValue());
                i6++;
            }
            return;
        }
        c0632o.B(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            i7 += C0632o.k(((Long) list.get(i8)).longValue());
        }
        c0632o.D(i7);
        while (i6 < list.size()) {
            c0632o.F(((Long) list.get(i6)).longValue());
            i6++;
        }
    }

    public static Object j(Object obj, int i5, InterfaceC0642z interfaceC0642z, Object obj2, g0 g0Var) {
        return obj2;
    }
}
