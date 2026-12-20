package Nd;

import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public class E implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5148b;

    public E(String str, String str2) {
        this.f5147a = str;
        this.f5148b = str2;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        l0.a.C0072a function = (l0.a.C0072a) obj;
        C0932h c0932h = d0.f5183a;
        Intrinsics.checkNotNullParameter(function, "$this$function");
        C0932h c0932h2 = d0.f5184b;
        String str = this.f5147a;
        function.a(str, c0932h2);
        C0932h c0932h3 = d0.f5185c;
        function.a(str, c0932h3);
        C0932h c0932h4 = d0.f5183a;
        function.a(this.f5148b, c0932h2, c0932h3, c0932h3, c0932h4);
        function.b(str, c0932h4);
        return Unit.f31176a;
    }
}
