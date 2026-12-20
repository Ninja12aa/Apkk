package p174kotlin.reflect.jvm.internal.impl.renderer;

import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.Variance;
import p174kotlin.reflect.jvm.internal.impl.types.w0;

/* JADX INFO: loaded from: classes3.dex */
public class p implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f32551a;

    public p(t tVar) {
        this.f32551a = tVar;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        w0 it = (w0) obj;
        int i10 = t.f32555g;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.c()) {
            return "*";
        }
        P type = it.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        String strX = this.f32551a.X(type);
        if (it.a() == Variance.INVARIANT) {
            return strX;
        }
        return it.a() + ' ' + strX;
    }
}
