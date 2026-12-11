package c5;

import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class e0 extends I4.a implements U {

    /* renamed from: T, reason: collision with root package name */
    public static final e0 f6605T = new e0(C0764s.f6636T);

    @Override // c5.U
    public final boolean a() {
        return true;
    }

    @Override // c5.U
    public final InterfaceC0757k i(c0 c0Var) {
        return f0.f6606S;
    }

    @Override // c5.U
    public final boolean isCancelled() {
        return false;
    }

    @Override // c5.U
    public final F k(boolean z2, boolean z6, X x6) {
        return f0.f6606S;
    }

    @Override // c5.U
    public final CancellationException n() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // c5.U
    public final boolean start() {
        return false;
    }

    public final String toString() {
        return "NonCancellable";
    }

    @Override // c5.U
    public final F u(R4.l lVar) {
        return f0.f6606S;
    }

    @Override // c5.U
    public final void c(CancellationException cancellationException) {
    }
}
