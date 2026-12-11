package D;

import B.RunnableC0008c;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class T implements InterfaceC0107t0 {

    /* renamed from: T, reason: collision with root package name */
    public static final T f986T = new T(null);

    /* renamed from: S, reason: collision with root package name */
    public final H.n f987S;

    public T(Object obj) {
        this.f987S = H.l.e(obj);
    }

    @Override // D.InterfaceC0107t0
    public final void a(Executor executor, InterfaceC0105s0 interfaceC0105s0) {
        this.f987S.addListener(new RunnableC0008c(11, this, interfaceC0105s0), executor);
    }

    @Override // D.InterfaceC0107t0
    public final ListenableFuture c() {
        return this.f987S;
    }

    @Override // D.InterfaceC0107t0
    public final void k(InterfaceC0105s0 interfaceC0105s0) {
    }
}
