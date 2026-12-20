package p174kotlin.reflect.jvm.internal.impl.resolve.constants;

import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p394yd.InterfaceC3385x;

/* JADX INFO: loaded from: classes3.dex */
public class x implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final P f32654a;

    public x(P p10) {
        this.f32654a = p10;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC3385x it = (InterfaceC3385x) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return this.f32654a;
    }
}
