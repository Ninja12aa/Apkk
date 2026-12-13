package com.google.crypto.tink.shaded.protobuf;

import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public abstract class e0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Class f10854a;

    /* renamed from: b, reason: collision with root package name */
    public static final h0 f10855b;

    /* renamed from: c, reason: collision with root package name */
    public static final h0 f10856c;

    /* renamed from: d, reason: collision with root package name */
    public static final h0 f10857d;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            cls = null;
        }
        f10854a = cls;
        f10855b = w(false);
        f10856c = w(true);
        f10857d = new h0();
    }

    public static void A(int i9, List list, M m) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m.getClass();
        for (int i10 = 0; i10 < list.size(); i10++) {
            AbstractC0593i abstractC0593i = (AbstractC0593i) list.get(i10);
            C0596l c0596l = (C0596l) m.f10813a;
            c0596l.h0(i9, 2);
            c0596l.i0(abstractC0593i.size());
            C0592h c0592h = (C0592h) abstractC0593i;
            c0596l.b0(c0592h.f10867d, c0592h.z(), c0592h.size());
        }
    }

    public static void B(int i9, List list, M m, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0596l c0596l = (C0596l) m.f10813a;
        int i10 = 0;
        if (!z8) {
            while (i10 < list.size()) {
                double doubleValue = ((Double) list.get(i10)).doubleValue();
                c0596l.getClass();
                c0596l.e0(i9, Double.doubleToRawLongBits(doubleValue));
                i10++;
            }
            return;
        }
        c0596l.h0(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Double) list.get(i12)).getClass();
            Logger logger = C0596l.f10889g;
            i11 += 8;
        }
        c0596l.i0(i11);
        while (i10 < list.size()) {
            c0596l.f0(Double.doubleToRawLongBits(((Double) list.get(i10)).doubleValue()));
            i10++;
        }
    }

    public static void C(int i9, List list, M m, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0596l c0596l = (C0596l) m.f10813a;
        if (!z8) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                int intValue = ((Integer) list.get(i10)).intValue();
                c0596l.h0(i9, 0);
                c0596l.g0(intValue);
            }
            return;
        }
        c0596l.h0(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            i11 += C0596l.V(((Integer) list.get(i12)).intValue());
        }
        c0596l.i0(i11);
        for (int i13 = 0; i13 < list.size(); i13++) {
            c0596l.g0(((Integer) list.get(i13)).intValue());
        }
    }

    public static void D(int i9, List list, M m, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0596l c0596l = (C0596l) m.f10813a;
        int i10 = 0;
        if (!z8) {
            while (i10 < list.size()) {
                c0596l.c0(i9, ((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        c0596l.h0(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Integer) list.get(i12)).getClass();
            Logger logger = C0596l.f10889g;
            i11 += 4;
        }
        c0596l.i0(i11);
        while (i10 < list.size()) {
            c0596l.d0(((Integer) list.get(i10)).intValue());
            i10++;
        }
    }

    public static void E(int i9, List list, M m, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0596l c0596l = (C0596l) m.f10813a;
        int i10 = 0;
        if (!z8) {
            while (i10 < list.size()) {
                c0596l.e0(i9, ((Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        c0596l.h0(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Long) list.get(i12)).getClass();
            Logger logger = C0596l.f10889g;
            i11 += 8;
        }
        c0596l.i0(i11);
        while (i10 < list.size()) {
            c0596l.f0(((Long) list.get(i10)).longValue());
            i10++;
        }
    }

    public static void F(int i9, List list, M m, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0596l c0596l = (C0596l) m.f10813a;
        int i10 = 0;
        if (!z8) {
            while (i10 < list.size()) {
                float floatValue = ((Float) list.get(i10)).floatValue();
                c0596l.getClass();
                c0596l.c0(i9, Float.floatToRawIntBits(floatValue));
                i10++;
            }
            return;
        }
        c0596l.h0(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Float) list.get(i12)).getClass();
            Logger logger = C0596l.f10889g;
            i11 += 4;
        }
        c0596l.i0(i11);
        while (i10 < list.size()) {
            c0596l.d0(Float.floatToRawIntBits(((Float) list.get(i10)).floatValue()));
            i10++;
        }
    }

    public static void G(int i9, List list, M m, d0 d0Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m.getClass();
        for (int i10 = 0; i10 < list.size(); i10++) {
            m.b(i9, list.get(i10), d0Var);
        }
    }

    public static void H(int i9, List list, M m, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0596l c0596l = (C0596l) m.f10813a;
        if (!z8) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                int intValue = ((Integer) list.get(i10)).intValue();
                c0596l.h0(i9, 0);
                c0596l.g0(intValue);
            }
            return;
        }
        c0596l.h0(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            i11 += C0596l.V(((Integer) list.get(i12)).intValue());
        }
        c0596l.i0(i11);
        for (int i13 = 0; i13 < list.size(); i13++) {
            c0596l.g0(((Integer) list.get(i13)).intValue());
        }
    }

    public static void I(int i9, List list, M m, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0596l c0596l = (C0596l) m.f10813a;
        int i10 = 0;
        if (!z8) {
            while (i10 < list.size()) {
                c0596l.j0(i9, ((Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        c0596l.h0(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            i11 += C0596l.Z(((Long) list.get(i12)).longValue());
        }
        c0596l.i0(i11);
        while (i10 < list.size()) {
            c0596l.k0(((Long) list.get(i10)).longValue());
            i10++;
        }
    }

    public static void J(int i9, List list, M m, d0 d0Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m.getClass();
        for (int i10 = 0; i10 < list.size(); i10++) {
            m.c(i9, list.get(i10), d0Var);
        }
    }

    public static void K(int i9, List list, M m, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0596l c0596l = (C0596l) m.f10813a;
        int i10 = 0;
        if (!z8) {
            while (i10 < list.size()) {
                c0596l.c0(i9, ((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        c0596l.h0(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Integer) list.get(i12)).getClass();
            Logger logger = C0596l.f10889g;
            i11 += 4;
        }
        c0596l.i0(i11);
        while (i10 < list.size()) {
            c0596l.d0(((Integer) list.get(i10)).intValue());
            i10++;
        }
    }

    public static void L(int i9, List list, M m, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0596l c0596l = (C0596l) m.f10813a;
        int i10 = 0;
        if (!z8) {
            while (i10 < list.size()) {
                c0596l.e0(i9, ((Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        c0596l.h0(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Long) list.get(i12)).getClass();
            Logger logger = C0596l.f10889g;
            i11 += 8;
        }
        c0596l.i0(i11);
        while (i10 < list.size()) {
            c0596l.f0(((Long) list.get(i10)).longValue());
            i10++;
        }
    }

    public static void M(int i9, List list, M m, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0596l c0596l = (C0596l) m.f10813a;
        if (!z8) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                int intValue = ((Integer) list.get(i10)).intValue();
                c0596l.h0(i9, 0);
                c0596l.i0((intValue >> 31) ^ (intValue << 1));
            }
            return;
        }
        c0596l.h0(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            int intValue2 = ((Integer) list.get(i12)).intValue();
            i11 += C0596l.Y((intValue2 >> 31) ^ (intValue2 << 1));
        }
        c0596l.i0(i11);
        for (int i13 = 0; i13 < list.size(); i13++) {
            int intValue3 = ((Integer) list.get(i13)).intValue();
            c0596l.i0((intValue3 >> 31) ^ (intValue3 << 1));
        }
    }

    public static void N(int i9, List list, M m, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0596l c0596l = (C0596l) m.f10813a;
        int i10 = 0;
        if (!z8) {
            while (i10 < list.size()) {
                long longValue = ((Long) list.get(i10)).longValue();
                c0596l.j0(i9, (longValue >> 63) ^ (longValue << 1));
                i10++;
            }
            return;
        }
        c0596l.h0(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            long longValue2 = ((Long) list.get(i12)).longValue();
            i11 += C0596l.Z((longValue2 >> 63) ^ (longValue2 << 1));
        }
        c0596l.i0(i11);
        while (i10 < list.size()) {
            long longValue3 = ((Long) list.get(i10)).longValue();
            c0596l.k0((longValue3 >> 63) ^ (longValue3 << 1));
            i10++;
        }
    }

    public static void O(int i9, List list, M m) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m.getClass();
        boolean z8 = list instanceof G;
        C0596l c0596l = (C0596l) m.f10813a;
        if (!z8) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                String str = (String) list.get(i10);
                c0596l.h0(i9, 2);
                int i11 = c0596l.f10894f;
                try {
                    int Y3 = C0596l.Y(str.length() * 3);
                    int Y8 = C0596l.Y(str.length());
                    byte[] bArr = c0596l.f10892d;
                    int i12 = c0596l.f10893e;
                    if (Y8 == Y3) {
                        int i13 = i11 + Y8;
                        c0596l.f10894f = i13;
                        int n2 = s0.f10915a.n(str, bArr, i13, i12 - i13);
                        c0596l.f10894f = i11;
                        c0596l.i0((n2 - i11) - Y8);
                        c0596l.f10894f = n2;
                    } else {
                        c0596l.i0(s0.b(str));
                        int i14 = c0596l.f10894f;
                        c0596l.f10894f = s0.f10915a.n(str, bArr, i14, i12 - i14);
                    }
                } catch (r0 e9) {
                    c0596l.f10894f = i11;
                    C0596l.f10889g.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e9);
                    byte[] bytes = str.getBytes(B.f10792a);
                    try {
                        c0596l.i0(bytes.length);
                        c0596l.b0(bytes, 0, bytes.length);
                    } catch (IndexOutOfBoundsException e10) {
                        throw new C0597m(e10);
                    }
                } catch (IndexOutOfBoundsException e11) {
                    throw new C0597m(e11);
                }
            }
            return;
        }
        G g2 = (G) list;
        for (int i15 = 0; i15 < list.size(); i15++) {
            Object c3 = g2.c(i15);
            if (c3 instanceof String) {
                String str2 = (String) c3;
                c0596l.h0(i9, 2);
                int i16 = c0596l.f10894f;
                try {
                    int Y9 = C0596l.Y(str2.length() * 3);
                    int Y10 = C0596l.Y(str2.length());
                    byte[] bArr2 = c0596l.f10892d;
                    int i17 = c0596l.f10893e;
                    if (Y10 == Y9) {
                        int i18 = i16 + Y10;
                        c0596l.f10894f = i18;
                        int n5 = s0.f10915a.n(str2, bArr2, i18, i17 - i18);
                        c0596l.f10894f = i16;
                        c0596l.i0((n5 - i16) - Y10);
                        c0596l.f10894f = n5;
                    } else {
                        c0596l.i0(s0.b(str2));
                        int i19 = c0596l.f10894f;
                        c0596l.f10894f = s0.f10915a.n(str2, bArr2, i19, i17 - i19);
                    }
                } catch (r0 e12) {
                    c0596l.f10894f = i16;
                    C0596l.f10889g.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e12);
                    byte[] bytes2 = str2.getBytes(B.f10792a);
                    try {
                        c0596l.i0(bytes2.length);
                        c0596l.b0(bytes2, 0, bytes2.length);
                    } catch (IndexOutOfBoundsException e13) {
                        throw new C0597m(e13);
                    }
                } catch (IndexOutOfBoundsException e14) {
                    throw new C0597m(e14);
                }
            } else {
                AbstractC0593i abstractC0593i = (AbstractC0593i) c3;
                c0596l.h0(i9, 2);
                c0596l.i0(abstractC0593i.size());
                C0592h c0592h = (C0592h) abstractC0593i;
                c0596l.b0(c0592h.f10867d, c0592h.z(), c0592h.size());
            }
        }
    }

    public static void P(int i9, List list, M m, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0596l c0596l = (C0596l) m.f10813a;
        if (!z8) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                int intValue = ((Integer) list.get(i10)).intValue();
                c0596l.h0(i9, 0);
                c0596l.i0(intValue);
            }
            return;
        }
        c0596l.h0(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            i11 += C0596l.Y(((Integer) list.get(i12)).intValue());
        }
        c0596l.i0(i11);
        for (int i13 = 0; i13 < list.size(); i13++) {
            c0596l.i0(((Integer) list.get(i13)).intValue());
        }
    }

    public static void Q(int i9, List list, M m, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0596l c0596l = (C0596l) m.f10813a;
        int i10 = 0;
        if (!z8) {
            while (i10 < list.size()) {
                c0596l.j0(i9, ((Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        c0596l.h0(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            i11 += C0596l.Z(((Long) list.get(i12)).longValue());
        }
        c0596l.i0(i11);
        while (i10 < list.size()) {
            c0596l.k0(((Long) list.get(i10)).longValue());
            i10++;
        }
    }

    public static int a(int i9, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int X6 = C0596l.X(i9) * size;
        for (int i10 = 0; i10 < list.size(); i10++) {
            X6 += C0596l.R((AbstractC0593i) list.get(i10));
        }
        return X6;
    }

    public static int b(int i9, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0596l.X(i9) * size) + c(list);
    }

    public static int c(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof AbstractC0608y) {
            AbstractC0608y abstractC0608y = (AbstractC0608y) list;
            if (size <= 0) {
                return 0;
            }
            abstractC0608y.v(0);
            throw null;
        }
        int i9 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            i9 += C0596l.V(((Integer) list.get(i10)).intValue());
        }
        return i9;
    }

    public static int d(int i9, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return C0596l.S(i9) * size;
    }

    public static int e(List list) {
        return list.size() * 4;
    }

    public static int f(int i9, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return C0596l.T(i9) * size;
    }

    public static int g(List list) {
        return list.size() * 8;
    }

    public static int h(int i9, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0596l.X(i9) * size) + i(list);
    }

    public static int i(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof AbstractC0608y) {
            AbstractC0608y abstractC0608y = (AbstractC0608y) list;
            if (size <= 0) {
                return 0;
            }
            abstractC0608y.v(0);
            throw null;
        }
        int i9 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            i9 += C0596l.V(((Integer) list.get(i10)).intValue());
        }
        return i9;
    }

    public static int j(int i9, List list) {
        if (list.size() == 0) {
            return 0;
        }
        return (C0596l.X(i9) * list.size()) + k(list);
    }

    public static int k(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof K) {
            K k2 = (K) list;
            if (size <= 0) {
                return 0;
            }
            k2.v(0);
            throw null;
        }
        int i9 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            i9 += C0596l.Z(((Long) list.get(i10)).longValue());
        }
        return i9;
    }

    public static int l(int i9, List list, d0 d0Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int X6 = C0596l.X(i9) * size;
        for (int i10 = 0; i10 < size; i10++) {
            int b9 = ((AbstractC0585a) list.get(i10)).b(d0Var);
            X6 += C0596l.Y(b9) + b9;
        }
        return X6;
    }

    public static int m(int i9, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0596l.X(i9) * size) + n(list);
    }

    public static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof AbstractC0608y) {
            AbstractC0608y abstractC0608y = (AbstractC0608y) list;
            if (size <= 0) {
                return 0;
            }
            abstractC0608y.v(0);
            throw null;
        }
        int i9 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            int intValue = ((Integer) list.get(i10)).intValue();
            i9 += C0596l.Y((intValue >> 31) ^ (intValue << 1));
        }
        return i9;
    }

    public static int o(int i9, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0596l.X(i9) * size) + p(list);
    }

    public static int p(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof K) {
            K k2 = (K) list;
            if (size <= 0) {
                return 0;
            }
            k2.v(0);
            throw null;
        }
        int i9 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            long longValue = ((Long) list.get(i10)).longValue();
            i9 += C0596l.Z((longValue >> 63) ^ (longValue << 1));
        }
        return i9;
    }

    public static int q(int i9, List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        int X6 = C0596l.X(i9) * size;
        if (!(list instanceof G)) {
            while (i10 < size) {
                Object obj = list.get(i10);
                X6 = (obj instanceof AbstractC0593i ? C0596l.R((AbstractC0593i) obj) : C0596l.W((String) obj)) + X6;
                i10++;
            }
            return X6;
        }
        G g2 = (G) list;
        while (i10 < size) {
            Object c3 = g2.c(i10);
            X6 = (c3 instanceof AbstractC0593i ? C0596l.R((AbstractC0593i) c3) : C0596l.W((String) c3)) + X6;
            i10++;
        }
        return X6;
    }

    public static int r(int i9, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0596l.X(i9) * size) + s(list);
    }

    public static int s(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof AbstractC0608y) {
            AbstractC0608y abstractC0608y = (AbstractC0608y) list;
            if (size <= 0) {
                return 0;
            }
            abstractC0608y.v(0);
            throw null;
        }
        int i9 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            i9 += C0596l.Y(((Integer) list.get(i10)).intValue());
        }
        return i9;
    }

    public static int t(int i9, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0596l.X(i9) * size) + u(list);
    }

    public static int u(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof K) {
            K k2 = (K) list;
            if (size <= 0) {
                return 0;
            }
            k2.v(0);
            throw null;
        }
        int i9 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            i9 += C0596l.Z(((Long) list.get(i10)).longValue());
        }
        return i9;
    }

    public static h0 w(boolean z8) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.crypto.tink.shaded.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (h0) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z8));
            } catch (Throwable unused2) {
            }
        }
        return null;
    }

    public static void x(h0 h0Var, Object obj, Object obj2) {
        h0Var.getClass();
        AbstractC0607x abstractC0607x = (AbstractC0607x) obj;
        g0 g0Var = abstractC0607x.unknownFields;
        g0 g0Var2 = ((AbstractC0607x) obj2).unknownFields;
        g0 g0Var3 = g0.f10861f;
        if (!g0Var3.equals(g0Var2)) {
            if (g0Var3.equals(g0Var)) {
                int i9 = g0Var.f10862a + g0Var2.f10862a;
                int[] copyOf = Arrays.copyOf(g0Var.f10863b, i9);
                System.arraycopy(g0Var2.f10863b, 0, copyOf, g0Var.f10862a, g0Var2.f10862a);
                Object[] copyOf2 = Arrays.copyOf(g0Var.f10864c, i9);
                System.arraycopy(g0Var2.f10864c, 0, copyOf2, g0Var.f10862a, g0Var2.f10862a);
                g0Var = new g0(i9, copyOf, copyOf2, true);
            } else {
                g0Var.getClass();
                if (!g0Var2.equals(g0Var3)) {
                    if (!g0Var.f10866e) {
                        throw new UnsupportedOperationException();
                    }
                    int i10 = g0Var.f10862a + g0Var2.f10862a;
                    g0Var.a(i10);
                    System.arraycopy(g0Var2.f10863b, 0, g0Var.f10863b, g0Var.f10862a, g0Var2.f10862a);
                    System.arraycopy(g0Var2.f10864c, 0, g0Var.f10864c, g0Var.f10862a, g0Var2.f10862a);
                    g0Var.f10862a = i10;
                }
            }
        }
        abstractC0607x.unknownFields = g0Var;
    }

    public static boolean y(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static void z(int i9, List list, M m, boolean z8) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0596l c0596l = (C0596l) m.f10813a;
        if (!z8) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                boolean booleanValue = ((Boolean) list.get(i10)).booleanValue();
                c0596l.h0(i9, 0);
                c0596l.a0(booleanValue ? (byte) 1 : (byte) 0);
            }
            return;
        }
        c0596l.h0(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Boolean) list.get(i12)).getClass();
            Logger logger = C0596l.f10889g;
            i11++;
        }
        c0596l.i0(i11);
        for (int i13 = 0; i13 < list.size(); i13++) {
            c0596l.a0(((Boolean) list.get(i13)).booleanValue() ? (byte) 1 : (byte) 0);
        }
    }

    public static Object v(Object obj, int i9, List list, Object obj2, h0 h0Var) {
        return obj2;
    }
}
