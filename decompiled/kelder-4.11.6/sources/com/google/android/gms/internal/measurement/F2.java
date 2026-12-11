package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public final class F2 {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f6824a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f6825b;

    public F2(int i5) {
        this.f6825b = i5;
    }

    public static C1012z2 c(G3 g32, ArrayList arrayList) {
        J2 j22 = J2.ADD;
        AbstractC0801c8.f("FN", 2, arrayList);
        A2 e6 = ((G2) g32.f6848U).e(g32, (A2) arrayList.get(0));
        A2 e7 = ((G2) g32.f6848U).e(g32, (A2) arrayList.get(1));
        if (!(e7 instanceof C0903n0)) {
            throw new IllegalArgumentException(AbstractC1781v.d("FN requires an ArrayValue of parameter names found ", e7.getClass().getCanonicalName()));
        }
        List q2 = ((C0903n0) e7).q();
        List arrayList2 = new ArrayList();
        if (arrayList.size() > 2) {
            arrayList2 = arrayList.subList(2, arrayList.size());
        }
        return new C1012z2(e6.zzc(), (ArrayList) q2, arrayList2, g32);
    }

    public static boolean d(A2 a22, A2 a23) {
        if (a22 instanceof InterfaceC0985w2) {
            a22 = new D2(a22.zzc());
        }
        if (a23 instanceof InterfaceC0985w2) {
            a23 = new D2(a23.zzc());
        }
        if ((a22 instanceof D2) && (a23 instanceof D2)) {
            return ((D2) a22).f6784S.compareTo(((D2) a23).f6784S) < 0;
        }
        double doubleValue = a22.c().doubleValue();
        double doubleValue2 = a23.c().doubleValue();
        return (Double.isNaN(doubleValue) || Double.isNaN(doubleValue2) || (doubleValue == 0.0d && doubleValue2 == 0.0d) || ((doubleValue == 0.0d && doubleValue2 == 0.0d) || Double.compare(doubleValue, doubleValue2) >= 0)) ? false : true;
    }

    public static A2 e(I2 i22, A2 a22, A2 a23) {
        if (a22 instanceof Iterable) {
            return g(i22, ((Iterable) a22).iterator(), a23);
        }
        throw new IllegalArgumentException("Non-iterable type in for...of loop.");
    }

    public static boolean f(A2 a22, A2 a23) {
        if (a22.getClass().equals(a23.getClass())) {
            if ((a22 instanceof E2) || (a22 instanceof C1003y2)) {
                return true;
            }
            return a22 instanceof C0904n1 ? (Double.isNaN(a22.c().doubleValue()) || Double.isNaN(a23.c().doubleValue()) || a22.c().doubleValue() != a23.c().doubleValue()) ? false : true : a22 instanceof D2 ? a22.zzc().equals(a23.zzc()) : a22 instanceof C0 ? a22.a().equals(a23.a()) : a22 == a23;
        }
        if (((a22 instanceof E2) || (a22 instanceof C1003y2)) && ((a23 instanceof E2) || (a23 instanceof C1003y2))) {
            return true;
        }
        boolean z2 = a22 instanceof C0904n1;
        if (z2 && (a23 instanceof D2)) {
            return f(a22, new C0904n1(a23.c()));
        }
        boolean z6 = a22 instanceof D2;
        if (z6 && (a23 instanceof C0904n1)) {
            return f(new C0904n1(a22.c()), a23);
        }
        if (a22 instanceof C0) {
            return f(new C0904n1(a22.c()), a23);
        }
        if (a23 instanceof C0) {
            return f(a22, new C0904n1(a23.c()));
        }
        if ((z6 || z2) && (a23 instanceof InterfaceC0985w2)) {
            return f(a22, new D2(a23.zzc()));
        }
        if ((a22 instanceof InterfaceC0985w2) && ((a23 instanceof D2) || (a23 instanceof C0904n1))) {
            return f(new D2(a22.zzc()), a23);
        }
        return false;
    }

    public static A2 g(I2 i22, Iterator it, A2 a22) {
        G3 d4;
        if (it != null) {
            while (it.hasNext()) {
                A2 a23 = (A2) it.next();
                switch (i22.f6887a) {
                    case 0:
                        d4 = i22.f6888b.d();
                        String str = i22.f6889c;
                        d4.g(str, a23);
                        ((HashMap) d4.f6850W).put(str, Boolean.TRUE);
                        break;
                    case 1:
                        d4 = i22.f6888b.d();
                        d4.g(i22.f6889c, a23);
                        break;
                    default:
                        String str2 = i22.f6889c;
                        d4 = i22.f6888b;
                        d4.g(str2, a23);
                        break;
                }
                A2 c6 = d4.c((C0903n0) a22);
                if (c6 instanceof S0) {
                    S0 s02 = (S0) c6;
                    if ("break".equals(s02.f7112T)) {
                        return A2.f6728I;
                    }
                    if ("return".equals(s02.f7112T)) {
                        return s02;
                    }
                }
            }
        }
        return A2.f6728I;
    }

    public static boolean h(A2 a22, A2 a23) {
        if (a22 instanceof InterfaceC0985w2) {
            a22 = new D2(a22.zzc());
        }
        if (a23 instanceof InterfaceC0985w2) {
            a23 = new D2(a23.zzc());
        }
        return (((a22 instanceof D2) && (a23 instanceof D2)) || !(Double.isNaN(a22.c().doubleValue()) || Double.isNaN(a23.c().doubleValue()))) && !d(a23, a22);
    }

    /* JADX WARN: Code restructure failed: missing block: B:361:0x0924, code lost:
    
        if ("return".equals(r4.f7112T) != false) goto L303;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.gms.internal.measurement.A2 a(java.lang.String r13, com.google.android.gms.internal.measurement.G3 r14, java.util.ArrayList r15) {
        /*
            Method dump skipped, instructions count: 3880
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.F2.a(java.lang.String, com.google.android.gms.internal.measurement.G3, java.util.ArrayList):com.google.android.gms.internal.measurement.A2");
    }

    public final void b(String str) {
        if (!this.f6824a.contains(AbstractC0801c8.i(str))) {
            throw new IllegalArgumentException("Command not supported");
        }
        throw new UnsupportedOperationException("Command not implemented: ".concat(String.valueOf(str)));
    }
}
