package p174kotlin.reflect.jvm.internal.impl.renderer;

import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.P;

/* JADX INFO: loaded from: classes3.dex */
public class r implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f32553a;

    public r(t tVar) {
        this.f32553a = tVar;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        P p10 = (P) obj;
        int i10 = t.f32555g;
        Intrinsics.c(p10);
        return this.f32553a.X(p10);
    }
}
