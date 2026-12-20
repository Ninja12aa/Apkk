package p093fe;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.types.error.ErrorEntity;
import p174kotlin.reflect.jvm.internal.impl.types.error.ErrorScopeKind;
import p174kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import p174kotlin.reflect.jvm.internal.impl.types.p0;
import p394yd.InterfaceC3369g;
import p394yd.M;

/* JADX INFO: compiled from: ErrorUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final i f27419a = new i();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final d f27420b = d.f27403a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final a f27421c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final g f27422d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final g f27423e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final Set<M> f27424f;

    static {
        String str = String.format(ErrorEntity.ERROR_CLASS.getDebugText(), Arrays.copyOf(new Object[]{"unknown class"}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        f fVarL = f.l(str);
        Intrinsics.checkNotNullExpressionValue(fVarL, "special(...)");
        f27421c = new a(fVarL);
        f27422d = c(ErrorTypeKind.CYCLIC_SUPERTYPES, new String[0]);
        f27423e = c(ErrorTypeKind.ERROR_PROPERTY_TYPE, new String[0]);
        f27424f = p174kotlin.collections.M.b(new e());
    }

    private i() {
    }

    @NotNull
    public static final f a(@NotNull ErrorScopeKind kind, boolean z10, @NotNull String... formatParams) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(formatParams, "formatParams");
        return z10 ? new j(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length)) : new f(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    @NotNull
    public static final f b(@NotNull ErrorScopeKind kind, @NotNull String... formatParams) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(formatParams, "formatParams");
        return a(kind, false, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    @NotNull
    public static final g c(@NotNull ErrorTypeKind kind, @NotNull String... formatParams) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(formatParams, "formatParams");
        EmptyList arguments = EmptyList.f31207a;
        String[] formatParams2 = (String[]) Arrays.copyOf(formatParams, formatParams.length);
        f27419a.getClass();
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Intrinsics.checkNotNullParameter(formatParams2, "formatParams");
        return e(kind, arguments, d(kind, (String[]) Arrays.copyOf(formatParams2, formatParams2.length)), (String[]) Arrays.copyOf(formatParams2, formatParams2.length));
    }

    @NotNull
    public static h d(@NotNull ErrorTypeKind kind, @NotNull String... formatParams) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(formatParams, "formatParams");
        return new h(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    @NotNull
    public static g e(@NotNull ErrorTypeKind kind, @NotNull List arguments, @NotNull p0 typeConstructor, @NotNull String... formatParams) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Intrinsics.checkNotNullParameter(typeConstructor, "typeConstructor");
        Intrinsics.checkNotNullParameter(formatParams, "formatParams");
        return new g(typeConstructor, b(ErrorScopeKind.ERROR_TYPE_SCOPE, typeConstructor.toString()), kind, arguments, false, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    public static final boolean f(@Nullable InterfaceC3369g interfaceC3369g) {
        if (interfaceC3369g != null) {
            f27419a.getClass();
            if ((interfaceC3369g instanceof a) || (interfaceC3369g.e() instanceof a) || interfaceC3369g == f27420b) {
                return true;
            }
        }
        return false;
    }
}
