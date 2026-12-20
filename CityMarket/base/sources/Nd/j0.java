package Nd;

import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.F0;
import p394yd.InterfaceC3366d;

/* JADX INFO: loaded from: classes3.dex */
public class j0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j0 f5212a = new j0();

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC3366d interfaceC3366dQ = ((F0) obj).M0().q();
        if (interfaceC3366dQ == null) {
            return Boolean.FALSE;
        }
        p174kotlin.reflect.jvm.internal.impl.name.f name = interfaceC3366dQ.getName();
        p174kotlin.reflect.jvm.internal.impl.builtins.jvm.c.f31518a.getClass();
        p174kotlin.reflect.jvm.internal.impl.name.c cVar = p174kotlin.reflect.jvm.internal.impl.builtins.jvm.c.f31524g;
        return Boolean.valueOf(Intrinsics.a(name, cVar.f32390a.f()) && Intrinsics.a(Wd.e.c(interfaceC3366dQ), cVar));
    }
}
