package p078ee;

import p174kotlin.collections.O;
import p174kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public class D implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y.b f27013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y f27014b;

    public D(y.b bVar, y yVar) {
        this.f27013a = bVar;
        this.f27014b = yVar;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        return O.f(this.f27013a.f27105b.keySet(), this.f27014b.p());
    }
}
