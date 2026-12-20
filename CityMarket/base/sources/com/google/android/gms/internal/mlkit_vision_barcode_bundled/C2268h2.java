package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.h2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2268h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2332u2 f19250a;

    static {
        V1 v10 = V1.f19195c;
        f19250a = new C2332u2();
    }

    public static void A(int i10, List list, F2 f10, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Q0 q10 = (Q0) f10;
        q10.getClass();
        boolean z11 = list instanceof C2277j1;
        int i11 = 0;
        P0 p10 = q10.f19162a;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    p10.j(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            p10.p(i10, 2);
            int iB = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iB += P0.b(((Integer) list.get(i12)).intValue());
            }
            p10.r(iB);
            while (i11 < list.size()) {
                p10.k(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        C2277j1 c2277j1 = (C2277j1) list;
        if (!z10) {
            while (i11 < c2277j1.f19254c) {
                p10.j(i10, c2277j1.c(i11));
                i11++;
            }
            return;
        }
        p10.p(i10, 2);
        int iB2 = 0;
        for (int i13 = 0; i13 < c2277j1.f19254c; i13++) {
            iB2 += P0.b(c2277j1.c(i13));
        }
        p10.r(iB2);
        while (i11 < c2277j1.f19254c) {
            p10.k(c2277j1.c(i11));
            i11++;
        }
    }

    public static void B(int i10, List list, F2 f10, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Q0 q10 = (Q0) f10;
        q10.getClass();
        boolean z11 = list instanceof C1;
        int i11 = 0;
        P0 p10 = q10.f19162a;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    p10.s(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            p10.p(i10, 2);
            int iB = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iB += P0.b(((Long) list.get(i12)).longValue());
            }
            p10.r(iB);
            while (i11 < list.size()) {
                p10.t(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        C1 c10 = (C1) list;
        if (!z10) {
            while (i11 < c10.f19133c) {
                p10.s(i10, c10.c(i11));
                i11++;
            }
            return;
        }
        p10.p(i10, 2);
        int iB2 = 0;
        for (int i13 = 0; i13 < c10.f19133c; i13++) {
            iB2 += P0.b(c10.c(i13));
        }
        p10.r(iB2);
        while (i11 < c10.f19133c) {
            p10.t(c10.c(i11));
            i11++;
        }
    }

    public static void C(int i10, List list, F2 f10, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Q0 q10 = (Q0) f10;
        q10.getClass();
        boolean z11 = list instanceof C2277j1;
        int i11 = 0;
        P0 p10 = q10.f19162a;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    p10.f(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            p10.p(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Integer) list.get(i13)).getClass();
                i12 += 4;
            }
            p10.r(i12);
            while (i11 < list.size()) {
                p10.g(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        C2277j1 c2277j1 = (C2277j1) list;
        if (!z10) {
            while (i11 < c2277j1.f19254c) {
                p10.f(i10, c2277j1.c(i11));
                i11++;
            }
            return;
        }
        p10.p(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c2277j1.f19254c; i15++) {
            c2277j1.c(i15);
            i14 += 4;
        }
        p10.r(i14);
        while (i11 < c2277j1.f19254c) {
            p10.g(c2277j1.c(i11));
            i11++;
        }
    }

    public static void D(int i10, List list, F2 f10, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Q0 q10 = (Q0) f10;
        q10.getClass();
        boolean z11 = list instanceof C1;
        int i11 = 0;
        P0 p10 = q10.f19162a;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    p10.h(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            p10.p(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Long) list.get(i13)).getClass();
                i12 += 8;
            }
            p10.r(i12);
            while (i11 < list.size()) {
                p10.i(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        C1 c10 = (C1) list;
        if (!z10) {
            while (i11 < c10.f19133c) {
                p10.h(i10, c10.c(i11));
                i11++;
            }
            return;
        }
        p10.p(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c10.f19133c; i15++) {
            c10.c(i15);
            i14 += 8;
        }
        p10.r(i14);
        while (i11 < c10.f19133c) {
            p10.i(c10.c(i11));
            i11++;
        }
    }

    public static void a(int i10, List list, F2 f10, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Q0 q10 = (Q0) f10;
        q10.getClass();
        boolean z11 = list instanceof C2277j1;
        int i11 = 0;
        P0 p10 = q10.f19162a;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    int iIntValue = ((Integer) list.get(i11)).intValue();
                    p10.q(i10, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i11++;
                }
                return;
            }
            p10.p(i10, 2);
            int iA = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                int iIntValue2 = ((Integer) list.get(i12)).intValue();
                iA += P0.a((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
            }
            p10.r(iA);
            while (i11 < list.size()) {
                int iIntValue3 = ((Integer) list.get(i11)).intValue();
                p10.r((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i11++;
            }
            return;
        }
        C2277j1 c2277j1 = (C2277j1) list;
        if (!z10) {
            while (i11 < c2277j1.f19254c) {
                int iC = c2277j1.c(i11);
                p10.q(i10, (iC >> 31) ^ (iC + iC));
                i11++;
            }
            return;
        }
        p10.p(i10, 2);
        int iA2 = 0;
        for (int i13 = 0; i13 < c2277j1.f19254c; i13++) {
            int iC2 = c2277j1.c(i13);
            iA2 += P0.a((iC2 >> 31) ^ (iC2 + iC2));
        }
        p10.r(iA2);
        while (i11 < c2277j1.f19254c) {
            int iC3 = c2277j1.c(i11);
            p10.r((iC3 >> 31) ^ (iC3 + iC3));
            i11++;
        }
    }

    public static void b(int i10, List list, F2 f10, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Q0 q10 = (Q0) f10;
        q10.getClass();
        boolean z11 = list instanceof C1;
        int i11 = 0;
        P0 p10 = q10.f19162a;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    long jLongValue = ((Long) list.get(i11)).longValue();
                    p10.s(i10, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                    i11++;
                }
                return;
            }
            p10.p(i10, 2);
            int iB = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                long jLongValue2 = ((Long) list.get(i12)).longValue();
                iB += P0.b((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
            }
            p10.r(iB);
            while (i11 < list.size()) {
                long jLongValue3 = ((Long) list.get(i11)).longValue();
                p10.t((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
                i11++;
            }
            return;
        }
        C1 c10 = (C1) list;
        if (!z10) {
            while (i11 < c10.f19133c) {
                long jC = c10.c(i11);
                p10.s(i10, (jC >> 63) ^ (jC + jC));
                i11++;
            }
            return;
        }
        p10.p(i10, 2);
        int iB2 = 0;
        for (int i13 = 0; i13 < c10.f19133c; i13++) {
            long jC2 = c10.c(i13);
            iB2 += P0.b((jC2 >> 63) ^ (jC2 + jC2));
        }
        p10.r(iB2);
        while (i11 < c10.f19133c) {
            long jC3 = c10.c(i11);
            p10.t((jC3 >> 63) ^ (jC3 + jC3));
            i11++;
        }
    }

    public static void c(int i10, List list, F2 f10, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Q0 q10 = (Q0) f10;
        q10.getClass();
        boolean z11 = list instanceof C2277j1;
        int i11 = 0;
        P0 p10 = q10.f19162a;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    p10.q(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            p10.p(i10, 2);
            int iA = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iA += P0.a(((Integer) list.get(i12)).intValue());
            }
            p10.r(iA);
            while (i11 < list.size()) {
                p10.r(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        C2277j1 c2277j1 = (C2277j1) list;
        if (!z10) {
            while (i11 < c2277j1.f19254c) {
                p10.q(i10, c2277j1.c(i11));
                i11++;
            }
            return;
        }
        p10.p(i10, 2);
        int iA2 = 0;
        for (int i13 = 0; i13 < c2277j1.f19254c; i13++) {
            iA2 += P0.a(c2277j1.c(i13));
        }
        p10.r(iA2);
        while (i11 < c2277j1.f19254c) {
            p10.r(c2277j1.c(i11));
            i11++;
        }
    }

    public static void d(int i10, List list, F2 f10, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Q0 q10 = (Q0) f10;
        q10.getClass();
        boolean z11 = list instanceof C1;
        int i11 = 0;
        P0 p10 = q10.f19162a;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    p10.s(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            p10.p(i10, 2);
            int iB = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iB += P0.b(((Long) list.get(i12)).longValue());
            }
            p10.r(iB);
            while (i11 < list.size()) {
                p10.t(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        C1 c10 = (C1) list;
        if (!z10) {
            while (i11 < c10.f19133c) {
                p10.s(i10, c10.c(i11));
                i11++;
            }
            return;
        }
        p10.p(i10, 2);
        int iB2 = 0;
        for (int i13 = 0; i13 < c10.f19133c; i13++) {
            iB2 += P0.b(c10.c(i13));
        }
        p10.r(iB2);
        while (i11 < c10.f19133c) {
            p10.t(c10.c(i11));
            i11++;
        }
    }

    public static boolean e(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int f(List list) {
        int iB;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C2277j1) {
            C2277j1 c2277j1 = (C2277j1) list;
            iB = 0;
            while (i10 < size) {
                iB += P0.b(c2277j1.c(i10));
                i10++;
            }
        } else {
            iB = 0;
            while (i10 < size) {
                iB += P0.b(((Integer) list.get(i10)).intValue());
                i10++;
            }
        }
        return iB;
    }

    public static int g(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (P0.a(i10 << 3) + 4) * size;
    }

    public static int h(List list) {
        return list.size() * 4;
    }

    public static int i(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (P0.a(i10 << 3) + 8) * size;
    }

    public static int j(List list) {
        return list.size() * 8;
    }

    public static int k(List list) {
        int iB;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C2277j1) {
            C2277j1 c2277j1 = (C2277j1) list;
            iB = 0;
            while (i10 < size) {
                iB += P0.b(c2277j1.c(i10));
                i10++;
            }
        } else {
            iB = 0;
            while (i10 < size) {
                iB += P0.b(((Integer) list.get(i10)).intValue());
                i10++;
            }
        }
        return iB;
    }

    public static int l(List list) {
        int iB;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C1) {
            C1 c10 = (C1) list;
            iB = 0;
            while (i10 < size) {
                iB += P0.b(c10.c(i10));
                i10++;
            }
        } else {
            iB = 0;
            while (i10 < size) {
                iB += P0.b(((Long) list.get(i10)).longValue());
                i10++;
            }
        }
        return iB;
    }

    public static int m(int i10, Object obj, InterfaceC2263g2 interfaceC2263g2) {
        int i11 = i10 << 3;
        if (!(obj instanceof C2346x1)) {
            return P0.v((N1) obj, interfaceC2263g2) + P0.a(i11);
        }
        int iA = P0.a(i11);
        int iA2 = ((C2346x1) obj).a();
        return androidx.camera.camera2.pipe.internal.j.t(iA2, iA2, iA);
    }

    public static int n(List list) {
        int iA;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C2277j1) {
            C2277j1 c2277j1 = (C2277j1) list;
            iA = 0;
            while (i10 < size) {
                int iC = c2277j1.c(i10);
                iA += P0.a((iC >> 31) ^ (iC + iC));
                i10++;
            }
        } else {
            iA = 0;
            while (i10 < size) {
                int iIntValue = ((Integer) list.get(i10)).intValue();
                iA += P0.a((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i10++;
            }
        }
        return iA;
    }

    public static int o(List list) {
        int iB;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C1) {
            C1 c10 = (C1) list;
            iB = 0;
            while (i10 < size) {
                long jC = c10.c(i10);
                iB += P0.b((jC >> 63) ^ (jC + jC));
                i10++;
            }
        } else {
            iB = 0;
            while (i10 < size) {
                long jLongValue = ((Long) list.get(i10)).longValue();
                iB += P0.b((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i10++;
            }
        }
        return iB;
    }

    public static int p(List list) {
        int iA;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C2277j1) {
            C2277j1 c2277j1 = (C2277j1) list;
            iA = 0;
            while (i10 < size) {
                iA += P0.a(c2277j1.c(i10));
                i10++;
            }
        } else {
            iA = 0;
            while (i10 < size) {
                iA += P0.a(((Integer) list.get(i10)).intValue());
                i10++;
            }
        }
        return iA;
    }

    public static int q(List list) {
        int iB;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C1) {
            C1 c10 = (C1) list;
            iB = 0;
            while (i10 < size) {
                iB += P0.b(c10.c(i10));
                i10++;
            }
        } else {
            iB = 0;
            while (i10 < size) {
                iB += P0.b(((Long) list.get(i10)).longValue());
                i10++;
            }
        }
        return iB;
    }

    public static Object r(Object obj, int i10, int i11, Object obj2) {
        AbstractC2272i1 abstractC2272i1;
        C2327t2 c2327t2;
        Object obj3 = obj2;
        if (obj2 == null && (c2327t2 = (abstractC2272i1 = (AbstractC2272i1) obj).zzc) == C2327t2.f19323f) {
            obj3 = c2327t2;
            C2327t2 c2327t2C = C2327t2.c();
            abstractC2272i1.zzc = c2327t2C;
            obj3 = c2327t2C;
        }
        obj3 = c2327t2;
        ((C2327t2) obj3).d(i10 << 3, Long.valueOf(i11));
        return obj3;
    }

    public static void s(Object obj, Object obj2) {
        Z0 z10 = ((AbstractC2257f1) obj2).zzb;
        if (z10.f19216a.isEmpty()) {
            return;
        }
        Z0 z0T = ((AbstractC2257f1) obj).t();
        z0T.getClass();
        C2273i2 c2273i2 = z10.f19216a;
        int i10 = c2273i2.f19286b;
        for (int i11 = 0; i11 < i10; i11++) {
            z0T.g(c2273i2.e(i11));
        }
        Iterator it = c2273i2.c().iterator();
        while (it.hasNext()) {
            z0T.g((Map.Entry) it.next());
        }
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
    public static void t(Object obj, Object obj2) {
        AbstractC2272i1 abstractC2272i1 = (AbstractC2272i1) obj;
        C2327t2 c2327t2B = abstractC2272i1.zzc;
        C2327t2 c2327t2 = ((AbstractC2272i1) obj2).zzc;
        C2327t2 c2327t3 = C2327t2.f19323f;
        if (!c2327t3.equals(c2327t2)) {
            if (c2327t3.equals(c2327t2B)) {
                c2327t2B = C2327t2.b(c2327t2B, c2327t2);
            } else {
                c2327t2B.getClass();
                if (!c2327t2.equals(c2327t3)) {
                    if (!c2327t2B.f19328e) {
                        throw new UnsupportedOperationException();
                    }
                    int i10 = c2327t2B.f19324a + c2327t2.f19324a;
                    c2327t2B.f(i10);
                    System.arraycopy(c2327t2.f19325b, 0, c2327t2B.f19325b, c2327t2B.f19324a, c2327t2.f19324a);
                    System.arraycopy(c2327t2.f19326c, 0, c2327t2B.f19326c, c2327t2B.f19324a, c2327t2.f19324a);
                    c2327t2B.f19324a = i10;
                }
            }
        }
        abstractC2272i1.zzc = c2327t2B;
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
    public static void u(int i10, List list, F2 f10, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Q0 q10 = (Q0) f10;
        q10.getClass();
        boolean z11 = list instanceof C2350y0;
        int i11 = 0;
        P0 p10 = q10.f19162a;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    p10.d(i10, ((Boolean) list.get(i11)).booleanValue());
                    i11++;
                }
                return;
            }
            p10.p(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Boolean) list.get(i13)).getClass();
                i12++;
            }
            p10.r(i12);
            while (i11 < list.size()) {
                p10.c(((Boolean) list.get(i11)).booleanValue() ? (byte) 1 : (byte) 0);
                i11++;
            }
            return;
        }
        C2350y0 c2350y0 = (C2350y0) list;
        if (!z10) {
            while (i11 < c2350y0.f19358c) {
                c2350y0.d(i11);
                p10.d(i10, c2350y0.f19357b[i11]);
                i11++;
            }
            return;
        }
        p10.p(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c2350y0.f19358c; i15++) {
            c2350y0.d(i15);
            boolean z12 = c2350y0.f19357b[i15];
            i14++;
        }
        p10.r(i14);
        while (i11 < c2350y0.f19358c) {
            c2350y0.d(i11);
            p10.c(c2350y0.f19357b[i11] ? (byte) 1 : (byte) 0);
            i11++;
        }
    }

    public static void v(int i10, List list, F2 f10, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Q0 q10 = (Q0) f10;
        q10.getClass();
        boolean z11 = list instanceof R0;
        int i11 = 0;
        P0 p10 = q10.f19162a;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    p10.h(i10, Double.doubleToRawLongBits(((Double) list.get(i11)).doubleValue()));
                    i11++;
                }
                return;
            }
            p10.p(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Double) list.get(i13)).getClass();
                i12 += 8;
            }
            p10.r(i12);
            while (i11 < list.size()) {
                p10.i(Double.doubleToRawLongBits(((Double) list.get(i11)).doubleValue()));
                i11++;
            }
            return;
        }
        R0 r10 = (R0) list;
        if (!z10) {
            while (i11 < r10.f19179c) {
                r10.d(i11);
                p10.h(i10, Double.doubleToRawLongBits(r10.f19178b[i11]));
                i11++;
            }
            return;
        }
        p10.p(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < r10.f19179c; i15++) {
            r10.d(i15);
            double d10 = r10.f19178b[i15];
            i14 += 8;
        }
        p10.r(i14);
        while (i11 < r10.f19179c) {
            r10.d(i11);
            p10.i(Double.doubleToRawLongBits(r10.f19178b[i11]));
            i11++;
        }
    }

    public static void w(int i10, List list, F2 f10, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Q0 q10 = (Q0) f10;
        q10.getClass();
        boolean z11 = list instanceof C2277j1;
        int i11 = 0;
        P0 p10 = q10.f19162a;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    p10.j(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            p10.p(i10, 2);
            int iB = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iB += P0.b(((Integer) list.get(i12)).intValue());
            }
            p10.r(iB);
            while (i11 < list.size()) {
                p10.k(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        C2277j1 c2277j1 = (C2277j1) list;
        if (!z10) {
            while (i11 < c2277j1.f19254c) {
                p10.j(i10, c2277j1.c(i11));
                i11++;
            }
            return;
        }
        p10.p(i10, 2);
        int iB2 = 0;
        for (int i13 = 0; i13 < c2277j1.f19254c; i13++) {
            iB2 += P0.b(c2277j1.c(i13));
        }
        p10.r(iB2);
        while (i11 < c2277j1.f19254c) {
            p10.k(c2277j1.c(i11));
            i11++;
        }
    }

    public static void x(int i10, List list, F2 f10, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Q0 q10 = (Q0) f10;
        q10.getClass();
        boolean z11 = list instanceof C2277j1;
        int i11 = 0;
        P0 p10 = q10.f19162a;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    p10.f(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            p10.p(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Integer) list.get(i13)).getClass();
                i12 += 4;
            }
            p10.r(i12);
            while (i11 < list.size()) {
                p10.g(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        C2277j1 c2277j1 = (C2277j1) list;
        if (!z10) {
            while (i11 < c2277j1.f19254c) {
                p10.f(i10, c2277j1.c(i11));
                i11++;
            }
            return;
        }
        p10.p(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c2277j1.f19254c; i15++) {
            c2277j1.c(i15);
            i14 += 4;
        }
        p10.r(i14);
        while (i11 < c2277j1.f19254c) {
            p10.g(c2277j1.c(i11));
            i11++;
        }
    }

    public static void y(int i10, List list, F2 f10, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Q0 q10 = (Q0) f10;
        q10.getClass();
        boolean z11 = list instanceof C1;
        int i11 = 0;
        P0 p10 = q10.f19162a;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    p10.h(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            p10.p(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Long) list.get(i13)).getClass();
                i12 += 8;
            }
            p10.r(i12);
            while (i11 < list.size()) {
                p10.i(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        C1 c10 = (C1) list;
        if (!z10) {
            while (i11 < c10.f19133c) {
                p10.h(i10, c10.c(i11));
                i11++;
            }
            return;
        }
        p10.p(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c10.f19133c; i15++) {
            c10.c(i15);
            i14 += 8;
        }
        p10.r(i14);
        while (i11 < c10.f19133c) {
            p10.i(c10.c(i11));
            i11++;
        }
    }

    public static void z(int i10, List list, F2 f10, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Q0 q10 = (Q0) f10;
        q10.getClass();
        boolean z11 = list instanceof C2232a1;
        int i11 = 0;
        P0 p10 = q10.f19162a;
        if (!z11) {
            if (!z10) {
                while (i11 < list.size()) {
                    p10.f(i10, Float.floatToRawIntBits(((Float) list.get(i11)).floatValue()));
                    i11++;
                }
                return;
            }
            p10.p(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Float) list.get(i13)).getClass();
                i12 += 4;
            }
            p10.r(i12);
            while (i11 < list.size()) {
                p10.g(Float.floatToRawIntBits(((Float) list.get(i11)).floatValue()));
                i11++;
            }
            return;
        }
        C2232a1 c2232a1 = (C2232a1) list;
        if (!z10) {
            while (i11 < c2232a1.f19222c) {
                c2232a1.e(i11);
                p10.f(i10, Float.floatToRawIntBits(c2232a1.f19221b[i11]));
                i11++;
            }
            return;
        }
        p10.p(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c2232a1.f19222c; i15++) {
            c2232a1.e(i15);
            float f11 = c2232a1.f19221b[i15];
            i14 += 4;
        }
        p10.r(i14);
        while (i11 < c2232a1.f19222c) {
            c2232a1.e(i11);
            p10.g(Float.floatToRawIntBits(c2232a1.f19221b[i11]));
            i11++;
        }
    }
}
