package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class D2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final N2 f17340a = new N2();

    @Deprecated
    public static int A(int i10, InterfaceC1806p2 interfaceC1806p2, C2 c10) {
        int iNumberOfLeadingZeros = (352 - (Integer.numberOfLeadingZeros(i10 << 3) * 9)) >>> 6;
        return iNumberOfLeadingZeros + iNumberOfLeadingZeros + ((Z0) interfaceC1806p2).e(c10);
    }

    public static boolean B(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void a(Object obj, Object obj2) {
        O1 o10 = (O1) obj;
        M2 m2B = o10.zzc;
        M2 m10 = ((O1) obj2).zzc;
        M2 m11 = M2.f17560f;
        if (!m11.equals(m10)) {
            if (m11.equals(m2B)) {
                m2B = M2.b(m2B, m10);
            } else {
                m2B.getClass();
                if (!m10.equals(m11)) {
                    if (!m2B.f17565e) {
                        throw new UnsupportedOperationException();
                    }
                    int i10 = m2B.f17561a + m10.f17561a;
                    m2B.g(i10);
                    System.arraycopy(m10.f17562b, 0, m2B.f17562b, m2B.f17561a, m10.f17561a);
                    System.arraycopy(m10.f17563c, 0, m2B.f17563c, m2B.f17561a, m10.f17561a);
                    m2B.f17561a = i10;
                }
            }
        }
        o10.zzc = m2B;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object b(Object obj, int i10, Y1 y10, S1 s10, Object obj2) {
        if (s10 == null) {
            return obj2;
        }
        if (y10 != null) {
            int size = y10.size();
            int i11 = 0;
            for (int i12 = 0; i12 < size; i12++) {
                Integer num = (Integer) y10.get(i12);
                int iIntValue = num.intValue();
                if (s10.a(iIntValue)) {
                    if (i12 != i11) {
                        y10.set(i11, num);
                    }
                    i11++;
                } else {
                    obj2 = c(obj, i10, iIntValue, obj2);
                }
            }
            if (i11 != size) {
                y10.subList(i11, size).clear();
                return obj2;
            }
        } else {
            Iterator<E> it = y10.iterator();
            while (it.hasNext()) {
                int iIntValue2 = ((Integer) it.next()).intValue();
                if (!s10.a(iIntValue2)) {
                    obj2 = c(obj, i10, iIntValue2, obj2);
                    it.remove();
                }
            }
        }
        return obj2;
    }

    public static Object c(Object obj, int i10, int i11, Object obj2) {
        if (obj2 == null) {
            obj2 = N2.i(obj);
        }
        ((M2) obj2).f(i10 << 3, Long.valueOf(i11));
        return obj2;
    }

    public static void d(int i10, List list, C1940x1 c1940x1, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c1940x1.getClass();
        boolean z11 = list instanceof C1957y1;
        AbstractC1923w1 abstractC1923w1 = c1940x1.f18465a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC1923w1.h(i10, Double.doubleToRawLongBits(((Double) list.get(i11)).doubleValue()));
                    i11++;
                }
                return;
            }
            abstractC1923w1.c(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Double) list.get(i13)).getClass();
                i12 += 8;
            }
            abstractC1923w1.s(i12);
            while (i11 < list.size()) {
                abstractC1923w1.v(Double.doubleToRawLongBits(((Double) list.get(i11)).doubleValue()));
                i11++;
            }
            return;
        }
        C1957y1 c1957y1 = (C1957y1) list;
        if (!z10) {
            while (i11 < c1957y1.f18487c) {
                c1957y1.e(i11);
                abstractC1923w1.h(i10, Double.doubleToRawLongBits(c1957y1.f18486b[i11]));
                i11++;
            }
            return;
        }
        abstractC1923w1.c(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c1957y1.f18487c; i15++) {
            c1957y1.e(i15);
            double d10 = c1957y1.f18486b[i15];
            i14 += 8;
        }
        abstractC1923w1.s(i14);
        while (i11 < c1957y1.f18487c) {
            c1957y1.e(i11);
            abstractC1923w1.v(Double.doubleToRawLongBits(c1957y1.f18486b[i11]));
            i11++;
        }
    }

    public static void e(int i10, List list, C1940x1 c1940x1, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c1940x1.getClass();
        boolean z11 = list instanceof G1;
        AbstractC1923w1 abstractC1923w1 = c1940x1.f18465a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC1923w1.f(i10, Float.floatToRawIntBits(((Float) list.get(i11)).floatValue()));
                    i11++;
                }
                return;
            }
            abstractC1923w1.c(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Float) list.get(i13)).getClass();
                i12 += 4;
            }
            abstractC1923w1.s(i12);
            while (i11 < list.size()) {
                abstractC1923w1.t(Float.floatToRawIntBits(((Float) list.get(i11)).floatValue()));
                i11++;
            }
            return;
        }
        G1 g10 = (G1) list;
        if (!z10) {
            while (i11 < g10.f17421c) {
                g10.e(i11);
                abstractC1923w1.f(i10, Float.floatToRawIntBits(g10.f17420b[i11]));
                i11++;
            }
            return;
        }
        abstractC1923w1.c(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < g10.f17421c; i15++) {
            g10.e(i15);
            float f10 = g10.f17420b[i15];
            i14 += 4;
        }
        abstractC1923w1.s(i14);
        while (i11 < g10.f17421c) {
            g10.e(i11);
            abstractC1923w1.t(Float.floatToRawIntBits(g10.f17420b[i11]));
            i11++;
        }
    }

    public static void f(int i10, List list, C1940x1 c1940x1, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c1940x1.getClass();
        boolean z11 = list instanceof C1671h2;
        AbstractC1923w1 abstractC1923w1 = c1940x1.f18465a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC1923w1.g(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            abstractC1923w1.c(i10, 2);
            int iNumberOfLeadingZeros = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(((Long) list.get(i12)).longValue()) * 9)) >>> 6;
            }
            abstractC1923w1.s(iNumberOfLeadingZeros);
            while (i11 < list.size()) {
                abstractC1923w1.u(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        C1671h2 c1671h2 = (C1671h2) list;
        if (!z10) {
            while (i11 < c1671h2.f18042c) {
                abstractC1923w1.g(i10, c1671h2.c(i11));
                i11++;
            }
            return;
        }
        abstractC1923w1.c(i10, 2);
        int iNumberOfLeadingZeros2 = 0;
        for (int i13 = 0; i13 < c1671h2.f18042c; i13++) {
            iNumberOfLeadingZeros2 += (640 - (Long.numberOfLeadingZeros(c1671h2.c(i13)) * 9)) >>> 6;
        }
        abstractC1923w1.s(iNumberOfLeadingZeros2);
        while (i11 < c1671h2.f18042c) {
            abstractC1923w1.u(c1671h2.c(i11));
            i11++;
        }
    }

    public static void g(int i10, List list, C1940x1 c1940x1, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c1940x1.getClass();
        boolean z11 = list instanceof C1671h2;
        AbstractC1923w1 abstractC1923w1 = c1940x1.f18465a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC1923w1.g(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            abstractC1923w1.c(i10, 2);
            int iNumberOfLeadingZeros = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(((Long) list.get(i12)).longValue()) * 9)) >>> 6;
            }
            abstractC1923w1.s(iNumberOfLeadingZeros);
            while (i11 < list.size()) {
                abstractC1923w1.u(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        C1671h2 c1671h2 = (C1671h2) list;
        if (!z10) {
            while (i11 < c1671h2.f18042c) {
                abstractC1923w1.g(i10, c1671h2.c(i11));
                i11++;
            }
            return;
        }
        abstractC1923w1.c(i10, 2);
        int iNumberOfLeadingZeros2 = 0;
        for (int i13 = 0; i13 < c1671h2.f18042c; i13++) {
            iNumberOfLeadingZeros2 += (640 - (Long.numberOfLeadingZeros(c1671h2.c(i13)) * 9)) >>> 6;
        }
        abstractC1923w1.s(iNumberOfLeadingZeros2);
        while (i11 < c1671h2.f18042c) {
            abstractC1923w1.u(c1671h2.c(i11));
            i11++;
        }
    }

    public static void h(int i10, List list, C1940x1 c1940x1, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c1940x1.getClass();
        boolean z11 = list instanceof C1671h2;
        AbstractC1923w1 abstractC1923w1 = c1940x1.f18465a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    long jLongValue = ((Long) list.get(i11)).longValue();
                    abstractC1923w1.g(i10, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                    i11++;
                }
                return;
            }
            abstractC1923w1.c(i10, 2);
            int iNumberOfLeadingZeros = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                long jLongValue2 = ((Long) list.get(i12)).longValue();
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2)) * 9)) >>> 6;
            }
            abstractC1923w1.s(iNumberOfLeadingZeros);
            while (i11 < list.size()) {
                long jLongValue3 = ((Long) list.get(i11)).longValue();
                abstractC1923w1.u((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
                i11++;
            }
            return;
        }
        C1671h2 c1671h2 = (C1671h2) list;
        if (!z10) {
            while (i11 < c1671h2.f18042c) {
                long jC = c1671h2.c(i11);
                abstractC1923w1.g(i10, (jC >> 63) ^ (jC + jC));
                i11++;
            }
            return;
        }
        abstractC1923w1.c(i10, 2);
        int iNumberOfLeadingZeros2 = 0;
        for (int i13 = 0; i13 < c1671h2.f18042c; i13++) {
            long jC2 = c1671h2.c(i13);
            iNumberOfLeadingZeros2 += (640 - (Long.numberOfLeadingZeros((jC2 >> 63) ^ (jC2 + jC2)) * 9)) >>> 6;
        }
        abstractC1923w1.s(iNumberOfLeadingZeros2);
        while (i11 < c1671h2.f18042c) {
            long jC3 = c1671h2.c(i11);
            abstractC1923w1.u((jC3 >> 63) ^ (jC3 + jC3));
            i11++;
        }
    }

    public static void i(int i10, List list, C1940x1 c1940x1, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c1940x1.getClass();
        boolean z11 = list instanceof C1671h2;
        AbstractC1923w1 abstractC1923w1 = c1940x1.f18465a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC1923w1.h(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            abstractC1923w1.c(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Long) list.get(i13)).getClass();
                i12 += 8;
            }
            abstractC1923w1.s(i12);
            while (i11 < list.size()) {
                abstractC1923w1.v(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        C1671h2 c1671h2 = (C1671h2) list;
        if (!z10) {
            while (i11 < c1671h2.f18042c) {
                abstractC1923w1.h(i10, c1671h2.c(i11));
                i11++;
            }
            return;
        }
        abstractC1923w1.c(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c1671h2.f18042c; i15++) {
            c1671h2.c(i15);
            i14 += 8;
        }
        abstractC1923w1.s(i14);
        while (i11 < c1671h2.f18042c) {
            abstractC1923w1.v(c1671h2.c(i11));
            i11++;
        }
    }

    public static void j(int i10, List list, C1940x1 c1940x1, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c1940x1.getClass();
        boolean z11 = list instanceof C1671h2;
        AbstractC1923w1 abstractC1923w1 = c1940x1.f18465a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC1923w1.h(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            abstractC1923w1.c(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Long) list.get(i13)).getClass();
                i12 += 8;
            }
            abstractC1923w1.s(i12);
            while (i11 < list.size()) {
                abstractC1923w1.v(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        C1671h2 c1671h2 = (C1671h2) list;
        if (!z10) {
            while (i11 < c1671h2.f18042c) {
                abstractC1923w1.h(i10, c1671h2.c(i11));
                i11++;
            }
            return;
        }
        abstractC1923w1.c(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c1671h2.f18042c; i15++) {
            c1671h2.c(i15);
            i14 += 8;
        }
        abstractC1923w1.s(i14);
        while (i11 < c1671h2.f18042c) {
            abstractC1923w1.v(c1671h2.c(i11));
            i11++;
        }
    }

    public static void k(int i10, List list, C1940x1 c1940x1, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c1940x1.getClass();
        boolean z11 = list instanceof P1;
        AbstractC1923w1 abstractC1923w1 = c1940x1.f18465a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC1923w1.d(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            abstractC1923w1.c(i10, 2);
            int iNumberOfLeadingZeros = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(((Integer) list.get(i12)).intValue()) * 9)) >>> 6;
            }
            abstractC1923w1.s(iNumberOfLeadingZeros);
            while (i11 < list.size()) {
                abstractC1923w1.r(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        P1 p10 = (P1) list;
        if (!z10) {
            while (i11 < p10.f17630c) {
                abstractC1923w1.d(i10, p10.d(i11));
                i11++;
            }
            return;
        }
        abstractC1923w1.c(i10, 2);
        int iNumberOfLeadingZeros2 = 0;
        for (int i13 = 0; i13 < p10.f17630c; i13++) {
            iNumberOfLeadingZeros2 += (640 - (Long.numberOfLeadingZeros(p10.d(i13)) * 9)) >>> 6;
        }
        abstractC1923w1.s(iNumberOfLeadingZeros2);
        while (i11 < p10.f17630c) {
            abstractC1923w1.r(p10.d(i11));
            i11++;
        }
    }

    public static void l(int i10, List list, C1940x1 c1940x1, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c1940x1.getClass();
        boolean z11 = list instanceof P1;
        AbstractC1923w1 abstractC1923w1 = c1940x1.f18465a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC1923w1.e(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            abstractC1923w1.c(i10, 2);
            int iNumberOfLeadingZeros = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iNumberOfLeadingZeros += (352 - (Integer.numberOfLeadingZeros(((Integer) list.get(i12)).intValue()) * 9)) >>> 6;
            }
            abstractC1923w1.s(iNumberOfLeadingZeros);
            while (i11 < list.size()) {
                abstractC1923w1.s(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        P1 p10 = (P1) list;
        if (!z10) {
            while (i11 < p10.f17630c) {
                abstractC1923w1.e(i10, p10.d(i11));
                i11++;
            }
            return;
        }
        abstractC1923w1.c(i10, 2);
        int iNumberOfLeadingZeros2 = 0;
        for (int i13 = 0; i13 < p10.f17630c; i13++) {
            iNumberOfLeadingZeros2 += (352 - (Integer.numberOfLeadingZeros(p10.d(i13)) * 9)) >>> 6;
        }
        abstractC1923w1.s(iNumberOfLeadingZeros2);
        while (i11 < p10.f17630c) {
            abstractC1923w1.s(p10.d(i11));
            i11++;
        }
    }

    public static void m(int i10, List list, C1940x1 c1940x1, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c1940x1.getClass();
        boolean z11 = list instanceof P1;
        AbstractC1923w1 abstractC1923w1 = c1940x1.f18465a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    int iIntValue = ((Integer) list.get(i11)).intValue();
                    abstractC1923w1.e(i10, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i11++;
                }
                return;
            }
            abstractC1923w1.c(i10, 2);
            int iC = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                int iIntValue2 = ((Integer) list.get(i12)).intValue();
                iC += androidx.camera.camera2.pipe.internal.j.c((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2), 9, 352) >>> 6;
            }
            abstractC1923w1.s(iC);
            while (i11 < list.size()) {
                int iIntValue3 = ((Integer) list.get(i11)).intValue();
                abstractC1923w1.s((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i11++;
            }
            return;
        }
        P1 p10 = (P1) list;
        if (!z10) {
            while (i11 < p10.f17630c) {
                int iD = p10.d(i11);
                abstractC1923w1.e(i10, (iD >> 31) ^ (iD + iD));
                i11++;
            }
            return;
        }
        abstractC1923w1.c(i10, 2);
        int iC2 = 0;
        for (int i13 = 0; i13 < p10.f17630c; i13++) {
            int iD2 = p10.d(i13);
            iC2 += androidx.camera.camera2.pipe.internal.j.c((iD2 >> 31) ^ (iD2 + iD2), 9, 352) >>> 6;
        }
        abstractC1923w1.s(iC2);
        while (i11 < p10.f17630c) {
            int iD3 = p10.d(i11);
            abstractC1923w1.s((iD3 >> 31) ^ (iD3 + iD3));
            i11++;
        }
    }

    public static void n(int i10, List list, C1940x1 c1940x1, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c1940x1.getClass();
        boolean z11 = list instanceof P1;
        AbstractC1923w1 abstractC1923w1 = c1940x1.f18465a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC1923w1.f(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            abstractC1923w1.c(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Integer) list.get(i13)).getClass();
                i12 += 4;
            }
            abstractC1923w1.s(i12);
            while (i11 < list.size()) {
                abstractC1923w1.t(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        P1 p10 = (P1) list;
        if (!z10) {
            while (i11 < p10.f17630c) {
                abstractC1923w1.f(i10, p10.d(i11));
                i11++;
            }
            return;
        }
        abstractC1923w1.c(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < p10.f17630c; i15++) {
            p10.d(i15);
            i14 += 4;
        }
        abstractC1923w1.s(i14);
        while (i11 < p10.f17630c) {
            abstractC1923w1.t(p10.d(i11));
            i11++;
        }
    }

    public static void o(int i10, List list, C1940x1 c1940x1, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c1940x1.getClass();
        boolean z11 = list instanceof P1;
        AbstractC1923w1 abstractC1923w1 = c1940x1.f18465a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC1923w1.f(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            abstractC1923w1.c(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Integer) list.get(i13)).getClass();
                i12 += 4;
            }
            abstractC1923w1.s(i12);
            while (i11 < list.size()) {
                abstractC1923w1.t(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        P1 p10 = (P1) list;
        if (!z10) {
            while (i11 < p10.f17630c) {
                abstractC1923w1.f(i10, p10.d(i11));
                i11++;
            }
            return;
        }
        abstractC1923w1.c(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < p10.f17630c; i15++) {
            p10.d(i15);
            i14 += 4;
        }
        abstractC1923w1.s(i14);
        while (i11 < p10.f17630c) {
            abstractC1923w1.t(p10.d(i11));
            i11++;
        }
    }

    public static void p(int i10, List list, C1940x1 c1940x1, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c1940x1.getClass();
        boolean z11 = list instanceof P1;
        AbstractC1923w1 abstractC1923w1 = c1940x1.f18465a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC1923w1.d(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            abstractC1923w1.c(i10, 2);
            int iNumberOfLeadingZeros = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(((Integer) list.get(i12)).intValue()) * 9)) >>> 6;
            }
            abstractC1923w1.s(iNumberOfLeadingZeros);
            while (i11 < list.size()) {
                abstractC1923w1.r(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        P1 p10 = (P1) list;
        if (!z10) {
            while (i11 < p10.f17630c) {
                abstractC1923w1.d(i10, p10.d(i11));
                i11++;
            }
            return;
        }
        abstractC1923w1.c(i10, 2);
        int iNumberOfLeadingZeros2 = 0;
        for (int i13 = 0; i13 < p10.f17630c; i13++) {
            iNumberOfLeadingZeros2 += (640 - (Long.numberOfLeadingZeros(p10.d(i13)) * 9)) >>> 6;
        }
        abstractC1923w1.s(iNumberOfLeadingZeros2);
        while (i11 < p10.f17630c) {
            abstractC1923w1.r(p10.d(i11));
            i11++;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void q(int i10, List list, C1940x1 c1940x1, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c1940x1.getClass();
        boolean z11 = list instanceof C1636f1;
        AbstractC1923w1 abstractC1923w1 = c1940x1.f18465a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC1923w1.i(i10, ((Boolean) list.get(i11)).booleanValue());
                    i11++;
                }
                return;
            }
            abstractC1923w1.c(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Boolean) list.get(i13)).getClass();
                i12++;
            }
            abstractC1923w1.s(i12);
            while (i11 < list.size()) {
                abstractC1923w1.q(((Boolean) list.get(i11)).booleanValue() ? (byte) 1 : (byte) 0);
                i11++;
            }
            return;
        }
        C1636f1 c1636f1 = (C1636f1) list;
        if (!z10) {
            while (i11 < c1636f1.f17999c) {
                c1636f1.d(i11);
                abstractC1923w1.i(i10, c1636f1.f17998b[i11]);
                i11++;
            }
            return;
        }
        abstractC1923w1.c(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c1636f1.f17999c; i15++) {
            c1636f1.d(i15);
            boolean z12 = c1636f1.f17998b[i15];
            i14++;
        }
        abstractC1923w1.s(i14);
        while (i11 < c1636f1.f17999c) {
            c1636f1.d(i11);
            abstractC1923w1.q(c1636f1.f17998b[i11] ? (byte) 1 : (byte) 0);
            i11++;
        }
    }

    public static int r(List list) {
        int iNumberOfLeadingZeros;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C1671h2) {
            C1671h2 c1671h2 = (C1671h2) list;
            iNumberOfLeadingZeros = 0;
            while (i10 < size) {
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(c1671h2.c(i10)) * 9)) >>> 6;
                i10++;
            }
        } else {
            iNumberOfLeadingZeros = 0;
            while (i10 < size) {
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(((Long) list.get(i10)).longValue()) * 9)) >>> 6;
                i10++;
            }
        }
        return iNumberOfLeadingZeros;
    }

    public static int s(List list) {
        int iNumberOfLeadingZeros;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C1671h2) {
            C1671h2 c1671h2 = (C1671h2) list;
            iNumberOfLeadingZeros = 0;
            while (i10 < size) {
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(c1671h2.c(i10)) * 9)) >>> 6;
                i10++;
            }
        } else {
            iNumberOfLeadingZeros = 0;
            while (i10 < size) {
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(((Long) list.get(i10)).longValue()) * 9)) >>> 6;
                i10++;
            }
        }
        return iNumberOfLeadingZeros;
    }

    public static int t(List list) {
        int iNumberOfLeadingZeros;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C1671h2) {
            C1671h2 c1671h2 = (C1671h2) list;
            iNumberOfLeadingZeros = 0;
            while (i10 < size) {
                long jC = c1671h2.c(i10);
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros((jC >> 63) ^ (jC + jC)) * 9)) >>> 6;
                i10++;
            }
        } else {
            iNumberOfLeadingZeros = 0;
            while (i10 < size) {
                long jLongValue = ((Long) list.get(i10)).longValue();
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros((jLongValue >> 63) ^ (jLongValue + jLongValue)) * 9)) >>> 6;
                i10++;
            }
        }
        return iNumberOfLeadingZeros;
    }

    public static int u(List list) {
        int iNumberOfLeadingZeros;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof P1) {
            P1 p10 = (P1) list;
            iNumberOfLeadingZeros = 0;
            while (i10 < size) {
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(p10.d(i10)) * 9)) >>> 6;
                i10++;
            }
        } else {
            iNumberOfLeadingZeros = 0;
            while (i10 < size) {
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(((Integer) list.get(i10)).intValue()) * 9)) >>> 6;
                i10++;
            }
        }
        return iNumberOfLeadingZeros;
    }

    public static int v(List list) {
        int iNumberOfLeadingZeros;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof P1) {
            P1 p10 = (P1) list;
            iNumberOfLeadingZeros = 0;
            while (i10 < size) {
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(p10.d(i10)) * 9)) >>> 6;
                i10++;
            }
        } else {
            iNumberOfLeadingZeros = 0;
            while (i10 < size) {
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(((Integer) list.get(i10)).intValue()) * 9)) >>> 6;
                i10++;
            }
        }
        return iNumberOfLeadingZeros;
    }

    public static int w(List list) {
        int iNumberOfLeadingZeros;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof P1) {
            P1 p10 = (P1) list;
            iNumberOfLeadingZeros = 0;
            while (i10 < size) {
                iNumberOfLeadingZeros += (352 - (Integer.numberOfLeadingZeros(p10.d(i10)) * 9)) >>> 6;
                i10++;
            }
        } else {
            iNumberOfLeadingZeros = 0;
            while (i10 < size) {
                iNumberOfLeadingZeros += (352 - (Integer.numberOfLeadingZeros(((Integer) list.get(i10)).intValue()) * 9)) >>> 6;
                i10++;
            }
        }
        return iNumberOfLeadingZeros;
    }

    public static int x(List list) {
        int iC;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof P1) {
            P1 p10 = (P1) list;
            iC = 0;
            while (i10 < size) {
                int iD = p10.d(i10);
                iC += androidx.camera.camera2.pipe.internal.j.c((iD >> 31) ^ (iD + iD), 9, 352) >>> 6;
                i10++;
            }
        } else {
            iC = 0;
            while (i10 < size) {
                int iIntValue = ((Integer) list.get(i10)).intValue();
                iC += androidx.camera.camera2.pipe.internal.j.c((iIntValue >> 31) ^ (iIntValue + iIntValue), 9, 352) >>> 6;
                i10++;
            }
        }
        return iC;
    }

    public static int y(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return ((androidx.camera.camera2.pipe.internal.j.c(i10 << 3, 9, 352) >>> 6) + 4) * size;
    }

    public static int z(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return ((androidx.camera.camera2.pipe.internal.j.c(i10 << 3, 9, 352) >>> 6) + 8) * size;
    }
}
