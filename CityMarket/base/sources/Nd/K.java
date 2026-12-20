package Nd;

import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public class K implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5156b;

    public K(String str, String str2) {
        this.f5155a = str;
        this.f5156b = str2;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        l0.a.C0072a function = (l0.a.C0072a) obj;
        C0932h c0932h = d0.f5183a;
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.a(this.f5155a, d0.f5183a);
        function.b(this.f5156b, d0.f5184b, d0.f5185c);
        return Unit.f31176a;
    }
}
