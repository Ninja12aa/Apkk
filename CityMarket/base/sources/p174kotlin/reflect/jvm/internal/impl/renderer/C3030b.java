package p174kotlin.reflect.jvm.internal.impl.renderer;

import p174kotlin.Unit;
import p174kotlin.collections.EmptySet;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.renderer.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C3030b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3030b f32532a = new C3030b();

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        u withOptions = (u) obj;
        m.a aVar = m.f32543a;
        Intrinsics.checkNotNullParameter(withOptions, "$this$withOptions");
        withOptions.d(EmptySet.f31178a);
        return Unit.f31176a;
    }
}
