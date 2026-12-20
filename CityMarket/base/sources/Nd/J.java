package Nd;

import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public class J implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5154b;

    public J(String str, String str2) {
        this.f5153a = str;
        this.f5154b = str2;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        l0.a.C0072a function = (l0.a.C0072a) obj;
        C0932h c0932h = d0.f5183a;
        Intrinsics.checkNotNullParameter(function, "$this$function");
        C0932h c0932h2 = d0.f5185c;
        function.a(this.f5153a, c0932h2);
        function.b(this.f5154b, d0.f5184b, c0932h2);
        return Unit.f31176a;
    }
}
