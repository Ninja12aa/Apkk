package j$.util.stream;

import j$.util.Objects;
import java.util.function.IntConsumer;

/* loaded from: classes2.dex */
public final class v0 extends e5 {

    /* renamed from: b, reason: collision with root package name */
    public boolean f12856b;

    /* renamed from: c, reason: collision with root package name */
    public final j$.util.k0 f12857c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t0 f12858d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(t0 t0Var, k5 k5Var) {
        super(k5Var);
        this.f12858d = t0Var;
        k5 k5Var2 = this.f12610a;
        Objects.requireNonNull(k5Var2);
        this.f12857c = new j$.util.k0(k5Var2, 1);
    }

    @Override // j$.util.stream.e5, j$.util.stream.k5
    public final void c(long j6) {
        this.f12610a.c(-1L);
    }

    @Override // j$.util.stream.i5, j$.util.stream.k5
    public final void accept(int i6) {
        IntStream intStream = (IntStream) ((k0) this.f12858d.f12817t).apply(i6);
        if (intStream != null) {
            try {
                boolean z6 = this.f12856b;
                j$.util.k0 k0Var = this.f12857c;
                if (!z6) {
                    intStream.sequential().forEach(k0Var);
                } else {
                    j$.util.z0 spliterator = intStream.sequential().spliterator();
                    while (!this.f12610a.e() && spliterator.tryAdvance((IntConsumer) k0Var)) {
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

    @Override // j$.util.stream.e5, j$.util.stream.k5
    public final boolean e() {
        this.f12856b = true;
        return this.f12610a.e();
    }
}
