package w4;

import M1.C0153z;
import O2.RunnableC0225h0;
import androidx.lifecycle.EnumC0716n;
import androidx.lifecycle.F;
import androidx.lifecycle.InterfaceC0721t;
import b3.j;
import f5.C0984g;
import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import v2.v;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: w4.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1873c implements Closeable, InterfaceC0721t {

    /* renamed from: X, reason: collision with root package name */
    public static final C0153z f13989X = new C0153z("MobileVisionBase", "");

    /* renamed from: H, reason: collision with root package name */
    public final AtomicBoolean f13990H = new AtomicBoolean(false);

    /* renamed from: L, reason: collision with root package name */
    public final l3.e f13991L;

    /* renamed from: M, reason: collision with root package name */
    public final Q3.c f13992M;

    /* renamed from: Q, reason: collision with root package name */
    public final Executor f13993Q;

    public AbstractC1873c(u4.f fVar, Executor executor) {
        this.f13991L = fVar;
        Q3.c cVar = new Q3.c(24);
        this.f13992M = cVar;
        this.f13993Q = executor;
        ((AtomicInteger) fVar.f11504b).incrementAndGet();
        fVar.a(executor, CallableC1876f.f13996a, (Q3.c) cVar.f3867L).j(C1875e.f13994H);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, q4.InterfaceC1622a
    @F(EnumC0716n.ON_DESTROY)
    public synchronized void close() {
        boolean z3 = true;
        if (!this.f13990H.getAndSet(true)) {
            this.f13992M.m();
            l3.e eVar = this.f13991L;
            Executor executor = this.f13993Q;
            if (((AtomicInteger) eVar.f11504b).get() <= 0) {
                z3 = false;
            }
            v.j(z3);
            ((C0984g) eVar.f11503a).c(new RunnableC0225h0(eVar, 8, new j()), executor);
        }
    }
}
