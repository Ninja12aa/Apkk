package Hd;

import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import p394yd.InterfaceC3385x;
import p394yd.f0;

/* JADX INFO: loaded from: classes3.dex */
public class f implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f2887a = new f();

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        P type;
        InterfaceC3385x module = (InterfaceC3385x) obj;
        g gVar = g.f2888a;
        Intrinsics.checkNotNullParameter(module, "module");
        e.f2882a.getClass();
        f0 f0VarB = b.b(e.f2884c, module.p().j(xd.p.a.f37513u));
        return (f0VarB == null || (type = f0VarB.getType()) == null) ? p093fe.i.c(ErrorTypeKind.UNMAPPED_ANNOTATION_TARGET_TYPE, new String[0]) : type;
    }
}
