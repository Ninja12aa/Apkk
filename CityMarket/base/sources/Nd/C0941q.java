package Nd;

import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Nd.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C0941q implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5237a;

    public C0941q(String str) {
        this.f5237a = str;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        l0.a.C0072a function = (l0.a.C0072a) obj;
        C0932h c0932h = d0.f5183a;
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.a(this.f5237a, d0.f5184b);
        return Unit.f31176a;
    }
}
