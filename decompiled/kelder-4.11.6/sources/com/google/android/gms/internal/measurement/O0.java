package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class O0 {

    /* renamed from: a, reason: collision with root package name */
    public static final C0833g0 f7055a;

    static {
        int i5 = O.f7054a;
        f7055a = new C0833g0(1);
    }

    public static boolean a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static void b(Object obj, Object obj2) {
        AbstractC0863j0 abstractC0863j0 = (AbstractC0863j0) obj;
        T0 t02 = abstractC0863j0.zzc;
        T0 t03 = ((AbstractC0863j0) obj2).zzc;
        T0 t04 = T0.f7121f;
        if (!t04.equals(t03)) {
            if (t04.equals(t02)) {
                int i5 = t02.f7122a + t03.f7122a;
                int[] copyOf = Arrays.copyOf(t02.f7123b, i5);
                System.arraycopy(t03.f7123b, 0, copyOf, t02.f7122a, t03.f7122a);
                Object[] copyOf2 = Arrays.copyOf(t02.f7124c, i5);
                System.arraycopy(t03.f7124c, 0, copyOf2, t02.f7122a, t03.f7122a);
                t02 = new T0(i5, copyOf, copyOf2, true);
            } else {
                t02.getClass();
                if (!t03.equals(t04)) {
                    if (!t02.f7126e) {
                        throw new UnsupportedOperationException();
                    }
                    int i6 = t02.f7122a + t03.f7122a;
                    t02.e(i6);
                    System.arraycopy(t03.f7123b, 0, t02.f7123b, t02.f7122a, t03.f7122a);
                    System.arraycopy(t03.f7124c, 0, t02.f7124c, t02.f7122a, t03.f7122a);
                    t02.f7122a = i6;
                }
            }
        }
        abstractC0863j0.zzc = t02;
    }

    public static Object c(Object obj, int i5, InterfaceC0956t0 interfaceC0956t0, InterfaceC0893m0 interfaceC0893m0, Object obj2, C0833g0 c0833g0) {
        if (interfaceC0893m0 == null) {
            return obj2;
        }
        if (interfaceC0956t0 == null) {
            Iterator it = interfaceC0956t0.iterator();
            while (it.hasNext()) {
                int intValue = ((Integer) it.next()).intValue();
                if (!interfaceC0893m0.a(intValue)) {
                    if (obj2 == null) {
                        c0833g0.getClass();
                        obj2 = C0833g0.f(obj);
                    }
                    c0833g0.getClass();
                    ((T0) obj2).d(i5 << 3, Long.valueOf(intValue));
                    it.remove();
                }
            }
            return obj2;
        }
        int size = interfaceC0956t0.size();
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            Integer num = (Integer) interfaceC0956t0.get(i7);
            int intValue2 = num.intValue();
            if (interfaceC0893m0.a(intValue2)) {
                if (i7 != i6) {
                    interfaceC0956t0.set(i6, num);
                }
                i6++;
            } else {
                if (obj2 == null) {
                    c0833g0.getClass();
                    obj2 = C0833g0.f(obj);
                }
                c0833g0.getClass();
                ((T0) obj2).d(i5 << 3, Long.valueOf(intValue2));
            }
        }
        if (i6 != size) {
            interfaceC0956t0.subList(i6, size).clear();
        }
        return obj2;
    }

    public static void d(int i5, List list, P2 p22, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC0773a0 abstractC0773a0 = (AbstractC0773a0) p22.f7075T;
        int i6 = 0;
        if (!z2) {
            while (i6 < list.size()) {
                abstractC0773a0.w(i5, Double.doubleToRawLongBits(((Double) list.get(i6)).doubleValue()));
                i6++;
            }
            return;
        }
        abstractC0773a0.r(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            ((Double) list.get(i8)).getClass();
            i7 += 8;
        }
        abstractC0773a0.F(i7);
        while (i6 < list.size()) {
            abstractC0773a0.I(Double.doubleToRawLongBits(((Double) list.get(i6)).doubleValue()));
            i6++;
        }
    }

    public static void e(int i5, List list, P2 p22, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC0773a0 abstractC0773a0 = (AbstractC0773a0) p22.f7075T;
        int i6 = 0;
        if (!z2) {
            while (i6 < list.size()) {
                abstractC0773a0.u(i5, Float.floatToRawIntBits(((Float) list.get(i6)).floatValue()));
                i6++;
            }
            return;
        }
        abstractC0773a0.r(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            ((Float) list.get(i8)).getClass();
            i7 += 4;
        }
        abstractC0773a0.F(i7);
        while (i6 < list.size()) {
            abstractC0773a0.G(Float.floatToRawIntBits(((Float) list.get(i6)).floatValue()));
            i6++;
        }
    }

    public static void f(int i5, List list, P2 p22, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        p22.getClass();
        boolean z6 = list instanceof C1001y0;
        AbstractC0773a0 abstractC0773a0 = (AbstractC0773a0) p22.f7075T;
        int i6 = 0;
        if (!z6) {
            if (!z2) {
                while (i6 < list.size()) {
                    abstractC0773a0.v(i5, ((Long) list.get(i6)).longValue());
                    i6++;
                }
                return;
            }
            abstractC0773a0.r(i5, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                i7 += AbstractC0773a0.q(((Long) list.get(i8)).longValue());
            }
            abstractC0773a0.F(i7);
            while (i6 < list.size()) {
                abstractC0773a0.H(((Long) list.get(i6)).longValue());
                i6++;
            }
            return;
        }
        C1001y0 c1001y0 = (C1001y0) list;
        if (!z2) {
            while (i6 < c1001y0.f7673U) {
                abstractC0773a0.v(i5, c1001y0.b(i6));
                i6++;
            }
            return;
        }
        abstractC0773a0.r(i5, 2);
        int i9 = 0;
        for (int i10 = 0; i10 < c1001y0.f7673U; i10++) {
            i9 += AbstractC0773a0.q(c1001y0.b(i10));
        }
        abstractC0773a0.F(i9);
        while (i6 < c1001y0.f7673U) {
            abstractC0773a0.H(c1001y0.b(i6));
            i6++;
        }
    }

    public static void g(int i5, List list, P2 p22, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        p22.getClass();
        boolean z6 = list instanceof C1001y0;
        AbstractC0773a0 abstractC0773a0 = (AbstractC0773a0) p22.f7075T;
        int i6 = 0;
        if (!z6) {
            if (!z2) {
                while (i6 < list.size()) {
                    abstractC0773a0.v(i5, ((Long) list.get(i6)).longValue());
                    i6++;
                }
                return;
            }
            abstractC0773a0.r(i5, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                i7 += AbstractC0773a0.q(((Long) list.get(i8)).longValue());
            }
            abstractC0773a0.F(i7);
            while (i6 < list.size()) {
                abstractC0773a0.H(((Long) list.get(i6)).longValue());
                i6++;
            }
            return;
        }
        C1001y0 c1001y0 = (C1001y0) list;
        if (!z2) {
            while (i6 < c1001y0.f7673U) {
                abstractC0773a0.v(i5, c1001y0.b(i6));
                i6++;
            }
            return;
        }
        abstractC0773a0.r(i5, 2);
        int i9 = 0;
        for (int i10 = 0; i10 < c1001y0.f7673U; i10++) {
            i9 += AbstractC0773a0.q(c1001y0.b(i10));
        }
        abstractC0773a0.F(i9);
        while (i6 < c1001y0.f7673U) {
            abstractC0773a0.H(c1001y0.b(i6));
            i6++;
        }
    }

    public static void h(int i5, List list, P2 p22, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        p22.getClass();
        boolean z6 = list instanceof C1001y0;
        AbstractC0773a0 abstractC0773a0 = (AbstractC0773a0) p22.f7075T;
        int i6 = 0;
        if (!z6) {
            if (!z2) {
                while (i6 < list.size()) {
                    long longValue = ((Long) list.get(i6)).longValue();
                    abstractC0773a0.v(i5, (longValue >> 63) ^ (longValue + longValue));
                    i6++;
                }
                return;
            }
            abstractC0773a0.r(i5, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                long longValue2 = ((Long) list.get(i8)).longValue();
                i7 += AbstractC0773a0.q((longValue2 >> 63) ^ (longValue2 + longValue2));
            }
            abstractC0773a0.F(i7);
            while (i6 < list.size()) {
                long longValue3 = ((Long) list.get(i6)).longValue();
                abstractC0773a0.H((longValue3 >> 63) ^ (longValue3 + longValue3));
                i6++;
            }
            return;
        }
        C1001y0 c1001y0 = (C1001y0) list;
        if (!z2) {
            while (i6 < c1001y0.f7673U) {
                long b2 = c1001y0.b(i6);
                abstractC0773a0.v(i5, (b2 >> 63) ^ (b2 + b2));
                i6++;
            }
            return;
        }
        abstractC0773a0.r(i5, 2);
        int i9 = 0;
        for (int i10 = 0; i10 < c1001y0.f7673U; i10++) {
            long b4 = c1001y0.b(i10);
            i9 += AbstractC0773a0.q((b4 >> 63) ^ (b4 + b4));
        }
        abstractC0773a0.F(i9);
        while (i6 < c1001y0.f7673U) {
            long b6 = c1001y0.b(i6);
            abstractC0773a0.H((b6 >> 63) ^ (b6 + b6));
            i6++;
        }
    }

    public static void i(int i5, List list, P2 p22, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        p22.getClass();
        boolean z6 = list instanceof C1001y0;
        AbstractC0773a0 abstractC0773a0 = (AbstractC0773a0) p22.f7075T;
        int i6 = 0;
        if (!z6) {
            if (!z2) {
                while (i6 < list.size()) {
                    abstractC0773a0.w(i5, ((Long) list.get(i6)).longValue());
                    i6++;
                }
                return;
            }
            abstractC0773a0.r(i5, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                ((Long) list.get(i8)).getClass();
                i7 += 8;
            }
            abstractC0773a0.F(i7);
            while (i6 < list.size()) {
                abstractC0773a0.I(((Long) list.get(i6)).longValue());
                i6++;
            }
            return;
        }
        C1001y0 c1001y0 = (C1001y0) list;
        if (!z2) {
            while (i6 < c1001y0.f7673U) {
                abstractC0773a0.w(i5, c1001y0.b(i6));
                i6++;
            }
            return;
        }
        abstractC0773a0.r(i5, 2);
        int i9 = 0;
        for (int i10 = 0; i10 < c1001y0.f7673U; i10++) {
            c1001y0.b(i10);
            i9 += 8;
        }
        abstractC0773a0.F(i9);
        while (i6 < c1001y0.f7673U) {
            abstractC0773a0.I(c1001y0.b(i6));
            i6++;
        }
    }

    public static void j(int i5, List list, P2 p22, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        p22.getClass();
        boolean z6 = list instanceof C1001y0;
        AbstractC0773a0 abstractC0773a0 = (AbstractC0773a0) p22.f7075T;
        int i6 = 0;
        if (!z6) {
            if (!z2) {
                while (i6 < list.size()) {
                    abstractC0773a0.w(i5, ((Long) list.get(i6)).longValue());
                    i6++;
                }
                return;
            }
            abstractC0773a0.r(i5, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                ((Long) list.get(i8)).getClass();
                i7 += 8;
            }
            abstractC0773a0.F(i7);
            while (i6 < list.size()) {
                abstractC0773a0.I(((Long) list.get(i6)).longValue());
                i6++;
            }
            return;
        }
        C1001y0 c1001y0 = (C1001y0) list;
        if (!z2) {
            while (i6 < c1001y0.f7673U) {
                abstractC0773a0.w(i5, c1001y0.b(i6));
                i6++;
            }
            return;
        }
        abstractC0773a0.r(i5, 2);
        int i9 = 0;
        for (int i10 = 0; i10 < c1001y0.f7673U; i10++) {
            c1001y0.b(i10);
            i9 += 8;
        }
        abstractC0773a0.F(i9);
        while (i6 < c1001y0.f7673U) {
            abstractC0773a0.I(c1001y0.b(i6));
            i6++;
        }
    }

    public static void k(int i5, List list, P2 p22, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        p22.getClass();
        boolean z6 = list instanceof C0873k0;
        AbstractC0773a0 abstractC0773a0 = (AbstractC0773a0) p22.f7075T;
        int i6 = 0;
        if (!z6) {
            if (!z2) {
                while (i6 < list.size()) {
                    abstractC0773a0.s(i5, ((Integer) list.get(i6)).intValue());
                    i6++;
                }
                return;
            }
            abstractC0773a0.r(i5, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                i7 += AbstractC0773a0.q(((Integer) list.get(i8)).intValue());
            }
            abstractC0773a0.F(i7);
            while (i6 < list.size()) {
                abstractC0773a0.E(((Integer) list.get(i6)).intValue());
                i6++;
            }
            return;
        }
        C0873k0 c0873k0 = (C0873k0) list;
        if (!z2) {
            while (i6 < c0873k0.f7408U) {
                abstractC0773a0.s(i5, c0873k0.c(i6));
                i6++;
            }
            return;
        }
        abstractC0773a0.r(i5, 2);
        int i9 = 0;
        for (int i10 = 0; i10 < c0873k0.f7408U; i10++) {
            i9 += AbstractC0773a0.q(c0873k0.c(i10));
        }
        abstractC0773a0.F(i9);
        while (i6 < c0873k0.f7408U) {
            abstractC0773a0.E(c0873k0.c(i6));
            i6++;
        }
    }

    public static void l(int i5, List list, P2 p22, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        p22.getClass();
        boolean z6 = list instanceof C0873k0;
        AbstractC0773a0 abstractC0773a0 = (AbstractC0773a0) p22.f7075T;
        int i6 = 0;
        if (!z6) {
            if (!z2) {
                while (i6 < list.size()) {
                    abstractC0773a0.t(i5, ((Integer) list.get(i6)).intValue());
                    i6++;
                }
                return;
            }
            abstractC0773a0.r(i5, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                i7 += AbstractC0773a0.p(((Integer) list.get(i8)).intValue());
            }
            abstractC0773a0.F(i7);
            while (i6 < list.size()) {
                abstractC0773a0.F(((Integer) list.get(i6)).intValue());
                i6++;
            }
            return;
        }
        C0873k0 c0873k0 = (C0873k0) list;
        if (!z2) {
            while (i6 < c0873k0.f7408U) {
                abstractC0773a0.t(i5, c0873k0.c(i6));
                i6++;
            }
            return;
        }
        abstractC0773a0.r(i5, 2);
        int i9 = 0;
        for (int i10 = 0; i10 < c0873k0.f7408U; i10++) {
            i9 += AbstractC0773a0.p(c0873k0.c(i10));
        }
        abstractC0773a0.F(i9);
        while (i6 < c0873k0.f7408U) {
            abstractC0773a0.F(c0873k0.c(i6));
            i6++;
        }
    }

    public static void m(int i5, List list, P2 p22, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        p22.getClass();
        boolean z6 = list instanceof C0873k0;
        AbstractC0773a0 abstractC0773a0 = (AbstractC0773a0) p22.f7075T;
        int i6 = 0;
        if (!z6) {
            if (!z2) {
                while (i6 < list.size()) {
                    int intValue = ((Integer) list.get(i6)).intValue();
                    abstractC0773a0.t(i5, (intValue >> 31) ^ (intValue + intValue));
                    i6++;
                }
                return;
            }
            abstractC0773a0.r(i5, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                int intValue2 = ((Integer) list.get(i8)).intValue();
                i7 += AbstractC0773a0.p((intValue2 >> 31) ^ (intValue2 + intValue2));
            }
            abstractC0773a0.F(i7);
            while (i6 < list.size()) {
                int intValue3 = ((Integer) list.get(i6)).intValue();
                abstractC0773a0.F((intValue3 >> 31) ^ (intValue3 + intValue3));
                i6++;
            }
            return;
        }
        C0873k0 c0873k0 = (C0873k0) list;
        if (!z2) {
            while (i6 < c0873k0.f7408U) {
                int c6 = c0873k0.c(i6);
                abstractC0773a0.t(i5, (c6 >> 31) ^ (c6 + c6));
                i6++;
            }
            return;
        }
        abstractC0773a0.r(i5, 2);
        int i9 = 0;
        for (int i10 = 0; i10 < c0873k0.f7408U; i10++) {
            int c7 = c0873k0.c(i10);
            i9 += AbstractC0773a0.p((c7 >> 31) ^ (c7 + c7));
        }
        abstractC0773a0.F(i9);
        while (i6 < c0873k0.f7408U) {
            int c8 = c0873k0.c(i6);
            abstractC0773a0.F((c8 >> 31) ^ (c8 + c8));
            i6++;
        }
    }

    public static void n(int i5, List list, P2 p22, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        p22.getClass();
        boolean z6 = list instanceof C0873k0;
        AbstractC0773a0 abstractC0773a0 = (AbstractC0773a0) p22.f7075T;
        int i6 = 0;
        if (!z6) {
            if (!z2) {
                while (i6 < list.size()) {
                    abstractC0773a0.u(i5, ((Integer) list.get(i6)).intValue());
                    i6++;
                }
                return;
            }
            abstractC0773a0.r(i5, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                ((Integer) list.get(i8)).getClass();
                i7 += 4;
            }
            abstractC0773a0.F(i7);
            while (i6 < list.size()) {
                abstractC0773a0.G(((Integer) list.get(i6)).intValue());
                i6++;
            }
            return;
        }
        C0873k0 c0873k0 = (C0873k0) list;
        if (!z2) {
            while (i6 < c0873k0.f7408U) {
                abstractC0773a0.u(i5, c0873k0.c(i6));
                i6++;
            }
            return;
        }
        abstractC0773a0.r(i5, 2);
        int i9 = 0;
        for (int i10 = 0; i10 < c0873k0.f7408U; i10++) {
            c0873k0.c(i10);
            i9 += 4;
        }
        abstractC0773a0.F(i9);
        while (i6 < c0873k0.f7408U) {
            abstractC0773a0.G(c0873k0.c(i6));
            i6++;
        }
    }

    public static void o(int i5, List list, P2 p22, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        p22.getClass();
        boolean z6 = list instanceof C0873k0;
        AbstractC0773a0 abstractC0773a0 = (AbstractC0773a0) p22.f7075T;
        int i6 = 0;
        if (!z6) {
            if (!z2) {
                while (i6 < list.size()) {
                    abstractC0773a0.u(i5, ((Integer) list.get(i6)).intValue());
                    i6++;
                }
                return;
            }
            abstractC0773a0.r(i5, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                ((Integer) list.get(i8)).getClass();
                i7 += 4;
            }
            abstractC0773a0.F(i7);
            while (i6 < list.size()) {
                abstractC0773a0.G(((Integer) list.get(i6)).intValue());
                i6++;
            }
            return;
        }
        C0873k0 c0873k0 = (C0873k0) list;
        if (!z2) {
            while (i6 < c0873k0.f7408U) {
                abstractC0773a0.u(i5, c0873k0.c(i6));
                i6++;
            }
            return;
        }
        abstractC0773a0.r(i5, 2);
        int i9 = 0;
        for (int i10 = 0; i10 < c0873k0.f7408U; i10++) {
            c0873k0.c(i10);
            i9 += 4;
        }
        abstractC0773a0.F(i9);
        while (i6 < c0873k0.f7408U) {
            abstractC0773a0.G(c0873k0.c(i6));
            i6++;
        }
    }

    public static void p(int i5, List list, P2 p22, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        p22.getClass();
        boolean z6 = list instanceof C0873k0;
        AbstractC0773a0 abstractC0773a0 = (AbstractC0773a0) p22.f7075T;
        int i6 = 0;
        if (!z6) {
            if (!z2) {
                while (i6 < list.size()) {
                    abstractC0773a0.s(i5, ((Integer) list.get(i6)).intValue());
                    i6++;
                }
                return;
            }
            abstractC0773a0.r(i5, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                i7 += AbstractC0773a0.q(((Integer) list.get(i8)).intValue());
            }
            abstractC0773a0.F(i7);
            while (i6 < list.size()) {
                abstractC0773a0.E(((Integer) list.get(i6)).intValue());
                i6++;
            }
            return;
        }
        C0873k0 c0873k0 = (C0873k0) list;
        if (!z2) {
            while (i6 < c0873k0.f7408U) {
                abstractC0773a0.s(i5, c0873k0.c(i6));
                i6++;
            }
            return;
        }
        abstractC0773a0.r(i5, 2);
        int i9 = 0;
        for (int i10 = 0; i10 < c0873k0.f7408U; i10++) {
            i9 += AbstractC0773a0.q(c0873k0.c(i10));
        }
        abstractC0773a0.F(i9);
        while (i6 < c0873k0.f7408U) {
            abstractC0773a0.E(c0873k0.c(i6));
            i6++;
        }
    }

    public static void q(int i5, List list, P2 p22, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC0773a0 abstractC0773a0 = (AbstractC0773a0) p22.f7075T;
        int i6 = 0;
        if (!z2) {
            while (i6 < list.size()) {
                abstractC0773a0.x(i5, ((Boolean) list.get(i6)).booleanValue());
                i6++;
            }
            return;
        }
        abstractC0773a0.r(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            ((Boolean) list.get(i8)).getClass();
            i7++;
        }
        abstractC0773a0.F(i7);
        while (i6 < list.size()) {
            abstractC0773a0.D(((Boolean) list.get(i6)).booleanValue() ? (byte) 1 : (byte) 0);
            i6++;
        }
    }

    public static int r(List list) {
        int size = list.size();
        int i5 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C1001y0)) {
            int i6 = 0;
            while (i5 < size) {
                i6 += AbstractC0773a0.q(((Long) list.get(i5)).longValue());
                i5++;
            }
            return i6;
        }
        C1001y0 c1001y0 = (C1001y0) list;
        int i7 = 0;
        while (i5 < size) {
            i7 += AbstractC0773a0.q(c1001y0.b(i5));
            i5++;
        }
        return i7;
    }

    public static int s(List list) {
        int size = list.size();
        int i5 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C1001y0)) {
            int i6 = 0;
            while (i5 < size) {
                i6 += AbstractC0773a0.q(((Long) list.get(i5)).longValue());
                i5++;
            }
            return i6;
        }
        C1001y0 c1001y0 = (C1001y0) list;
        int i7 = 0;
        while (i5 < size) {
            i7 += AbstractC0773a0.q(c1001y0.b(i5));
            i5++;
        }
        return i7;
    }

    public static int t(List list) {
        int size = list.size();
        int i5 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C1001y0)) {
            int i6 = 0;
            while (i5 < size) {
                long longValue = ((Long) list.get(i5)).longValue();
                i6 += AbstractC0773a0.q((longValue >> 63) ^ (longValue + longValue));
                i5++;
            }
            return i6;
        }
        C1001y0 c1001y0 = (C1001y0) list;
        int i7 = 0;
        while (i5 < size) {
            long b2 = c1001y0.b(i5);
            i7 += AbstractC0773a0.q((b2 >> 63) ^ (b2 + b2));
            i5++;
        }
        return i7;
    }

    public static int u(List list) {
        int size = list.size();
        int i5 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C0873k0)) {
            int i6 = 0;
            while (i5 < size) {
                i6 += AbstractC0773a0.q(((Integer) list.get(i5)).intValue());
                i5++;
            }
            return i6;
        }
        C0873k0 c0873k0 = (C0873k0) list;
        int i7 = 0;
        while (i5 < size) {
            i7 += AbstractC0773a0.q(c0873k0.c(i5));
            i5++;
        }
        return i7;
    }

    public static int v(List list) {
        int size = list.size();
        int i5 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C0873k0)) {
            int i6 = 0;
            while (i5 < size) {
                i6 += AbstractC0773a0.q(((Integer) list.get(i5)).intValue());
                i5++;
            }
            return i6;
        }
        C0873k0 c0873k0 = (C0873k0) list;
        int i7 = 0;
        while (i5 < size) {
            i7 += AbstractC0773a0.q(c0873k0.c(i5));
            i5++;
        }
        return i7;
    }

    public static int w(List list) {
        int size = list.size();
        int i5 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C0873k0)) {
            int i6 = 0;
            while (i5 < size) {
                i6 += AbstractC0773a0.p(((Integer) list.get(i5)).intValue());
                i5++;
            }
            return i6;
        }
        C0873k0 c0873k0 = (C0873k0) list;
        int i7 = 0;
        while (i5 < size) {
            i7 += AbstractC0773a0.p(c0873k0.c(i5));
            i5++;
        }
        return i7;
    }

    public static int x(List list) {
        int size = list.size();
        int i5 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C0873k0)) {
            int i6 = 0;
            while (i5 < size) {
                int intValue = ((Integer) list.get(i5)).intValue();
                i6 += AbstractC0773a0.p((intValue >> 31) ^ (intValue + intValue));
                i5++;
            }
            return i6;
        }
        C0873k0 c0873k0 = (C0873k0) list;
        int i7 = 0;
        while (i5 < size) {
            int c6 = c0873k0.c(i5);
            i7 += AbstractC0773a0.p((c6 >> 31) ^ (c6 + c6));
            i5++;
        }
        return i7;
    }

    public static int y(List list, int i5) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC0773a0.p(i5 << 3) + 4) * size;
    }

    public static int z(List list, int i5) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC0773a0.p(i5 << 3) + 8) * size;
    }
}
