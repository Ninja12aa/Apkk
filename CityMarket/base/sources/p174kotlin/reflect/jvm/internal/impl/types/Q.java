package p174kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.checker.g;

/* JADX INFO: loaded from: classes3.dex */
public class Q implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p0 f32712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f32713b;

    public Q(p0 p0Var, List list, o0 o0Var, boolean z10) {
        this.f32712a = p0Var;
        this.f32713b = list;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        g refiner = (g) obj;
        T t10 = T.f32717a;
        Intrinsics.checkNotNullParameter(refiner, "refiner");
        T.f32717a.getClass();
        T.c(this.f32712a, refiner, this.f32713b);
        return null;
    }
}
