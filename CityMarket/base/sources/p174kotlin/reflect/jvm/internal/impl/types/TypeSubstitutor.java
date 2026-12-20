package p174kotlin.reflect.jvm.internal.impl.types;

import com.appsflyer.attribution.RequestError;
import com.huawei.hms.api.ConnectionResult;
import com.medallia.digital.mobilesdk.S0;
import io.flutter.Build;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p093fe.i;
import p125he.e;
import p157je.c;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.checker.n;
import p174kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import p220ne.d;
import p378xd.j;
import p378xd.p;
import p394yd.Y;
import p409zd.g;
import p409zd.o;

/* JADX INFO: loaded from: classes3.dex */
public class TypeSubstitutor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final TypeSubstitutor f32732b = e(z0.f32856a);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final z0 f32733a;

    public enum VarianceConflictType {
        NO_CONFLICT,
        IN_IN_OUT_POSITION,
        OUT_IN_IN_POSITION
    }

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32734a;

        static {
            int[] iArr = new int[VarianceConflictType.values().length];
            f32734a = iArr;
            try {
                iArr[VarianceConflictType.OUT_IN_IN_POSITION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f32734a[VarianceConflictType.IN_IN_OUT_POSITION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f32734a[VarianceConflictType.NO_CONFLICT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static final class b extends Exception {
        public b(String str) {
            super(str);
        }
    }

    public TypeSubstitutor(@NotNull z0 z0Var) {
        if (z0Var != null) {
            this.f32733a = z0Var;
        } else {
            a(7);
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0021 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:56:0x00b8  */
    public static /* synthetic */ void a(int i10) {
        String str;
        int i11;
        if (i10 != 1 && i10 != 2 && i10 != 8 && i10 != 34 && i10 != 37) {
            switch (i10) {
                default:
                    switch (i10) {
                        default:
                            switch (i10) {
                                default:
                                    switch (i10) {
                                        case RequestError.NETWORK_FAILURE /* 40 */:
                                        case RequestError.NO_DEV_KEY /* 41 */:
                                        case 42:
                                            break;
                                        default:
                                            str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                                            break;
                                    }
                                case 29:
                                case 30:
                                case 31:
                                case 32:
                                    str = "@NotNull method %s.%s must not return null";
                                    break;
                            }
                        case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                        case 20:
                        case 21:
                        case Build.API_LEVELS.API_22 /* 22 */:
                        case Build.API_LEVELS.API_23 /* 23 */:
                        case 24:
                        case 25:
                            str = "@NotNull method %s.%s must not return null";
                            break;
                    }
                case 11:
                case 12:
                case 13:
                    str = "@NotNull method %s.%s must not return null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i10 != 1 && i10 != 2 && i10 != 8 && i10 != 34 && i10 != 37) {
            switch (i10) {
                case 11:
                case 12:
                case 13:
                    i11 = 2;
                    break;
                default:
                    switch (i10) {
                        case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                        case 20:
                        case 21:
                        case Build.API_LEVELS.API_22 /* 22 */:
                        case Build.API_LEVELS.API_23 /* 23 */:
                        case 24:
                        case 25:
                            i11 = 2;
                            break;
                        default:
                            switch (i10) {
                                case 29:
                                case 30:
                                case 31:
                                case 32:
                                    i11 = 2;
                                    break;
                                default:
                                    switch (i10) {
                                        case RequestError.NETWORK_FAILURE /* 40 */:
                                        case RequestError.NO_DEV_KEY /* 41 */:
                                        case 42:
                                            i11 = 2;
                                            break;
                                        default:
                                            i11 = 3;
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            i11 = 2;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
            case 2:
            case 8:
            case 11:
            case 12:
            case 13:
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
            case 20:
            case 21:
            case Build.API_LEVELS.API_22 /* 22 */:
            case Build.API_LEVELS.API_23 /* 23 */:
            case 24:
            case 25:
            case 29:
            case 30:
            case 31:
            case 32:
            case Build.API_LEVELS.API_34 /* 34 */:
            case 37:
            case RequestError.NETWORK_FAILURE /* 40 */:
            case RequestError.NO_DEV_KEY /* 41 */:
            case 42:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor";
                break;
            case 3:
                objArr[0] = "first";
                break;
            case 4:
                objArr[0] = "second";
                break;
            case 5:
                objArr[0] = "substitutionContext";
                break;
            case 6:
                objArr[0] = "context";
                break;
            case 7:
            default:
                objArr[0] = "substitution";
                break;
            case 9:
            case 14:
                objArr[0] = S0.f24292a;
                break;
            case 10:
            case 15:
                objArr[0] = "howThisTypeIsUsed";
                break;
            case 16:
            case 17:
            case Build.API_LEVELS.API_36 /* 36 */:
                objArr[0] = "typeProjection";
                break;
            case 18:
            case 28:
                objArr[0] = "originalProjection";
                break;
            case 26:
                objArr[0] = "originalType";
                break;
            case 27:
                objArr[0] = "substituted";
                break;
            case Build.API_LEVELS.API_33 /* 33 */:
                objArr[0] = "annotations";
                break;
            case 35:
            case 38:
                objArr[0] = "typeParameterVariance";
                break;
            case 39:
                objArr[0] = "projectionKind";
                break;
        }
        if (i10 == 1) {
            objArr[1] = "replaceWithNonApproximatingSubstitution";
        } else if (i10 == 2) {
            objArr[1] = "replaceWithContravariantApproximatingSubstitution";
        } else if (i10 == 8) {
            objArr[1] = "getSubstitution";
        } else if (i10 == 34) {
            objArr[1] = "filterOutUnsafeVariance";
        } else if (i10 != 37) {
            switch (i10) {
                case 11:
                case 12:
                case 13:
                    objArr[1] = "safeSubstitute";
                    break;
                default:
                    switch (i10) {
                        case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                        case 20:
                        case 21:
                        case Build.API_LEVELS.API_22 /* 22 */:
                        case Build.API_LEVELS.API_23 /* 23 */:
                        case 24:
                        case 25:
                            objArr[1] = "unsafeSubstitute";
                            break;
                        default:
                            switch (i10) {
                                case 29:
                                case 30:
                                case 31:
                                case 32:
                                    objArr[1] = "projectedTypeForConflictedTypeWithUnsafeVariance";
                                    break;
                                default:
                                    switch (i10) {
                                        case RequestError.NETWORK_FAILURE /* 40 */:
                                        case RequestError.NO_DEV_KEY /* 41 */:
                                        case 42:
                                            objArr[1] = "combine";
                                            break;
                                        default:
                                            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor";
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            objArr[1] = "combine";
        }
        switch (i10) {
            case 1:
            case 2:
            case 8:
            case 11:
            case 12:
            case 13:
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
            case 20:
            case 21:
            case Build.API_LEVELS.API_22 /* 22 */:
            case Build.API_LEVELS.API_23 /* 23 */:
            case 24:
            case 25:
            case 29:
            case 30:
            case 31:
            case 32:
            case Build.API_LEVELS.API_34 /* 34 */:
            case 37:
            case RequestError.NETWORK_FAILURE /* 40 */:
            case RequestError.NO_DEV_KEY /* 41 */:
            case 42:
                break;
            case 3:
            case 4:
                objArr[2] = "createChainedSubstitutor";
                break;
            case 5:
            case 6:
            default:
                objArr[2] = "create";
                break;
            case 7:
                objArr[2] = "<init>";
                break;
            case 9:
            case 10:
                objArr[2] = "safeSubstitute";
                break;
            case 14:
            case 15:
            case 16:
                objArr[2] = "substitute";
                break;
            case 17:
                objArr[2] = "substituteWithoutApproximation";
                break;
            case 18:
                objArr[2] = "unsafeSubstitute";
                break;
            case 26:
            case 27:
            case 28:
                objArr[2] = "projectedTypeForConflictedTypeWithUnsafeVariance";
                break;
            case Build.API_LEVELS.API_33 /* 33 */:
                objArr[2] = "filterOutUnsafeVariance";
                break;
            case 35:
            case Build.API_LEVELS.API_36 /* 36 */:
            case 38:
            case 39:
                objArr[2] = "combine";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 1 && i10 != 2 && i10 != 8 && i10 != 34 && i10 != 37) {
            switch (i10) {
                case 11:
                case 12:
                case 13:
                    break;
                default:
                    switch (i10) {
                        case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                        case 20:
                        case 21:
                        case Build.API_LEVELS.API_22 /* 22 */:
                        case Build.API_LEVELS.API_23 /* 23 */:
                        case 24:
                        case 25:
                            break;
                        default:
                            switch (i10) {
                                case 29:
                                case 30:
                                case 31:
                                case 32:
                                    break;
                                default:
                                    switch (i10) {
                                        case RequestError.NETWORK_FAILURE /* 40 */:
                                        case RequestError.NO_DEV_KEY /* 41 */:
                                        case 42:
                                            break;
                                        default:
                                            throw new IllegalArgumentException(str2);
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        }
        throw new IllegalStateException(str2);
    }

    @NotNull
    public static Variance b(@NotNull Variance variance, @NotNull Variance variance2) {
        if (variance == null) {
            a(38);
            throw null;
        }
        if (variance2 == null) {
            a(39);
            throw null;
        }
        Variance variance3 = Variance.INVARIANT;
        if (variance == variance3) {
            if (variance2 != null) {
                return variance2;
            }
            a(40);
            throw null;
        }
        if (variance2 == variance3) {
            if (variance != null) {
                return variance;
            }
            a(41);
            throw null;
        }
        if (variance == variance2) {
            if (variance2 != null) {
                return variance2;
            }
            a(42);
            throw null;
        }
        throw new AssertionError("Variance conflict: type parameter variance '" + variance + "' and projection kind '" + variance2 + "' cannot be combined");
    }

    public static VarianceConflictType c(Variance variance, Variance variance2) {
        Variance variance3 = Variance.IN_VARIANCE;
        if (variance == variance3 && variance2 == Variance.OUT_VARIANCE) {
            return VarianceConflictType.OUT_IN_IN_POSITION;
        }
        return (variance == Variance.OUT_VARIANCE && variance2 == variance3) ? VarianceConflictType.IN_IN_OUT_POSITION : VarianceConflictType.NO_CONFLICT;
    }

    @NotNull
    public static TypeSubstitutor d(@NotNull P p10) {
        if (p10 == null) {
            a(6);
            throw null;
        }
        return e(r0.f32832b.a(p10.M0(), p10.K0()));
    }

    @NotNull
    public static TypeSubstitutor e(@NotNull z0 z0Var) {
        if (z0Var != null) {
            return new TypeSubstitutor(z0Var);
        }
        a(0);
        throw null;
    }

    @NotNull
    public static TypeSubstitutor f(@NotNull z0 first, @NotNull z0 second) {
        DefaultConstructorMarker defaultConstructorMarker = null;
        if (first == null) {
            a(3);
            throw null;
        }
        if (second == null) {
            a(4);
            throw null;
        }
        B.f32685d.getClass();
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(second, "second");
        if (first.f()) {
            first = second;
        } else if (!second.f()) {
            first = new B(first, second, defaultConstructorMarker);
        }
        return e(first);
    }

    public static String i(Object obj) {
        try {
            return obj.toString();
        } catch (Throwable th) {
            if (d.a(th)) {
                throw th;
            }
            return "[Exception while computing toString(): " + th + "]";
        }
    }

    @NotNull
    public final z0 g() {
        z0 z0Var = this.f32733a;
        if (z0Var != null) {
            return z0Var;
        }
        a(8);
        throw null;
    }

    @NotNull
    public final P h(@NotNull Variance variance, @NotNull P p10) {
        if (p10 == null) {
            a(9);
            throw null;
        }
        if (variance == null) {
            a(10);
            throw null;
        }
        if (this.f32733a.f()) {
            return p10;
        }
        try {
            P type = k(new y0(variance, p10), null, 0).getType();
            if (type != null) {
                return type;
            }
            a(12);
            throw null;
        } catch (b e10) {
            return i.c(ErrorTypeKind.UNABLE_TO_SUBSTITUTE_TYPE, e10.getMessage());
        }
    }

    @Nullable
    public final P j(@NotNull Variance variance, @NotNull P p10) {
        if (p10 == null) {
            a(14);
            throw null;
        }
        if (variance == null) {
            a(15);
            throw null;
        }
        w0 y0Var = new y0(variance, g().g(variance, p10));
        z0 z0Var = this.f32733a;
        if (!z0Var.f()) {
            try {
                y0Var = k(y0Var, null, 0);
            } catch (b unused) {
                y0Var = null;
            }
        }
        if (z0Var.a() || z0Var.b()) {
            boolean zB = z0Var.b();
            if (y0Var == null) {
                y0Var = null;
            } else if (!y0Var.c()) {
                P type = y0Var.getType();
                Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                if (D0.c(type, p157je.b.f30808a)) {
                    Variance varianceA = y0Var.a();
                    Intrinsics.checkNotNullExpressionValue(varianceA, "getProjectionKind(...)");
                    if (varianceA == Variance.OUT_VARIANCE) {
                        y0Var = new y0(varianceA, c.a(type).f30807b);
                    } else if (zB) {
                        y0Var = new y0(varianceA, c.a(type).f30806a);
                    } else {
                        TypeSubstitutor typeSubstitutorE = e(new p157je.d());
                        Intrinsics.checkNotNullExpressionValue(typeSubstitutorE, "create(...)");
                        if (!typeSubstitutorE.f32733a.f()) {
                            try {
                                y0Var = typeSubstitutorE.k(y0Var, null, 0);
                            } catch (b unused2) {
                                y0Var = null;
                            }
                        }
                    }
                }
            }
        }
        if (y0Var == null) {
            return null;
        }
        return y0Var.getType();
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    @NotNull
    public final w0 k(@NotNull w0 w0Var, @Nullable Y y10, int i10) throws b {
        TypeSubstitutor typeSubstitutor;
        TypeSubstitutor typeSubstitutor2 = this;
        int i11 = 0;
        P pJ = null;
        if (w0Var == null) {
            a(18);
            throw null;
        }
        z0 z0Var = typeSubstitutor2.f32733a;
        if (i10 > 100) {
            throw new IllegalStateException("Recursion too deep. Most likely infinite loop while substituting " + i(w0Var) + "; substitution: " + i(z0Var));
        }
        if (w0Var.c()) {
            return w0Var;
        }
        P type = w0Var.getType();
        if (type instanceof E0) {
            E0 e10 = (E0) type;
            F0 f0G0 = e10.G0();
            P pH = e10.H();
            w0 w0VarK = typeSubstitutor2.k(new y0(w0Var.a(), f0G0), y10, i10 + 1);
            return w0VarK.c() ? w0VarK : new y0(w0VarK.a(), A.g(w0VarK.getType().P0(), typeSubstitutor2.j(w0Var.a(), pH)));
        }
        if (!D.a(type) && !(type.P0() instanceof Kd.i)) {
            w0 w0VarE = z0Var.e(type);
            if (w0VarE == null) {
                w0VarE = null;
            } else if (type.getAnnotations().M0(p.a.f37518z)) {
                p0 p0VarM0 = w0VarE.getType().M0();
                if (p0VarM0 instanceof n) {
                    w0 w0Var2 = ((n) p0VarM0).f32769a;
                    Variance varianceA = w0Var2.a();
                    VarianceConflictType varianceConflictTypeC = c(w0Var.a(), varianceA);
                    VarianceConflictType varianceConflictType = VarianceConflictType.OUT_IN_IN_POSITION;
                    if (varianceConflictTypeC == varianceConflictType) {
                        w0VarE = new y0(w0Var2.getType());
                    } else if (y10 != null && c(y10.o(), varianceA) == varianceConflictType) {
                        w0VarE = new y0(w0Var2.getType());
                    }
                }
            }
            Variance varianceA2 = w0Var.a();
            if (w0VarE == null && J.a(type)) {
                Intrinsics.checkNotNullParameter(type, "<this>");
                e eVarP0 = type.P0();
                InterfaceC3062u interfaceC3062u = eVarP0 instanceof InterfaceC3062u ? (InterfaceC3062u) eVarP0 : null;
                if (!(interfaceC3062u != null ? interfaceC3062u.A0() : false)) {
                    Intrinsics.checkNotNullParameter(type, "<this>");
                    G g10 = (G) type.P0();
                    Y y11 = g10.f32697b;
                    int i12 = i10 + 1;
                    w0 w0VarK2 = typeSubstitutor2.k(new y0(varianceA2, y11), y10, i12);
                    Y y12 = g10.f32698c;
                    w0 w0VarK3 = typeSubstitutor2.k(new y0(varianceA2, y12), y10, i12);
                    return (w0VarK2.getType() == y11 && w0VarK3.getType() == y12) ? w0Var : new y0(w0VarK2.a(), T.b(B0.a(w0VarK2.getType()), B0.a(w0VarK3.getType())));
                }
            }
            if (!j.F(type) && !A.d(type)) {
                if (w0VarE != null) {
                    VarianceConflictType varianceConflictTypeC2 = c(varianceA2, w0VarE.a());
                    Intrinsics.checkNotNullParameter(type, "<this>");
                    if (!(type.M0() instanceof Ud.b)) {
                        int i13 = a.f32734a[varianceConflictTypeC2.ordinal()];
                        if (i13 == 1) {
                            throw new b("Out-projection in in-position");
                        }
                        if (i13 == 2) {
                            return new y0(Variance.OUT_VARIANCE, type.M0().p().p());
                        }
                    }
                    Intrinsics.checkNotNullParameter(type, "<this>");
                    e eVarP1 = type.P0();
                    InterfaceC3062u interfaceC3062u2 = eVarP1 instanceof InterfaceC3062u ? (InterfaceC3062u) eVarP1 : null;
                    if (interfaceC3062u2 == null || !interfaceC3062u2.A0()) {
                        interfaceC3062u2 = null;
                    }
                    if (w0VarE.c()) {
                        return w0VarE;
                    }
                    P pK = interfaceC3062u2 != null ? interfaceC3062u2.K(w0VarE.getType()) : D0.j(w0VarE.getType(), type.N0());
                    if (!type.getAnnotations().isEmpty()) {
                        g gVarD = z0Var.d(type.getAnnotations());
                        if (gVarD == null) {
                            a(33);
                            throw null;
                        }
                        if (gVarD.M0(p.a.f37518z)) {
                            gVarD = new o(gVarD, new C0());
                        }
                        pK = p141ie.d.k(pK, new p409zd.n(pK.getAnnotations(), gVarD));
                    }
                    if (varianceConflictTypeC2 == VarianceConflictType.NO_CONFLICT) {
                        varianceA2 = b(varianceA2, w0VarE.a());
                    }
                    return new y0(varianceA2, pK);
                }
                P type2 = w0Var.getType();
                Variance varianceA3 = w0Var.a();
                if (type2.M0().q() instanceof Y) {
                    return w0Var;
                }
                Intrinsics.checkNotNullParameter(type2, "<this>");
                Intrinsics.checkNotNullParameter(type2, "<this>");
                F0 f0P0 = type2.P0();
                C3035a c3035a = f0P0 instanceof C3035a ? (C3035a) f0P0 : null;
                Y y13 = c3035a != null ? c3035a.f32746c : null;
                if (y13 != null) {
                    if ((z0Var instanceof K) && z0Var.b()) {
                        K k10 = (K) z0Var;
                        typeSubstitutor = new TypeSubstitutor(new K(k10.f32701b, k10.f32702c, false));
                    } else {
                        typeSubstitutor = typeSubstitutor2;
                    }
                    pJ = typeSubstitutor.j(Variance.INVARIANT, y13);
                }
                List<Y> parameters = type2.M0().getParameters();
                List<w0> newArguments = type2.K0();
                ArrayList arrayList = new ArrayList(parameters.size());
                boolean z10 = false;
                while (i11 < parameters.size()) {
                    Y y14 = parameters.get(i11);
                    w0 w0Var3 = newArguments.get(i11);
                    w0 w0VarK4 = typeSubstitutor2.k(w0Var3, y14, i10 + 1);
                    int i14 = a.f32734a[c(y14.o(), w0VarK4.a()).ordinal()];
                    if (i14 == 1 || i14 == 2) {
                        w0VarK4 = D0.l(y14);
                    } else if (i14 == 3) {
                        Variance varianceO = y14.o();
                        Variance variance = Variance.INVARIANT;
                        if (varianceO != variance && !w0VarK4.c()) {
                            w0VarK4 = new y0(variance, w0VarK4.getType());
                        }
                    }
                    if (w0VarK4 != w0Var3) {
                        z10 = true;
                    }
                    arrayList.add(w0VarK4);
                    i11++;
                    typeSubstitutor2 = this;
                }
                if (z10) {
                    newArguments = arrayList;
                }
                g newAnnotations = z0Var.d(type2.getAnnotations());
                Intrinsics.checkNotNullParameter(type2, "<this>");
                Intrinsics.checkNotNullParameter(newArguments, "newArguments");
                Intrinsics.checkNotNullParameter(newAnnotations, "newAnnotations");
                P pC = B0.c(type2, newArguments, newAnnotations, 4);
                if ((pC instanceof Y) && (pJ instanceof Y)) {
                    pC = C3040c0.c((Y) pC, (Y) pJ);
                }
                return new y0(varianceA3, pC);
            }
        }
        return w0Var;
    }
}
