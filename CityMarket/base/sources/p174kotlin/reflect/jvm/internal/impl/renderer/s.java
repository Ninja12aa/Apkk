package p174kotlin.reflect.jvm.internal.impl.renderer;

import p174kotlin.Unit;
import p174kotlin.collections.O;
import p174kotlin.collections.p;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public class s implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f32554a = new s();

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        u withOptions = (u) obj;
        int i10 = t.f32555g;
        Intrinsics.checkNotNullParameter(withOptions, "$this$withOptions");
        withOptions.f(O.f(withOptions.l(), p.g(xd.p.a.f37509q, xd.p.a.f37510r)));
        return Unit.f31176a;
    }
}
