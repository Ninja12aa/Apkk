package Nd;

import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Nd.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C0945v implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p174kotlin.reflect.jvm.internal.impl.load.kotlin.F f5242a;

    public C0945v(p174kotlin.reflect.jvm.internal.impl.load.kotlin.F f10) {
        this.f5242a = f10;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        l0.a.C0072a function = (l0.a.C0072a) obj;
        C0932h c0932h = d0.f5183a;
        Intrinsics.checkNotNullParameter(function, "$this$function");
        this.f5242a.getClass();
        String strG = p174kotlin.reflect.jvm.internal.impl.load.kotlin.F.g("Spliterator");
        C0932h c0932h2 = d0.f5184b;
        function.b(strG, c0932h2, c0932h2);
        return Unit.f31176a;
    }
}
