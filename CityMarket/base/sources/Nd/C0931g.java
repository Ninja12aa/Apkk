package Nd;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.C2978n;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.MutabilityQualifier;
import p174kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier;
import p174kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.TypeComponentPosition;
import p174kotlin.reflect.jvm.internal.impl.types.C3063v;
import p174kotlin.reflect.jvm.internal.impl.types.D0;
import p174kotlin.reflect.jvm.internal.impl.types.F0;
import p174kotlin.reflect.jvm.internal.impl.types.Variance;
import p174kotlin.reflect.jvm.internal.impl.types.p0;
import p174kotlin.reflect.jvm.internal.impl.types.w0;
import p174kotlin.reflect.jvm.internal.impl.types.x0;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3366d;

/* JADX INFO: renamed from: Nd.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: typeEnhancement.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C0931g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Id.e f5194a;

    /* JADX INFO: renamed from: Nd.g$a */
    /* JADX INFO: compiled from: typeEnhancement.kt */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final p174kotlin.reflect.jvm.internal.impl.types.P f5195a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f5196b;

        public a(@Nullable p174kotlin.reflect.jvm.internal.impl.types.P p10, int i10) {
            this.f5195a = p10;
            this.f5196b = i10;
        }
    }

    /* JADX INFO: renamed from: Nd.g$b */
    /* JADX INFO: compiled from: typeEnhancement.kt */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final p174kotlin.reflect.jvm.internal.impl.types.Y f5197a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f5198b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f5199c;

        public b(@Nullable p174kotlin.reflect.jvm.internal.impl.types.Y y10, int i10, boolean z10) {
            this.f5197a = y10;
            this.f5198b = i10;
            this.f5199c = z10;
        }
    }

    public C0931g(@NotNull Id.e javaResolverSettings) {
        Intrinsics.checkNotNullParameter(javaResolverSettings, "javaResolverSettings");
        this.f5194a = javaResolverSettings;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0059  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f8  */
    public final b a(p174kotlin.reflect.jvm.internal.impl.types.Y y10, C0926b c0926b, int i10, TypeComponentPosition typeComponentPosition, boolean z10, boolean z11) {
        InterfaceC3366d interfaceC3366dQ;
        InterfaceC3364b interfaceC3364bA;
        Boolean bool;
        p0 p0VarM0;
        Iterator it;
        a aVar;
        x0 x0VarL;
        C0926b c0926b2 = c0926b;
        Intrinsics.checkNotNullParameter(typeComponentPosition, "<this>");
        TypeComponentPosition typeComponentPosition2 = TypeComponentPosition.INFLEXIBLE;
        boolean z12 = typeComponentPosition != typeComponentPosition2;
        boolean z13 = (z11 && z10) ? false : true;
        p174kotlin.reflect.jvm.internal.impl.types.P p10 = null;
        if ((z12 || !y10.K0().isEmpty()) && (interfaceC3366dQ = y10.M0().q()) != null) {
            C0932h c0932h = (C0932h) c0926b2.invoke(Integer.valueOf(i10));
            C0930f c0930f = o0.f5233a;
            p174kotlin.reflect.jvm.internal.impl.builtins.jvm.d dVar = p174kotlin.reflect.jvm.internal.impl.builtins.jvm.d.f31536a;
            Intrinsics.checkNotNullParameter(typeComponentPosition, "<this>");
            if (typeComponentPosition == typeComponentPosition2 || !(interfaceC3366dQ instanceof InterfaceC3364b)) {
                interfaceC3364bA = null;
            } else if (c0932h.f5204b == MutabilityQualifier.READ_ONLY && typeComponentPosition == TypeComponentPosition.FLEXIBLE_LOWER) {
                InterfaceC3364b mutable = (InterfaceC3364b) interfaceC3366dQ;
                dVar.getClass();
                if (p174kotlin.reflect.jvm.internal.impl.builtins.jvm.d.b(mutable)) {
                    Intrinsics.checkNotNullParameter(mutable, "mutable");
                    p174kotlin.reflect.jvm.internal.impl.name.d dVarG = Td.i.g(mutable);
                    p174kotlin.reflect.jvm.internal.impl.builtins.jvm.c.f31518a.getClass();
                    p174kotlin.reflect.jvm.internal.impl.name.c cVar = p174kotlin.reflect.jvm.internal.impl.builtins.jvm.c.f31528k.get(dVarG);
                    if (cVar == null) {
                        throw new IllegalArgumentException("Given class " + mutable + " is not a mutable collection");
                    }
                    interfaceC3364bA = Wd.e.e(mutable).j(cVar);
                    Intrinsics.checkNotNullExpressionValue(interfaceC3364bA, "getBuiltInClassByFqName(...)");
                } else if (c0932h.f5204b == MutabilityQualifier.MUTABLE) {
                    interfaceC3364bA = null;
                } else {
                    interfaceC3364bA = null;
                }
            } else if (c0932h.f5204b == MutabilityQualifier.MUTABLE || typeComponentPosition != TypeComponentPosition.FLEXIBLE_UPPER) {
                interfaceC3364bA = null;
            } else {
                InterfaceC3364b readOnly = (InterfaceC3364b) interfaceC3366dQ;
                dVar.getClass();
                Intrinsics.checkNotNullParameter(readOnly, "readOnly");
                p174kotlin.reflect.jvm.internal.impl.builtins.jvm.c cVar2 = p174kotlin.reflect.jvm.internal.impl.builtins.jvm.c.f31518a;
                p174kotlin.reflect.jvm.internal.impl.name.d dVarG2 = Td.i.g(readOnly);
                cVar2.getClass();
                if (p174kotlin.reflect.jvm.internal.impl.builtins.jvm.c.f31529l.containsKey(dVarG2)) {
                    interfaceC3364bA = p174kotlin.reflect.jvm.internal.impl.builtins.jvm.d.a(readOnly);
                } else {
                    interfaceC3364bA = null;
                }
            }
            Intrinsics.checkNotNullParameter(typeComponentPosition, "<this>");
            if (typeComponentPosition == typeComponentPosition2) {
                bool = null;
            } else {
                NullabilityQualifier nullabilityQualifier = c0932h.f5203a;
                int i11 = nullabilityQualifier == null ? -1 : o0.a.f5235a[nullabilityQualifier.ordinal()];
                if (i11 == 1) {
                    bool = Boolean.TRUE;
                } else if (i11 != 2) {
                    bool = null;
                } else {
                    bool = Boolean.FALSE;
                }
            }
            if (interfaceC3364bA == null || (p0VarM0 = interfaceC3364bA.k()) == null) {
                p0VarM0 = y10.M0();
            }
            int i12 = i10 + 1;
            List<w0> listK0 = y10.K0();
            List<p394yd.Y> parameters = p0VarM0.getParameters();
            Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
            List<p394yd.Y> list = parameters;
            Iterator it2 = listK0.iterator();
            Iterator<T> it3 = list.iterator();
            ArrayList arrayList = new ArrayList(Math.min(p174kotlin.collections.q.m(listK0, 10), p174kotlin.collections.q.m(list, 10)));
            while (it2.hasNext() && it3.hasNext()) {
                Object next = it2.next();
                p394yd.Y y11 = (p394yd.Y) it3.next();
                w0 w0Var = (w0) next;
                if (z13) {
                    it = it2;
                    if (!w0Var.c()) {
                        aVar = b(w0Var.getType().P0(), c0926b2, i12, z11);
                    } else if (((C0932h) c0926b2.invoke(Integer.valueOf(i12))).f5203a == NullabilityQualifier.FORCE_FLEXIBILITY) {
                        F0 f0P0 = w0Var.getType().P0();
                        aVar = new a(p174kotlin.reflect.jvm.internal.impl.types.T.b(p174kotlin.reflect.jvm.internal.impl.types.J.b(f0P0).Q0(false), p174kotlin.reflect.jvm.internal.impl.types.J.d(f0P0).Q0(true)), 1);
                    } else {
                        aVar = new a(null, 1);
                    }
                } else {
                    it = it2;
                    aVar = new a(p10, 0);
                }
                i12 += aVar.f5196b;
                p174kotlin.reflect.jvm.internal.impl.types.P p11 = aVar.f5195a;
                if (p11 != null) {
                    Variance varianceA = w0Var.a();
                    Intrinsics.checkNotNullExpressionValue(varianceA, "getProjectionKind(...)");
                    x0VarL = p141ie.d.c(p11, varianceA, y11);
                } else if (interfaceC3364bA == null || w0Var.c()) {
                    x0VarL = interfaceC3364bA != null ? D0.l(y11) : null;
                } else {
                    p174kotlin.reflect.jvm.internal.impl.types.P type = w0Var.getType();
                    Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                    Variance varianceA2 = w0Var.a();
                    Intrinsics.checkNotNullExpressionValue(varianceA2, "getProjectionKind(...)");
                    x0VarL = p141ie.d.c(type, varianceA2, y11);
                }
                arrayList.add(x0VarL);
                c0926b2 = c0926b;
                it2 = it;
                p10 = null;
            }
            int i13 = i12 - i10;
            if (interfaceC3364bA == null && bool == null) {
                if (!arrayList.isEmpty()) {
                    Iterator it4 = arrayList.iterator();
                    do {
                        if (it4.hasNext()) {
                        }
                    } while (((w0) it4.next()) == null);
                }
                return new b(null, i13, false);
            }
            p409zd.g annotations = y10.getAnnotations();
            C0930f c0930f2 = o0.f5234b;
            if (interfaceC3364bA == null) {
                c0930f2 = null;
            }
            C0930f c0930f3 = o0.f5233a;
            if (bool == null) {
                c0930f3 = null;
            }
            p409zd.g[] elements = {annotations, c0930f2, c0930f3};
            Intrinsics.checkNotNullParameter(elements, "elements");
            ArrayList arrayListT = C2978n.t(elements);
            int size = arrayListT.size();
            if (size == 0) {
                throw new IllegalStateException("At least one Annotations object expected");
            }
            p409zd.g nVar = size != 1 ? new p409zd.n((List<? extends p409zd.g>) CollectionsKt.i0(arrayListT)) : (p409zd.g) CollectionsKt.Z(arrayListT);
            Intrinsics.checkNotNullParameter(nVar, "<this>");
            p174kotlin.reflect.jvm.internal.impl.types.o0 o0VarA = C3063v.f32841a.a(nVar);
            List<w0> listK1 = y10.K0();
            Iterator it5 = arrayList.iterator();
            Iterator<T> it6 = listK1.iterator();
            ArrayList arrayList2 = new ArrayList(Math.min(p174kotlin.collections.q.m(arrayList, 10), p174kotlin.collections.q.m(listK1, 10)));
            while (it5.hasNext() && it6.hasNext()) {
                Object next2 = it5.next();
                w0 w0Var2 = (w0) it6.next();
                w0 w0Var3 = (w0) next2;
                if (w0Var3 != null) {
                    w0Var2 = w0Var3;
                }
                arrayList2.add(w0Var2);
            }
            p174kotlin.reflect.jvm.internal.impl.types.Y yE = p174kotlin.reflect.jvm.internal.impl.types.T.e(o0VarA, p0VarM0, arrayList2, bool != null ? bool.booleanValue() : y10.N0(), null);
            if (c0932h.f5205c) {
                this.f5194a.getClass();
                yE = new C0933i(yE);
            }
            return new b(yE, i13, bool != null && c0932h.f5206d);
        }
        return new b(null, 1, false);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0070  */
    public final a b(F0 f10, C0926b c0926b, int i10, boolean z10) {
        F0 f11;
        p174kotlin.reflect.jvm.internal.impl.types.Y y10;
        p174kotlin.reflect.jvm.internal.impl.types.Y y11;
        p174kotlin.reflect.jvm.internal.impl.types.P pG = null;
        if (p174kotlin.reflect.jvm.internal.impl.types.A.d(f10)) {
            return new a(null, 1);
        }
        if (!(f10 instanceof p174kotlin.reflect.jvm.internal.impl.types.G)) {
            if (!(f10 instanceof p174kotlin.reflect.jvm.internal.impl.types.Y)) {
                throw new NoWhenBranchMatchedException();
            }
            b bVarA = a((p174kotlin.reflect.jvm.internal.impl.types.Y) f10, c0926b, i10, TypeComponentPosition.INFLEXIBLE, false, z10);
            boolean z11 = bVarA.f5199c;
            p174kotlin.reflect.jvm.internal.impl.types.P pG2 = bVarA.f5197a;
            if (z11) {
                pG2 = p174kotlin.reflect.jvm.internal.impl.types.A.g(f10, pG2);
            }
            return new a(pG2, bVarA.f5198b);
        }
        boolean z12 = f10 instanceof Kd.i;
        p174kotlin.reflect.jvm.internal.impl.types.G g10 = (p174kotlin.reflect.jvm.internal.impl.types.G) f10;
        b bVarA2 = a(g10.f32697b, c0926b, i10, TypeComponentPosition.FLEXIBLE_LOWER, z12, z10);
        b bVarA3 = a(g10.f32698c, c0926b, i10, TypeComponentPosition.FLEXIBLE_UPPER, z12, z10);
        p174kotlin.reflect.jvm.internal.impl.types.Y y12 = bVarA2.f5197a;
        p174kotlin.reflect.jvm.internal.impl.types.Y y13 = bVarA3.f5197a;
        if (y12 != null || y13 != null) {
            if (bVarA2.f5199c || bVarA3.f5199c) {
                if (y13 == null) {
                    Intrinsics.c(y12);
                    f11 = y12;
                } else {
                    F0 f0B = p174kotlin.reflect.jvm.internal.impl.types.T.b(y12 == null ? y13 : y12, y13);
                    if (f0B == null) {
                        Intrinsics.c(y12);
                        f11 = y12;
                    } else {
                        f11 = f0B;
                    }
                }
                pG = p174kotlin.reflect.jvm.internal.impl.types.A.g(f10, f11);
            } else {
                p174kotlin.reflect.jvm.internal.impl.types.Y y14 = g10.f32698c;
                p174kotlin.reflect.jvm.internal.impl.types.Y y15 = g10.f32697b;
                if (z12) {
                    if (y12 == null) {
                        y10 = y12;
                        y11 = y12;
                        y11 = y15;
                    }
                    if (y13 == null) {
                        y13 = y14;
                    }
                    pG = new Kd.i(y11, y13);
                } else {
                    if (y12 == null) {
                        y10 = y15;
                    }
                    if (y13 == null) {
                        y13 = y14;
                    }
                    pG = p174kotlin.reflect.jvm.internal.impl.types.T.b(y10, y13);
                }
            }
        }
        return new a(pG, bVarA2.f5198b);
    }
}
