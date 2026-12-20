package p174kotlin.reflect.jvm.internal.impl.types;

import com.appsflyer.attribution.RequestError;
import com.huawei.hms.api.ConnectionResult;
import com.mastercard.gateway.android.sdk.AuthenticationHandler;
import com.medallia.digital.mobilesdk.AbstractActivityC2525f2;
import com.medallia.digital.mobilesdk.S0;
import io.flutter.Build;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p093fe.g;
import p093fe.i;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.checker.q;
import p174kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import p220ne.l;
import p394yd.InterfaceC3364b;
import p394yd.Y;

/* JADX INFO: compiled from: TypeUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class D0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f32689a = i.c(ErrorTypeKind.DONT_CARE, new String[0]);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g f32690b = i.c(ErrorTypeKind.UNINFERRED_LAMBDA_PARAMETER_TYPE, new String[0]);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final a f32691c = new a("NO_EXPECTED_TYPE");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f32692d = new a("UNIT_EXPECTED_TYPE");

    /* JADX INFO: compiled from: TypeUtils.java */
    public static class a extends AbstractC3066y {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f32693b;

        public a(String str) {
            this.f32693b = str;
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0030  */
        public static /* synthetic */ void Y0(int i10) {
            String str = (i10 == 1 || i10 == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i10 == 1 || i10 == 4) ? 2 : 3];
            if (i10 == 1) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils$SpecialType";
            } else if (i10 == 2) {
                objArr[0] = "delegate";
            } else if (i10 == 3) {
                objArr[0] = "kotlinTypeRefiner";
            } else if (i10 != 4) {
                objArr[0] = "newAttributes";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils$SpecialType";
            }
            if (i10 == 1) {
                objArr[1] = "toString";
            } else if (i10 != 4) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils$SpecialType";
            } else {
                objArr[1] = "refine";
            }
            if (i10 != 1) {
                if (i10 == 2) {
                    objArr[2] = "replaceDelegate";
                } else if (i10 == 3) {
                    objArr[2] = "refine";
                } else if (i10 != 4) {
                    objArr[2] = "replaceAttributes";
                }
            }
            String str2 = String.format(str, objArr);
            if (i10 != 1 && i10 != 4) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.types.AbstractC3066y, p174kotlin.reflect.jvm.internal.impl.types.P
        @NotNull
        /* JADX INFO: renamed from: O0 */
        public final P R0(@NotNull p174kotlin.reflect.jvm.internal.impl.types.checker.g gVar) {
            if (gVar != null) {
                return this;
            }
            Y0(3);
            throw null;
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.types.Y, p174kotlin.reflect.jvm.internal.impl.types.F0
        @NotNull
        public final /* bridge */ /* synthetic */ F0 Q0(boolean z10) {
            Q0(z10);
            throw null;
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.types.AbstractC3066y, p174kotlin.reflect.jvm.internal.impl.types.F0
        @NotNull
        /* JADX INFO: renamed from: R0 */
        public final F0 O0(@NotNull p174kotlin.reflect.jvm.internal.impl.types.checker.g gVar) {
            if (gVar != null) {
                return this;
            }
            Y0(3);
            throw null;
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.types.Y, p174kotlin.reflect.jvm.internal.impl.types.F0
        @NotNull
        public final /* bridge */ /* synthetic */ F0 S0(@NotNull o0 o0Var) {
            S0(o0Var);
            throw null;
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.types.Y
        @NotNull
        /* JADX INFO: renamed from: T0 */
        public final Y Q0(boolean z10) {
            throw new IllegalStateException(this.f32693b);
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.types.Y
        @NotNull
        /* JADX INFO: renamed from: U0 */
        public final Y S0(@NotNull o0 o0Var) {
            if (o0Var != null) {
                throw new IllegalStateException(this.f32693b);
            }
            Y0(0);
            throw null;
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.types.AbstractC3066y
        @NotNull
        public final Y V0() {
            throw new IllegalStateException(this.f32693b);
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.types.AbstractC3066y
        @NotNull
        /* JADX INFO: renamed from: W0 */
        public final Y O0(@NotNull p174kotlin.reflect.jvm.internal.impl.types.checker.g gVar) {
            if (gVar != null) {
                return this;
            }
            Y0(3);
            throw null;
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.types.AbstractC3066y
        @NotNull
        public final AbstractC3066y X0(@NotNull Y y10) {
            throw new IllegalStateException(this.f32693b);
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.types.Y
        @NotNull
        public final String toString() {
            String str = this.f32693b;
            if (str != null) {
                return str;
            }
            Y0(1);
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0035  */
    /* JADX WARN: Code duplicated, block: B:75:0x010b  */
    /* JADX WARN: Code duplicated, block: B:82:0x0120  */
    public static /* synthetic */ void a(int i10) {
        String str;
        int i11;
        if (i10 != 4 && i10 != 9 && i10 != 11 && i10 != 15 && i10 != 17 && i10 != 19 && i10 != 26 && i10 != 35 && i10 != 48 && i10 != 53 && i10 != 6 && i10 != 7) {
            switch (i10) {
                case 56:
                case 57:
                case 58:
                case 59:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i10 != 4 && i10 != 9 && i10 != 11 && i10 != 15 && i10 != 17 && i10 != 19 && i10 != 26 && i10 != 35 && i10 != 48 && i10 != 53 && i10 != 6 && i10 != 7) {
            switch (i10) {
                case 56:
                case 57:
                case 58:
                case 59:
                    i11 = 2;
                    break;
                default:
                    i11 = 3;
                    break;
            }
        } else {
            i11 = 2;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 4:
            case 6:
            case 7:
            case 9:
            case 11:
            case 15:
            case 17:
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
            case 26:
            case 35:
            case 48:
            case 53:
            case 56:
            case 57:
            case 58:
            case 59:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils";
                break;
            case 5:
            case 8:
            case 10:
            case 18:
            case Build.API_LEVELS.API_23 /* 23 */:
            case 25:
            case 27:
            case 28:
            case 29:
            case 30:
            case 38:
            case RequestError.NETWORK_FAILURE /* 40 */:
            default:
                objArr[0] = S0.f24292a;
                break;
            case 12:
                objArr[0] = "typeConstructor";
                break;
            case 13:
                objArr[0] = "unsubstitutedMemberScope";
                break;
            case 14:
                objArr[0] = "refinedTypeFactory";
                break;
            case 16:
                objArr[0] = Constants.PARAMETERS;
                break;
            case 20:
                objArr[0] = "subType";
                break;
            case 21:
                objArr[0] = "superType";
                break;
            case Build.API_LEVELS.API_22 /* 22 */:
                objArr[0] = "substitutor";
                break;
            case 24:
                objArr[0] = "result";
                break;
            case 31:
            case Build.API_LEVELS.API_33 /* 33 */:
                objArr[0] = "clazz";
                break;
            case 32:
                objArr[0] = "typeArguments";
                break;
            case Build.API_LEVELS.API_34 /* 34 */:
                objArr[0] = "projections";
                break;
            case Build.API_LEVELS.API_36 /* 36 */:
                objArr[0] = "a";
                break;
            case 37:
                objArr[0] = "b";
                break;
            case 39:
                objArr[0] = "typeParameters";
                break;
            case RequestError.NO_DEV_KEY /* 41 */:
                objArr[0] = "typeParameterConstructors";
                break;
            case 42:
                objArr[0] = "specialType";
                break;
            case 43:
            case 44:
                objArr[0] = "isSpecialType";
                break;
            case 45:
            case 46:
                objArr[0] = "parameterDescriptor";
                break;
            case 47:
            case 51:
                objArr[0] = "numberValueTypeConstructor";
                break;
            case 49:
            case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                objArr[0] = "supertypes";
                break;
            case 52:
            case 55:
                objArr[0] = "expectedType";
                break;
            case 54:
                objArr[0] = "literalTypeConstructor";
                break;
        }
        if (i10 == 4) {
            objArr[1] = "makeNullableAsSpecified";
        } else if (i10 == 9) {
            objArr[1] = "makeNullableIfNeeded";
        } else if (i10 == 11 || i10 == 15) {
            objArr[1] = "makeUnsubstitutedType";
        } else if (i10 == 17) {
            objArr[1] = "getDefaultTypeProjections";
        } else if (i10 == 19) {
            objArr[1] = "getImmediateSupertypes";
        } else if (i10 == 26) {
            objArr[1] = "getAllSupertypes";
        } else if (i10 == 35) {
            objArr[1] = "substituteProjectionsForParameters";
        } else if (i10 == 48) {
            objArr[1] = "getDefaultPrimitiveNumberType";
        } else if (i10 != 53) {
            if (i10 != 6 && i10 != 7) {
                switch (i10) {
                    case 56:
                    case 57:
                    case 58:
                    case 59:
                        objArr[1] = "getPrimitiveNumberType";
                        break;
                    default:
                        objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils";
                        break;
                }
            } else {
                objArr[1] = "makeNullableIfNeeded";
            }
        } else {
            objArr[1] = "getPrimitiveNumberType";
        }
        switch (i10) {
            case 1:
                objArr[2] = "makeNullable";
                break;
            case 2:
                objArr[2] = "makeNotNullable";
                break;
            case 3:
                objArr[2] = "makeNullableAsSpecified";
                break;
            case 4:
            case 6:
            case 7:
            case 9:
            case 11:
            case 15:
            case 17:
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
            case 26:
            case 35:
            case 48:
            case 53:
            case 56:
            case 57:
            case 58:
            case 59:
                break;
            case 5:
            case 8:
                objArr[2] = "makeNullableIfNeeded";
                break;
            case 10:
                objArr[2] = "canHaveSubtypes";
                break;
            case 12:
            case 13:
            case 14:
                objArr[2] = "makeUnsubstitutedType";
                break;
            case 16:
                objArr[2] = "getDefaultTypeProjections";
                break;
            case 18:
                objArr[2] = "getImmediateSupertypes";
                break;
            case 20:
            case 21:
            case Build.API_LEVELS.API_22 /* 22 */:
                objArr[2] = "createSubstitutedSupertype";
                break;
            case Build.API_LEVELS.API_23 /* 23 */:
            case 24:
                objArr[2] = "collectAllSupertypes";
                break;
            case 25:
                objArr[2] = "getAllSupertypes";
                break;
            case 27:
                objArr[2] = "isNullableType";
                break;
            case 28:
                objArr[2] = "acceptsNullable";
                break;
            case 29:
                objArr[2] = "hasNullableSuperType";
                break;
            case 30:
                objArr[2] = "getClassDescriptor";
                break;
            case 31:
            case 32:
                objArr[2] = "substituteParameters";
                break;
            case Build.API_LEVELS.API_33 /* 33 */:
            case Build.API_LEVELS.API_34 /* 34 */:
                objArr[2] = "substituteProjectionsForParameters";
                break;
            case Build.API_LEVELS.API_36 /* 36 */:
            case 37:
                objArr[2] = "equalTypes";
                break;
            case 38:
            case 39:
                objArr[2] = "dependsOnTypeParameters";
                break;
            case RequestError.NETWORK_FAILURE /* 40 */:
            case RequestError.NO_DEV_KEY /* 41 */:
                objArr[2] = "dependsOnTypeConstructors";
                break;
            case 42:
            case 43:
            case 44:
                objArr[2] = "contains";
                break;
            case 45:
            case 46:
                objArr[2] = "makeStarProjection";
                break;
            case 47:
            case 49:
                objArr[2] = "getDefaultPrimitiveNumberType";
                break;
            case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                objArr[2] = "findByFqName";
                break;
            case 51:
            case 52:
            case 54:
            case 55:
                objArr[2] = "getPrimitiveNumberType";
                break;
            case AbstractActivityC2525f2.f24701q /* 60 */:
                objArr[2] = "isTypeParameter";
                break;
            case AuthenticationHandler.MIN_API_VERSION /* 61 */:
                objArr[2] = "isReifiedTypeParameter";
                break;
            case 62:
                objArr[2] = "isNonReifiedTypeParameter";
                break;
            case 63:
                objArr[2] = "getTypeParameterDescriptorOrNull";
                break;
            default:
                objArr[2] = "noExpectedType";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 4 && i10 != 9 && i10 != 11 && i10 != 15 && i10 != 17 && i10 != 19 && i10 != 26 && i10 != 35 && i10 != 48 && i10 != 53 && i10 != 6 && i10 != 7) {
            switch (i10) {
                case 56:
                case 57:
                case 58:
                case 59:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    public static boolean b(@NotNull P p10) {
        if (p10 == null) {
            a(28);
            throw null;
        }
        if (p10.N0()) {
            return true;
        }
        if (!J.a(p10)) {
            return false;
        }
        Intrinsics.checkNotNullParameter(p10, "<this>");
        return b(((G) p10.P0()).f32698c);
    }

    public static boolean c(@Nullable P p10, @NotNull Function1<F0, Boolean> function1) {
        if (function1 != null) {
            return d(p10, function1, null);
        }
        a(43);
        throw null;
    }

    public static boolean d(@Nullable P p10, @NotNull Function1<F0, Boolean> function1, l<P> lVar) {
        if (function1 == null) {
            a(44);
            throw null;
        }
        if (p10 == null) {
            return false;
        }
        F0 f0P0 = p10.P0();
        if (o(p10)) {
            return function1.invoke(f0P0).booleanValue();
        }
        if (lVar != null && lVar.contains(p10)) {
            return false;
        }
        if (function1.invoke(f0P0).booleanValue()) {
            return true;
        }
        if (lVar == null) {
            l.f33750c.getClass();
            lVar = l.b.a();
        }
        lVar.add(p10);
        G g10 = f0P0 instanceof G ? (G) f0P0 : null;
        if (g10 != null && (d(g10.f32697b, function1, lVar) || d(g10.f32698c, function1, lVar))) {
            return true;
        }
        if ((f0P0 instanceof C3064w) && d(((C3064w) f0P0).f32850b, function1, lVar)) {
            return true;
        }
        p0 p0VarM0 = p10.M0();
        if (p0VarM0 instanceof O) {
            Iterator<P> it = ((O) p0VarM0).f32708b.iterator();
            while (it.hasNext()) {
                if (d(it.next(), function1, lVar)) {
                    return true;
                }
            }
            return false;
        }
        for (w0 w0Var : p10.K0()) {
            if (!w0Var.c() && d(w0Var.getType(), function1, lVar)) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public static List<w0> e(@NotNull List<Y> list) {
        if (list == null) {
            a(16);
            throw null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<Y> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new y0(it.next().u()));
        }
        List<w0> listI0 = CollectionsKt.i0(arrayList);
        if (listI0 != null) {
            return listI0;
        }
        a(17);
        throw null;
    }

    public static boolean f(@NotNull P p10) {
        if (p10 == null) {
            a(29);
            throw null;
        }
        if (p10.M0().q() instanceof InterfaceC3364b) {
            return false;
        }
        TypeSubstitutor typeSubstitutorD = TypeSubstitutor.d(p10);
        Collection<P> collectionN = p10.M0().n();
        ArrayList arrayList = new ArrayList(collectionN.size());
        for (P p11 : collectionN) {
            if (p11 == null) {
                a(21);
                throw null;
            }
            P pJ = typeSubstitutorD.j(Variance.INVARIANT, p11);
            P pJ2 = pJ != null ? j(pJ, p10.N0()) : null;
            if (pJ2 != null) {
                arrayList.add(pJ2);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (g((P) it.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean g(@NotNull P p10) {
        if (p10 == null) {
            a(27);
            throw null;
        }
        if (p10.N0()) {
            return true;
        }
        if (J.a(p10)) {
            Intrinsics.checkNotNullParameter(p10, "<this>");
            if (g(((G) p10.P0()).f32698c)) {
                return true;
            }
        }
        Intrinsics.checkNotNullParameter(p10, "<this>");
        if (p10.P0() instanceof C3064w) {
            return false;
        }
        if (h(p10)) {
            return f(p10);
        }
        if (p10 instanceof AbstractC3044e) {
            Y yA = ((AbstractC3044e) p10).f32788b.a();
            return yA == null || f(yA.u());
        }
        p0 p0VarM0 = p10.M0();
        if (p0VarM0 instanceof O) {
            Iterator<P> it = ((O) p0VarM0).f32708b.iterator();
            while (it.hasNext()) {
                if (g(it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean h(@NotNull P p10) {
        if (p10 == null) {
            a(60);
            throw null;
        }
        if (p10 != null) {
            return (p10.M0().q() instanceof Y ? (Y) p10.M0().q() : null) != null || (p10.M0() instanceof q);
        }
        a(63);
        throw null;
    }

    @NotNull
    public static F0 i(@NotNull P p10, boolean z10) {
        if (p10 == null) {
            a(3);
            throw null;
        }
        F0 f0Q0 = p10.P0().Q0(z10);
        if (f0Q0 != null) {
            return f0Q0;
        }
        a(4);
        throw null;
    }

    @NotNull
    public static P j(@NotNull P p10, boolean z10) {
        if (p10 != null) {
            return z10 ? i(p10, true) : p10;
        }
        a(8);
        throw null;
    }

    @NotNull
    public static Y k(@NotNull Y y10, boolean z10) {
        if (y10 == null) {
            a(5);
            throw null;
        }
        if (!z10) {
            return y10;
        }
        Y yQ0 = y10.Q0(true);
        if (yQ0 != null) {
            return yQ0;
        }
        a(6);
        throw null;
    }

    @NotNull
    public static C3047f0 l(@NotNull Y y10) {
        if (y10 != null) {
            return new C3047f0(y10);
        }
        a(45);
        throw null;
    }

    @NotNull
    public static x0 m(@NotNull Y y10, F f10) {
        if (y10 != null) {
            return f10.b() == TypeUsage.SUPERTYPE ? new y0(h0.c(y10)) : new C3047f0(y10);
        }
        a(46);
        throw null;
    }

    @NotNull
    public static Y n(@NotNull p0 p0Var, @NotNull Zd.l lVar, @NotNull Function1<p174kotlin.reflect.jvm.internal.impl.types.checker.g, Y> function1) {
        if (p0Var == null) {
            a(12);
            throw null;
        }
        if (lVar == null) {
            a(13);
            throw null;
        }
        List<w0> listE = e(p0Var.getParameters());
        o0.f32825b.getClass();
        return T.f(o0.f32826c, p0Var, listE, false, lVar, function1);
    }

    public static boolean o(@NotNull P p10) {
        if (p10 != null) {
            return p10 == f32691c || p10 == f32692d;
        }
        a(0);
        throw null;
    }
}
