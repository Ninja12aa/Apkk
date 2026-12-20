package p174kotlin.reflect.jvm.internal.impl.builtins.jvm;

import Hd.k;
import Id.d;
import Jd.C0862n;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.j;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3369g;

/* JADX INFO: loaded from: classes3.dex */
public class p implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0862n f31559a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC3364b f31560b;

    public p(C0862n c0862n, InterfaceC3364b interfaceC3364b) {
        this.f31559a = c0862n;
        this.f31560b = interfaceC3364b;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        j<Object>[] jVarArr = JvmBuiltInsCustomizer.f31504i;
        k.a javaResolverCache = k.f2895a;
        Intrinsics.checkNotNullExpressionValue(javaResolverCache, "EMPTY");
        C0862n c0862n = this.f31559a;
        c0862n.getClass();
        Intrinsics.checkNotNullParameter(javaResolverCache, "javaResolverCache");
        Id.k kVar = c0862n.f4004l;
        d dVar = kVar.f3236a;
        dVar.getClass();
        Intrinsics.checkNotNullParameter(javaResolverCache, "javaResolverCache");
        d components = new d(dVar.f3202a, dVar.f3203b, dVar.f3204c, dVar.f3205d, dVar.f3206e, dVar.f3207f, javaResolverCache, dVar.f3209h, dVar.f3210i, dVar.f3211j, dVar.f3212k, dVar.f3213l, dVar.f3214m, dVar.f3215n, dVar.f3216o, dVar.f3217p, dVar.f3218q, dVar.f3219r, dVar.f3220s, dVar.f3221t, dVar.f3222u, dVar.f3223v, dVar.f3224w, null, 8388608, null);
        Intrinsics.checkNotNullParameter(kVar, "<this>");
        Intrinsics.checkNotNullParameter(components, "components");
        Id.k kVar2 = new Id.k(components, kVar.f3237b, kVar.f3238c);
        InterfaceC3369g interfaceC3369gE = c0862n.e();
        Intrinsics.checkNotNullExpressionValue(interfaceC3369gE, "getContainingDeclaration(...)");
        return new C0862n(kVar2, interfaceC3369gE, c0862n.f4002j, this.f31560b);
    }
}
