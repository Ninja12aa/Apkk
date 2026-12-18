package x5;

import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class i0 extends f {

    /* renamed from: b, reason: collision with root package name */
    private final Function1 f15481b;

    public i0(Function1 function1) {
        this.f15481b = function1;
    }

    @Override // x5.g
    public void a(Throwable th) {
        this.f15481b.invoke(th);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Throwable) obj);
        return g5.r.f11911a;
    }

    public String toString() {
        return "InvokeOnCancel[" + v.a(this.f15481b) + '@' + v.b(this) + ']';
    }
}
