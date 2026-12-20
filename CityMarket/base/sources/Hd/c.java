package Hd;

import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.Y;

/* JADX INFO: loaded from: classes3.dex */
public class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Id.k f2874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f2875b;

    public c(Id.k kVar, d dVar) {
        this.f2874a = kVar;
        this.f2875b = dVar;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        p174kotlin.reflect.j<Object>[] jVarArr = d.f2876f;
        Y yU = this.f2874a.f3236a.f3216o.p().j(this.f2875b.f2877a).u();
        Intrinsics.checkNotNullExpressionValue(yU, "getDefaultType(...)");
        return yU;
    }
}
