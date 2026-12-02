package com.google.crypto.tink.shaded.protobuf;

import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class i0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Class f7027a;

    /* renamed from: b, reason: collision with root package name */
    public static final k0 f7028b;

    /* renamed from: c, reason: collision with root package name */
    public static final k0 f7029c;

    /* renamed from: d, reason: collision with root package name */
    public static final m0 f7030d;

    /* JADX WARN: Type inference failed for: r0v6, types: [com.google.crypto.tink.shaded.protobuf.m0, java.lang.Object] */
    static {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            cls = null;
        }
        f7027a = cls;
        f7028b = v(false);
        f7029c = v(true);
        f7030d = new Object();
    }

    public static void A(int i6, List list, P p6, boolean z3) {
        if (list != null && !list.isEmpty()) {
            C0884l c0884l = (C0884l) p6.f6974a;
            int i7 = 0;
            if (z3) {
                c0884l.r(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    ((Double) list.get(i9)).getClass();
                    Logger logger = C0884l.f7042e;
                    i8 += 8;
                }
                c0884l.s(i8);
                while (i7 < list.size()) {
                    c0884l.p(Double.doubleToRawLongBits(((Double) list.get(i7)).doubleValue()));
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                double doubleValue = ((Double) list.get(i7)).doubleValue();
                c0884l.getClass();
                c0884l.o(Double.doubleToRawLongBits(doubleValue), i6);
                i7++;
            }
        }
    }

    public static void B(int i6, List list, P p6, boolean z3) {
        if (list != null && !list.isEmpty()) {
            C0884l c0884l = (C0884l) p6.f6974a;
            if (z3) {
                c0884l.r(i6, 2);
                int i7 = 0;
                for (int i8 = 0; i8 < list.size(); i8++) {
                    i7 += C0884l.f(((Integer) list.get(i8)).intValue());
                }
                c0884l.s(i7);
                for (int i9 = 0; i9 < list.size(); i9++) {
                    c0884l.q(((Integer) list.get(i9)).intValue());
                }
                return;
            }
            for (int i10 = 0; i10 < list.size(); i10++) {
                int intValue = ((Integer) list.get(i10)).intValue();
                c0884l.r(i6, 0);
                c0884l.q(intValue);
            }
        }
    }

    public static void C(int i6, List list, P p6, boolean z3) {
        if (list != null && !list.isEmpty()) {
            C0884l c0884l = (C0884l) p6.f6974a;
            int i7 = 0;
            if (z3) {
                c0884l.r(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    ((Integer) list.get(i9)).getClass();
                    Logger logger = C0884l.f7042e;
                    i8 += 4;
                }
                c0884l.s(i8);
                while (i7 < list.size()) {
                    c0884l.n(((Integer) list.get(i7)).intValue());
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                c0884l.m(i6, ((Integer) list.get(i7)).intValue());
                i7++;
            }
        }
    }

    public static void D(int i6, List list, P p6, boolean z3) {
        if (list != null && !list.isEmpty()) {
            C0884l c0884l = (C0884l) p6.f6974a;
            int i7 = 0;
            if (z3) {
                c0884l.r(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    ((Long) list.get(i9)).getClass();
                    Logger logger = C0884l.f7042e;
                    i8 += 8;
                }
                c0884l.s(i8);
                while (i7 < list.size()) {
                    c0884l.p(((Long) list.get(i7)).longValue());
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                c0884l.o(((Long) list.get(i7)).longValue(), i6);
                i7++;
            }
        }
    }

    public static void E(int i6, List list, P p6, boolean z3) {
        if (list != null && !list.isEmpty()) {
            C0884l c0884l = (C0884l) p6.f6974a;
            int i7 = 0;
            if (z3) {
                c0884l.r(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    ((Float) list.get(i9)).getClass();
                    Logger logger = C0884l.f7042e;
                    i8 += 4;
                }
                c0884l.s(i8);
                while (i7 < list.size()) {
                    c0884l.n(Float.floatToRawIntBits(((Float) list.get(i7)).floatValue()));
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                float floatValue = ((Float) list.get(i7)).floatValue();
                c0884l.getClass();
                c0884l.m(i6, Float.floatToRawIntBits(floatValue));
                i7++;
            }
        }
    }

    public static void F(int i6, List list, P p6, h0 h0Var) {
        if (list != null && !list.isEmpty()) {
            p6.getClass();
            for (int i7 = 0; i7 < list.size(); i7++) {
                p6.h(i6, list.get(i7), h0Var);
            }
        }
    }

    public static void G(int i6, List list, P p6, boolean z3) {
        if (list != null && !list.isEmpty()) {
            C0884l c0884l = (C0884l) p6.f6974a;
            if (z3) {
                c0884l.r(i6, 2);
                int i7 = 0;
                for (int i8 = 0; i8 < list.size(); i8++) {
                    i7 += C0884l.f(((Integer) list.get(i8)).intValue());
                }
                c0884l.s(i7);
                for (int i9 = 0; i9 < list.size(); i9++) {
                    c0884l.q(((Integer) list.get(i9)).intValue());
                }
                return;
            }
            for (int i10 = 0; i10 < list.size(); i10++) {
                int intValue = ((Integer) list.get(i10)).intValue();
                c0884l.r(i6, 0);
                c0884l.q(intValue);
            }
        }
    }

    public static void H(int i6, List list, P p6, boolean z3) {
        if (list != null && !list.isEmpty()) {
            C0884l c0884l = (C0884l) p6.f6974a;
            int i7 = 0;
            if (z3) {
                c0884l.r(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    i8 += C0884l.j(((Long) list.get(i9)).longValue());
                }
                c0884l.s(i8);
                while (i7 < list.size()) {
                    c0884l.u(((Long) list.get(i7)).longValue());
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                c0884l.t(((Long) list.get(i7)).longValue(), i6);
                i7++;
            }
        }
    }

    public static void I(int i6, List list, P p6, h0 h0Var) {
        if (list != null && !list.isEmpty()) {
            p6.getClass();
            for (int i7 = 0; i7 < list.size(); i7++) {
                p6.k(i6, list.get(i7), h0Var);
            }
        }
    }

    public static void J(int i6, List list, P p6, boolean z3) {
        if (list != null && !list.isEmpty()) {
            C0884l c0884l = (C0884l) p6.f6974a;
            int i7 = 0;
            if (z3) {
                c0884l.r(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    ((Integer) list.get(i9)).getClass();
                    Logger logger = C0884l.f7042e;
                    i8 += 4;
                }
                c0884l.s(i8);
                while (i7 < list.size()) {
                    c0884l.n(((Integer) list.get(i7)).intValue());
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                c0884l.m(i6, ((Integer) list.get(i7)).intValue());
                i7++;
            }
        }
    }

    public static void K(int i6, List list, P p6, boolean z3) {
        if (list != null && !list.isEmpty()) {
            C0884l c0884l = (C0884l) p6.f6974a;
            int i7 = 0;
            if (z3) {
                c0884l.r(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    ((Long) list.get(i9)).getClass();
                    Logger logger = C0884l.f7042e;
                    i8 += 8;
                }
                c0884l.s(i8);
                while (i7 < list.size()) {
                    c0884l.p(((Long) list.get(i7)).longValue());
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                c0884l.o(((Long) list.get(i7)).longValue(), i6);
                i7++;
            }
        }
    }

    public static void L(int i6, List list, P p6, boolean z3) {
        if (list != null && !list.isEmpty()) {
            C0884l c0884l = (C0884l) p6.f6974a;
            if (z3) {
                c0884l.r(i6, 2);
                int i7 = 0;
                for (int i8 = 0; i8 < list.size(); i8++) {
                    int intValue = ((Integer) list.get(i8)).intValue();
                    i7 += C0884l.i((intValue >> 31) ^ (intValue << 1));
                }
                c0884l.s(i7);
                for (int i9 = 0; i9 < list.size(); i9++) {
                    int intValue2 = ((Integer) list.get(i9)).intValue();
                    c0884l.s((intValue2 >> 31) ^ (intValue2 << 1));
                }
                return;
            }
            for (int i10 = 0; i10 < list.size(); i10++) {
                int intValue3 = ((Integer) list.get(i10)).intValue();
                c0884l.r(i6, 0);
                c0884l.s((intValue3 >> 31) ^ (intValue3 << 1));
            }
        }
    }

    public static void M(int i6, List list, P p6, boolean z3) {
        if (list != null && !list.isEmpty()) {
            C0884l c0884l = (C0884l) p6.f6974a;
            int i7 = 0;
            if (z3) {
                c0884l.r(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    long longValue = ((Long) list.get(i9)).longValue();
                    i8 += C0884l.j((longValue >> 63) ^ (longValue << 1));
                }
                c0884l.s(i8);
                while (i7 < list.size()) {
                    long longValue2 = ((Long) list.get(i7)).longValue();
                    c0884l.u((longValue2 >> 63) ^ (longValue2 << 1));
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                long longValue3 = ((Long) list.get(i7)).longValue();
                c0884l.t((longValue3 >> 63) ^ (longValue3 << 1), i6);
                i7++;
            }
        }
    }

    public static void N(int i6, List list, P p6) {
        if (list != null && !list.isEmpty()) {
            C0884l c0884l = (C0884l) p6.f6974a;
            if (list instanceof J) {
                J j = (J) list;
                for (int i7 = 0; i7 < list.size(); i7++) {
                    Object E6 = j.E(i7);
                    if (E6 instanceof String) {
                        String str = (String) E6;
                        c0884l.r(i6, 2);
                        int i8 = c0884l.f7046c;
                        byte[] bArr = c0884l.f7045b;
                        int i9 = c0884l.f7047d;
                        try {
                            int i10 = C0884l.i(str.length() * 3);
                            int i11 = C0884l.i(str.length());
                            if (i11 == i10) {
                                int i12 = i9 + i11;
                                c0884l.f7047d = i12;
                                int b6 = x0.f7078a.b(str, bArr, i12, i8 - i12);
                                c0884l.f7047d = i9;
                                c0884l.s((b6 - i9) - i11);
                                c0884l.f7047d = b6;
                            } else {
                                c0884l.s(x0.b(str));
                                int i13 = c0884l.f7047d;
                                c0884l.f7047d = x0.f7078a.b(str, bArr, i13, i8 - i13);
                            }
                        } catch (w0 e5) {
                            c0884l.f7047d = i9;
                            C0884l.f7042e.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e5);
                            byte[] bytes = str.getBytes(F.f6965a);
                            try {
                                c0884l.s(bytes.length);
                                c0884l.l(bytes, 0, bytes.length);
                            } catch (IndexOutOfBoundsException e6) {
                                throw new C0885m(e6);
                            }
                        } catch (IndexOutOfBoundsException e7) {
                            throw new C0885m(e7);
                        }
                    } else {
                        AbstractC0880h abstractC0880h = (AbstractC0880h) E6;
                        c0884l.r(i6, 2);
                        c0884l.s(abstractC0880h.size());
                        C0879g c0879g = (C0879g) abstractC0880h;
                        c0884l.l(c0879g.f7012Q, c0879g.i(), c0879g.size());
                    }
                }
                return;
            }
            for (int i14 = 0; i14 < list.size(); i14++) {
                String str2 = (String) list.get(i14);
                c0884l.r(i6, 2);
                int i15 = c0884l.f7046c;
                byte[] bArr2 = c0884l.f7045b;
                int i16 = c0884l.f7047d;
                try {
                    int i17 = C0884l.i(str2.length() * 3);
                    int i18 = C0884l.i(str2.length());
                    if (i18 == i17) {
                        int i19 = i16 + i18;
                        c0884l.f7047d = i19;
                        int b7 = x0.f7078a.b(str2, bArr2, i19, i15 - i19);
                        c0884l.f7047d = i16;
                        c0884l.s((b7 - i16) - i18);
                        c0884l.f7047d = b7;
                    } else {
                        c0884l.s(x0.b(str2));
                        int i20 = c0884l.f7047d;
                        c0884l.f7047d = x0.f7078a.b(str2, bArr2, i20, i15 - i20);
                    }
                } catch (w0 e8) {
                    c0884l.f7047d = i16;
                    C0884l.f7042e.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e8);
                    byte[] bytes2 = str2.getBytes(F.f6965a);
                    try {
                        c0884l.s(bytes2.length);
                        c0884l.l(bytes2, 0, bytes2.length);
                    } catch (IndexOutOfBoundsException e9) {
                        throw new C0885m(e9);
                    }
                } catch (IndexOutOfBoundsException e10) {
                    throw new C0885m(e10);
                }
            }
        }
    }

    public static void O(int i6, List list, P p6, boolean z3) {
        if (list != null && !list.isEmpty()) {
            C0884l c0884l = (C0884l) p6.f6974a;
            if (z3) {
                c0884l.r(i6, 2);
                int i7 = 0;
                for (int i8 = 0; i8 < list.size(); i8++) {
                    i7 += C0884l.i(((Integer) list.get(i8)).intValue());
                }
                c0884l.s(i7);
                for (int i9 = 0; i9 < list.size(); i9++) {
                    c0884l.s(((Integer) list.get(i9)).intValue());
                }
                return;
            }
            for (int i10 = 0; i10 < list.size(); i10++) {
                int intValue = ((Integer) list.get(i10)).intValue();
                c0884l.r(i6, 0);
                c0884l.s(intValue);
            }
        }
    }

    public static void P(int i6, List list, P p6, boolean z3) {
        if (list != null && !list.isEmpty()) {
            C0884l c0884l = (C0884l) p6.f6974a;
            int i7 = 0;
            if (z3) {
                c0884l.r(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    i8 += C0884l.j(((Long) list.get(i9)).longValue());
                }
                c0884l.s(i8);
                while (i7 < list.size()) {
                    c0884l.u(((Long) list.get(i7)).longValue());
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                c0884l.t(((Long) list.get(i7)).longValue(), i6);
                i7++;
            }
        }
    }

    public static int a(int i6, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int h6 = C0884l.h(i6) * size;
        for (int i7 = 0; i7 < list.size(); i7++) {
            h6 += C0884l.b((AbstractC0880h) list.get(i7));
        }
        return h6;
    }

    public static int b(int i6, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0884l.h(i6) * size) + c(list);
    }

    public static int c(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof B) {
            B b6 = (B) list;
            if (size <= 0) {
                return 0;
            }
            b6.f(0);
            throw null;
        }
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            i6 += C0884l.f(((Integer) list.get(i7)).intValue());
        }
        return i6;
    }

    public static int d(int i6, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return C0884l.c(i6) * size;
    }

    public static int e(List list) {
        return list.size() * 4;
    }

    public static int f(int i6, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return C0884l.d(i6) * size;
    }

    public static int g(List list) {
        return list.size() * 8;
    }

    public static int h(int i6, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0884l.h(i6) * size) + i(list);
    }

    public static int i(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof B) {
            B b6 = (B) list;
            if (size <= 0) {
                return 0;
            }
            b6.f(0);
            throw null;
        }
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            i6 += C0884l.f(((Integer) list.get(i7)).intValue());
        }
        return i6;
    }

    public static int j(int i6, List list) {
        if (list.size() == 0) {
            return 0;
        }
        return (C0884l.h(i6) * list.size()) + k(list);
    }

    public static int k(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof N) {
            N n6 = (N) list;
            if (size <= 0) {
                return 0;
            }
            n6.f(0);
            throw null;
        }
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            i6 += C0884l.j(((Long) list.get(i7)).longValue());
        }
        return i6;
    }

    public static int l(int i6, List list, h0 h0Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int h6 = C0884l.h(i6) * size;
        for (int i7 = 0; i7 < size; i7++) {
            int b6 = ((AbstractC0873a) list.get(i7)).b(h0Var);
            h6 += C0884l.i(b6) + b6;
        }
        return h6;
    }

    public static int m(int i6, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0884l.h(i6) * size) + n(list);
    }

    public static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof B) {
            B b6 = (B) list;
            if (size <= 0) {
                return 0;
            }
            b6.f(0);
            throw null;
        }
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            int intValue = ((Integer) list.get(i7)).intValue();
            i6 += C0884l.i((intValue >> 31) ^ (intValue << 1));
        }
        return i6;
    }

    public static int o(int i6, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0884l.h(i6) * size) + p(list);
    }

    public static int p(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof N) {
            N n6 = (N) list;
            if (size <= 0) {
                return 0;
            }
            n6.f(0);
            throw null;
        }
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            long longValue = ((Long) list.get(i7)).longValue();
            i6 += C0884l.j((longValue >> 63) ^ (longValue << 1));
        }
        return i6;
    }

    public static int q(int i6, List list) {
        int size = list.size();
        int i7 = 0;
        if (size == 0) {
            return 0;
        }
        int h6 = C0884l.h(i6) * size;
        if (list instanceof J) {
            J j = (J) list;
            while (i7 < size) {
                Object E6 = j.E(i7);
                if (E6 instanceof AbstractC0880h) {
                    int size2 = ((AbstractC0880h) E6).size();
                    h6 = C0884l.i(size2) + size2 + h6;
                } else {
                    h6 = C0884l.g((String) E6) + h6;
                }
                i7++;
            }
            return h6;
        }
        while (i7 < size) {
            Object obj = list.get(i7);
            if (obj instanceof AbstractC0880h) {
                int size3 = ((AbstractC0880h) obj).size();
                h6 = C0884l.i(size3) + size3 + h6;
            } else {
                h6 = C0884l.g((String) obj) + h6;
            }
            i7++;
        }
        return h6;
    }

    public static int r(int i6, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0884l.h(i6) * size) + s(list);
    }

    public static int s(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof B) {
            B b6 = (B) list;
            if (size <= 0) {
                return 0;
            }
            b6.f(0);
            throw null;
        }
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            i6 += C0884l.i(((Integer) list.get(i7)).intValue());
        }
        return i6;
    }

    public static int t(int i6, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0884l.h(i6) * size) + u(list);
    }

    public static int u(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof N) {
            N n6 = (N) list;
            if (size <= 0) {
                return 0;
            }
            n6.f(0);
            throw null;
        }
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            i6 += C0884l.j(((Long) list.get(i7)).longValue());
        }
        return i6;
    }

    public static k0 v(boolean z3) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.crypto.tink.shaded.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (k0) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z3));
            } catch (Throwable unused2) {
                return null;
            }
        }
        return null;
    }

    public static void w(k0 k0Var, Object obj, Object obj2) {
        ((m0) k0Var).getClass();
        A a6 = (A) obj;
        l0 l0Var = a6.unknownFields;
        l0 l0Var2 = ((A) obj2).unknownFields;
        l0 l0Var3 = l0.f7048f;
        if (!l0Var3.equals(l0Var2)) {
            if (l0Var3.equals(l0Var)) {
                int i6 = l0Var.f7049a + l0Var2.f7049a;
                int[] copyOf = Arrays.copyOf(l0Var.f7050b, i6);
                System.arraycopy(l0Var2.f7050b, 0, copyOf, l0Var.f7049a, l0Var2.f7049a);
                Object[] copyOf2 = Arrays.copyOf(l0Var.f7051c, i6);
                System.arraycopy(l0Var2.f7051c, 0, copyOf2, l0Var.f7049a, l0Var2.f7049a);
                l0Var = new l0(i6, copyOf, copyOf2, true);
            } else {
                l0Var.getClass();
                if (!l0Var2.equals(l0Var3)) {
                    if (l0Var.f7053e) {
                        int i7 = l0Var.f7049a + l0Var2.f7049a;
                        l0Var.a(i7);
                        System.arraycopy(l0Var2.f7050b, 0, l0Var.f7050b, l0Var.f7049a, l0Var2.f7049a);
                        System.arraycopy(l0Var2.f7051c, 0, l0Var.f7051c, l0Var.f7049a, l0Var2.f7049a);
                        l0Var.f7049a = i7;
                    } else {
                        throw new UnsupportedOperationException();
                    }
                }
            }
        }
        a6.unknownFields = l0Var;
    }

    public static boolean x(Object obj, Object obj2) {
        if (obj != obj2) {
            if (obj == null || !obj.equals(obj2)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static void y(int i6, List list, P p6, boolean z3) {
        if (list != null && !list.isEmpty()) {
            C0884l c0884l = (C0884l) p6.f6974a;
            if (z3) {
                c0884l.r(i6, 2);
                int i7 = 0;
                for (int i8 = 0; i8 < list.size(); i8++) {
                    ((Boolean) list.get(i8)).getClass();
                    Logger logger = C0884l.f7042e;
                    i7++;
                }
                c0884l.s(i7);
                for (int i9 = 0; i9 < list.size(); i9++) {
                    c0884l.k(((Boolean) list.get(i9)).booleanValue() ? (byte) 1 : (byte) 0);
                }
                return;
            }
            for (int i10 = 0; i10 < list.size(); i10++) {
                boolean booleanValue = ((Boolean) list.get(i10)).booleanValue();
                c0884l.r(i6, 0);
                c0884l.k(booleanValue ? (byte) 1 : (byte) 0);
            }
        }
    }

    public static void z(int i6, List list, P p6) {
        if (list != null && !list.isEmpty()) {
            p6.getClass();
            for (int i7 = 0; i7 < list.size(); i7++) {
                C0884l c0884l = (C0884l) p6.f6974a;
                AbstractC0880h abstractC0880h = (AbstractC0880h) list.get(i7);
                c0884l.r(i6, 2);
                c0884l.s(abstractC0880h.size());
                C0879g c0879g = (C0879g) abstractC0880h;
                c0884l.l(c0879g.f7012Q, c0879g.i(), c0879g.size());
            }
        }
    }
}
