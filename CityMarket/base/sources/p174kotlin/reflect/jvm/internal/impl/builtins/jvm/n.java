package p174kotlin.reflect.jvm.internal.impl.builtins.jvm;

import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.Y;

/* JADX INFO: loaded from: classes3.dex */
public class n implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JvmBuiltInsCustomizer f31557a;

    public n(JvmBuiltInsCustomizer jvmBuiltInsCustomizer) {
        this.f31557a = jvmBuiltInsCustomizer;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        Y yE = this.f31557a.f31505a.p().e();
        Intrinsics.checkNotNullExpressionValue(yE, "getAnyType(...)");
        return yE;
    }
}
