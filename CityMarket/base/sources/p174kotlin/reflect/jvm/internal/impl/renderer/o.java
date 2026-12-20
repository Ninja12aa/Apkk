package p174kotlin.reflect.jvm.internal.impl.renderer;

import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.i0;

/* JADX INFO: loaded from: classes3.dex */
public class o implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f32550a = new o();

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        P it = (P) obj;
        int i10 = t.f32555g;
        Intrinsics.checkNotNullParameter(it, "it");
        return it instanceof i0 ? ((i0) it).f32788b : it;
    }
}
