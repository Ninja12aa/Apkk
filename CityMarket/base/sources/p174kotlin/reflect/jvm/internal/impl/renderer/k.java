package p174kotlin.reflect.jvm.internal.impl.renderer;

import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public class k implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f32541a = new k();

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        u withOptions = (u) obj;
        m.a aVar = m.f32543a;
        Intrinsics.checkNotNullParameter(withOptions, "$this$withOptions");
        withOptions.h(InterfaceC3029a.b.f32530a);
        withOptions.e(ParameterNameRenderingPolicy.ONLY_NON_SYNTHESIZED);
        return Unit.f31176a;
    }
}
