package j$.util.stream;

import j$.util.Objects;
import java.util.function.LongConsumer;

/* loaded from: classes2.dex */
public final class c1 extends f5 {

    /* renamed from: b, reason: collision with root package name */
    public boolean f12579b;

    /* renamed from: c, reason: collision with root package name */
    public final j$.util.o0 f12580c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d1 f12581d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(d1 d1Var, k5 k5Var) {
        super(k5Var);
        this.f12581d = d1Var;
        k5 k5Var2 = this.f12622a;
        Objects.requireNonNull(k5Var2);
        this.f12580c = new j$.util.o0(k5Var2, 1);
    }

    @Override // j$.util.stream.f5, j$.util.stream.k5
    public final void c(long j6) {
        this.f12622a.c(-1L);
    }

    @Override // j$.util.stream.j5, j$.util.stream.k5, java.util.function.LongConsumer
    public final void accept(long j6) {
        k1 k1Var = (k1) ((j$.util.r) this.f12581d.f12599t).apply(j6);
        if (k1Var != null) {
            try {
                boolean z6 = this.f12579b;
                j$.util.o0 o0Var = this.f12580c;
                if (!z6) {
                    k1Var.sequential().forEach(o0Var);
                } else {
                    j$.util.c1 spliterator = k1Var.sequential().spliterator();
                    while (!this.f12622a.e() && spliterator.tryAdvance((LongConsumer) o0Var)) {
                    }
                }
            } catch (Throwable th) {
                try {
                    k1Var.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (k1Var != null) {
            k1Var.close();
        }
    }

    @Override // j$.util.stream.f5, j$.util.stream.k5
    public final boolean e() {
        this.f12579b = true;
        return this.f12622a.e();
    }
}
