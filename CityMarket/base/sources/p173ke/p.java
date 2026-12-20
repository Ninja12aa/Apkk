package p173ke;

import java.util.List;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.e;
import p394yd.f0;

/* JADX INFO: loaded from: classes3.dex */
public class p implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f31136a = new p();

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        e Checks = (e) obj;
        s sVar = s.f31139a;
        Intrinsics.checkNotNullParameter(Checks, "$this$Checks");
        List<f0> listH = Checks.h();
        Intrinsics.checkNotNullExpressionValue(listH, "getValueParameters(...)");
        f0 f0Var = (f0) CollectionsKt.Q(listH);
        if (f0Var == null || Wd.e.a(f0Var) || f0Var.k0() != null) {
            return "last parameter should not have a default value or be a vararg";
        }
        return null;
    }
}
