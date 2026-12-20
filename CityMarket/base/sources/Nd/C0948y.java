package Nd;

import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Nd.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C0948y implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5245a;

    public C0948y(String str) {
        this.f5245a = str;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        l0.a.C0072a function = (l0.a.C0072a) obj;
        C0932h c0932h = d0.f5183a;
        Intrinsics.checkNotNullParameter(function, "$this$function");
        C0932h c0932h2 = d0.f5184b;
        String str = this.f5245a;
        function.a(str, c0932h2);
        function.a(str, c0932h2);
        function.b(str, d0.f5183a);
        return Unit.f31176a;
    }
}
