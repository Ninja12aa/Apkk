package p174kotlin.reflect.jvm.internal.impl.renderer;

import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public class c implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f32533a = new c();

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        u withOptions = (u) obj;
        m.a aVar = m.f32543a;
        Intrinsics.checkNotNullParameter(withOptions, "$this$withOptions");
        withOptions.i(RenderingFormat.HTML);
        withOptions.d(DescriptorRendererModifier.ALL);
        return Unit.f31176a;
    }
}
