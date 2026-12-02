package j$.util.stream;

import j$.util.C1218p;
import java.util.Objects;
import java.util.function.LongConsumer;
import java.util.function.LongFunction;

/* renamed from: j$.util.stream.u0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1321u0 extends AbstractC1343y2 {

    /* renamed from: b, reason: collision with root package name */
    public boolean f11279b;

    /* renamed from: c, reason: collision with root package name */
    public final C1218p f11280c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ B f11281d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1321u0(B b6, D2 d22) {
        super(d22);
        this.f11281d = b6;
        D2 d23 = this.f11336a;
        Objects.requireNonNull(d23);
        this.f11280c = new C1218p(d23);
    }

    @Override // j$.util.stream.AbstractC1343y2, j$.util.stream.D2
    public final void f(long j) {
        this.f11336a.f(-1L);
    }

    @Override // j$.util.stream.C2, j$.util.stream.D2, java.util.function.LongConsumer
    public final void accept(long j) {
        B0 b02 = (B0) ((LongFunction) this.f11281d.f10907t).apply(j);
        if (b02 != null) {
            try {
                if (!this.f11279b) {
                    b02.sequential().forEach(this.f11280c);
                } else {
                    j$.util.B spliterator = b02.sequential().spliterator();
                    while (!this.f11336a.h() && spliterator.tryAdvance((LongConsumer) this.f11280c)) {
                    }
                }
            } catch (Throwable th) {
                try {
                    b02.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (b02 != null) {
            b02.close();
        }
    }

    @Override // j$.util.stream.AbstractC1343y2, j$.util.stream.D2
    public final boolean h() {
        this.f11279b = true;
        return this.f11336a.h();
    }
}
