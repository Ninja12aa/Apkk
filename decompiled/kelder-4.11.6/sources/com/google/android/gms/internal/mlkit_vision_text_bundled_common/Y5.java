package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class Y5 {

    /* renamed from: a, reason: collision with root package name */
    public static final C1166s5 f7795a;

    static {
        U5 u5 = U5.f7778c;
        f7795a = new C1166s5(7);
    }

    public static void a(int i5, List list, L5 l52, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l52.getClass();
        boolean z6 = list instanceof C1215z5;
        int i6 = 0;
        C1104k5 c1104k5 = (C1104k5) l52.f7724a;
        if (!z6) {
            if (!z2) {
                while (i6 < list.size()) {
                    int intValue = ((Integer) list.get(i6)).intValue();
                    c1104k5.o(i5, (intValue >> 31) ^ (intValue + intValue));
                    i6++;
                }
                return;
            }
            c1104k5.n(i5, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                int intValue2 = ((Integer) list.get(i8)).intValue();
                i7 += C1104k5.b((intValue2 >> 31) ^ (intValue2 + intValue2));
            }
            c1104k5.p(i7);
            while (i6 < list.size()) {
                int intValue3 = ((Integer) list.get(i6)).intValue();
                c1104k5.p((intValue3 >> 31) ^ (intValue3 + intValue3));
                i6++;
            }
            return;
        }
        C1215z5 c1215z5 = (C1215z5) list;
        if (!z2) {
            while (i6 < c1215z5.f7967U) {
                int b2 = c1215z5.b(i6);
                c1104k5.o(i5, (b2 >> 31) ^ (b2 + b2));
                i6++;
            }
            return;
        }
        c1104k5.n(i5, 2);
        int i9 = 0;
        for (int i10 = 0; i10 < c1215z5.f7967U; i10++) {
            int b4 = c1215z5.b(i10);
            i9 += C1104k5.b((b4 >> 31) ^ (b4 + b4));
        }
        c1104k5.p(i9);
        while (i6 < c1215z5.f7967U) {
            int b6 = c1215z5.b(i6);
            c1104k5.p((b6 >> 31) ^ (b6 + b6));
            i6++;
        }
    }

    public static void b(int i5, List list, L5 l52, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l52.getClass();
        boolean z6 = list instanceof K5;
        int i6 = 0;
        C1104k5 c1104k5 = (C1104k5) l52.f7724a;
        if (!z6) {
            if (!z2) {
                while (i6 < list.size()) {
                    long longValue = ((Long) list.get(i6)).longValue();
                    c1104k5.q(i5, (longValue >> 63) ^ (longValue + longValue));
                    i6++;
                }
                return;
            }
            c1104k5.n(i5, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                long longValue2 = ((Long) list.get(i8)).longValue();
                i7 += C1104k5.c((longValue2 >> 63) ^ (longValue2 + longValue2));
            }
            c1104k5.p(i7);
            while (i6 < list.size()) {
                long longValue3 = ((Long) list.get(i6)).longValue();
                c1104k5.r((longValue3 >> 63) ^ (longValue3 + longValue3));
                i6++;
            }
            return;
        }
        K5 k52 = (K5) list;
        if (!z2) {
            while (i6 < k52.f7722U) {
                long b2 = k52.b(i6);
                c1104k5.q(i5, (b2 >> 63) ^ (b2 + b2));
                i6++;
            }
            return;
        }
        c1104k5.n(i5, 2);
        int i9 = 0;
        for (int i10 = 0; i10 < k52.f7722U; i10++) {
            long b4 = k52.b(i10);
            i9 += C1104k5.c((b4 >> 63) ^ (b4 + b4));
        }
        c1104k5.p(i9);
        while (i6 < k52.f7722U) {
            long b6 = k52.b(i6);
            c1104k5.r((b6 >> 63) ^ (b6 + b6));
            i6++;
        }
    }

    public static void c(int i5, List list, L5 l52, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l52.getClass();
        boolean z6 = list instanceof C1215z5;
        int i6 = 0;
        C1104k5 c1104k5 = (C1104k5) l52.f7724a;
        if (!z6) {
            if (!z2) {
                while (i6 < list.size()) {
                    c1104k5.o(i5, ((Integer) list.get(i6)).intValue());
                    i6++;
                }
                return;
            }
            c1104k5.n(i5, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                i7 += C1104k5.b(((Integer) list.get(i8)).intValue());
            }
            c1104k5.p(i7);
            while (i6 < list.size()) {
                c1104k5.p(((Integer) list.get(i6)).intValue());
                i6++;
            }
            return;
        }
        C1215z5 c1215z5 = (C1215z5) list;
        if (!z2) {
            while (i6 < c1215z5.f7967U) {
                c1104k5.o(i5, c1215z5.b(i6));
                i6++;
            }
            return;
        }
        c1104k5.n(i5, 2);
        int i9 = 0;
        for (int i10 = 0; i10 < c1215z5.f7967U; i10++) {
            i9 += C1104k5.b(c1215z5.b(i10));
        }
        c1104k5.p(i9);
        while (i6 < c1215z5.f7967U) {
            c1104k5.p(c1215z5.b(i6));
            i6++;
        }
    }

    public static void d(int i5, List list, L5 l52, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l52.getClass();
        boolean z6 = list instanceof K5;
        int i6 = 0;
        C1104k5 c1104k5 = (C1104k5) l52.f7724a;
        if (!z6) {
            if (!z2) {
                while (i6 < list.size()) {
                    c1104k5.q(i5, ((Long) list.get(i6)).longValue());
                    i6++;
                }
                return;
            }
            c1104k5.n(i5, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                i7 += C1104k5.c(((Long) list.get(i8)).longValue());
            }
            c1104k5.p(i7);
            while (i6 < list.size()) {
                c1104k5.r(((Long) list.get(i6)).longValue());
                i6++;
            }
            return;
        }
        K5 k52 = (K5) list;
        if (!z2) {
            while (i6 < k52.f7722U) {
                c1104k5.q(i5, k52.b(i6));
                i6++;
            }
            return;
        }
        c1104k5.n(i5, 2);
        int i9 = 0;
        for (int i10 = 0; i10 < k52.f7722U; i10++) {
            i9 += C1104k5.c(k52.b(i10));
        }
        c1104k5.p(i9);
        while (i6 < k52.f7722U) {
            c1104k5.r(k52.b(i6));
            i6++;
        }
    }

    public static boolean e(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int f(List list) {
        int size = list.size();
        int i5 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C1215z5)) {
            int i6 = 0;
            while (i5 < size) {
                i6 += C1104k5.c(((Integer) list.get(i5)).intValue());
                i5++;
            }
            return i6;
        }
        C1215z5 c1215z5 = (C1215z5) list;
        int i7 = 0;
        while (i5 < size) {
            i7 += C1104k5.c(c1215z5.b(i5));
            i5++;
        }
        return i7;
    }

    public static int g(List list, int i5) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C1104k5.b(i5 << 3) + 4) * size;
    }

    public static int h(List list, int i5) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C1104k5.b(i5 << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i5 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C1215z5)) {
            int i6 = 0;
            while (i5 < size) {
                i6 += C1104k5.c(((Integer) list.get(i5)).intValue());
                i5++;
            }
            return i6;
        }
        C1215z5 c1215z5 = (C1215z5) list;
        int i7 = 0;
        while (i5 < size) {
            i7 += C1104k5.c(c1215z5.b(i5));
            i5++;
        }
        return i7;
    }

    public static int j(List list) {
        int size = list.size();
        int i5 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof K5)) {
            int i6 = 0;
            while (i5 < size) {
                i6 += C1104k5.c(((Long) list.get(i5)).longValue());
                i5++;
            }
            return i6;
        }
        K5 k52 = (K5) list;
        int i7 = 0;
        while (i5 < size) {
            i7 += C1104k5.c(k52.b(i5));
            i5++;
        }
        return i7;
    }

    public static int k(List list) {
        int size = list.size();
        int i5 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C1215z5)) {
            int i6 = 0;
            while (i5 < size) {
                int intValue = ((Integer) list.get(i5)).intValue();
                i6 += C1104k5.b((intValue >> 31) ^ (intValue + intValue));
                i5++;
            }
            return i6;
        }
        C1215z5 c1215z5 = (C1215z5) list;
        int i7 = 0;
        while (i5 < size) {
            int b2 = c1215z5.b(i5);
            i7 += C1104k5.b((b2 >> 31) ^ (b2 + b2));
            i5++;
        }
        return i7;
    }

    public static int l(List list) {
        int size = list.size();
        int i5 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof K5)) {
            int i6 = 0;
            while (i5 < size) {
                long longValue = ((Long) list.get(i5)).longValue();
                i6 += C1104k5.c((longValue >> 63) ^ (longValue + longValue));
                i5++;
            }
            return i6;
        }
        K5 k52 = (K5) list;
        int i7 = 0;
        while (i5 < size) {
            long b2 = k52.b(i5);
            i7 += C1104k5.c((b2 >> 63) ^ (b2 + b2));
            i5++;
        }
        return i7;
    }

    public static int m(List list) {
        int size = list.size();
        int i5 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C1215z5)) {
            int i6 = 0;
            while (i5 < size) {
                i6 += C1104k5.b(((Integer) list.get(i5)).intValue());
                i5++;
            }
            return i6;
        }
        C1215z5 c1215z5 = (C1215z5) list;
        int i7 = 0;
        while (i5 < size) {
            i7 += C1104k5.b(c1215z5.b(i5));
            i5++;
        }
        return i7;
    }

    public static int n(List list) {
        int size = list.size();
        int i5 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof K5)) {
            int i6 = 0;
            while (i5 < size) {
                i6 += C1104k5.c(((Long) list.get(i5)).longValue());
                i5++;
            }
            return i6;
        }
        K5 k52 = (K5) list;
        int i7 = 0;
        while (i5 < size) {
            i7 += C1104k5.c(k52.b(i5));
            i5++;
        }
        return i7;
    }

    public static void o(Object obj, Object obj2) {
        C1136o5 c1136o5 = ((AbstractC1187v5) obj2).zbb;
        if (c1136o5.f7936a.isEmpty()) {
            return;
        }
        AbstractC1187v5 abstractC1187v5 = (AbstractC1187v5) obj;
        C1136o5 c1136o52 = abstractC1187v5.zbb;
        if (c1136o52.f7937b) {
            abstractC1187v5.zbb = c1136o52.clone();
        }
        C1136o5 c1136o53 = abstractC1187v5.zbb;
        c1136o53.getClass();
        C1025a6 c1025a6 = c1136o5.f7936a;
        if (c1025a6.f7798T > 0) {
            c1136o53.h(c1025a6.c(0));
            throw null;
        }
        Iterator it = c1025a6.a().iterator();
        if (it.hasNext()) {
            c1136o53.h((Map.Entry) it.next());
            throw null;
        }
    }

    public static void p(Object obj, Object obj2) {
        AbstractC1208y5 abstractC1208y5 = (AbstractC1208y5) obj;
        C1049d6 c1049d6 = abstractC1208y5.zbc;
        C1049d6 c1049d62 = ((AbstractC1208y5) obj2).zbc;
        C1049d6 c1049d63 = C1049d6.f7857f;
        if (!c1049d63.equals(c1049d62)) {
            if (c1049d63.equals(c1049d6)) {
                int i5 = c1049d6.f7858a + c1049d62.f7858a;
                int[] copyOf = Arrays.copyOf(c1049d6.f7859b, i5);
                System.arraycopy(c1049d62.f7859b, 0, copyOf, c1049d6.f7858a, c1049d62.f7858a);
                Object[] copyOf2 = Arrays.copyOf(c1049d6.f7860c, i5);
                System.arraycopy(c1049d62.f7860c, 0, copyOf2, c1049d6.f7858a, c1049d62.f7858a);
                c1049d6 = new C1049d6(i5, copyOf, copyOf2, true);
            } else {
                c1049d6.getClass();
                if (!c1049d62.equals(c1049d63)) {
                    if (!c1049d6.f7862e) {
                        throw new UnsupportedOperationException();
                    }
                    int i6 = c1049d6.f7858a + c1049d62.f7858a;
                    c1049d6.e(i6);
                    System.arraycopy(c1049d62.f7859b, 0, c1049d6.f7859b, c1049d6.f7858a, c1049d62.f7858a);
                    System.arraycopy(c1049d62.f7860c, 0, c1049d6.f7860c, c1049d6.f7858a, c1049d62.f7858a);
                    c1049d6.f7858a = i6;
                }
            }
        }
        abstractC1208y5.zbc = c1049d6;
    }

    public static void q(int i5, List list, L5 l52, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1104k5 c1104k5 = (C1104k5) l52.f7724a;
        int i6 = 0;
        if (!z2) {
            while (i6 < list.size()) {
                boolean booleanValue = ((Boolean) list.get(i6)).booleanValue();
                c1104k5.p(i5 << 3);
                c1104k5.d(booleanValue ? (byte) 1 : (byte) 0);
                i6++;
            }
            return;
        }
        c1104k5.n(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            ((Boolean) list.get(i8)).getClass();
            i7++;
        }
        c1104k5.p(i7);
        while (i6 < list.size()) {
            c1104k5.d(((Boolean) list.get(i6)).booleanValue() ? (byte) 1 : (byte) 0);
            i6++;
        }
    }

    public static void r(int i5, List list, L5 l52, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1104k5 c1104k5 = (C1104k5) l52.f7724a;
        int i6 = 0;
        if (!z2) {
            while (i6 < list.size()) {
                c1104k5.i(i5, Double.doubleToRawLongBits(((Double) list.get(i6)).doubleValue()));
                i6++;
            }
            return;
        }
        c1104k5.n(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            ((Double) list.get(i8)).getClass();
            i7 += 8;
        }
        c1104k5.p(i7);
        while (i6 < list.size()) {
            c1104k5.j(Double.doubleToRawLongBits(((Double) list.get(i6)).doubleValue()));
            i6++;
        }
    }

    public static void s(int i5, List list, L5 l52, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l52.getClass();
        boolean z6 = list instanceof C1215z5;
        int i6 = 0;
        C1104k5 c1104k5 = (C1104k5) l52.f7724a;
        if (!z6) {
            if (!z2) {
                while (i6 < list.size()) {
                    c1104k5.k(i5, ((Integer) list.get(i6)).intValue());
                    i6++;
                }
                return;
            }
            c1104k5.n(i5, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                i7 += C1104k5.c(((Integer) list.get(i8)).intValue());
            }
            c1104k5.p(i7);
            while (i6 < list.size()) {
                c1104k5.l(((Integer) list.get(i6)).intValue());
                i6++;
            }
            return;
        }
        C1215z5 c1215z5 = (C1215z5) list;
        if (!z2) {
            while (i6 < c1215z5.f7967U) {
                c1104k5.k(i5, c1215z5.b(i6));
                i6++;
            }
            return;
        }
        c1104k5.n(i5, 2);
        int i9 = 0;
        for (int i10 = 0; i10 < c1215z5.f7967U; i10++) {
            i9 += C1104k5.c(c1215z5.b(i10));
        }
        c1104k5.p(i9);
        while (i6 < c1215z5.f7967U) {
            c1104k5.l(c1215z5.b(i6));
            i6++;
        }
    }

    public static void t(int i5, List list, L5 l52, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l52.getClass();
        boolean z6 = list instanceof C1215z5;
        int i6 = 0;
        C1104k5 c1104k5 = (C1104k5) l52.f7724a;
        if (!z6) {
            if (!z2) {
                while (i6 < list.size()) {
                    c1104k5.g(i5, ((Integer) list.get(i6)).intValue());
                    i6++;
                }
                return;
            }
            c1104k5.n(i5, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                ((Integer) list.get(i8)).getClass();
                i7 += 4;
            }
            c1104k5.p(i7);
            while (i6 < list.size()) {
                c1104k5.h(((Integer) list.get(i6)).intValue());
                i6++;
            }
            return;
        }
        C1215z5 c1215z5 = (C1215z5) list;
        if (!z2) {
            while (i6 < c1215z5.f7967U) {
                c1104k5.g(i5, c1215z5.b(i6));
                i6++;
            }
            return;
        }
        c1104k5.n(i5, 2);
        int i9 = 0;
        for (int i10 = 0; i10 < c1215z5.f7967U; i10++) {
            c1215z5.b(i10);
            i9 += 4;
        }
        c1104k5.p(i9);
        while (i6 < c1215z5.f7967U) {
            c1104k5.h(c1215z5.b(i6));
            i6++;
        }
    }

    public static void u(int i5, List list, L5 l52, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l52.getClass();
        boolean z6 = list instanceof K5;
        int i6 = 0;
        C1104k5 c1104k5 = (C1104k5) l52.f7724a;
        if (!z6) {
            if (!z2) {
                while (i6 < list.size()) {
                    c1104k5.i(i5, ((Long) list.get(i6)).longValue());
                    i6++;
                }
                return;
            }
            c1104k5.n(i5, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                ((Long) list.get(i8)).getClass();
                i7 += 8;
            }
            c1104k5.p(i7);
            while (i6 < list.size()) {
                c1104k5.j(((Long) list.get(i6)).longValue());
                i6++;
            }
            return;
        }
        K5 k52 = (K5) list;
        if (!z2) {
            while (i6 < k52.f7722U) {
                c1104k5.i(i5, k52.b(i6));
                i6++;
            }
            return;
        }
        c1104k5.n(i5, 2);
        int i9 = 0;
        for (int i10 = 0; i10 < k52.f7722U; i10++) {
            k52.b(i10);
            i9 += 8;
        }
        c1104k5.p(i9);
        while (i6 < k52.f7722U) {
            c1104k5.j(k52.b(i6));
            i6++;
        }
    }

    public static void v(int i5, List list, L5 l52, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l52.getClass();
        boolean z6 = list instanceof C1152q5;
        int i6 = 0;
        C1104k5 c1104k5 = (C1104k5) l52.f7724a;
        if (!z6) {
            if (!z2) {
                while (i6 < list.size()) {
                    c1104k5.g(i5, Float.floatToRawIntBits(((Float) list.get(i6)).floatValue()));
                    i6++;
                }
                return;
            }
            c1104k5.n(i5, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                ((Float) list.get(i8)).getClass();
                i7 += 4;
            }
            c1104k5.p(i7);
            while (i6 < list.size()) {
                c1104k5.h(Float.floatToRawIntBits(((Float) list.get(i6)).floatValue()));
                i6++;
            }
            return;
        }
        C1152q5 c1152q5 = (C1152q5) list;
        if (!z2) {
            while (i6 < c1152q5.f7952U) {
                c1152q5.c(i6);
                c1104k5.g(i5, Float.floatToRawIntBits(c1152q5.f7951T[i6]));
                i6++;
            }
            return;
        }
        c1104k5.n(i5, 2);
        int i9 = 0;
        for (int i10 = 0; i10 < c1152q5.f7952U; i10++) {
            c1152q5.c(i10);
            float f6 = c1152q5.f7951T[i10];
            i9 += 4;
        }
        c1104k5.p(i9);
        while (i6 < c1152q5.f7952U) {
            c1152q5.c(i6);
            c1104k5.h(Float.floatToRawIntBits(c1152q5.f7951T[i6]));
            i6++;
        }
    }

    public static void w(int i5, List list, L5 l52, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l52.getClass();
        boolean z6 = list instanceof C1215z5;
        int i6 = 0;
        C1104k5 c1104k5 = (C1104k5) l52.f7724a;
        if (!z6) {
            if (!z2) {
                while (i6 < list.size()) {
                    c1104k5.k(i5, ((Integer) list.get(i6)).intValue());
                    i6++;
                }
                return;
            }
            c1104k5.n(i5, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                i7 += C1104k5.c(((Integer) list.get(i8)).intValue());
            }
            c1104k5.p(i7);
            while (i6 < list.size()) {
                c1104k5.l(((Integer) list.get(i6)).intValue());
                i6++;
            }
            return;
        }
        C1215z5 c1215z5 = (C1215z5) list;
        if (!z2) {
            while (i6 < c1215z5.f7967U) {
                c1104k5.k(i5, c1215z5.b(i6));
                i6++;
            }
            return;
        }
        c1104k5.n(i5, 2);
        int i9 = 0;
        for (int i10 = 0; i10 < c1215z5.f7967U; i10++) {
            i9 += C1104k5.c(c1215z5.b(i10));
        }
        c1104k5.p(i9);
        while (i6 < c1215z5.f7967U) {
            c1104k5.l(c1215z5.b(i6));
            i6++;
        }
    }

    public static void x(int i5, List list, L5 l52, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l52.getClass();
        boolean z6 = list instanceof K5;
        int i6 = 0;
        C1104k5 c1104k5 = (C1104k5) l52.f7724a;
        if (!z6) {
            if (!z2) {
                while (i6 < list.size()) {
                    c1104k5.q(i5, ((Long) list.get(i6)).longValue());
                    i6++;
                }
                return;
            }
            c1104k5.n(i5, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                i7 += C1104k5.c(((Long) list.get(i8)).longValue());
            }
            c1104k5.p(i7);
            while (i6 < list.size()) {
                c1104k5.r(((Long) list.get(i6)).longValue());
                i6++;
            }
            return;
        }
        K5 k52 = (K5) list;
        if (!z2) {
            while (i6 < k52.f7722U) {
                c1104k5.q(i5, k52.b(i6));
                i6++;
            }
            return;
        }
        c1104k5.n(i5, 2);
        int i9 = 0;
        for (int i10 = 0; i10 < k52.f7722U; i10++) {
            i9 += C1104k5.c(k52.b(i10));
        }
        c1104k5.p(i9);
        while (i6 < k52.f7722U) {
            c1104k5.r(k52.b(i6));
            i6++;
        }
    }

    public static void y(int i5, List list, L5 l52, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l52.getClass();
        boolean z6 = list instanceof C1215z5;
        int i6 = 0;
        C1104k5 c1104k5 = (C1104k5) l52.f7724a;
        if (!z6) {
            if (!z2) {
                while (i6 < list.size()) {
                    c1104k5.g(i5, ((Integer) list.get(i6)).intValue());
                    i6++;
                }
                return;
            }
            c1104k5.n(i5, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                ((Integer) list.get(i8)).getClass();
                i7 += 4;
            }
            c1104k5.p(i7);
            while (i6 < list.size()) {
                c1104k5.h(((Integer) list.get(i6)).intValue());
                i6++;
            }
            return;
        }
        C1215z5 c1215z5 = (C1215z5) list;
        if (!z2) {
            while (i6 < c1215z5.f7967U) {
                c1104k5.g(i5, c1215z5.b(i6));
                i6++;
            }
            return;
        }
        c1104k5.n(i5, 2);
        int i9 = 0;
        for (int i10 = 0; i10 < c1215z5.f7967U; i10++) {
            c1215z5.b(i10);
            i9 += 4;
        }
        c1104k5.p(i9);
        while (i6 < c1215z5.f7967U) {
            c1104k5.h(c1215z5.b(i6));
            i6++;
        }
    }

    public static void z(int i5, List list, L5 l52, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l52.getClass();
        boolean z6 = list instanceof K5;
        int i6 = 0;
        C1104k5 c1104k5 = (C1104k5) l52.f7724a;
        if (!z6) {
            if (!z2) {
                while (i6 < list.size()) {
                    c1104k5.i(i5, ((Long) list.get(i6)).longValue());
                    i6++;
                }
                return;
            }
            c1104k5.n(i5, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                ((Long) list.get(i8)).getClass();
                i7 += 8;
            }
            c1104k5.p(i7);
            while (i6 < list.size()) {
                c1104k5.j(((Long) list.get(i6)).longValue());
                i6++;
            }
            return;
        }
        K5 k52 = (K5) list;
        if (!z2) {
            while (i6 < k52.f7722U) {
                c1104k5.i(i5, k52.b(i6));
                i6++;
            }
            return;
        }
        c1104k5.n(i5, 2);
        int i9 = 0;
        for (int i10 = 0; i10 < k52.f7722U; i10++) {
            k52.b(i10);
            i9 += 8;
        }
        c1104k5.p(i9);
        while (i6 < k52.f7722U) {
            c1104k5.j(k52.b(i6));
            i6++;
        }
    }
}
