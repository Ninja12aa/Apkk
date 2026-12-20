package Kd;

import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.Y;
import p394yd.InterfaceC3364b;

/* JADX INFO: loaded from: classes3.dex */
public class f implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC3364b f4413a;

    public f(InterfaceC3364b interfaceC3364b, g gVar, Y y10, a aVar) {
        this.f4413a = interfaceC3364b;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        p174kotlin.reflect.jvm.internal.impl.types.checker.g kotlinTypeRefiner = (p174kotlin.reflect.jvm.internal.impl.types.checker.g) obj;
        a aVar = g.f4414d;
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        p174kotlin.reflect.jvm.internal.impl.name.b bVarF = Wd.e.f(this.f4413a);
        if (bVarF == null) {
            return null;
        }
        kotlinTypeRefiner.b(bVarF);
        return null;
    }
}
