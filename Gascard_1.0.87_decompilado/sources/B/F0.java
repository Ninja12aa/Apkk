package B;

import d3.InterfaceFutureC0908a;
import java.util.concurrent.CancellationException;
import m0.AbstractC1394c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class F0 implements K.c {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ InterfaceFutureC0908a f117H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ a0.i f118L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ String f119M;

    public F0(InterfaceFutureC0908a interfaceFutureC0908a, a0.i iVar, String str) {
        this.f117H = interfaceFutureC0908a;
        this.f118L = iVar;
        this.f119M = str;
    }

    @Override // K.c
    public final void C(Throwable th) {
        boolean z3 = th instanceof CancellationException;
        a0.i iVar = this.f118L;
        if (z3) {
            AbstractC1394c.f(null, iVar.b(new RuntimeException(AbstractC0025m0.o(new StringBuilder(), this.f119M, " cancelled."), th)));
        } else {
            iVar.a(null);
        }
    }

    @Override // K.c, b3.f
    public final void c(Object obj) {
        K.i.e(this.f117H, this.f118L);
    }
}
