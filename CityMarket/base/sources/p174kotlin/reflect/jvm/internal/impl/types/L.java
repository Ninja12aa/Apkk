package p174kotlin.reflect.jvm.internal.impl.types;

import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public class L implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f32704a;

    public L(Function1 function1) {
        this.f32704a = function1;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        P p10 = (P) obj;
        Intrinsics.c(p10);
        return this.f32704a.invoke(p10).toString();
    }
}
