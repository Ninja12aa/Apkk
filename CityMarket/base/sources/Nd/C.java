package Nd;

import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public class C implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5144b;

    public C(String str, String str2) {
        this.f5143a = str;
        this.f5144b = str2;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        l0.a.C0072a function = (l0.a.C0072a) obj;
        C0932h c0932h = d0.f5183a;
        Intrinsics.checkNotNullParameter(function, "$this$function");
        C0932h c0932h2 = d0.f5184b;
        String str = this.f5143a;
        function.a(str, c0932h2);
        function.a(this.f5144b, c0932h2, c0932h2, c0932h2);
        function.b(str, c0932h2);
        return Unit.f31176a;
    }
}
