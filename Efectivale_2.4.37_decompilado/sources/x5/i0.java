package x5;

import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class i0 extends f {

    /* renamed from: b, reason: collision with root package name */
    private final Function1 f15495b;

    public i0(Function1 function1) {
        this.f15495b = function1;
    }

    @Override // x5.g
    public void a(Throwable th) {
        this.f15495b.invoke(th);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Throwable) obj);
        return g5.r.f11914a;
    }

    public String toString() {
        return "InvokeOnCancel[" + v.a(this.f15495b) + '@' + v.b(this) + ']';
    }
}
