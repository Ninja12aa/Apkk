package com.google.protobuf;

import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public abstract class f0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Class f11348a;

    /* renamed from: b, reason: collision with root package name */
    public static final n0 f11349b;

    /* renamed from: c, reason: collision with root package name */
    public static final n0 f11350c;

    static {
        Class<?> cls;
        Class<?> cls2;
        n0 n0Var = null;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            cls = null;
        }
        f11348a = cls;
        try {
            cls2 = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused2) {
            cls2 = null;
        }
        if (cls2 != null) {
            try {
                n0Var = (n0) cls2.getConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (Throwable unused3) {
            }
        }
        f11349b = n0Var;
        f11350c = new n0();
    }

    public static int a(List list) {
        int size = list.size();
        int i9 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C0640x)) {
            int i10 = 0;
            while (i9 < size) {
                i10 += C0627j.x(((Integer) list.get(i9)).intValue());
                i9++;
            }
            return i10;
        }
        C0640x c0640x = (C0640x) list;
        int i11 = 0;
        while (i9 < size) {
            c0640x.v(i9);
            i11 += C0627j.x(c0640x.f11410b[i9]);
            i9++;
        }
        return i11;
    }

    public static int b(int i9, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0627j.z(i9) + 4) * size;
    }

    public static int c(int i9, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0627j.z(i9) + 8) * size;
    }

    public static int d(List list) {
        int size = list.size();
        int i9 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C0640x)) {
            int i10 = 0;
            while (i9 < size) {
                i10 += C0627j.x(((Integer) list.get(i9)).intValue());
                i9++;
            }
            return i10;
        }
        C0640x c0640x = (C0640x) list;
        int i11 = 0;
        while (i9 < size) {
            c0640x.v(i9);
            i11 += C0627j.x(c0640x.f11410b[i9]);
            i9++;
        }
        return i11;
    }

    public static int e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof M) {
            M m = (M) list;
            if (size <= 0) {
                return 0;
            }
            m.v(0);
            throw null;
        }
        int i9 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            i9 += C0627j.B(((Long) list.get(i10)).longValue());
        }
        return i9;
    }

    public static int f(List list) {
        int size = list.size();
        int i9 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C0640x)) {
            int i10 = 0;
            while (i9 < size) {
                int intValue = ((Integer) list.get(i9)).intValue();
                i10 += C0627j.A((intValue >> 31) ^ (intValue << 1));
                i9++;
            }
            return i10;
        }
        C0640x c0640x = (C0640x) list;
        int i11 = 0;
        while (i9 < size) {
            c0640x.v(i9);
            int i12 = c0640x.f11410b[i9];
            i11 += C0627j.A((i12 >> 31) ^ (i12 << 1));
            i9++;
        }
        return i11;
    }

    public static int g(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof M) {
            M m = (M) list;
            if (size <= 0) {
                return 0;
            }
            m.v(0);
            throw null;
        }
        int i9 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            long longValue = ((Long) list.get(i10)).longValue();
            i9 += C0627j.B((longValue >> 63) ^ (longValue << 1));
        }
        return i9;
    }

    public static int h(List list) {
        int size = list.size();
        int i9 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C0640x)) {
            int i10 = 0;
            while (i9 < size) {
                i10 += C0627j.A(((Integer) list.get(i9)).intValue());
                i9++;
            }
            return i10;
        }
        C0640x c0640x = (C0640x) list;
        int i11 = 0;
        while (i9 < size) {
            c0640x.v(i9);
            i11 += C0627j.A(c0640x.f11410b[i9]);
            i9++;
        }
        return i11;
    }

    public static int i(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof M) {
            M m = (M) list;
            if (size <= 0) {
                return 0;
            }
            m.v(0);
            throw null;
        }
        int i9 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            i9 += C0627j.B(((Long) list.get(i10)).longValue());
        }
        return i9;
    }

    public static void j(n0 n0Var, Object obj, Object obj2) {
        n0Var.getClass();
        AbstractC0639w abstractC0639w = (AbstractC0639w) obj;
        m0 m0Var = abstractC0639w.unknownFields;
        m0 m0Var2 = ((AbstractC0639w) obj2).unknownFields;
        m0 m0Var3 = m0.f11374f;
        if (!m0Var3.equals(m0Var2)) {
            if (m0Var3.equals(m0Var)) {
                int i9 = m0Var.f11375a + m0Var2.f11375a;
                int[] copyOf = Arrays.copyOf(m0Var.f11376b, i9);
                System.arraycopy(m0Var2.f11376b, 0, copyOf, m0Var.f11375a, m0Var2.f11375a);
                Object[] copyOf2 = Arrays.copyOf(m0Var.f11377c, i9);
                System.arraycopy(m0Var2.f11377c, 0, copyOf2, m0Var.f11375a, m0Var2.f11375a);
                m0Var = new m0(i9, copyOf, copyOf2, true);
            } else {
                m0Var.getClass();
                if (!m0Var2.equals(m0Var3)) {
                    if (!m0Var.f11379e) {
                        throw new UnsupportedOperationException();
                    }
                    int i10 = m0Var.f11375a + m0Var2.f11375a;
                    m0Var.a(i10);
                    System.arraycopy(m0Var2.f11376b, 0, m0Var.f11376b, m0Var.f11375a, m0Var2.f11375a);
                    System.arraycopy(m0Var2.f11377c, 0, m0Var.f11377c, m0Var.f11375a, m0Var2.f11375a);
                    m0Var.f11375a = i10;
                }
            }
        }
        abstractC0639w.unknownFields = m0Var;
    }

    public static boolean k(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static void l(int i9, List list, O o8, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0627j c0627j = (C0627j) o8.f11311a;
        if (!z8) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                boolean booleanValue = ((Boolean) list.get(i10)).booleanValue();
                c0627j.L(i9, 0);
                c0627j.C(booleanValue ? (byte) 1 : (byte) 0);
            }
            return;
        }
        c0627j.L(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Boolean) list.get(i12)).getClass();
            Logger logger = C0627j.f11362g;
            i11++;
        }
        c0627j.M(i11);
        for (int i13 = 0; i13 < list.size(); i13++) {
            c0627j.C(((Boolean) list.get(i13)).booleanValue() ? (byte) 1 : (byte) 0);
        }
    }

    public static void m(int i9, List list, O o8, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0627j c0627j = (C0627j) o8.f11311a;
        int i10 = 0;
        if (!z8) {
            while (i10 < list.size()) {
                double doubleValue = ((Double) list.get(i10)).doubleValue();
                c0627j.getClass();
                c0627j.H(i9, Double.doubleToRawLongBits(doubleValue));
                i10++;
            }
            return;
        }
        c0627j.L(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Double) list.get(i12)).getClass();
            Logger logger = C0627j.f11362g;
            i11 += 8;
        }
        c0627j.M(i11);
        while (i10 < list.size()) {
            c0627j.I(Double.doubleToRawLongBits(((Double) list.get(i10)).doubleValue()));
            i10++;
        }
    }

    public static void n(int i9, List list, O o8, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0627j c0627j = (C0627j) o8.f11311a;
        if (!z8) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                int intValue = ((Integer) list.get(i10)).intValue();
                c0627j.L(i9, 0);
                c0627j.J(intValue);
            }
            return;
        }
        c0627j.L(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            i11 += C0627j.x(((Integer) list.get(i12)).intValue());
        }
        c0627j.M(i11);
        for (int i13 = 0; i13 < list.size(); i13++) {
            c0627j.J(((Integer) list.get(i13)).intValue());
        }
    }

    public static void o(int i9, List list, O o8, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0627j c0627j = (C0627j) o8.f11311a;
        int i10 = 0;
        if (!z8) {
            while (i10 < list.size()) {
                c0627j.F(i9, ((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        c0627j.L(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Integer) list.get(i12)).getClass();
            Logger logger = C0627j.f11362g;
            i11 += 4;
        }
        c0627j.M(i11);
        while (i10 < list.size()) {
            c0627j.G(((Integer) list.get(i10)).intValue());
            i10++;
        }
    }

    public static void p(int i9, List list, O o8, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0627j c0627j = (C0627j) o8.f11311a;
        int i10 = 0;
        if (!z8) {
            while (i10 < list.size()) {
                c0627j.H(i9, ((Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        c0627j.L(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Long) list.get(i12)).getClass();
            Logger logger = C0627j.f11362g;
            i11 += 8;
        }
        c0627j.M(i11);
        while (i10 < list.size()) {
            c0627j.I(((Long) list.get(i10)).longValue());
            i10++;
        }
    }

    public static void q(int i9, List list, O o8, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0627j c0627j = (C0627j) o8.f11311a;
        int i10 = 0;
        if (!z8) {
            while (i10 < list.size()) {
                float floatValue = ((Float) list.get(i10)).floatValue();
                c0627j.getClass();
                c0627j.F(i9, Float.floatToRawIntBits(floatValue));
                i10++;
            }
            return;
        }
        c0627j.L(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Float) list.get(i12)).getClass();
            Logger logger = C0627j.f11362g;
            i11 += 4;
        }
        c0627j.M(i11);
        while (i10 < list.size()) {
            c0627j.G(Float.floatToRawIntBits(((Float) list.get(i10)).floatValue()));
            i10++;
        }
    }

    public static void r(int i9, List list, O o8, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0627j c0627j = (C0627j) o8.f11311a;
        if (!z8) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                int intValue = ((Integer) list.get(i10)).intValue();
                c0627j.L(i9, 0);
                c0627j.J(intValue);
            }
            return;
        }
        c0627j.L(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            i11 += C0627j.x(((Integer) list.get(i12)).intValue());
        }
        c0627j.M(i11);
        for (int i13 = 0; i13 < list.size(); i13++) {
            c0627j.J(((Integer) list.get(i13)).intValue());
        }
    }

    public static void s(int i9, List list, O o8, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0627j c0627j = (C0627j) o8.f11311a;
        int i10 = 0;
        if (!z8) {
            while (i10 < list.size()) {
                c0627j.N(i9, ((Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        c0627j.L(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            i11 += C0627j.B(((Long) list.get(i12)).longValue());
        }
        c0627j.M(i11);
        while (i10 < list.size()) {
            c0627j.O(((Long) list.get(i10)).longValue());
            i10++;
        }
    }

    public static void t(int i9, List list, O o8, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0627j c0627j = (C0627j) o8.f11311a;
        int i10 = 0;
        if (!z8) {
            while (i10 < list.size()) {
                c0627j.F(i9, ((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        c0627j.L(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Integer) list.get(i12)).getClass();
            Logger logger = C0627j.f11362g;
            i11 += 4;
        }
        c0627j.M(i11);
        while (i10 < list.size()) {
            c0627j.G(((Integer) list.get(i10)).intValue());
            i10++;
        }
    }

    public static void u(int i9, List list, O o8, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0627j c0627j = (C0627j) o8.f11311a;
        int i10 = 0;
        if (!z8) {
            while (i10 < list.size()) {
                c0627j.H(i9, ((Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        c0627j.L(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Long) list.get(i12)).getClass();
            Logger logger = C0627j.f11362g;
            i11 += 8;
        }
        c0627j.M(i11);
        while (i10 < list.size()) {
            c0627j.I(((Long) list.get(i10)).longValue());
            i10++;
        }
    }

    public static void v(int i9, List list, O o8, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0627j c0627j = (C0627j) o8.f11311a;
        if (!z8) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                int intValue = ((Integer) list.get(i10)).intValue();
                c0627j.L(i9, 0);
                c0627j.M((intValue >> 31) ^ (intValue << 1));
            }
            return;
        }
        c0627j.L(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            int intValue2 = ((Integer) list.get(i12)).intValue();
            i11 += C0627j.A((intValue2 >> 31) ^ (intValue2 << 1));
        }
        c0627j.M(i11);
        for (int i13 = 0; i13 < list.size(); i13++) {
            int intValue3 = ((Integer) list.get(i13)).intValue();
            c0627j.M((intValue3 >> 31) ^ (intValue3 << 1));
        }
    }

    public static void w(int i9, List list, O o8, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0627j c0627j = (C0627j) o8.f11311a;
        int i10 = 0;
        if (!z8) {
            while (i10 < list.size()) {
                long longValue = ((Long) list.get(i10)).longValue();
                c0627j.N(i9, (longValue >> 63) ^ (longValue << 1));
                i10++;
            }
            return;
        }
        c0627j.L(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            long longValue2 = ((Long) list.get(i12)).longValue();
            i11 += C0627j.B((longValue2 >> 63) ^ (longValue2 << 1));
        }
        c0627j.M(i11);
        while (i10 < list.size()) {
            long longValue3 = ((Long) list.get(i10)).longValue();
            c0627j.O((longValue3 >> 63) ^ (longValue3 << 1));
            i10++;
        }
    }

    public static void x(int i9, List list, O o8, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0627j c0627j = (C0627j) o8.f11311a;
        if (!z8) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                int intValue = ((Integer) list.get(i10)).intValue();
                c0627j.L(i9, 0);
                c0627j.M(intValue);
            }
            return;
        }
        c0627j.L(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            i11 += C0627j.A(((Integer) list.get(i12)).intValue());
        }
        c0627j.M(i11);
        for (int i13 = 0; i13 < list.size(); i13++) {
            c0627j.M(((Integer) list.get(i13)).intValue());
        }
    }

    public static void y(int i9, List list, O o8, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0627j c0627j = (C0627j) o8.f11311a;
        int i10 = 0;
        if (!z8) {
            while (i10 < list.size()) {
                c0627j.N(i9, ((Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        c0627j.L(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            i11 += C0627j.B(((Long) list.get(i12)).longValue());
        }
        c0627j.M(i11);
        while (i10 < list.size()) {
            c0627j.O(((Long) list.get(i10)).longValue());
            i10++;
        }
    }
}
