package p078ee;

import p174kotlin.collections.O;
import p174kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public class C implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y.b f27011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y f27012b;

    public C(y.b bVar, y yVar) {
        this.f27011a = bVar;
        this.f27012b = yVar;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        return O.f(this.f27011a.f27104a.keySet(), this.f27012b.o());
    }
}
