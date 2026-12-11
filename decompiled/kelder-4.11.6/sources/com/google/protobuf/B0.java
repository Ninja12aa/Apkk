package com.google.protobuf;

import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public abstract class B0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Class f8247a;

    /* renamed from: b, reason: collision with root package name */
    public static final J0 f8248b;

    /* renamed from: c, reason: collision with root package name */
    public static final J0 f8249c;

    static {
        Class<?> cls;
        Class<?> cls2;
        J0 j02 = null;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            cls = null;
        }
        f8247a = cls;
        try {
            cls2 = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused2) {
            cls2 = null;
        }
        if (cls2 != null) {
            try {
                j02 = (J0) cls2.getConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (Throwable unused3) {
            }
        }
        f8248b = j02;
        f8249c = new J0();
    }

    public static void A(int i5, List list, C1229g0 c1229g0, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC1251s abstractC1251s = (AbstractC1251s) c1229g0.f8348a;
        int i6 = 0;
        if (!z2) {
            while (i6 < list.size()) {
                abstractC1251s.Z(i5, ((Long) list.get(i6)).longValue());
                i6++;
            }
            return;
        }
        abstractC1251s.W(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            i7 += AbstractC1251s.F(((Long) list.get(i8)).longValue());
        }
        abstractC1251s.Y(i7);
        while (i6 < list.size()) {
            abstractC1251s.a0(((Long) list.get(i6)).longValue());
            i6++;
        }
    }

    public static int a(List list) {
        int size = list.size();
        int i5 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof J)) {
            int i6 = 0;
            while (i5 < size) {
                i6 += AbstractC1251s.B(((Integer) list.get(i5)).intValue());
                i5++;
            }
            return i6;
        }
        J j = (J) list;
        int i7 = 0;
        while (i5 < size) {
            i7 += AbstractC1251s.B(j.f(i5));
            i5++;
        }
        return i7;
    }

    public static int b(List list, int i5) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC1251s.D(i5) + 4) * size;
    }

    public static int c(List list, int i5) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC1251s.D(i5) + 8) * size;
    }

    public static int d(List list) {
        int size = list.size();
        int i5 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof J)) {
            int i6 = 0;
            while (i5 < size) {
                i6 += AbstractC1251s.B(((Integer) list.get(i5)).intValue());
                i5++;
            }
            return i6;
        }
        J j = (J) list;
        int i7 = 0;
        while (i5 < size) {
            i7 += AbstractC1251s.B(j.f(i5));
            i5++;
        }
        return i7;
    }

    public static int e(List list) {
        int size = list.size();
        int i5 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C1225e0)) {
            int i6 = 0;
            while (i5 < size) {
                i6 += AbstractC1251s.F(((Long) list.get(i5)).longValue());
                i5++;
            }
            return i6;
        }
        C1225e0 c1225e0 = (C1225e0) list;
        int i7 = 0;
        while (i5 < size) {
            c1225e0.c(i5);
            i7 += AbstractC1251s.F(c1225e0.f8340T[i5]);
            i5++;
        }
        return i7;
    }

    public static int f(List list) {
        int size = list.size();
        int i5 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof J)) {
            int i6 = 0;
            while (i5 < size) {
                int intValue = ((Integer) list.get(i5)).intValue();
                i6 += AbstractC1251s.E((intValue >> 31) ^ (intValue << 1));
                i5++;
            }
            return i6;
        }
        J j = (J) list;
        int i7 = 0;
        while (i5 < size) {
            int f6 = j.f(i5);
            i7 += AbstractC1251s.E((f6 >> 31) ^ (f6 << 1));
            i5++;
        }
        return i7;
    }

    public static int g(List list) {
        int size = list.size();
        int i5 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C1225e0)) {
            int i6 = 0;
            while (i5 < size) {
                long longValue = ((Long) list.get(i5)).longValue();
                i6 += AbstractC1251s.F((longValue >> 63) ^ (longValue << 1));
                i5++;
            }
            return i6;
        }
        C1225e0 c1225e0 = (C1225e0) list;
        int i7 = 0;
        while (i5 < size) {
            c1225e0.c(i5);
            long j = c1225e0.f8340T[i5];
            i7 += AbstractC1251s.F((j >> 63) ^ (j << 1));
            i5++;
        }
        return i7;
    }

    public static int h(List list) {
        int size = list.size();
        int i5 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof J)) {
            int i6 = 0;
            while (i5 < size) {
                i6 += AbstractC1251s.E(((Integer) list.get(i5)).intValue());
                i5++;
            }
            return i6;
        }
        J j = (J) list;
        int i7 = 0;
        while (i5 < size) {
            i7 += AbstractC1251s.E(j.f(i5));
            i5++;
        }
        return i7;
    }

    public static int i(List list) {
        int size = list.size();
        int i5 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C1225e0)) {
            int i6 = 0;
            while (i5 < size) {
                i6 += AbstractC1251s.F(((Long) list.get(i5)).longValue());
                i5++;
            }
            return i6;
        }
        C1225e0 c1225e0 = (C1225e0) list;
        int i7 = 0;
        while (i5 < size) {
            c1225e0.c(i5);
            i7 += AbstractC1251s.F(c1225e0.f8340T[i5]);
            i5++;
        }
        return i7;
    }

    public static Object j(Object obj, int i5, List list, O o6, Object obj2, J0 j02) {
        if (o6 == null) {
            return obj2;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int intValue = ((Integer) it.next()).intValue();
                if (!o6.isInRange(intValue)) {
                    obj2 = m(obj, i5, intValue, obj2, j02);
                    it.remove();
                }
            }
            return obj2;
        }
        int size = list.size();
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            Integer num = (Integer) list.get(i7);
            int intValue2 = num.intValue();
            if (o6.isInRange(intValue2)) {
                if (i7 != i6) {
                    list.set(i6, num);
                }
                i6++;
            } else {
                obj2 = m(obj, i5, intValue2, obj2, j02);
            }
        }
        if (i6 != size) {
            list.subList(i6, size).clear();
        }
        return obj2;
    }

    public static void k(J0 j02, Object obj, Object obj2) {
        j02.getClass();
        I i5 = (I) obj;
        I0 i02 = i5.unknownFields;
        I0 i03 = ((I) obj2).unknownFields;
        I0 i04 = I0.f8276f;
        if (!i04.equals(i03)) {
            if (i04.equals(i02)) {
                i02 = I0.e(i02, i03);
            } else {
                i02.getClass();
                if (!i03.equals(i04)) {
                    i02.a();
                    int i6 = i02.f8277a + i03.f8277a;
                    i02.b(i6);
                    System.arraycopy(i03.f8278b, 0, i02.f8278b, i02.f8277a, i03.f8277a);
                    System.arraycopy(i03.f8279c, 0, i02.f8279c, i02.f8277a, i03.f8277a);
                    i02.f8277a = i6;
                }
            }
        }
        i5.unknownFields = i02;
    }

    public static boolean l(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static Object m(Object obj, int i5, int i6, Object obj2, J0 j02) {
        if (obj2 == null) {
            j02.getClass();
            obj2 = J0.a(obj);
        }
        j02.getClass();
        ((I0) obj2).f(i5 << 3, Long.valueOf(i6));
        return obj2;
    }

    public static void n(int i5, List list, C1229g0 c1229g0, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC1251s abstractC1251s = (AbstractC1251s) c1229g0.f8348a;
        int i6 = 0;
        if (!z2) {
            while (i6 < list.size()) {
                abstractC1251s.I(i5, ((Boolean) list.get(i6)).booleanValue());
                i6++;
            }
            return;
        }
        abstractC1251s.W(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            ((Boolean) list.get(i8)).getClass();
            Logger logger = AbstractC1251s.f8409d;
            i7++;
        }
        abstractC1251s.Y(i7);
        while (i6 < list.size()) {
            abstractC1251s.H(((Boolean) list.get(i6)).booleanValue() ? (byte) 1 : (byte) 0);
            i6++;
        }
    }

    public static void o(int i5, List list, C1229g0 c1229g0, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC1251s abstractC1251s = (AbstractC1251s) c1229g0.f8348a;
        int i6 = 0;
        if (!z2) {
            while (i6 < list.size()) {
                double doubleValue = ((Double) list.get(i6)).doubleValue();
                abstractC1251s.getClass();
                abstractC1251s.O(i5, Double.doubleToRawLongBits(doubleValue));
                i6++;
            }
            return;
        }
        abstractC1251s.W(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            ((Double) list.get(i8)).getClass();
            Logger logger = AbstractC1251s.f8409d;
            i7 += 8;
        }
        abstractC1251s.Y(i7);
        while (i6 < list.size()) {
            abstractC1251s.P(Double.doubleToRawLongBits(((Double) list.get(i6)).doubleValue()));
            i6++;
        }
    }

    public static void p(int i5, List list, C1229g0 c1229g0, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC1251s abstractC1251s = (AbstractC1251s) c1229g0.f8348a;
        int i6 = 0;
        if (!z2) {
            while (i6 < list.size()) {
                abstractC1251s.Q(i5, ((Integer) list.get(i6)).intValue());
                i6++;
            }
            return;
        }
        abstractC1251s.W(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            i7 += AbstractC1251s.B(((Integer) list.get(i8)).intValue());
        }
        abstractC1251s.Y(i7);
        while (i6 < list.size()) {
            abstractC1251s.R(((Integer) list.get(i6)).intValue());
            i6++;
        }
    }

    public static void q(int i5, List list, C1229g0 c1229g0, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC1251s abstractC1251s = (AbstractC1251s) c1229g0.f8348a;
        int i6 = 0;
        if (!z2) {
            while (i6 < list.size()) {
                abstractC1251s.M(i5, ((Integer) list.get(i6)).intValue());
                i6++;
            }
            return;
        }
        abstractC1251s.W(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            ((Integer) list.get(i8)).getClass();
            Logger logger = AbstractC1251s.f8409d;
            i7 += 4;
        }
        abstractC1251s.Y(i7);
        while (i6 < list.size()) {
            abstractC1251s.N(((Integer) list.get(i6)).intValue());
            i6++;
        }
    }

    public static void r(int i5, List list, C1229g0 c1229g0, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC1251s abstractC1251s = (AbstractC1251s) c1229g0.f8348a;
        int i6 = 0;
        if (!z2) {
            while (i6 < list.size()) {
                abstractC1251s.O(i5, ((Long) list.get(i6)).longValue());
                i6++;
            }
            return;
        }
        abstractC1251s.W(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            ((Long) list.get(i8)).getClass();
            Logger logger = AbstractC1251s.f8409d;
            i7 += 8;
        }
        abstractC1251s.Y(i7);
        while (i6 < list.size()) {
            abstractC1251s.P(((Long) list.get(i6)).longValue());
            i6++;
        }
    }

    public static void s(int i5, List list, C1229g0 c1229g0, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC1251s abstractC1251s = (AbstractC1251s) c1229g0.f8348a;
        int i6 = 0;
        if (!z2) {
            while (i6 < list.size()) {
                float floatValue = ((Float) list.get(i6)).floatValue();
                abstractC1251s.getClass();
                abstractC1251s.M(i5, Float.floatToRawIntBits(floatValue));
                i6++;
            }
            return;
        }
        abstractC1251s.W(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            ((Float) list.get(i8)).getClass();
            Logger logger = AbstractC1251s.f8409d;
            i7 += 4;
        }
        abstractC1251s.Y(i7);
        while (i6 < list.size()) {
            abstractC1251s.N(Float.floatToRawIntBits(((Float) list.get(i6)).floatValue()));
            i6++;
        }
    }

    public static void t(int i5, List list, C1229g0 c1229g0, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC1251s abstractC1251s = (AbstractC1251s) c1229g0.f8348a;
        int i6 = 0;
        if (!z2) {
            while (i6 < list.size()) {
                abstractC1251s.Q(i5, ((Integer) list.get(i6)).intValue());
                i6++;
            }
            return;
        }
        abstractC1251s.W(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            i7 += AbstractC1251s.B(((Integer) list.get(i8)).intValue());
        }
        abstractC1251s.Y(i7);
        while (i6 < list.size()) {
            abstractC1251s.R(((Integer) list.get(i6)).intValue());
            i6++;
        }
    }

    public static void u(int i5, List list, C1229g0 c1229g0, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC1251s abstractC1251s = (AbstractC1251s) c1229g0.f8348a;
        int i6 = 0;
        if (!z2) {
            while (i6 < list.size()) {
                abstractC1251s.Z(i5, ((Long) list.get(i6)).longValue());
                i6++;
            }
            return;
        }
        abstractC1251s.W(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            i7 += AbstractC1251s.F(((Long) list.get(i8)).longValue());
        }
        abstractC1251s.Y(i7);
        while (i6 < list.size()) {
            abstractC1251s.a0(((Long) list.get(i6)).longValue());
            i6++;
        }
    }

    public static void v(int i5, List list, C1229g0 c1229g0, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC1251s abstractC1251s = (AbstractC1251s) c1229g0.f8348a;
        int i6 = 0;
        if (!z2) {
            while (i6 < list.size()) {
                abstractC1251s.M(i5, ((Integer) list.get(i6)).intValue());
                i6++;
            }
            return;
        }
        abstractC1251s.W(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            ((Integer) list.get(i8)).getClass();
            Logger logger = AbstractC1251s.f8409d;
            i7 += 4;
        }
        abstractC1251s.Y(i7);
        while (i6 < list.size()) {
            abstractC1251s.N(((Integer) list.get(i6)).intValue());
            i6++;
        }
    }

    public static void w(int i5, List list, C1229g0 c1229g0, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC1251s abstractC1251s = (AbstractC1251s) c1229g0.f8348a;
        int i6 = 0;
        if (!z2) {
            while (i6 < list.size()) {
                abstractC1251s.O(i5, ((Long) list.get(i6)).longValue());
                i6++;
            }
            return;
        }
        abstractC1251s.W(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            ((Long) list.get(i8)).getClass();
            Logger logger = AbstractC1251s.f8409d;
            i7 += 8;
        }
        abstractC1251s.Y(i7);
        while (i6 < list.size()) {
            abstractC1251s.P(((Long) list.get(i6)).longValue());
            i6++;
        }
    }

    public static void x(int i5, List list, C1229g0 c1229g0, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC1251s abstractC1251s = (AbstractC1251s) c1229g0.f8348a;
        int i6 = 0;
        if (!z2) {
            while (i6 < list.size()) {
                int intValue = ((Integer) list.get(i6)).intValue();
                abstractC1251s.X(i5, (intValue >> 31) ^ (intValue << 1));
                i6++;
            }
            return;
        }
        abstractC1251s.W(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            int intValue2 = ((Integer) list.get(i8)).intValue();
            i7 += AbstractC1251s.E((intValue2 >> 31) ^ (intValue2 << 1));
        }
        abstractC1251s.Y(i7);
        while (i6 < list.size()) {
            int intValue3 = ((Integer) list.get(i6)).intValue();
            abstractC1251s.Y((intValue3 >> 31) ^ (intValue3 << 1));
            i6++;
        }
    }

    public static void y(int i5, List list, C1229g0 c1229g0, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC1251s abstractC1251s = (AbstractC1251s) c1229g0.f8348a;
        int i6 = 0;
        if (!z2) {
            while (i6 < list.size()) {
                long longValue = ((Long) list.get(i6)).longValue();
                abstractC1251s.Z(i5, (longValue >> 63) ^ (longValue << 1));
                i6++;
            }
            return;
        }
        abstractC1251s.W(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            long longValue2 = ((Long) list.get(i8)).longValue();
            i7 += AbstractC1251s.F((longValue2 >> 63) ^ (longValue2 << 1));
        }
        abstractC1251s.Y(i7);
        while (i6 < list.size()) {
            long longValue3 = ((Long) list.get(i6)).longValue();
            abstractC1251s.a0((longValue3 >> 63) ^ (longValue3 << 1));
            i6++;
        }
    }

    public static void z(int i5, List list, C1229g0 c1229g0, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC1251s abstractC1251s = (AbstractC1251s) c1229g0.f8348a;
        int i6 = 0;
        if (!z2) {
            while (i6 < list.size()) {
                abstractC1251s.X(i5, ((Integer) list.get(i6)).intValue());
                i6++;
            }
            return;
        }
        abstractC1251s.W(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            i7 += AbstractC1251s.E(((Integer) list.get(i8)).intValue());
        }
        abstractC1251s.Y(i7);
        while (i6 < list.size()) {
            abstractC1251s.Y(((Integer) list.get(i6)).intValue());
            i6++;
        }
    }
}
