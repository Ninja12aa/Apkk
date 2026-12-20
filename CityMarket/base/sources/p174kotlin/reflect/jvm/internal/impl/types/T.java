package p174kotlin.reflect.jvm.internal.impl.types;

import Bd.E;
import Wd.e;
import Zd.l;
import Zd.y;
import java.util.LinkedHashSet;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p093fe.i;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.checker.g;
import p174kotlin.reflect.jvm.internal.impl.types.error.ErrorScopeKind;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3366d;
import p394yd.X;
import p394yd.Y;

/* JADX INFO: compiled from: KotlinTypeFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class T {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final T f32717a = new T();

    /* JADX INFO: compiled from: KotlinTypeFactory.kt */
    public static final class a implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int f32718a = 0;

        static {
            new a();
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Intrinsics.checkNotNullParameter((g) obj, "<unused var>");
            return null;
        }
    }

    /* JADX INFO: compiled from: KotlinTypeFactory.kt */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final p0 f32719a;

        public b(@Nullable Y y10, @Nullable p0 p0Var) {
            this.f32719a = p0Var;
        }
    }

    static {
        int i10 = a.f32718a;
    }

    private T() {
    }

    @NotNull
    public static final Y a(@NotNull X x10, @NotNull List<? extends w0> arguments) {
        Intrinsics.checkNotNullParameter(x10, "<this>");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        j0 j0Var = new j0(l0.a.f32820a, false);
        k0.f32814e.getClass();
        k0 typeAliasExpansion = k0.a.a(null, x10, arguments);
        o0.f32825b.getClass();
        o0 attributes = o0.f32826c;
        Intrinsics.checkNotNullParameter(typeAliasExpansion, "typeAliasExpansion");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        return j0Var.c(typeAliasExpansion, attributes, false, 0, true);
    }

    @NotNull
    public static final F0 b(@NotNull Y lowerBound, @NotNull Y upperBound) {
        Intrinsics.checkNotNullParameter(lowerBound, "lowerBound");
        Intrinsics.checkNotNullParameter(upperBound, "upperBound");
        return Intrinsics.a(lowerBound, upperBound) ? lowerBound : new H(lowerBound, upperBound);
    }

    public static b c(p0 p0Var, g gVar, List list) {
        InterfaceC3366d interfaceC3366dQ = p0Var.q();
        if (interfaceC3366dQ == null) {
            return null;
        }
        gVar.d(interfaceC3366dQ);
        return null;
    }

    @NotNull
    public static final Y d(@NotNull o0 attributes, @NotNull InterfaceC3364b descriptor, @NotNull List<? extends w0> arguments) {
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        p0 p0VarK = descriptor.k();
        Intrinsics.checkNotNullExpressionValue(p0VarK, "getTypeConstructor(...)");
        return e(attributes, p0VarK, arguments, false, null);
    }

    @NotNull
    public static final Y e(@NotNull o0 attributes, @NotNull p0 constructor, @NotNull List<? extends w0> arguments, boolean z10, @Nullable g kotlinTypeRefiner) {
        l lVarA;
        E e10;
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        if (attributes.isEmpty() && arguments.isEmpty() && !z10 && constructor.q() != null) {
            InterfaceC3366d interfaceC3366dQ = constructor.q();
            Intrinsics.c(interfaceC3366dQ);
            Y yU = interfaceC3366dQ.u();
            Intrinsics.checkNotNullExpressionValue(yU, "getDefaultType(...)");
            return yU;
        }
        f32717a.getClass();
        InterfaceC3366d interfaceC3366dQ2 = constructor.q();
        if (interfaceC3366dQ2 instanceof Y) {
            lVarA = ((Y) interfaceC3366dQ2).u().s();
        } else if (interfaceC3366dQ2 instanceof InterfaceC3364b) {
            if (kotlinTypeRefiner == null) {
                kotlinTypeRefiner = e.i(e.j(interfaceC3366dQ2));
            }
            if (arguments.isEmpty()) {
                InterfaceC3364b interfaceC3364b = (InterfaceC3364b) interfaceC3366dQ2;
                Intrinsics.checkNotNullParameter(interfaceC3364b, "<this>");
                Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
                E.f637a.getClass();
                Intrinsics.checkNotNullParameter(interfaceC3364b, "<this>");
                Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
                e10 = interfaceC3364b instanceof E ? (E) interfaceC3364b : null;
                if (e10 == null || (lVarA = e10.K(kotlinTypeRefiner)) == null) {
                    lVarA = interfaceC3364b.E0();
                    Intrinsics.checkNotNullExpressionValue(lVarA, "getUnsubstitutedMemberScope(...)");
                }
            } else {
                InterfaceC3364b interfaceC3364b2 = (InterfaceC3364b) interfaceC3366dQ2;
                z0 typeSubstitution = r0.f32832b.a(constructor, arguments);
                Intrinsics.checkNotNullParameter(interfaceC3364b2, "<this>");
                Intrinsics.checkNotNullParameter(typeSubstitution, "typeSubstitution");
                Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
                E.f637a.getClass();
                Intrinsics.checkNotNullParameter(interfaceC3364b2, "<this>");
                Intrinsics.checkNotNullParameter(typeSubstitution, "typeSubstitution");
                Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
                e10 = interfaceC3364b2 instanceof E ? (E) interfaceC3364b2 : null;
                if (e10 == null || (lVarA = e10.H(typeSubstitution, kotlinTypeRefiner)) == null) {
                    lVarA = interfaceC3364b2.b0(typeSubstitution);
                    Intrinsics.checkNotNullExpressionValue(lVarA, "getMemberScope(...)");
                }
            }
        } else if (interfaceC3366dQ2 instanceof X) {
            lVarA = i.a(ErrorScopeKind.SCOPE_FOR_ABBREVIATION_TYPE, true, ((X) interfaceC3366dQ2).getName().f32399a);
        } else {
            if (!(constructor instanceof O)) {
                throw new IllegalStateException("Unsupported classifier: " + interfaceC3366dQ2 + " for constructor: " + constructor);
            }
            y.a aVar = y.f10431c;
            LinkedHashSet<P> linkedHashSet = ((O) constructor).f32708b;
            aVar.getClass();
            lVarA = y.a.a("member scope for intersection type", linkedHashSet);
        }
        return f(attributes, constructor, arguments, z10, lVarA, new Q(constructor, arguments, attributes, z10));
    }

    @NotNull
    public static final Y f(@NotNull o0 attributes, @NotNull p0 constructor, @NotNull List<? extends w0> arguments, boolean z10, @NotNull l memberScope, @NotNull Function1<? super g, ? extends Y> refinedTypeFactory) {
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Intrinsics.checkNotNullParameter(memberScope, "memberScope");
        Intrinsics.checkNotNullParameter(refinedTypeFactory, "refinedTypeFactory");
        Z z11 = new Z(constructor, arguments, z10, memberScope, refinedTypeFactory);
        return attributes.isEmpty() ? z11 : new C3036a0(z11, attributes);
    }

    @NotNull
    public static final Y g(@NotNull p0 constructor, @NotNull List arguments, @NotNull o0 attributes, boolean z10, @NotNull l memberScope) {
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Intrinsics.checkNotNullParameter(memberScope, "memberScope");
        Z z11 = new Z(constructor, arguments, z10, memberScope, new S(constructor, arguments, attributes, z10, memberScope));
        return attributes.isEmpty() ? z11 : new C3036a0(z11, attributes);
    }
}
