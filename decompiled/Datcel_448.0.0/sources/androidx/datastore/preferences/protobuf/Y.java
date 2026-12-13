package androidx.datastore.preferences.protobuf;

import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public abstract class Y {

    /* renamed from: a, reason: collision with root package name */
    public static final Class f8919a;

    /* renamed from: b, reason: collision with root package name */
    public static final f0 f8920b;

    /* renamed from: c, reason: collision with root package name */
    public static final f0 f8921c;

    static {
        Class<?> cls;
        Class<?> cls2;
        U u6 = U.f8909c;
        f0 f0Var = null;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        f8919a = cls;
        try {
            U u9 = U.f8909c;
            try {
                cls2 = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                f0Var = (f0) cls2.getConstructor(new Class[0]).newInstance(new Object[0]);
            }
        } catch (Throwable unused3) {
        }
        f8920b = f0Var;
        f8921c = new f0();
    }

    public static int a(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i9 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            i9 += C0378n.N(((Integer) list.get(i10)).intValue());
        }
        return i9;
    }

    public static int b(int i9, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0378n.L(i9) + 4) * size;
    }

    public static int c(int i9, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0378n.L(i9) + 8) * size;
    }

    public static int d(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i9 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            i9 += C0378n.N(((Integer) list.get(i10)).intValue());
        }
        return i9;
    }

    public static int e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i9 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            i9 += C0378n.N(((Long) list.get(i10)).longValue());
        }
        return i9;
    }

    public static int f(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i9 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            int intValue = ((Integer) list.get(i10)).intValue();
            i9 += C0378n.M((intValue >> 31) ^ (intValue << 1));
        }
        return i9;
    }

    public static int g(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i9 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            long longValue = ((Long) list.get(i10)).longValue();
            i9 += C0378n.N((longValue >> 63) ^ (longValue << 1));
        }
        return i9;
    }

    public static int h(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i9 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            i9 += C0378n.M(((Integer) list.get(i10)).intValue());
        }
        return i9;
    }

    public static int i(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i9 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            i9 += C0378n.N(((Long) list.get(i10)).longValue());
        }
        return i9;
    }

    public static void k(f0 f0Var, Object obj, Object obj2) {
        f0Var.getClass();
        AbstractC0387x abstractC0387x = (AbstractC0387x) obj;
        e0 e0Var = abstractC0387x.unknownFields;
        e0 e0Var2 = ((AbstractC0387x) obj2).unknownFields;
        e0 e0Var3 = e0.f8946f;
        if (!e0Var3.equals(e0Var2)) {
            if (e0Var3.equals(e0Var)) {
                int i9 = e0Var.f8947a + e0Var2.f8947a;
                int[] copyOf = Arrays.copyOf(e0Var.f8948b, i9);
                System.arraycopy(e0Var2.f8948b, 0, copyOf, e0Var.f8947a, e0Var2.f8947a);
                Object[] copyOf2 = Arrays.copyOf(e0Var.f8949c, i9);
                System.arraycopy(e0Var2.f8949c, 0, copyOf2, e0Var.f8947a, e0Var2.f8947a);
                e0Var = new e0(i9, copyOf, copyOf2, true);
            } else {
                e0Var.getClass();
                if (!e0Var2.equals(e0Var3)) {
                    if (!e0Var.f8951e) {
                        throw new UnsupportedOperationException();
                    }
                    int i10 = e0Var.f8947a + e0Var2.f8947a;
                    e0Var.a(i10);
                    System.arraycopy(e0Var2.f8948b, 0, e0Var.f8948b, e0Var.f8947a, e0Var2.f8947a);
                    System.arraycopy(e0Var2.f8949c, 0, e0Var.f8949c, e0Var.f8947a, e0Var2.f8947a);
                    e0Var.f8947a = i10;
                }
            }
        }
        abstractC0387x.unknownFields = e0Var;
    }

    public static boolean l(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static void m(int i9, List list, G g2, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0378n c0378n = (C0378n) g2.f8881a;
        int i10 = 0;
        if (!z8) {
            while (i10 < list.size()) {
                c0378n.S(i9, ((Boolean) list.get(i10)).booleanValue());
                i10++;
            }
            return;
        }
        c0378n.e0(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Boolean) list.get(i12)).getClass();
            Logger logger = C0378n.f8988j;
            i11++;
        }
        c0378n.g0(i11);
        while (i10 < list.size()) {
            c0378n.Q(((Boolean) list.get(i10)).booleanValue() ? (byte) 1 : (byte) 0);
            i10++;
        }
    }

    public static void n(int i9, List list, G g2, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0378n c0378n = (C0378n) g2.f8881a;
        int i10 = 0;
        if (!z8) {
            while (i10 < list.size()) {
                double doubleValue = ((Double) list.get(i10)).doubleValue();
                c0378n.getClass();
                c0378n.X(i9, Double.doubleToRawLongBits(doubleValue));
                i10++;
            }
            return;
        }
        c0378n.e0(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Double) list.get(i12)).getClass();
            Logger logger = C0378n.f8988j;
            i11 += 8;
        }
        c0378n.g0(i11);
        while (i10 < list.size()) {
            c0378n.Y(Double.doubleToRawLongBits(((Double) list.get(i10)).doubleValue()));
            i10++;
        }
    }

    public static void o(int i9, List list, G g2, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0378n c0378n = (C0378n) g2.f8881a;
        int i10 = 0;
        if (!z8) {
            while (i10 < list.size()) {
                c0378n.Z(i9, ((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        c0378n.e0(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            i11 += C0378n.N(((Integer) list.get(i12)).intValue());
        }
        c0378n.g0(i11);
        while (i10 < list.size()) {
            c0378n.a0(((Integer) list.get(i10)).intValue());
            i10++;
        }
    }

    public static void p(int i9, List list, G g2, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0378n c0378n = (C0378n) g2.f8881a;
        int i10 = 0;
        if (!z8) {
            while (i10 < list.size()) {
                c0378n.V(i9, ((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        c0378n.e0(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Integer) list.get(i12)).getClass();
            Logger logger = C0378n.f8988j;
            i11 += 4;
        }
        c0378n.g0(i11);
        while (i10 < list.size()) {
            c0378n.W(((Integer) list.get(i10)).intValue());
            i10++;
        }
    }

    public static void q(int i9, List list, G g2, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0378n c0378n = (C0378n) g2.f8881a;
        int i10 = 0;
        if (!z8) {
            while (i10 < list.size()) {
                c0378n.X(i9, ((Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        c0378n.e0(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Long) list.get(i12)).getClass();
            Logger logger = C0378n.f8988j;
            i11 += 8;
        }
        c0378n.g0(i11);
        while (i10 < list.size()) {
            c0378n.Y(((Long) list.get(i10)).longValue());
            i10++;
        }
    }

    public static void r(int i9, List list, G g2, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0378n c0378n = (C0378n) g2.f8881a;
        int i10 = 0;
        if (!z8) {
            while (i10 < list.size()) {
                float floatValue = ((Float) list.get(i10)).floatValue();
                c0378n.getClass();
                c0378n.V(i9, Float.floatToRawIntBits(floatValue));
                i10++;
            }
            return;
        }
        c0378n.e0(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Float) list.get(i12)).getClass();
            Logger logger = C0378n.f8988j;
            i11 += 4;
        }
        c0378n.g0(i11);
        while (i10 < list.size()) {
            c0378n.W(Float.floatToRawIntBits(((Float) list.get(i10)).floatValue()));
            i10++;
        }
    }

    public static void s(int i9, List list, G g2, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0378n c0378n = (C0378n) g2.f8881a;
        int i10 = 0;
        if (!z8) {
            while (i10 < list.size()) {
                c0378n.Z(i9, ((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        c0378n.e0(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            i11 += C0378n.N(((Integer) list.get(i12)).intValue());
        }
        c0378n.g0(i11);
        while (i10 < list.size()) {
            c0378n.a0(((Integer) list.get(i10)).intValue());
            i10++;
        }
    }

    public static void t(int i9, List list, G g2, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0378n c0378n = (C0378n) g2.f8881a;
        int i10 = 0;
        if (!z8) {
            while (i10 < list.size()) {
                c0378n.h0(i9, ((Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        c0378n.e0(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            i11 += C0378n.N(((Long) list.get(i12)).longValue());
        }
        c0378n.g0(i11);
        while (i10 < list.size()) {
            c0378n.i0(((Long) list.get(i10)).longValue());
            i10++;
        }
    }

    public static void u(int i9, List list, G g2, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0378n c0378n = (C0378n) g2.f8881a;
        int i10 = 0;
        if (!z8) {
            while (i10 < list.size()) {
                c0378n.V(i9, ((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        c0378n.e0(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Integer) list.get(i12)).getClass();
            Logger logger = C0378n.f8988j;
            i11 += 4;
        }
        c0378n.g0(i11);
        while (i10 < list.size()) {
            c0378n.W(((Integer) list.get(i10)).intValue());
            i10++;
        }
    }

    public static void v(int i9, List list, G g2, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0378n c0378n = (C0378n) g2.f8881a;
        int i10 = 0;
        if (!z8) {
            while (i10 < list.size()) {
                c0378n.X(i9, ((Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        c0378n.e0(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Long) list.get(i12)).getClass();
            Logger logger = C0378n.f8988j;
            i11 += 8;
        }
        c0378n.g0(i11);
        while (i10 < list.size()) {
            c0378n.Y(((Long) list.get(i10)).longValue());
            i10++;
        }
    }

    public static void w(int i9, List list, G g2, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0378n c0378n = (C0378n) g2.f8881a;
        int i10 = 0;
        if (!z8) {
            while (i10 < list.size()) {
                int intValue = ((Integer) list.get(i10)).intValue();
                c0378n.f0(i9, (intValue >> 31) ^ (intValue << 1));
                i10++;
            }
            return;
        }
        c0378n.e0(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            int intValue2 = ((Integer) list.get(i12)).intValue();
            i11 += C0378n.M((intValue2 >> 31) ^ (intValue2 << 1));
        }
        c0378n.g0(i11);
        while (i10 < list.size()) {
            int intValue3 = ((Integer) list.get(i10)).intValue();
            c0378n.g0((intValue3 >> 31) ^ (intValue3 << 1));
            i10++;
        }
    }

    public static void x(int i9, List list, G g2, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0378n c0378n = (C0378n) g2.f8881a;
        int i10 = 0;
        if (!z8) {
            while (i10 < list.size()) {
                long longValue = ((Long) list.get(i10)).longValue();
                c0378n.h0(i9, (longValue >> 63) ^ (longValue << 1));
                i10++;
            }
            return;
        }
        c0378n.e0(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            long longValue2 = ((Long) list.get(i12)).longValue();
            i11 += C0378n.N((longValue2 >> 63) ^ (longValue2 << 1));
        }
        c0378n.g0(i11);
        while (i10 < list.size()) {
            long longValue3 = ((Long) list.get(i10)).longValue();
            c0378n.i0((longValue3 >> 63) ^ (longValue3 << 1));
            i10++;
        }
    }

    public static void y(int i9, List list, G g2, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0378n c0378n = (C0378n) g2.f8881a;
        int i10 = 0;
        if (!z8) {
            while (i10 < list.size()) {
                c0378n.f0(i9, ((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        c0378n.e0(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            i11 += C0378n.M(((Integer) list.get(i12)).intValue());
        }
        c0378n.g0(i11);
        while (i10 < list.size()) {
            c0378n.g0(((Integer) list.get(i10)).intValue());
            i10++;
        }
    }

    public static void z(int i9, List list, G g2, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0378n c0378n = (C0378n) g2.f8881a;
        int i10 = 0;
        if (!z8) {
            while (i10 < list.size()) {
                c0378n.h0(i9, ((Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        c0378n.e0(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            i11 += C0378n.N(((Long) list.get(i12)).longValue());
        }
        c0378n.g0(i11);
        while (i10 < list.size()) {
            c0378n.i0(((Long) list.get(i10)).longValue());
            i10++;
        }
    }

    public static Object j(Object obj, int i9, InterfaceC0388y interfaceC0388y, Object obj2, f0 f0Var) {
        return obj2;
    }
}
