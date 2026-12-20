package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.logging.Logger;

/* JADX INFO: compiled from: SchemaUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class<?> f21280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l0<?, ?> f21281b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n0 f21282c;

    static {
        Class<?> cls;
        Class<?> cls2;
        b0 b0Var = b0.f21257c;
        l0<?, ?> l0Var = null;
        try {
            cls = Class.forName("com.google.crypto.tink.shaded.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        f21280a = cls;
        try {
            b0 b0Var2 = b0.f21257c;
            try {
                cls2 = Class.forName("com.google.crypto.tink.shaded.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                l0Var = (l0) cls2.getConstructor(null).newInstance(null);
            }
        } catch (Throwable unused3) {
        }
        f21281b = l0Var;
        f21282c = new n0();
    }

    private f0() {
    }

    public static <UT, UB> UB A(Object obj, int i10, List<Integer> list, C2432z.c cVar, UB ub2, l0<UT, UB> l0Var) {
        if (cVar == null) {
            return ub2;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i11 = 0;
            for (int i12 = 0; i12 < size; i12++) {
                Integer num = list.get(i12);
                int iIntValue = num.intValue();
                if (cVar.a(iIntValue)) {
                    if (i12 != i11) {
                        list.set(i11, num);
                    }
                    i11++;
                } else {
                    ub2 = (UB) D(obj, i10, iIntValue, ub2, l0Var);
                }
            }
            if (i11 != size) {
                list.subList(i11, size).clear();
            }
        } else {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue2 = it.next().intValue();
                if (!cVar.a(iIntValue2)) {
                    ub2 = (UB) D(obj, i10, iIntValue2, ub2, l0Var);
                    it.remove();
                }
            }
        }
        return ub2;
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
    public static <T, FT extends C2428v.b<FT>> void B(r<FT> rVar, T t10, T t11) {
        C2428v<T> c2428vC = rVar.c(t11);
        if (c2428vC.f21394a.isEmpty()) {
            return;
        }
        C2428v<T> c2428vD = rVar.d(t10);
        c2428vD.getClass();
        h0<T, Object> h0Var = c2428vC.f21394a;
        int i10 = h0Var.f21288b;
        for (int i11 = 0; i11 < i10; i11++) {
            c2428vD.n(h0Var.c(i11));
        }
        Iterator<T> it = h0Var.d().iterator();
        while (it.hasNext()) {
            c2428vD.n((Map.Entry) it.next());
        }
    }

    public static boolean C(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static <UT, UB> UB D(Object obj, int i10, int i11, UB ub2, l0<UT, UB> l0Var) {
        if (ub2 == null) {
            ub2 = (UB) l0Var.f(obj);
        }
        l0Var.e(i10, i11, ub2);
        return ub2;
    }

    public static void E(int i10, List<Boolean> list, Writer writer, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2420m c2420m = (C2420m) writer;
        c2420m.getClass();
        boolean z11 = list instanceof C2413f;
        AbstractC2419l abstractC2419l = c2420m.f21351a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC2419l.A(i10, list.get(i11).booleanValue());
                    i11++;
                }
                return;
            }
            abstractC2419l.P(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                list.get(i13).getClass();
                Logger logger = AbstractC2419l.f21345b;
                i12++;
            }
            abstractC2419l.R(i12);
            while (i11 < list.size()) {
                abstractC2419l.z(list.get(i11).booleanValue() ? (byte) 1 : (byte) 0);
                i11++;
            }
            return;
        }
        C2413f c2413f = (C2413f) list;
        if (!z10) {
            while (i11 < c2413f.f21279c) {
                c2413f.d(i11);
                abstractC2419l.A(i10, c2413f.f21278b[i11]);
                i11++;
            }
            return;
        }
        abstractC2419l.P(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c2413f.f21279c; i15++) {
            c2413f.d(i15);
            boolean z12 = c2413f.f21278b[i15];
            Logger logger2 = AbstractC2419l.f21345b;
            i14++;
        }
        abstractC2419l.R(i14);
        while (i11 < c2413f.f21279c) {
            c2413f.d(i11);
            abstractC2419l.z(c2413f.f21278b[i11] ? (byte) 1 : (byte) 0);
            i11++;
        }
    }

    public static void F(int i10, List<AbstractC2416i> list, Writer writer) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2420m c2420m = (C2420m) writer;
        c2420m.getClass();
        for (int i11 = 0; i11 < list.size(); i11++) {
            c2420m.f21351a.C(i10, list.get(i11));
        }
    }

    public static void G(int i10, List<Double> list, Writer writer, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2420m c2420m = (C2420m) writer;
        c2420m.getClass();
        boolean z11 = list instanceof C2421n;
        AbstractC2419l abstractC2419l = c2420m.f21351a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    double dDoubleValue = list.get(i11).doubleValue();
                    abstractC2419l.getClass();
                    abstractC2419l.G(i10, Double.doubleToRawLongBits(dDoubleValue));
                    i11++;
                }
                return;
            }
            abstractC2419l.P(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                list.get(i13).getClass();
                Logger logger = AbstractC2419l.f21345b;
                i12 += 8;
            }
            abstractC2419l.R(i12);
            while (i11 < list.size()) {
                abstractC2419l.H(Double.doubleToRawLongBits(list.get(i11).doubleValue()));
                i11++;
            }
            return;
        }
        C2421n c2421n = (C2421n) list;
        if (!z10) {
            while (i11 < c2421n.f21360c) {
                c2421n.d(i11);
                double d10 = c2421n.f21359b[i11];
                abstractC2419l.getClass();
                abstractC2419l.G(i10, Double.doubleToRawLongBits(d10));
                i11++;
            }
            return;
        }
        abstractC2419l.P(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c2421n.f21360c; i15++) {
            c2421n.d(i15);
            double d11 = c2421n.f21359b[i15];
            Logger logger2 = AbstractC2419l.f21345b;
            i14 += 8;
        }
        abstractC2419l.R(i14);
        while (i11 < c2421n.f21360c) {
            c2421n.d(i11);
            abstractC2419l.H(Double.doubleToRawLongBits(c2421n.f21359b[i11]));
            i11++;
        }
    }

    public static void H(int i10, List<Integer> list, Writer writer, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2420m c2420m = (C2420m) writer;
        c2420m.getClass();
        boolean z11 = list instanceof C2431y;
        AbstractC2419l abstractC2419l = c2420m.f21351a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC2419l.I(i10, list.get(i11).intValue());
                    i11++;
                }
                return;
            }
            abstractC2419l.P(i10, 2);
            int iY = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iY += AbstractC2419l.y(list.get(i12).intValue());
            }
            abstractC2419l.R(iY);
            while (i11 < list.size()) {
                abstractC2419l.J(list.get(i11).intValue());
                i11++;
            }
            return;
        }
        C2431y c2431y = (C2431y) list;
        if (!z10) {
            while (i11 < c2431y.f21405c) {
                abstractC2419l.I(i10, c2431y.e(i11));
                i11++;
            }
            return;
        }
        abstractC2419l.P(i10, 2);
        int iY2 = 0;
        for (int i13 = 0; i13 < c2431y.f21405c; i13++) {
            iY2 += AbstractC2419l.y(c2431y.e(i13));
        }
        abstractC2419l.R(iY2);
        while (i11 < c2431y.f21405c) {
            abstractC2419l.J(c2431y.e(i11));
            i11++;
        }
    }

    public static void I(int i10, List<Integer> list, Writer writer, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2420m c2420m = (C2420m) writer;
        c2420m.getClass();
        boolean z11 = list instanceof C2431y;
        AbstractC2419l abstractC2419l = c2420m.f21351a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC2419l.E(i10, list.get(i11).intValue());
                    i11++;
                }
                return;
            }
            abstractC2419l.P(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                list.get(i13).getClass();
                Logger logger = AbstractC2419l.f21345b;
                i12 += 4;
            }
            abstractC2419l.R(i12);
            while (i11 < list.size()) {
                abstractC2419l.F(list.get(i11).intValue());
                i11++;
            }
            return;
        }
        C2431y c2431y = (C2431y) list;
        if (!z10) {
            while (i11 < c2431y.f21405c) {
                abstractC2419l.E(i10, c2431y.e(i11));
                i11++;
            }
            return;
        }
        abstractC2419l.P(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c2431y.f21405c; i15++) {
            c2431y.e(i15);
            Logger logger2 = AbstractC2419l.f21345b;
            i14 += 4;
        }
        abstractC2419l.R(i14);
        while (i11 < c2431y.f21405c) {
            abstractC2419l.F(c2431y.e(i11));
            i11++;
        }
    }

    public static void J(int i10, List<Long> list, Writer writer, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2420m c2420m = (C2420m) writer;
        c2420m.getClass();
        boolean z11 = list instanceof H;
        AbstractC2419l abstractC2419l = c2420m.f21351a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC2419l.G(i10, list.get(i11).longValue());
                    i11++;
                }
                return;
            }
            abstractC2419l.P(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                list.get(i13).getClass();
                Logger logger = AbstractC2419l.f21345b;
                i12 += 8;
            }
            abstractC2419l.R(i12);
            while (i11 < list.size()) {
                abstractC2419l.H(list.get(i11).longValue());
                i11++;
            }
            return;
        }
        H h10 = (H) list;
        if (!z10) {
            while (i11 < h10.f21209c) {
                abstractC2419l.G(i10, h10.e(i11));
                i11++;
            }
            return;
        }
        abstractC2419l.P(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < h10.f21209c; i15++) {
            h10.e(i15);
            Logger logger2 = AbstractC2419l.f21345b;
            i14 += 8;
        }
        abstractC2419l.R(i14);
        while (i11 < h10.f21209c) {
            abstractC2419l.H(h10.e(i11));
            i11++;
        }
    }

    public static void K(int i10, List<Float> list, Writer writer, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2420m c2420m = (C2420m) writer;
        c2420m.getClass();
        boolean z11 = list instanceof C2429w;
        AbstractC2419l abstractC2419l = c2420m.f21351a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    float fFloatValue = list.get(i11).floatValue();
                    abstractC2419l.getClass();
                    abstractC2419l.E(i10, Float.floatToRawIntBits(fFloatValue));
                    i11++;
                }
                return;
            }
            abstractC2419l.P(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                list.get(i13).getClass();
                Logger logger = AbstractC2419l.f21345b;
                i12 += 4;
            }
            abstractC2419l.R(i12);
            while (i11 < list.size()) {
                abstractC2419l.F(Float.floatToRawIntBits(list.get(i11).floatValue()));
                i11++;
            }
            return;
        }
        C2429w c2429w = (C2429w) list;
        if (!z10) {
            while (i11 < c2429w.f21401c) {
                c2429w.d(i11);
                float f10 = c2429w.f21400b[i11];
                abstractC2419l.getClass();
                abstractC2419l.E(i10, Float.floatToRawIntBits(f10));
                i11++;
            }
            return;
        }
        abstractC2419l.P(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c2429w.f21401c; i15++) {
            c2429w.d(i15);
            float f11 = c2429w.f21400b[i15];
            Logger logger2 = AbstractC2419l.f21345b;
            i14 += 4;
        }
        abstractC2419l.R(i14);
        while (i11 < c2429w.f21401c) {
            c2429w.d(i11);
            abstractC2419l.F(Float.floatToRawIntBits(c2429w.f21400b[i11]));
            i11++;
        }
    }

    public static void L(int i10, List<?> list, Writer writer, e0<?> e0Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2420m c2420m = (C2420m) writer;
        c2420m.getClass();
        for (int i11 = 0; i11 < list.size(); i11++) {
            c2420m.i(i10, list.get(i11), e0Var);
        }
    }

    public static void M(int i10, List<Integer> list, Writer writer, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2420m c2420m = (C2420m) writer;
        c2420m.getClass();
        boolean z11 = list instanceof C2431y;
        AbstractC2419l abstractC2419l = c2420m.f21351a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC2419l.I(i10, list.get(i11).intValue());
                    i11++;
                }
                return;
            }
            abstractC2419l.P(i10, 2);
            int iY = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iY += AbstractC2419l.y(list.get(i12).intValue());
            }
            abstractC2419l.R(iY);
            while (i11 < list.size()) {
                abstractC2419l.J(list.get(i11).intValue());
                i11++;
            }
            return;
        }
        C2431y c2431y = (C2431y) list;
        if (!z10) {
            while (i11 < c2431y.f21405c) {
                abstractC2419l.I(i10, c2431y.e(i11));
                i11++;
            }
            return;
        }
        abstractC2419l.P(i10, 2);
        int iY2 = 0;
        for (int i13 = 0; i13 < c2431y.f21405c; i13++) {
            iY2 += AbstractC2419l.y(c2431y.e(i13));
        }
        abstractC2419l.R(iY2);
        while (i11 < c2431y.f21405c) {
            abstractC2419l.J(c2431y.e(i11));
            i11++;
        }
    }

    public static void N(int i10, List<Long> list, Writer writer, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2420m c2420m = (C2420m) writer;
        c2420m.getClass();
        boolean z11 = list instanceof H;
        AbstractC2419l abstractC2419l = c2420m.f21351a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC2419l.S(i10, list.get(i11).longValue());
                    i11++;
                }
                return;
            }
            abstractC2419l.P(i10, 2);
            int iY = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iY += AbstractC2419l.y(list.get(i12).longValue());
            }
            abstractC2419l.R(iY);
            while (i11 < list.size()) {
                abstractC2419l.T(list.get(i11).longValue());
                i11++;
            }
            return;
        }
        H h10 = (H) list;
        if (!z10) {
            while (i11 < h10.f21209c) {
                abstractC2419l.S(i10, h10.e(i11));
                i11++;
            }
            return;
        }
        abstractC2419l.P(i10, 2);
        int iY2 = 0;
        for (int i13 = 0; i13 < h10.f21209c; i13++) {
            iY2 += AbstractC2419l.y(h10.e(i13));
        }
        abstractC2419l.R(iY2);
        while (i11 < h10.f21209c) {
            abstractC2419l.T(h10.e(i11));
            i11++;
        }
    }

    public static void O(int i10, List<?> list, Writer writer, e0<?> e0Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2420m c2420m = (C2420m) writer;
        c2420m.getClass();
        for (int i11 = 0; i11 < list.size(); i11++) {
            c2420m.l(i10, list.get(i11), e0Var);
        }
    }

    public static void P(int i10, List<Integer> list, Writer writer, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2420m c2420m = (C2420m) writer;
        c2420m.getClass();
        boolean z11 = list instanceof C2431y;
        AbstractC2419l abstractC2419l = c2420m.f21351a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC2419l.E(i10, list.get(i11).intValue());
                    i11++;
                }
                return;
            }
            abstractC2419l.P(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                list.get(i13).getClass();
                Logger logger = AbstractC2419l.f21345b;
                i12 += 4;
            }
            abstractC2419l.R(i12);
            while (i11 < list.size()) {
                abstractC2419l.F(list.get(i11).intValue());
                i11++;
            }
            return;
        }
        C2431y c2431y = (C2431y) list;
        if (!z10) {
            while (i11 < c2431y.f21405c) {
                abstractC2419l.E(i10, c2431y.e(i11));
                i11++;
            }
            return;
        }
        abstractC2419l.P(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c2431y.f21405c; i15++) {
            c2431y.e(i15);
            Logger logger2 = AbstractC2419l.f21345b;
            i14 += 4;
        }
        abstractC2419l.R(i14);
        while (i11 < c2431y.f21405c) {
            abstractC2419l.F(c2431y.e(i11));
            i11++;
        }
    }

    public static void Q(int i10, List<Long> list, Writer writer, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2420m c2420m = (C2420m) writer;
        c2420m.getClass();
        boolean z11 = list instanceof H;
        AbstractC2419l abstractC2419l = c2420m.f21351a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC2419l.G(i10, list.get(i11).longValue());
                    i11++;
                }
                return;
            }
            abstractC2419l.P(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                list.get(i13).getClass();
                Logger logger = AbstractC2419l.f21345b;
                i12 += 8;
            }
            abstractC2419l.R(i12);
            while (i11 < list.size()) {
                abstractC2419l.H(list.get(i11).longValue());
                i11++;
            }
            return;
        }
        H h10 = (H) list;
        if (!z10) {
            while (i11 < h10.f21209c) {
                abstractC2419l.G(i10, h10.e(i11));
                i11++;
            }
            return;
        }
        abstractC2419l.P(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < h10.f21209c; i15++) {
            h10.e(i15);
            Logger logger2 = AbstractC2419l.f21345b;
            i14 += 8;
        }
        abstractC2419l.R(i14);
        while (i11 < h10.f21209c) {
            abstractC2419l.H(h10.e(i11));
            i11++;
        }
    }

    public static void R(int i10, List<Integer> list, Writer writer, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2420m c2420m = (C2420m) writer;
        c2420m.getClass();
        boolean z11 = list instanceof C2431y;
        AbstractC2419l abstractC2419l = c2420m.f21351a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    int iIntValue = list.get(i11).intValue();
                    abstractC2419l.Q(i10, (iIntValue >> 31) ^ (iIntValue << 1));
                    i11++;
                }
                return;
            }
            abstractC2419l.P(i10, 2);
            int iP = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iP += AbstractC2419l.p(list.get(i12).intValue());
            }
            abstractC2419l.R(iP);
            while (i11 < list.size()) {
                int iIntValue2 = list.get(i11).intValue();
                abstractC2419l.R((iIntValue2 >> 31) ^ (iIntValue2 << 1));
                i11++;
            }
            return;
        }
        C2431y c2431y = (C2431y) list;
        if (!z10) {
            while (i11 < c2431y.f21405c) {
                int iE = c2431y.e(i11);
                abstractC2419l.Q(i10, (iE >> 31) ^ (iE << 1));
                i11++;
            }
            return;
        }
        abstractC2419l.P(i10, 2);
        int iP2 = 0;
        for (int i13 = 0; i13 < c2431y.f21405c; i13++) {
            iP2 += AbstractC2419l.p(c2431y.e(i13));
        }
        abstractC2419l.R(iP2);
        while (i11 < c2431y.f21405c) {
            int iE2 = c2431y.e(i11);
            abstractC2419l.R((iE2 >> 31) ^ (iE2 << 1));
            i11++;
        }
    }

    public static void S(int i10, List<Long> list, Writer writer, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2420m c2420m = (C2420m) writer;
        c2420m.getClass();
        boolean z11 = list instanceof H;
        AbstractC2419l abstractC2419l = c2420m.f21351a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    long jLongValue = list.get(i11).longValue();
                    abstractC2419l.S(i10, (jLongValue >> 63) ^ (jLongValue << 1));
                    i11++;
                }
                return;
            }
            abstractC2419l.P(i10, 2);
            int iR = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iR += AbstractC2419l.r(list.get(i12).longValue());
            }
            abstractC2419l.R(iR);
            while (i11 < list.size()) {
                long jLongValue2 = list.get(i11).longValue();
                abstractC2419l.T((jLongValue2 >> 63) ^ (jLongValue2 << 1));
                i11++;
            }
            return;
        }
        H h10 = (H) list;
        if (!z10) {
            while (i11 < h10.f21209c) {
                long jE = h10.e(i11);
                abstractC2419l.S(i10, (jE >> 63) ^ (jE << 1));
                i11++;
            }
            return;
        }
        abstractC2419l.P(i10, 2);
        int iR2 = 0;
        for (int i13 = 0; i13 < h10.f21209c; i13++) {
            iR2 += AbstractC2419l.r(h10.e(i13));
        }
        abstractC2419l.R(iR2);
        while (i11 < h10.f21209c) {
            long jE2 = h10.e(i11);
            abstractC2419l.T((jE2 >> 63) ^ (jE2 << 1));
            i11++;
        }
    }

    public static void T(int i10, List<String> list, Writer writer) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2420m c2420m = (C2420m) writer;
        c2420m.getClass();
        boolean z10 = list instanceof D;
        AbstractC2419l abstractC2419l = c2420m.f21351a;
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                abstractC2419l.N(i10, list.get(i11));
                i11++;
            }
            return;
        }
        D d10 = (D) list;
        while (i11 < list.size()) {
            Object objJ = d10.j();
            if (objJ instanceof String) {
                abstractC2419l.N(i10, (String) objJ);
            } else {
                abstractC2419l.C(i10, (AbstractC2416i) objJ);
            }
            i11++;
        }
    }

    public static void U(int i10, List<Integer> list, Writer writer, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2420m c2420m = (C2420m) writer;
        c2420m.getClass();
        boolean z11 = list instanceof C2431y;
        AbstractC2419l abstractC2419l = c2420m.f21351a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC2419l.Q(i10, list.get(i11).intValue());
                    i11++;
                }
                return;
            }
            abstractC2419l.P(i10, 2);
            int iW = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iW += AbstractC2419l.w(list.get(i12).intValue());
            }
            abstractC2419l.R(iW);
            while (i11 < list.size()) {
                abstractC2419l.R(list.get(i11).intValue());
                i11++;
            }
            return;
        }
        C2431y c2431y = (C2431y) list;
        if (!z10) {
            while (i11 < c2431y.f21405c) {
                abstractC2419l.Q(i10, c2431y.e(i11));
                i11++;
            }
            return;
        }
        abstractC2419l.P(i10, 2);
        int iW2 = 0;
        for (int i13 = 0; i13 < c2431y.f21405c; i13++) {
            iW2 += AbstractC2419l.w(c2431y.e(i13));
        }
        abstractC2419l.R(iW2);
        while (i11 < c2431y.f21405c) {
            abstractC2419l.R(c2431y.e(i11));
            i11++;
        }
    }

    public static void V(int i10, List<Long> list, Writer writer, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2420m c2420m = (C2420m) writer;
        c2420m.getClass();
        boolean z11 = list instanceof H;
        AbstractC2419l abstractC2419l = c2420m.f21351a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC2419l.S(i10, list.get(i11).longValue());
                    i11++;
                }
                return;
            }
            abstractC2419l.P(i10, 2);
            int iY = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iY += AbstractC2419l.y(list.get(i12).longValue());
            }
            abstractC2419l.R(iY);
            while (i11 < list.size()) {
                abstractC2419l.T(list.get(i11).longValue());
                i11++;
            }
            return;
        }
        H h10 = (H) list;
        if (!z10) {
            while (i11 < h10.f21209c) {
                abstractC2419l.S(i10, h10.e(i11));
                i11++;
            }
            return;
        }
        abstractC2419l.P(i10, 2);
        int iY2 = 0;
        for (int i13 = 0; i13 < h10.f21209c; i13++) {
            iY2 += AbstractC2419l.y(h10.e(i13));
        }
        abstractC2419l.R(iY2);
        while (i11 < h10.f21209c) {
            abstractC2419l.T(h10.e(i11));
            i11++;
        }
    }

    public static int a(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return AbstractC2419l.a(i10) * size;
    }

    public static int b(List<?> list) {
        return list.size();
    }

    public static int c(int i10, List<AbstractC2416i> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iU = AbstractC2419l.u(i10) * size;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iU += AbstractC2419l.c(list.get(i11));
        }
        return iU;
    }

    public static int d(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC2419l.u(i10) * size) + e(list);
    }

    public static int e(List<Integer> list) {
        int iY;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C2431y) {
            C2431y c2431y = (C2431y) list;
            iY = 0;
            while (i10 < size) {
                iY += AbstractC2419l.y(c2431y.e(i10));
                i10++;
            }
        } else {
            iY = 0;
            while (i10 < size) {
                iY += AbstractC2419l.y(list.get(i10).intValue());
                i10++;
            }
        }
        return iY;
    }

    public static int f(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return AbstractC2419l.f(i10) * size;
    }

    public static int g(List<?> list) {
        return list.size() * 4;
    }

    public static int h(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return AbstractC2419l.g(i10) * size;
    }

    public static int i(List<?> list) {
        return list.size() * 8;
    }

    public static int j(int i10, List<Q> list, e0<?> e0Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            i11 += AbstractC2419l.i(i10, list.get(i12), e0Var);
        }
        return i11;
    }

    public static int k(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC2419l.u(i10) * size) + l(list);
    }

    public static int l(List<Integer> list) {
        int iY;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C2431y) {
            C2431y c2431y = (C2431y) list;
            iY = 0;
            while (i10 < size) {
                iY += AbstractC2419l.y(c2431y.e(i10));
                i10++;
            }
        } else {
            iY = 0;
            while (i10 < size) {
                iY += AbstractC2419l.y(list.get(i10).intValue());
                i10++;
            }
        }
        return iY;
    }

    public static int m(int i10, List list) {
        if (list.size() == 0) {
            return 0;
        }
        return (AbstractC2419l.u(i10) * list.size()) + n(list);
    }

    public static int n(List<Long> list) {
        int iY;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof H) {
            H h10 = (H) list;
            iY = 0;
            while (i10 < size) {
                iY += AbstractC2419l.y(h10.e(i10));
                i10++;
            }
        } else {
            iY = 0;
            while (i10 < size) {
                iY += AbstractC2419l.y(list.get(i10).longValue());
                i10++;
            }
        }
        return iY;
    }

    public static int o(int i10, Object obj, e0<?> e0Var) {
        if (obj instanceof C) {
            return AbstractC2419l.l((C) obj) + AbstractC2419l.u(i10);
        }
        int iU = AbstractC2419l.u(i10);
        int iK = ((AbstractC2408a) obj).k(e0Var);
        return AbstractC2419l.w(iK) + iK + iU;
    }

    public static int p(int i10, List<?> list, e0<?> e0Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iU = AbstractC2419l.u(i10) * size;
        for (int i11 = 0; i11 < size; i11++) {
            Object obj = list.get(i11);
            if (obj instanceof C) {
                iU = AbstractC2419l.l((C) obj) + iU;
            } else {
                int iK = ((AbstractC2408a) obj).k(e0Var);
                iU = AbstractC2419l.w(iK) + iK + iU;
            }
        }
        return iU;
    }

    public static int q(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC2419l.u(i10) * size) + r(list);
    }

    public static int r(List<Integer> list) {
        int iP;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C2431y) {
            C2431y c2431y = (C2431y) list;
            iP = 0;
            while (i10 < size) {
                iP += AbstractC2419l.p(c2431y.e(i10));
                i10++;
            }
        } else {
            iP = 0;
            while (i10 < size) {
                iP += AbstractC2419l.p(list.get(i10).intValue());
                i10++;
            }
        }
        return iP;
    }

    public static int s(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC2419l.u(i10) * size) + t(list);
    }

    public static int t(List<Long> list) {
        int iR;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof H) {
            H h10 = (H) list;
            iR = 0;
            while (i10 < size) {
                iR += AbstractC2419l.r(h10.e(i10));
                i10++;
            }
        } else {
            iR = 0;
            while (i10 < size) {
                iR += AbstractC2419l.r(list.get(i10).longValue());
                i10++;
            }
        }
        return iR;
    }

    public static int u(int i10, List<?> list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        int iU = AbstractC2419l.u(i10) * size;
        if (list instanceof D) {
            D d10 = (D) list;
            while (i11 < size) {
                Object objJ = d10.j();
                iU = (objJ instanceof AbstractC2416i ? AbstractC2419l.c((AbstractC2416i) objJ) : AbstractC2419l.t((String) objJ)) + iU;
                i11++;
            }
        } else {
            while (i11 < size) {
                Object obj = list.get(i11);
                iU = (obj instanceof AbstractC2416i ? AbstractC2419l.c((AbstractC2416i) obj) : AbstractC2419l.t((String) obj)) + iU;
                i11++;
            }
        }
        return iU;
    }

    public static int v(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC2419l.u(i10) * size) + w(list);
    }

    public static int w(List<Integer> list) {
        int iW;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C2431y) {
            C2431y c2431y = (C2431y) list;
            iW = 0;
            while (i10 < size) {
                iW += AbstractC2419l.w(c2431y.e(i10));
                i10++;
            }
        } else {
            iW = 0;
            while (i10 < size) {
                iW += AbstractC2419l.w(list.get(i10).intValue());
                i10++;
            }
        }
        return iW;
    }

    public static int x(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC2419l.u(i10) * size) + y(list);
    }

    public static int y(List<Long> list) {
        int iY;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof H) {
            H h10 = (H) list;
            iY = 0;
            while (i10 < size) {
                iY += AbstractC2419l.y(h10.e(i10));
                i10++;
            }
        } else {
            iY = 0;
            while (i10 < size) {
                iY += AbstractC2419l.y(list.get(i10).longValue());
                i10++;
            }
        }
        return iY;
    }

    public static Object z(Object obj, int i10, AbstractList abstractList, C2432z.b bVar, Object obj2, l0 l0Var) {
        if (bVar == null) {
            return obj2;
        }
        int size = abstractList.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            Integer num = (Integer) abstractList.get(i12);
            int iIntValue = num.intValue();
            if (bVar.a(iIntValue) != null) {
                if (i12 != i11) {
                    abstractList.set(i11, num);
                }
                i11++;
            } else {
                obj2 = D(obj, i10, iIntValue, obj2, l0Var);
            }
        }
        if (i11 != size) {
            abstractList.subList(i11, size).clear();
        }
        return obj2;
    }
}
