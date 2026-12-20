package p174kotlin.reflect.jvm.internal.impl.types;

import Zd.l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p093fe.i;
import p141ie.b;
import p141ie.d;
import p174kotlin.collections.p;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import p394yd.InterfaceC3366d;
import p394yd.X;
import p394yd.Y;
import p409zd.c;
import p409zd.g;

/* JADX INFO: compiled from: TypeAliasExpander.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class j0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final a f32810c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final l0 f32811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f32812b;

    /* JADX INFO: compiled from: TypeAliasExpander.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new j0(l0.a.f32820a, false);
    }

    public j0(@NotNull l0 reportStrategy, boolean z10) {
        Intrinsics.checkNotNullParameter(reportStrategy, "reportStrategy");
        this.f32811a = reportStrategy;
        this.f32812b = z10;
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
    public static o0 b(F0 f10, o0 o0Var) {
        C3059q c3059qA;
        if (A.d(f10)) {
            return f10.L0();
        }
        o0 other = f10.L0();
        o0Var.getClass();
        Intrinsics.checkNotNullParameter(other, "other");
        if (o0Var.isEmpty() && other.isEmpty()) {
            return o0Var;
        }
        ArrayList arrayList = new ArrayList();
        Collection<Integer> collectionValues = o0.f32825b.f31172a.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<Integer> it = collectionValues.iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            m0 m0Var = (m0) o0Var.f31111a.get(iIntValue);
            m0 m0Var2 = (m0) other.f31111a.get(iIntValue);
            if (m0Var == null) {
                c3059qA = m0Var2 != null ? m0Var2.a(m0Var) : null;
            } else {
                c3059qA = m0Var.a(m0Var2);
            }
            p220ne.a.a(arrayList, c3059qA);
        }
        return o0.a.a(arrayList);
    }

    public final void a(g gVar, g gVar2) {
        HashSet hashSet = new HashSet();
        Iterator<c> it = gVar.iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().d());
        }
        for (c cVar : gVar2) {
            if (hashSet.contains(cVar.d())) {
                this.f32811a.b(cVar);
            }
        }
    }

    public final Y c(k0 k0Var, o0 o0Var, boolean z10, int i10, boolean z11) {
        Variance variance = Variance.INVARIANT;
        X x10 = k0Var.f32816b;
        w0 w0VarD = d(new y0(variance, x10.g0()), k0Var, null, i10);
        P type = w0VarD.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        Y yA = B0.a(type);
        if (A.d(yA)) {
            return yA;
        }
        w0VarD.a();
        a(yA.getAnnotations(), r.a(o0Var));
        if (!A.d(yA)) {
            yA = B0.d(yA, null, b(yA, o0Var), 1);
        }
        Y yK = D0.k(yA, z10);
        Intrinsics.checkNotNullExpressionValue(yK, "let(...)");
        if (!z11) {
            return yK;
        }
        p0 p0VarK = x10.k();
        Intrinsics.checkNotNullExpressionValue(p0VarK, "getTypeConstructor(...)");
        return C3040c0.c(yK, T.g(p0VarK, k0Var.f32817c, o0Var, z10, l.b.f10414b));
    }

    public final w0 d(w0 w0Var, k0 k0Var, Y y10, int i10) {
        Variance varianceO;
        P c10;
        Variance variance;
        Variance variance2;
        f32810c.getClass();
        X x10 = k0Var.f32816b;
        if (i10 > 100) {
            throw new AssertionError("Too deep recursion while expanding type alias " + x10.getName());
        }
        if (w0Var.c()) {
            Intrinsics.c(y10);
            C3047f0 c3047f0L = D0.l(y10);
            Intrinsics.checkNotNullExpressionValue(c3047f0L, "makeStarProjection(...)");
            return c3047f0L;
        }
        P type = w0Var.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        p0 constructor = type.M0();
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        InterfaceC3366d interfaceC3366dQ = constructor.q();
        w0 w0Var2 = interfaceC3366dQ instanceof Y ? k0Var.f32818d.get(interfaceC3366dQ) : null;
        l0 l0Var = this.f32811a;
        if (w0Var2 != null) {
            if (w0Var2.c()) {
                Intrinsics.c(y10);
                C3047f0 c3047f0L2 = D0.l(y10);
                Intrinsics.checkNotNullExpressionValue(c3047f0L2, "makeStarProjection(...)");
                return c3047f0L2;
            }
            F0 f0P0 = w0Var2.getType().P0();
            Variance varianceA = w0Var2.a();
            Intrinsics.checkNotNullExpressionValue(varianceA, "getProjectionKind(...)");
            Variance varianceA2 = w0Var.a();
            Intrinsics.checkNotNullExpressionValue(varianceA2, "getProjectionKind(...)");
            if (varianceA2 != varianceA && varianceA2 != (variance2 = Variance.INVARIANT)) {
                if (varianceA == variance2) {
                    varianceA = varianceA2;
                } else {
                    l0Var.c(x10, f0P0);
                }
            }
            if (y10 == null || (varianceO = y10.o()) == null) {
                varianceO = Variance.INVARIANT;
            }
            if (varianceO != varianceA && varianceO != (variance = Variance.INVARIANT)) {
                if (varianceA == variance) {
                    varianceA = variance;
                } else {
                    l0Var.c(x10, f0P0);
                }
            }
            a(type.getAnnotations(), f0P0.getAnnotations());
            if (f0P0 instanceof C) {
                C c11 = (C) f0P0;
                o0 newAttributes = b(c11, type.L0());
                Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
                c10 = new C(d.e(c11.f32698c), newAttributes);
            } else {
                Y yK = D0.k(B0.a(f0P0), type.N0());
                Intrinsics.checkNotNullExpressionValue(yK, "makeNullableIfNeeded(...)");
                o0 o0VarL0 = type.L0();
                if (!A.d(yK)) {
                    yK = B0.d(yK, null, b(yK, o0VarL0), 1);
                }
                c10 = yK;
            }
            return new y0(varianceA, c10);
        }
        F0 f0P1 = w0Var.getType().P0();
        if (D.a(f0P1)) {
            return w0Var;
        }
        Y yA = B0.a(f0P1);
        if (A.d(yA)) {
            return w0Var;
        }
        Intrinsics.checkNotNullParameter(yA, "<this>");
        p141ie.c predicate = p141ie.c.f28883a;
        Intrinsics.checkNotNullParameter(yA, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        if (!D0.c(yA, predicate)) {
            return w0Var;
        }
        p0 p0VarM0 = yA.M0();
        InterfaceC3366d interfaceC3366dQ2 = p0VarM0.q();
        p0VarM0.getParameters().size();
        yA.K0().size();
        if (interfaceC3366dQ2 instanceof Y) {
            return w0Var;
        }
        int i11 = 0;
        if (interfaceC3366dQ2 instanceof X) {
            X x11 = (X) interfaceC3366dQ2;
            if (k0Var.a(x11)) {
                l0Var.a(x11);
                return new y0(Variance.INVARIANT, i.c(ErrorTypeKind.RECURSIVE_TYPE_ALIAS, x11.getName().f32399a));
            }
            List<w0> listK0 = yA.K0();
            ArrayList arrayList = new ArrayList(q.m(listK0, 10));
            for (Object obj : listK0) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    p.l();
                    throw null;
                }
                arrayList.add(d((w0) obj, k0Var, p0VarM0.getParameters().get(i11), i10 + 1));
                i11 = i12;
            }
            k0.f32814e.getClass();
            Y yC = c(k0.a.a(k0Var, x11, arrayList), yA.L0(), yA.N0(), i10 + 1, false);
            Y yE = e(yA, k0Var, i10);
            if (!D.a(yC)) {
                yC = C3040c0.c(yC, yE);
            }
            return new y0(w0Var.a(), yC);
        }
        Y yE2 = e(yA, k0Var, i10);
        TypeSubstitutor typeSubstitutorD = TypeSubstitutor.d(yE2);
        Intrinsics.checkNotNullExpressionValue(typeSubstitutorD, "create(...)");
        for (Object obj2 : yE2.K0()) {
            int i13 = i11 + 1;
            if (i11 < 0) {
                p.l();
                throw null;
            }
            w0 w0Var3 = (w0) obj2;
            if (!w0Var3.c()) {
                P type2 = w0Var3.getType();
                Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
                Intrinsics.checkNotNullParameter(type2, "<this>");
                b predicate2 = b.f28882a;
                Intrinsics.checkNotNullParameter(type2, "<this>");
                Intrinsics.checkNotNullParameter(predicate2, "predicate");
                if (!D0.c(type2, predicate2)) {
                    w0 w0Var4 = yA.K0().get(i11);
                    Y y11 = yA.M0().getParameters().get(i11);
                    if (this.f32812b) {
                        P type3 = w0Var4.getType();
                        Intrinsics.checkNotNullExpressionValue(type3, "getType(...)");
                        P type4 = w0Var3.getType();
                        Intrinsics.checkNotNullExpressionValue(type4, "getType(...)");
                        Intrinsics.c(y11);
                        l0Var.d(typeSubstitutorD, type3, type4, y11);
                    }
                }
            }
            i11 = i13;
        }
        return new y0(w0Var.a(), yE2);
    }

    public final Y e(Y y10, k0 k0Var, int i10) {
        p0 p0VarM0 = y10.M0();
        List<w0> listK0 = y10.K0();
        ArrayList arrayList = new ArrayList(q.m(listK0, 10));
        int i11 = 0;
        for (Object obj : listK0) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                p.l();
                throw null;
            }
            w0 w0Var = (w0) obj;
            w0 w0VarD = d(w0Var, k0Var, p0VarM0.getParameters().get(i11), i10 + 1);
            if (!w0VarD.c()) {
                w0VarD = new y0(w0VarD.a(), D0.j(w0VarD.getType(), w0Var.getType().N0()));
            }
            arrayList.add(w0VarD);
            i11 = i12;
        }
        return B0.d(y10, arrayList, null, 2);
    }
}
