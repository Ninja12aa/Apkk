package p394yd;

import Wd.e;
import Zd.l;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.B;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.J;
import p174kotlin.reflect.j;
import p174kotlin.reflect.jvm.internal.impl.storage.i;
import p174kotlin.reflect.jvm.internal.impl.storage.m;
import p174kotlin.reflect.jvm.internal.impl.storage.n;
import p174kotlin.reflect.jvm.internal.impl.types.checker.g;

/* JADX INFO: compiled from: ScopesHolderForClass.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class S<T extends l> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final InterfaceC3364b f38014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Function1<g, T> f38015b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final g f38016c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final i f38017d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ j<Object>[] f38013f = {J.f31221a.f(new B(S.class, "scopeForOwnerModule", "getScopeForOwnerModule()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", 0))};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final a f38012e = new a(null);

    /* JADX INFO: compiled from: ScopesHolderForClass.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private S(InterfaceC3364b interfaceC3364b, n nVar, Function1<? super g, ? extends T> function1, g gVar) {
        this.f38014a = interfaceC3364b;
        this.f38015b = function1;
        this.f38016c = gVar;
        this.f38017d = nVar.e(new Q(this));
    }

    public /* synthetic */ S(InterfaceC3364b interfaceC3364b, n nVar, Function1 function1, g gVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC3364b, nVar, function1, gVar);
    }

    @NotNull
    public final T a(@NotNull g kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        kotlinTypeRefiner.c(e.j(this.f38014a));
        return (T) m.a(this.f38017d, f38013f[0]);
    }
}
