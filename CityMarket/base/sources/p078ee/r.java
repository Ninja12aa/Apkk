package p078ee;

import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.reflect.jvm.internal.impl.metadata.c;

/* JADX INFO: loaded from: classes3.dex */
public class r implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f27094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f27095b;

    public r(n nVar, c cVar) {
        this.f27094a = nVar;
        this.f27095b = cVar;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        n nVar = this.f27094a;
        return CollectionsKt.i0(nVar.f27066m.f16823a.f16806e.i(nVar.f27077x, this.f27095b));
    }
}
