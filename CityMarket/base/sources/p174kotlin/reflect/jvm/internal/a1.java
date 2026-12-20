package p174kotlin.reflect.jvm.internal;

import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p394yd.f0;

/* JADX INFO: loaded from: classes3.dex */
public class a1 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a1 f31394a = new a1();

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        c1 c1Var = c1.f31399a;
        P type = ((f0) obj).getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        c1.f31399a.getClass();
        return c1.d(type);
    }
}
