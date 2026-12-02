package j$.util.stream;

import j$.util.C1214l;
import java.util.Objects;
import java.util.function.IntConsumer;
import java.util.function.IntFunction;

/* renamed from: j$.util.stream.h0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1257h0 extends AbstractC1338x2 {

    /* renamed from: b, reason: collision with root package name */
    public boolean f11189b;

    /* renamed from: c, reason: collision with root package name */
    public final C1214l f11190c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ A f11191d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1257h0(A a6, D2 d22) {
        super(d22);
        this.f11191d = a6;
        D2 d23 = this.f11327a;
        Objects.requireNonNull(d23);
        this.f11190c = new C1214l(d23);
    }

    @Override // j$.util.stream.AbstractC1338x2, j$.util.stream.D2
    public final void f(long j) {
        this.f11327a.f(-1L);
    }

    @Override // j$.util.stream.B2, j$.util.stream.D2, java.util.function.IntConsumer
    public final void accept(int i6) {
        IntStream intStream = (IntStream) ((IntFunction) this.f11191d.f10903t).apply(i6);
        if (intStream != null) {
            try {
                if (!this.f11189b) {
                    intStream.sequential().forEach(this.f11190c);
                } else {
                    j$.util.y spliterator = intStream.sequential().spliterator();
                    while (!this.f11327a.h() && spliterator.tryAdvance((IntConsumer) this.f11190c)) {
                    }
                }
            } catch (Throwable th) {
                try {
                    intStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (intStream != null) {
            intStream.close();
        }
    }

    @Override // j$.util.stream.AbstractC1338x2, j$.util.stream.D2
    public final boolean h() {
        this.f11189b = true;
        return this.f11327a.h();
    }
}
