package p409zd;

import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.types.Variance;
import p174kotlin.reflect.jvm.internal.impl.types.Y;
import p378xd.j;
import p394yd.InterfaceC3385x;

/* JADX INFO: loaded from: classes3.dex */
public class e implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f38353a;

    public e(j jVar) {
        this.f38353a = jVar;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC3385x module = (InterfaceC3385x) obj;
        f fVar = f.f38354a;
        Intrinsics.checkNotNullParameter(module, "module");
        Y yI = module.p().i(Variance.INVARIANT, this.f38353a.v());
        Intrinsics.checkNotNullExpressionValue(yI, "getArrayType(...)");
        return yI;
    }
}
