package p174kotlin.reflect.jvm.internal.impl.renderer;

import p174kotlin.Unit;
import p174kotlin.collections.EmptySet;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public class h implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f32538a = new h();

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        u withOptions = (u) obj;
        m.a aVar = m.f32543a;
        Intrinsics.checkNotNullParameter(withOptions, "$this$withOptions");
        withOptions.k();
        withOptions.d(EmptySet.f31178a);
        withOptions.h(InterfaceC3029a.b.f32530a);
        withOptions.g();
        withOptions.e(ParameterNameRenderingPolicy.NONE);
        withOptions.a();
        withOptions.c();
        withOptions.m();
        withOptions.j();
        return Unit.f31176a;
    }
}
