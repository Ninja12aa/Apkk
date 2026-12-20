package androidx.datastore.preferences.protobuf;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.logging.Logger;

/* JADX INFO: compiled from: SchemaUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class<?> f14711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m0<?, ?> f14712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o0 f14713c;

    static {
        Class<?> cls;
        Class<?> cls2;
        c0 c0Var = c0.f14696c;
        m0<?, ?> m0Var = null;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        f14711a = cls;
        try {
            c0 c0Var2 = c0.f14696c;
            try {
                cls2 = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                m0Var = (m0) cls2.getConstructor(null).newInstance(null);
            }
        } catch (Throwable unused3) {
        }
        f14712b = m0Var;
        f14713c = new o0();
    }

    private g0() {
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
    public static <T, FT extends C1459v.b<FT>> void A(r<FT> rVar, T t10, T t11) {
        C1459v<T> c1459vC = rVar.c(t11);
        if (c1459vC.f14827a.isEmpty()) {
            return;
        }
        C1459v<T> c1459vD = rVar.d(t10);
        c1459vD.getClass();
        i0<T, Object> i0Var = c1459vC.f14827a;
        int size = i0Var.f14726a.size();
        for (int i10 = 0; i10 < size; i10++) {
            c1459vD.m(i0Var.c(i10));
        }
        Iterator<T> it = i0Var.d().iterator();
        while (it.hasNext()) {
            c1459vD.m((Map.Entry) it.next());
        }
    }

    public static boolean B(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static <UT, UB> UB C(Object obj, int i10, int i11, UB ub2, m0<UT, UB> m0Var) {
        if (ub2 == null) {
            ub2 = (UB) m0Var.f(obj);
        }
        m0Var.e(i10, i11, ub2);
        return ub2;
    }

    public static void D(int i10, List<Boolean> list, Writer writer, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1451m c1451m = (C1451m) writer;
        c1451m.getClass();
        boolean z11 = list instanceof C1444f;
        AbstractC1450l abstractC1450l = c1451m.f14785a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC1450l.C(i10, list.get(i11).booleanValue());
                    i11++;
                }
                return;
            }
            abstractC1450l.S(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                list.get(i13).getClass();
                Logger logger = AbstractC1450l.f14774b;
                i12++;
            }
            abstractC1450l.U(i12);
            while (i11 < list.size()) {
                abstractC1450l.B(list.get(i11).booleanValue() ? (byte) 1 : (byte) 0);
                i11++;
            }
            return;
        }
        C1444f c1444f = (C1444f) list;
        if (!z10) {
            while (i11 < c1444f.f14710c) {
                c1444f.d(i11);
                abstractC1450l.C(i10, c1444f.f14709b[i11]);
                i11++;
            }
            return;
        }
        abstractC1450l.S(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c1444f.f14710c; i15++) {
            c1444f.d(i15);
            boolean z12 = c1444f.f14709b[i15];
            Logger logger2 = AbstractC1450l.f14774b;
            i14++;
        }
        abstractC1450l.U(i14);
        while (i11 < c1444f.f14710c) {
            c1444f.d(i11);
            abstractC1450l.B(c1444f.f14709b[i11] ? (byte) 1 : (byte) 0);
            i11++;
        }
    }

    public static void E(int i10, List<AbstractC1447i> list, Writer writer) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1451m c1451m = (C1451m) writer;
        c1451m.getClass();
        for (int i11 = 0; i11 < list.size(); i11++) {
            c1451m.f14785a.E(i10, list.get(i11));
        }
    }

    public static void F(int i10, List<Double> list, Writer writer, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1451m c1451m = (C1451m) writer;
        c1451m.getClass();
        boolean z11 = list instanceof C1452n;
        AbstractC1450l abstractC1450l = c1451m.f14785a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    double dDoubleValue = list.get(i11).doubleValue();
                    abstractC1450l.getClass();
                    abstractC1450l.I(i10, Double.doubleToRawLongBits(dDoubleValue));
                    i11++;
                }
                return;
            }
            abstractC1450l.S(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                list.get(i13).getClass();
                Logger logger = AbstractC1450l.f14774b;
                i12 += 8;
            }
            abstractC1450l.U(i12);
            while (i11 < list.size()) {
                abstractC1450l.J(Double.doubleToRawLongBits(list.get(i11).doubleValue()));
                i11++;
            }
            return;
        }
        C1452n c1452n = (C1452n) list;
        if (!z10) {
            while (i11 < c1452n.f14787c) {
                c1452n.d(i11);
                double d10 = c1452n.f14786b[i11];
                abstractC1450l.getClass();
                abstractC1450l.I(i10, Double.doubleToRawLongBits(d10));
                i11++;
            }
            return;
        }
        abstractC1450l.S(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c1452n.f14787c; i15++) {
            c1452n.d(i15);
            double d11 = c1452n.f14786b[i15];
            Logger logger2 = AbstractC1450l.f14774b;
            i14 += 8;
        }
        abstractC1450l.U(i14);
        while (i11 < c1452n.f14787c) {
            c1452n.d(i11);
            abstractC1450l.J(Double.doubleToRawLongBits(c1452n.f14786b[i11]));
            i11++;
        }
    }

    public static void G(int i10, List<Integer> list, Writer writer, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1451m c1451m = (C1451m) writer;
        c1451m.getClass();
        boolean z11 = list instanceof C1462y;
        AbstractC1450l abstractC1450l = c1451m.f14785a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC1450l.K(i10, list.get(i11).intValue());
                    i11++;
                }
                return;
            }
            abstractC1450l.S(i10, 2);
            int iZ = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iZ += AbstractC1450l.z(list.get(i12).intValue());
            }
            abstractC1450l.U(iZ);
            while (i11 < list.size()) {
                abstractC1450l.L(list.get(i11).intValue());
                i11++;
            }
            return;
        }
        C1462y c1462y = (C1462y) list;
        if (!z10) {
            while (i11 < c1462y.f14836c) {
                abstractC1450l.K(i10, c1462y.e(i11));
                i11++;
            }
            return;
        }
        abstractC1450l.S(i10, 2);
        int iZ2 = 0;
        for (int i13 = 0; i13 < c1462y.f14836c; i13++) {
            iZ2 += AbstractC1450l.z(c1462y.e(i13));
        }
        abstractC1450l.U(iZ2);
        while (i11 < c1462y.f14836c) {
            abstractC1450l.L(c1462y.e(i11));
            i11++;
        }
    }

    public static void H(int i10, List<Integer> list, Writer writer, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1451m c1451m = (C1451m) writer;
        c1451m.getClass();
        boolean z11 = list instanceof C1462y;
        AbstractC1450l abstractC1450l = c1451m.f14785a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC1450l.G(i10, list.get(i11).intValue());
                    i11++;
                }
                return;
            }
            abstractC1450l.S(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                list.get(i13).getClass();
                Logger logger = AbstractC1450l.f14774b;
                i12 += 4;
            }
            abstractC1450l.U(i12);
            while (i11 < list.size()) {
                abstractC1450l.H(list.get(i11).intValue());
                i11++;
            }
            return;
        }
        C1462y c1462y = (C1462y) list;
        if (!z10) {
            while (i11 < c1462y.f14836c) {
                abstractC1450l.G(i10, c1462y.e(i11));
                i11++;
            }
            return;
        }
        abstractC1450l.S(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c1462y.f14836c; i15++) {
            c1462y.e(i15);
            Logger logger2 = AbstractC1450l.f14774b;
            i14 += 4;
        }
        abstractC1450l.U(i14);
        while (i11 < c1462y.f14836c) {
            abstractC1450l.H(c1462y.e(i11));
            i11++;
        }
    }

    public static void I(int i10, List<Long> list, Writer writer, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1451m c1451m = (C1451m) writer;
        c1451m.getClass();
        boolean z11 = list instanceof H;
        AbstractC1450l abstractC1450l = c1451m.f14785a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC1450l.I(i10, list.get(i11).longValue());
                    i11++;
                }
                return;
            }
            abstractC1450l.S(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                list.get(i13).getClass();
                Logger logger = AbstractC1450l.f14774b;
                i12 += 8;
            }
            abstractC1450l.U(i12);
            while (i11 < list.size()) {
                abstractC1450l.J(list.get(i11).longValue());
                i11++;
            }
            return;
        }
        H h10 = (H) list;
        if (!z10) {
            while (i11 < h10.f14649c) {
                abstractC1450l.I(i10, h10.e(i11));
                i11++;
            }
            return;
        }
        abstractC1450l.S(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < h10.f14649c; i15++) {
            h10.e(i15);
            Logger logger2 = AbstractC1450l.f14774b;
            i14 += 8;
        }
        abstractC1450l.U(i14);
        while (i11 < h10.f14649c) {
            abstractC1450l.J(h10.e(i11));
            i11++;
        }
    }

    public static void J(int i10, List<Float> list, Writer writer, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1451m c1451m = (C1451m) writer;
        c1451m.getClass();
        boolean z11 = list instanceof C1460w;
        AbstractC1450l abstractC1450l = c1451m.f14785a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    float fFloatValue = list.get(i11).floatValue();
                    abstractC1450l.getClass();
                    abstractC1450l.G(i10, Float.floatToRawIntBits(fFloatValue));
                    i11++;
                }
                return;
            }
            abstractC1450l.S(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                list.get(i13).getClass();
                Logger logger = AbstractC1450l.f14774b;
                i12 += 4;
            }
            abstractC1450l.U(i12);
            while (i11 < list.size()) {
                abstractC1450l.H(Float.floatToRawIntBits(list.get(i11).floatValue()));
                i11++;
            }
            return;
        }
        C1460w c1460w = (C1460w) list;
        if (!z10) {
            while (i11 < c1460w.f14833c) {
                c1460w.d(i11);
                float f10 = c1460w.f14832b[i11];
                abstractC1450l.getClass();
                abstractC1450l.G(i10, Float.floatToRawIntBits(f10));
                i11++;
            }
            return;
        }
        abstractC1450l.S(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c1460w.f14833c; i15++) {
            c1460w.d(i15);
            float f11 = c1460w.f14832b[i15];
            Logger logger2 = AbstractC1450l.f14774b;
            i14 += 4;
        }
        abstractC1450l.U(i14);
        while (i11 < c1460w.f14833c) {
            c1460w.d(i11);
            abstractC1450l.H(Float.floatToRawIntBits(c1460w.f14832b[i11]));
            i11++;
        }
    }

    public static void K(int i10, List<?> list, Writer writer, f0 f0Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1451m c1451m = (C1451m) writer;
        c1451m.getClass();
        for (int i11 = 0; i11 < list.size(); i11++) {
            c1451m.i(i10, list.get(i11), f0Var);
        }
    }

    public static void L(int i10, List<Integer> list, Writer writer, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1451m c1451m = (C1451m) writer;
        c1451m.getClass();
        boolean z11 = list instanceof C1462y;
        AbstractC1450l abstractC1450l = c1451m.f14785a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC1450l.K(i10, list.get(i11).intValue());
                    i11++;
                }
                return;
            }
            abstractC1450l.S(i10, 2);
            int iZ = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iZ += AbstractC1450l.z(list.get(i12).intValue());
            }
            abstractC1450l.U(iZ);
            while (i11 < list.size()) {
                abstractC1450l.L(list.get(i11).intValue());
                i11++;
            }
            return;
        }
        C1462y c1462y = (C1462y) list;
        if (!z10) {
            while (i11 < c1462y.f14836c) {
                abstractC1450l.K(i10, c1462y.e(i11));
                i11++;
            }
            return;
        }
        abstractC1450l.S(i10, 2);
        int iZ2 = 0;
        for (int i13 = 0; i13 < c1462y.f14836c; i13++) {
            iZ2 += AbstractC1450l.z(c1462y.e(i13));
        }
        abstractC1450l.U(iZ2);
        while (i11 < c1462y.f14836c) {
            abstractC1450l.L(c1462y.e(i11));
            i11++;
        }
    }

    public static void M(int i10, List<Long> list, Writer writer, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1451m c1451m = (C1451m) writer;
        c1451m.getClass();
        boolean z11 = list instanceof H;
        AbstractC1450l abstractC1450l = c1451m.f14785a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC1450l.V(i10, list.get(i11).longValue());
                    i11++;
                }
                return;
            }
            abstractC1450l.S(i10, 2);
            int iZ = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iZ += AbstractC1450l.z(list.get(i12).longValue());
            }
            abstractC1450l.U(iZ);
            while (i11 < list.size()) {
                abstractC1450l.W(list.get(i11).longValue());
                i11++;
            }
            return;
        }
        H h10 = (H) list;
        if (!z10) {
            while (i11 < h10.f14649c) {
                abstractC1450l.V(i10, h10.e(i11));
                i11++;
            }
            return;
        }
        abstractC1450l.S(i10, 2);
        int iZ2 = 0;
        for (int i13 = 0; i13 < h10.f14649c; i13++) {
            iZ2 += AbstractC1450l.z(h10.e(i13));
        }
        abstractC1450l.U(iZ2);
        while (i11 < h10.f14649c) {
            abstractC1450l.W(h10.e(i11));
            i11++;
        }
    }

    public static void N(int i10, List<?> list, Writer writer, f0 f0Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1451m c1451m = (C1451m) writer;
        c1451m.getClass();
        for (int i11 = 0; i11 < list.size(); i11++) {
            c1451m.l(i10, list.get(i11), f0Var);
        }
    }

    public static void O(int i10, List<Integer> list, Writer writer, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1451m c1451m = (C1451m) writer;
        c1451m.getClass();
        boolean z11 = list instanceof C1462y;
        AbstractC1450l abstractC1450l = c1451m.f14785a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC1450l.G(i10, list.get(i11).intValue());
                    i11++;
                }
                return;
            }
            abstractC1450l.S(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                list.get(i13).getClass();
                Logger logger = AbstractC1450l.f14774b;
                i12 += 4;
            }
            abstractC1450l.U(i12);
            while (i11 < list.size()) {
                abstractC1450l.H(list.get(i11).intValue());
                i11++;
            }
            return;
        }
        C1462y c1462y = (C1462y) list;
        if (!z10) {
            while (i11 < c1462y.f14836c) {
                abstractC1450l.G(i10, c1462y.e(i11));
                i11++;
            }
            return;
        }
        abstractC1450l.S(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c1462y.f14836c; i15++) {
            c1462y.e(i15);
            Logger logger2 = AbstractC1450l.f14774b;
            i14 += 4;
        }
        abstractC1450l.U(i14);
        while (i11 < c1462y.f14836c) {
            abstractC1450l.H(c1462y.e(i11));
            i11++;
        }
    }

    public static void P(int i10, List<Long> list, Writer writer, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1451m c1451m = (C1451m) writer;
        c1451m.getClass();
        boolean z11 = list instanceof H;
        AbstractC1450l abstractC1450l = c1451m.f14785a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC1450l.I(i10, list.get(i11).longValue());
                    i11++;
                }
                return;
            }
            abstractC1450l.S(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                list.get(i13).getClass();
                Logger logger = AbstractC1450l.f14774b;
                i12 += 8;
            }
            abstractC1450l.U(i12);
            while (i11 < list.size()) {
                abstractC1450l.J(list.get(i11).longValue());
                i11++;
            }
            return;
        }
        H h10 = (H) list;
        if (!z10) {
            while (i11 < h10.f14649c) {
                abstractC1450l.I(i10, h10.e(i11));
                i11++;
            }
            return;
        }
        abstractC1450l.S(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < h10.f14649c; i15++) {
            h10.e(i15);
            Logger logger2 = AbstractC1450l.f14774b;
            i14 += 8;
        }
        abstractC1450l.U(i14);
        while (i11 < h10.f14649c) {
            abstractC1450l.J(h10.e(i11));
            i11++;
        }
    }

    public static void Q(int i10, List<Integer> list, Writer writer, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1451m c1451m = (C1451m) writer;
        c1451m.getClass();
        boolean z11 = list instanceof C1462y;
        AbstractC1450l abstractC1450l = c1451m.f14785a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    int iIntValue = list.get(i11).intValue();
                    abstractC1450l.T(i10, (iIntValue >> 31) ^ (iIntValue << 1));
                    i11++;
                }
                return;
            }
            abstractC1450l.S(i10, 2);
            int iQ = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iQ += AbstractC1450l.q(list.get(i12).intValue());
            }
            abstractC1450l.U(iQ);
            while (i11 < list.size()) {
                int iIntValue2 = list.get(i11).intValue();
                abstractC1450l.U((iIntValue2 >> 31) ^ (iIntValue2 << 1));
                i11++;
            }
            return;
        }
        C1462y c1462y = (C1462y) list;
        if (!z10) {
            while (i11 < c1462y.f14836c) {
                int iE = c1462y.e(i11);
                abstractC1450l.T(i10, (iE >> 31) ^ (iE << 1));
                i11++;
            }
            return;
        }
        abstractC1450l.S(i10, 2);
        int iQ2 = 0;
        for (int i13 = 0; i13 < c1462y.f14836c; i13++) {
            iQ2 += AbstractC1450l.q(c1462y.e(i13));
        }
        abstractC1450l.U(iQ2);
        while (i11 < c1462y.f14836c) {
            int iE2 = c1462y.e(i11);
            abstractC1450l.U((iE2 >> 31) ^ (iE2 << 1));
            i11++;
        }
    }

    public static void R(int i10, List<Long> list, Writer writer, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1451m c1451m = (C1451m) writer;
        c1451m.getClass();
        boolean z11 = list instanceof H;
        AbstractC1450l abstractC1450l = c1451m.f14785a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    long jLongValue = list.get(i11).longValue();
                    abstractC1450l.V(i10, (jLongValue >> 63) ^ (jLongValue << 1));
                    i11++;
                }
                return;
            }
            abstractC1450l.S(i10, 2);
            int iS = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iS += AbstractC1450l.s(list.get(i12).longValue());
            }
            abstractC1450l.U(iS);
            while (i11 < list.size()) {
                long jLongValue2 = list.get(i11).longValue();
                abstractC1450l.W((jLongValue2 >> 63) ^ (jLongValue2 << 1));
                i11++;
            }
            return;
        }
        H h10 = (H) list;
        if (!z10) {
            while (i11 < h10.f14649c) {
                long jE = h10.e(i11);
                abstractC1450l.V(i10, (jE >> 63) ^ (jE << 1));
                i11++;
            }
            return;
        }
        abstractC1450l.S(i10, 2);
        int iS2 = 0;
        for (int i13 = 0; i13 < h10.f14649c; i13++) {
            iS2 += AbstractC1450l.s(h10.e(i13));
        }
        abstractC1450l.U(iS2);
        while (i11 < h10.f14649c) {
            long jE2 = h10.e(i11);
            abstractC1450l.W((jE2 >> 63) ^ (jE2 << 1));
            i11++;
        }
    }

    public static void S(int i10, List<String> list, Writer writer) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1451m c1451m = (C1451m) writer;
        c1451m.getClass();
        boolean z10 = list instanceof D;
        AbstractC1450l abstractC1450l = c1451m.f14785a;
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                abstractC1450l.Q(i10, list.get(i11));
                i11++;
            }
            return;
        }
        D d10 = (D) list;
        while (i11 < list.size()) {
            Object objJ = d10.j();
            if (objJ instanceof String) {
                abstractC1450l.Q(i10, (String) objJ);
            } else {
                abstractC1450l.E(i10, (AbstractC1447i) objJ);
            }
            i11++;
        }
    }

    public static void T(int i10, List<Integer> list, Writer writer, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1451m c1451m = (C1451m) writer;
        c1451m.getClass();
        boolean z11 = list instanceof C1462y;
        AbstractC1450l abstractC1450l = c1451m.f14785a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC1450l.T(i10, list.get(i11).intValue());
                    i11++;
                }
                return;
            }
            abstractC1450l.S(i10, 2);
            int iX = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iX += AbstractC1450l.x(list.get(i12).intValue());
            }
            abstractC1450l.U(iX);
            while (i11 < list.size()) {
                abstractC1450l.U(list.get(i11).intValue());
                i11++;
            }
            return;
        }
        C1462y c1462y = (C1462y) list;
        if (!z10) {
            while (i11 < c1462y.f14836c) {
                abstractC1450l.T(i10, c1462y.e(i11));
                i11++;
            }
            return;
        }
        abstractC1450l.S(i10, 2);
        int iX2 = 0;
        for (int i13 = 0; i13 < c1462y.f14836c; i13++) {
            iX2 += AbstractC1450l.x(c1462y.e(i13));
        }
        abstractC1450l.U(iX2);
        while (i11 < c1462y.f14836c) {
            abstractC1450l.U(c1462y.e(i11));
            i11++;
        }
    }

    public static void U(int i10, List<Long> list, Writer writer, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C1451m c1451m = (C1451m) writer;
        c1451m.getClass();
        boolean z11 = list instanceof H;
        AbstractC1450l abstractC1450l = c1451m.f14785a;
        int i11 = 0;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    abstractC1450l.V(i10, list.get(i11).longValue());
                    i11++;
                }
                return;
            }
            abstractC1450l.S(i10, 2);
            int iZ = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iZ += AbstractC1450l.z(list.get(i12).longValue());
            }
            abstractC1450l.U(iZ);
            while (i11 < list.size()) {
                abstractC1450l.W(list.get(i11).longValue());
                i11++;
            }
            return;
        }
        H h10 = (H) list;
        if (!z10) {
            while (i11 < h10.f14649c) {
                abstractC1450l.V(i10, h10.e(i11));
                i11++;
            }
            return;
        }
        abstractC1450l.S(i10, 2);
        int iZ2 = 0;
        for (int i13 = 0; i13 < h10.f14649c; i13++) {
            iZ2 += AbstractC1450l.z(h10.e(i13));
        }
        abstractC1450l.U(iZ2);
        while (i11 < h10.f14649c) {
            abstractC1450l.W(h10.e(i11));
            i11++;
        }
    }

    public static int a(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return AbstractC1450l.b(i10) * size;
    }

    public static int b(List<?> list) {
        return list.size();
    }

    public static int c(int i10, List<AbstractC1447i> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iV = AbstractC1450l.v(i10) * size;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iV += AbstractC1450l.d(list.get(i11));
        }
        return iV;
    }

    public static int d(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC1450l.v(i10) * size) + e(list);
    }

    public static int e(List<Integer> list) {
        int iZ;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C1462y) {
            C1462y c1462y = (C1462y) list;
            iZ = 0;
            while (i10 < size) {
                iZ += AbstractC1450l.z(c1462y.e(i10));
                i10++;
            }
        } else {
            iZ = 0;
            while (i10 < size) {
                iZ += AbstractC1450l.z(list.get(i10).intValue());
                i10++;
            }
        }
        return iZ;
    }

    public static int f(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return AbstractC1450l.g(i10) * size;
    }

    public static int g(List<?> list) {
        return list.size() * 4;
    }

    public static int h(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return AbstractC1450l.h(i10) * size;
    }

    public static int i(List<?> list) {
        return list.size() * 8;
    }

    public static int j(int i10, List<Q> list, f0 f0Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iJ = 0;
        for (int i11 = 0; i11 < size; i11++) {
            iJ += AbstractC1450l.j(i10, list.get(i11), f0Var);
        }
        return iJ;
    }

    public static int k(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC1450l.v(i10) * size) + l(list);
    }

    public static int l(List<Integer> list) {
        int iZ;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C1462y) {
            C1462y c1462y = (C1462y) list;
            iZ = 0;
            while (i10 < size) {
                iZ += AbstractC1450l.z(c1462y.e(i10));
                i10++;
            }
        } else {
            iZ = 0;
            while (i10 < size) {
                iZ += AbstractC1450l.z(list.get(i10).intValue());
                i10++;
            }
        }
        return iZ;
    }

    public static int m(int i10, List list) {
        if (list.size() == 0) {
            return 0;
        }
        return (AbstractC1450l.v(i10) * list.size()) + n(list);
    }

    public static int n(List<Long> list) {
        int iZ;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof H) {
            H h10 = (H) list;
            iZ = 0;
            while (i10 < size) {
                iZ += AbstractC1450l.z(h10.e(i10));
                i10++;
            }
        } else {
            iZ = 0;
            while (i10 < size) {
                iZ += AbstractC1450l.z(list.get(i10).longValue());
                i10++;
            }
        }
        return iZ;
    }

    public static int o(int i10, Object obj, f0 f0Var) {
        if (obj instanceof C) {
            return AbstractC1450l.m((C) obj) + AbstractC1450l.v(i10);
        }
        int iV = AbstractC1450l.v(i10);
        int iE = ((AbstractC1439a) ((Q) obj)).e(f0Var);
        return AbstractC1450l.x(iE) + iE + iV;
    }

    public static int p(int i10, List<?> list, f0 f0Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iV = AbstractC1450l.v(i10) * size;
        for (int i11 = 0; i11 < size; i11++) {
            Object obj = list.get(i11);
            if (obj instanceof C) {
                iV = AbstractC1450l.m((C) obj) + iV;
            } else {
                int iE = ((AbstractC1439a) ((Q) obj)).e(f0Var);
                iV = AbstractC1450l.x(iE) + iE + iV;
            }
        }
        return iV;
    }

    public static int q(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC1450l.v(i10) * size) + r(list);
    }

    public static int r(List<Integer> list) {
        int iQ;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C1462y) {
            C1462y c1462y = (C1462y) list;
            iQ = 0;
            while (i10 < size) {
                iQ += AbstractC1450l.q(c1462y.e(i10));
                i10++;
            }
        } else {
            iQ = 0;
            while (i10 < size) {
                iQ += AbstractC1450l.q(list.get(i10).intValue());
                i10++;
            }
        }
        return iQ;
    }

    public static int s(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC1450l.v(i10) * size) + t(list);
    }

    public static int t(List<Long> list) {
        int iS;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof H) {
            H h10 = (H) list;
            iS = 0;
            while (i10 < size) {
                iS += AbstractC1450l.s(h10.e(i10));
                i10++;
            }
        } else {
            iS = 0;
            while (i10 < size) {
                iS += AbstractC1450l.s(list.get(i10).longValue());
                i10++;
            }
        }
        return iS;
    }

    public static int u(int i10, List<?> list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        int iV = AbstractC1450l.v(i10) * size;
        if (list instanceof D) {
            D d10 = (D) list;
            while (i11 < size) {
                Object objJ = d10.j();
                iV = (objJ instanceof AbstractC1447i ? AbstractC1450l.d((AbstractC1447i) objJ) : AbstractC1450l.u((String) objJ)) + iV;
                i11++;
            }
        } else {
            while (i11 < size) {
                Object obj = list.get(i11);
                iV = (obj instanceof AbstractC1447i ? AbstractC1450l.d((AbstractC1447i) obj) : AbstractC1450l.u((String) obj)) + iV;
                i11++;
            }
        }
        return iV;
    }

    public static int v(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC1450l.v(i10) * size) + w(list);
    }

    public static int w(List<Integer> list) {
        int iX;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C1462y) {
            C1462y c1462y = (C1462y) list;
            iX = 0;
            while (i10 < size) {
                iX += AbstractC1450l.x(c1462y.e(i10));
                i10++;
            }
        } else {
            iX = 0;
            while (i10 < size) {
                iX += AbstractC1450l.x(list.get(i10).intValue());
                i10++;
            }
        }
        return iX;
    }

    public static int x(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC1450l.v(i10) * size) + y(list);
    }

    public static int y(List<Long> list) {
        int iZ;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof H) {
            H h10 = (H) list;
            iZ = 0;
            while (i10 < size) {
                iZ += AbstractC1450l.z(h10.e(i10));
                i10++;
            }
        } else {
            iZ = 0;
            while (i10 < size) {
                iZ += AbstractC1450l.z(list.get(i10).longValue());
                i10++;
            }
        }
        return iZ;
    }

    public static <UT, UB> UB z(Object obj, int i10, List<Integer> list, C1463z.c cVar, UB ub2, m0<UT, UB> m0Var) {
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
                    ub2 = (UB) C(obj, i10, iIntValue, ub2, m0Var);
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
                    ub2 = (UB) C(obj, i10, iIntValue2, ub2, m0Var);
                    it.remove();
                }
            }
        }
        return ub2;
    }
}
