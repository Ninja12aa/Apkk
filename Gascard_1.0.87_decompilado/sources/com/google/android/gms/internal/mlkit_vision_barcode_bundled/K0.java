package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class K0 {

    /* renamed from: a, reason: collision with root package name */
    public static final C0826c0 f6738a;

    static {
        D0 d02 = D0.f6711c;
        f6738a = new C0826c0(6);
    }

    public static void A(int i6, List list, C0862u0 c0862u0, boolean z3) {
        if (list != null && !list.isEmpty()) {
            U u6 = (U) c0862u0.f6906a;
            int i7 = 0;
            if (z3) {
                u6.D(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    ((Long) list.get(i9)).getClass();
                    i8 += 8;
                }
                u6.F(i8);
                while (i7 < list.size()) {
                    u6.z(((Long) list.get(i7)).longValue());
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                u6.y(((Long) list.get(i7)).longValue(), i6);
                i7++;
            }
        }
    }

    public static void a(int i6, List list, C0862u0 c0862u0, boolean z3) {
        if (list != null && !list.isEmpty()) {
            U u6 = (U) c0862u0.f6906a;
            int i7 = 0;
            if (list instanceof C0839i0) {
                C0839i0 c0839i0 = (C0839i0) list;
                if (z3) {
                    u6.D(i6, 2);
                    int i8 = 0;
                    for (int i9 = 0; i9 < c0839i0.f6842M; i9++) {
                        int e5 = c0839i0.e(i9);
                        i8 += U.r((e5 >> 31) ^ (e5 + e5));
                    }
                    u6.F(i8);
                    while (i7 < c0839i0.f6842M) {
                        int e6 = c0839i0.e(i7);
                        u6.F((e6 >> 31) ^ (e6 + e6));
                        i7++;
                    }
                    return;
                }
                while (i7 < c0839i0.f6842M) {
                    int e7 = c0839i0.e(i7);
                    u6.E(i6, (e7 >> 31) ^ (e7 + e7));
                    i7++;
                }
                return;
            }
            if (z3) {
                u6.D(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    int intValue = ((Integer) list.get(i11)).intValue();
                    i10 += U.r((intValue >> 31) ^ (intValue + intValue));
                }
                u6.F(i10);
                while (i7 < list.size()) {
                    int intValue2 = ((Integer) list.get(i7)).intValue();
                    u6.F((intValue2 >> 31) ^ (intValue2 + intValue2));
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                int intValue3 = ((Integer) list.get(i7)).intValue();
                u6.E(i6, (intValue3 >> 31) ^ (intValue3 + intValue3));
                i7++;
            }
        }
    }

    public static void b(int i6, List list, C0862u0 c0862u0, boolean z3) {
        if (list != null && !list.isEmpty()) {
            U u6 = (U) c0862u0.f6906a;
            int i7 = 0;
            if (z3) {
                u6.D(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    long longValue = ((Long) list.get(i9)).longValue();
                    i8 += U.s((longValue >> 63) ^ (longValue + longValue));
                }
                u6.F(i8);
                while (i7 < list.size()) {
                    long longValue2 = ((Long) list.get(i7)).longValue();
                    u6.H((longValue2 >> 63) ^ (longValue2 + longValue2));
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                long longValue3 = ((Long) list.get(i7)).longValue();
                u6.G((longValue3 >> 63) ^ (longValue3 + longValue3), i6);
                i7++;
            }
        }
    }

    public static void c(int i6, List list, C0862u0 c0862u0, boolean z3) {
        if (list != null && !list.isEmpty()) {
            U u6 = (U) c0862u0.f6906a;
            int i7 = 0;
            if (list instanceof C0839i0) {
                C0839i0 c0839i0 = (C0839i0) list;
                if (z3) {
                    u6.D(i6, 2);
                    int i8 = 0;
                    for (int i9 = 0; i9 < c0839i0.f6842M; i9++) {
                        i8 += U.r(c0839i0.e(i9));
                    }
                    u6.F(i8);
                    while (i7 < c0839i0.f6842M) {
                        u6.F(c0839i0.e(i7));
                        i7++;
                    }
                    return;
                }
                while (i7 < c0839i0.f6842M) {
                    u6.E(i6, c0839i0.e(i7));
                    i7++;
                }
                return;
            }
            if (z3) {
                u6.D(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    i10 += U.r(((Integer) list.get(i11)).intValue());
                }
                u6.F(i10);
                while (i7 < list.size()) {
                    u6.F(((Integer) list.get(i7)).intValue());
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                u6.E(i6, ((Integer) list.get(i7)).intValue());
                i7++;
            }
        }
    }

    public static void d(int i6, List list, C0862u0 c0862u0, boolean z3) {
        if (list != null && !list.isEmpty()) {
            U u6 = (U) c0862u0.f6906a;
            int i7 = 0;
            if (z3) {
                u6.D(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    i8 += U.s(((Long) list.get(i9)).longValue());
                }
                u6.F(i8);
                while (i7 < list.size()) {
                    u6.H(((Long) list.get(i7)).longValue());
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                u6.G(((Long) list.get(i7)).longValue(), i6);
                i7++;
            }
        }
    }

    public static boolean e(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj != null && obj.equals(obj2)) {
            return true;
        }
        return false;
    }

    public static int f(List list) {
        int size = list.size();
        int i6 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C0839i0) {
            C0839i0 c0839i0 = (C0839i0) list;
            int i7 = 0;
            while (i6 < size) {
                i7 += U.s(c0839i0.e(i6));
                i6++;
            }
            return i7;
        }
        int i8 = 0;
        while (i6 < size) {
            i8 += U.s(((Integer) list.get(i6)).intValue());
            i6++;
        }
        return i8;
    }

    public static int g(int i6, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (U.r(i6 << 3) + 4) * size;
    }

    public static int h(int i6, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (U.r(i6 << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i6 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C0839i0) {
            C0839i0 c0839i0 = (C0839i0) list;
            int i7 = 0;
            while (i6 < size) {
                i7 += U.s(c0839i0.e(i6));
                i6++;
            }
            return i7;
        }
        int i8 = 0;
        while (i6 < size) {
            i8 += U.s(((Integer) list.get(i6)).intValue());
            i6++;
        }
        return i8;
    }

    public static int j(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            i6 += U.s(((Long) list.get(i7)).longValue());
        }
        return i6;
    }

    public static int k(List list) {
        int size = list.size();
        int i6 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C0839i0) {
            C0839i0 c0839i0 = (C0839i0) list;
            int i7 = 0;
            while (i6 < size) {
                int e5 = c0839i0.e(i6);
                i7 += U.r((e5 >> 31) ^ (e5 + e5));
                i6++;
            }
            return i7;
        }
        int i8 = 0;
        while (i6 < size) {
            int intValue = ((Integer) list.get(i6)).intValue();
            i8 += U.r((intValue >> 31) ^ (intValue + intValue));
            i6++;
        }
        return i8;
    }

    public static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            long longValue = ((Long) list.get(i7)).longValue();
            i6 += U.s((longValue >> 63) ^ (longValue + longValue));
        }
        return i6;
    }

    public static int m(List list) {
        int size = list.size();
        int i6 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C0839i0) {
            C0839i0 c0839i0 = (C0839i0) list;
            int i7 = 0;
            while (i6 < size) {
                i7 += U.r(c0839i0.e(i6));
                i6++;
            }
            return i7;
        }
        int i8 = 0;
        while (i6 < size) {
            i8 += U.r(((Integer) list.get(i6)).intValue());
            i6++;
        }
        return i8;
    }

    public static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            i6 += U.s(((Long) list.get(i7)).longValue());
        }
        return i6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:0:?, code lost:
    
        r4 = r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object o(Object obj, int i6, Object obj2, int i7) {
        Object obj3;
        if (obj2 == null) {
            AbstractC0837h0 abstractC0837h0 = (AbstractC0837h0) obj;
            O0 o02 = abstractC0837h0.zzc;
            obj3 = o02;
            if (o02 == O0.f6758f) {
                O0 b6 = O0.b();
                abstractC0837h0.zzc = b6;
                obj3 = b6;
            }
        }
        ((O0) obj3).c(i6 << 3, Long.valueOf(i7));
        return obj3;
    }

    public static void p(Object obj, Object obj2) {
        Z z3 = ((AbstractC0831e0) obj2).zzb;
        if (!z3.f6790a.isEmpty()) {
            AbstractC0831e0 abstractC0831e0 = (AbstractC0831e0) obj;
            Z z4 = abstractC0831e0.zzb;
            if (z4.f6791b) {
                abstractC0831e0.zzb = z4.clone();
            }
            Z z6 = abstractC0831e0.zzb;
            z6.getClass();
            L0 l02 = z3.f6790a;
            int i6 = l02.f6742L;
            for (int i7 = 0; i7 < i6; i7++) {
                z6.g(l02.c(i7));
            }
            Iterator it = l02.a().iterator();
            while (it.hasNext()) {
                z6.g((Map.Entry) it.next());
            }
        }
    }

    public static void q(Object obj, Object obj2) {
        AbstractC0837h0 abstractC0837h0 = (AbstractC0837h0) obj;
        O0 o02 = abstractC0837h0.zzc;
        O0 o03 = ((AbstractC0837h0) obj2).zzc;
        O0 o04 = O0.f6758f;
        if (!o04.equals(o03)) {
            if (o04.equals(o02)) {
                int i6 = o02.f6759a + o03.f6759a;
                int[] copyOf = Arrays.copyOf(o02.f6760b, i6);
                System.arraycopy(o03.f6760b, 0, copyOf, o02.f6759a, o03.f6759a);
                Object[] copyOf2 = Arrays.copyOf(o02.f6761c, i6);
                System.arraycopy(o03.f6761c, 0, copyOf2, o02.f6759a, o03.f6759a);
                o02 = new O0(i6, copyOf, copyOf2, true);
            } else {
                o02.getClass();
                if (!o03.equals(o04)) {
                    if (o02.f6763e) {
                        int i7 = o02.f6759a + o03.f6759a;
                        o02.e(i7);
                        System.arraycopy(o03.f6760b, 0, o02.f6760b, o02.f6759a, o03.f6759a);
                        System.arraycopy(o03.f6761c, 0, o02.f6761c, o02.f6759a, o03.f6759a);
                        o02.f6759a = i7;
                    } else {
                        throw new UnsupportedOperationException();
                    }
                }
            }
        }
        abstractC0837h0.zzc = o02;
    }

    public static void r(int i6, List list, C0862u0 c0862u0, boolean z3) {
        if (list != null && !list.isEmpty()) {
            U u6 = (U) c0862u0.f6906a;
            int i7 = 0;
            if (z3) {
                u6.D(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    ((Boolean) list.get(i9)).getClass();
                    i8++;
                }
                u6.F(i8);
                while (i7 < list.size()) {
                    u6.t(((Boolean) list.get(i7)).booleanValue() ? (byte) 1 : (byte) 0);
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                boolean booleanValue = ((Boolean) list.get(i7)).booleanValue();
                u6.F(i6 << 3);
                u6.t(booleanValue ? (byte) 1 : (byte) 0);
                i7++;
            }
        }
    }

    public static void s(int i6, List list, C0862u0 c0862u0, boolean z3) {
        if (list != null && !list.isEmpty()) {
            U u6 = (U) c0862u0.f6906a;
            int i7 = 0;
            if (z3) {
                u6.D(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    ((Double) list.get(i9)).getClass();
                    i8 += 8;
                }
                u6.F(i8);
                while (i7 < list.size()) {
                    u6.z(Double.doubleToRawLongBits(((Double) list.get(i7)).doubleValue()));
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                u6.y(Double.doubleToRawLongBits(((Double) list.get(i7)).doubleValue()), i6);
                i7++;
            }
        }
    }

    public static void t(int i6, List list, C0862u0 c0862u0, boolean z3) {
        if (list != null && !list.isEmpty()) {
            U u6 = (U) c0862u0.f6906a;
            int i7 = 0;
            if (list instanceof C0839i0) {
                C0839i0 c0839i0 = (C0839i0) list;
                if (z3) {
                    u6.D(i6, 2);
                    int i8 = 0;
                    for (int i9 = 0; i9 < c0839i0.f6842M; i9++) {
                        i8 += U.s(c0839i0.e(i9));
                    }
                    u6.F(i8);
                    while (i7 < c0839i0.f6842M) {
                        u6.B(c0839i0.e(i7));
                        i7++;
                    }
                    return;
                }
                while (i7 < c0839i0.f6842M) {
                    u6.A(i6, c0839i0.e(i7));
                    i7++;
                }
                return;
            }
            if (z3) {
                u6.D(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    i10 += U.s(((Integer) list.get(i11)).intValue());
                }
                u6.F(i10);
                while (i7 < list.size()) {
                    u6.B(((Integer) list.get(i7)).intValue());
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                u6.A(i6, ((Integer) list.get(i7)).intValue());
                i7++;
            }
        }
    }

    public static void u(int i6, List list, C0862u0 c0862u0, boolean z3) {
        if (list != null && !list.isEmpty()) {
            U u6 = (U) c0862u0.f6906a;
            int i7 = 0;
            if (list instanceof C0839i0) {
                C0839i0 c0839i0 = (C0839i0) list;
                if (z3) {
                    u6.D(i6, 2);
                    int i8 = 0;
                    for (int i9 = 0; i9 < c0839i0.f6842M; i9++) {
                        c0839i0.e(i9);
                        i8 += 4;
                    }
                    u6.F(i8);
                    while (i7 < c0839i0.f6842M) {
                        u6.x(c0839i0.e(i7));
                        i7++;
                    }
                    return;
                }
                while (i7 < c0839i0.f6842M) {
                    u6.w(i6, c0839i0.e(i7));
                    i7++;
                }
                return;
            }
            if (z3) {
                u6.D(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    ((Integer) list.get(i11)).getClass();
                    i10 += 4;
                }
                u6.F(i10);
                while (i7 < list.size()) {
                    u6.x(((Integer) list.get(i7)).intValue());
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                u6.w(i6, ((Integer) list.get(i7)).intValue());
                i7++;
            }
        }
    }

    public static void v(int i6, List list, C0862u0 c0862u0, boolean z3) {
        if (list != null && !list.isEmpty()) {
            U u6 = (U) c0862u0.f6906a;
            int i7 = 0;
            if (z3) {
                u6.D(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    ((Long) list.get(i9)).getClass();
                    i8 += 8;
                }
                u6.F(i8);
                while (i7 < list.size()) {
                    u6.z(((Long) list.get(i7)).longValue());
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                u6.y(((Long) list.get(i7)).longValue(), i6);
                i7++;
            }
        }
    }

    public static void w(int i6, List list, C0862u0 c0862u0, boolean z3) {
        if (list != null && !list.isEmpty()) {
            U u6 = (U) c0862u0.f6906a;
            int i7 = 0;
            if (list instanceof C0823b0) {
                C0823b0 c0823b0 = (C0823b0) list;
                if (z3) {
                    u6.D(i6, 2);
                    int i8 = 0;
                    for (int i9 = 0; i9 < c0823b0.f6794M; i9++) {
                        c0823b0.f(i9);
                        float f2 = c0823b0.f6793L[i9];
                        i8 += 4;
                    }
                    u6.F(i8);
                    while (i7 < c0823b0.f6794M) {
                        c0823b0.f(i7);
                        u6.x(Float.floatToRawIntBits(c0823b0.f6793L[i7]));
                        i7++;
                    }
                    return;
                }
                while (i7 < c0823b0.f6794M) {
                    c0823b0.f(i7);
                    u6.w(i6, Float.floatToRawIntBits(c0823b0.f6793L[i7]));
                    i7++;
                }
                return;
            }
            if (z3) {
                u6.D(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    ((Float) list.get(i11)).getClass();
                    i10 += 4;
                }
                u6.F(i10);
                while (i7 < list.size()) {
                    u6.x(Float.floatToRawIntBits(((Float) list.get(i7)).floatValue()));
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                u6.w(i6, Float.floatToRawIntBits(((Float) list.get(i7)).floatValue()));
                i7++;
            }
        }
    }

    public static void x(int i6, List list, C0862u0 c0862u0, boolean z3) {
        if (list != null && !list.isEmpty()) {
            U u6 = (U) c0862u0.f6906a;
            int i7 = 0;
            if (list instanceof C0839i0) {
                C0839i0 c0839i0 = (C0839i0) list;
                if (z3) {
                    u6.D(i6, 2);
                    int i8 = 0;
                    for (int i9 = 0; i9 < c0839i0.f6842M; i9++) {
                        i8 += U.s(c0839i0.e(i9));
                    }
                    u6.F(i8);
                    while (i7 < c0839i0.f6842M) {
                        u6.B(c0839i0.e(i7));
                        i7++;
                    }
                    return;
                }
                while (i7 < c0839i0.f6842M) {
                    u6.A(i6, c0839i0.e(i7));
                    i7++;
                }
                return;
            }
            if (z3) {
                u6.D(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    i10 += U.s(((Integer) list.get(i11)).intValue());
                }
                u6.F(i10);
                while (i7 < list.size()) {
                    u6.B(((Integer) list.get(i7)).intValue());
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                u6.A(i6, ((Integer) list.get(i7)).intValue());
                i7++;
            }
        }
    }

    public static void y(int i6, List list, C0862u0 c0862u0, boolean z3) {
        if (list != null && !list.isEmpty()) {
            U u6 = (U) c0862u0.f6906a;
            int i7 = 0;
            if (z3) {
                u6.D(i6, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    i8 += U.s(((Long) list.get(i9)).longValue());
                }
                u6.F(i8);
                while (i7 < list.size()) {
                    u6.H(((Long) list.get(i7)).longValue());
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                u6.G(((Long) list.get(i7)).longValue(), i6);
                i7++;
            }
        }
    }

    public static void z(int i6, List list, C0862u0 c0862u0, boolean z3) {
        if (list != null && !list.isEmpty()) {
            U u6 = (U) c0862u0.f6906a;
            int i7 = 0;
            if (list instanceof C0839i0) {
                C0839i0 c0839i0 = (C0839i0) list;
                if (z3) {
                    u6.D(i6, 2);
                    int i8 = 0;
                    for (int i9 = 0; i9 < c0839i0.f6842M; i9++) {
                        c0839i0.e(i9);
                        i8 += 4;
                    }
                    u6.F(i8);
                    while (i7 < c0839i0.f6842M) {
                        u6.x(c0839i0.e(i7));
                        i7++;
                    }
                    return;
                }
                while (i7 < c0839i0.f6842M) {
                    u6.w(i6, c0839i0.e(i7));
                    i7++;
                }
                return;
            }
            if (z3) {
                u6.D(i6, 2);
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    ((Integer) list.get(i11)).getClass();
                    i10 += 4;
                }
                u6.F(i10);
                while (i7 < list.size()) {
                    u6.x(((Integer) list.get(i7)).intValue());
                    i7++;
                }
                return;
            }
            while (i7 < list.size()) {
                u6.w(i6, ((Integer) list.get(i7)).intValue());
                i7++;
            }
        }
    }
}
