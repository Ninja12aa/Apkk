package P5;

import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d0 extends v5.a implements S {

    /* renamed from: L, reason: collision with root package name */
    public static final d0 f3787L = new v5.a(C0598s.f3816L);

    @Override // P5.S
    public final CancellationException C() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // P5.S
    public final F L(boolean z3, boolean z4, V v6) {
        return e0.f3788a;
    }

    @Override // P5.S
    public final boolean a() {
        return true;
    }

    @Override // P5.S
    public final F o(Function1 function1) {
        return e0.f3788a;
    }

    @Override // P5.S
    public final InterfaceC0590j q(a0 a0Var) {
        return e0.f3788a;
    }

    @Override // P5.S
    public final boolean start() {
        return false;
    }

    public final String toString() {
        return "NonCancellable";
    }

    @Override // P5.S
    public final void b(CancellationException cancellationException) {
    }
}
