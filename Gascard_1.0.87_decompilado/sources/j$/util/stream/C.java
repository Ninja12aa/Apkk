package j$.util.stream;

import j$.util.C1210h;
import j$.util.InterfaceC1352v;
import java.util.Objects;
import java.util.function.DoubleConsumer;
import java.util.function.DoubleFunction;

/* loaded from: classes2.dex */
public final class C extends AbstractC1333w2 {

    /* renamed from: b, reason: collision with root package name */
    public boolean f10914b;

    /* renamed from: c, reason: collision with root package name */
    public final C1210h f10915c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1345z f10916d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(C1345z c1345z, D2 d22) {
        super(d22);
        this.f10916d = c1345z;
        D2 d23 = this.f11312a;
        Objects.requireNonNull(d23);
        this.f10915c = new C1210h(d23);
    }

    @Override // j$.util.stream.AbstractC1333w2, j$.util.stream.D2
    public final void f(long j) {
        this.f11312a.f(-1L);
    }

    @Override // j$.util.stream.A2, j$.util.stream.D2, java.util.function.DoubleConsumer
    public final void accept(double d6) {
        K k6 = (K) ((DoubleFunction) this.f10916d.f11341t).apply(d6);
        if (k6 != null) {
            try {
                if (!this.f10914b) {
                    k6.sequential().forEach(this.f10915c);
                } else {
                    InterfaceC1352v spliterator = k6.sequential().spliterator();
                    while (!this.f11312a.h() && spliterator.tryAdvance((DoubleConsumer) this.f10915c)) {
                    }
                }
            } catch (Throwable th) {
                try {
                    k6.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (k6 != null) {
            k6.close();
        }
    }

    @Override // j$.util.stream.AbstractC1333w2, j$.util.stream.D2
    public final boolean h() {
        this.f10914b = true;
        return this.f11312a.h();
    }
}
