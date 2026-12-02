package j$.util.stream;

import j$.util.Objects;
import java.util.function.Consumer;
import java.util.function.LongConsumer;

/* loaded from: classes2.dex */
public final class o7 extends b7 implements j$.util.c1 {
    @Override // j$.util.i1
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        j$.util.c.c(this, consumer);
    }

    @Override // j$.util.i1
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return j$.util.c.j(this, consumer);
    }

    @Override // j$.util.stream.b7
    public final b7 e(j$.util.i1 i1Var) {
        return new b7(this.f12558b, i1Var, this.f12557a);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [j$.util.stream.t6, java.lang.Object, j$.util.stream.c, java.util.function.LongConsumer] */
    @Override // j$.util.stream.b7
    public final void d() {
        ?? t6Var = new t6();
        this.f12564h = t6Var;
        Objects.requireNonNull(t6Var);
        this.f12561e = this.f12558b.F0(new n7(t6Var, 1));
        this.f12562f = new j$.util.r(11, this);
    }

    @Override // j$.util.stream.b7, j$.util.i1
    public final j$.util.c1 trySplit() {
        return (j$.util.c1) super.trySplit();
    }

    @Override // j$.util.stream.b7, j$.util.i1
    public final j$.util.f1 trySplit() {
        return (j$.util.c1) super.trySplit();
    }

    @Override // j$.util.stream.b7, j$.util.i1
    public final j$.util.i1 trySplit() {
        return (j$.util.c1) super.trySplit();
    }

    @Override // j$.util.f1
    public final boolean tryAdvance(LongConsumer longConsumer) {
        long j6;
        Objects.requireNonNull(longConsumer);
        boolean a7 = a();
        if (a7) {
            r6 r6Var = (r6) this.f12564h;
            long j7 = this.f12563g;
            int r6 = r6Var.r(j7);
            if (r6Var.f12573c == 0 && r6 == 0) {
                j6 = ((long[]) r6Var.f12823e)[(int) j7];
            } else {
                j6 = ((long[][]) r6Var.f12824f)[r6][(int) (j7 - r6Var.f12574d[r6])];
            }
            longConsumer.accept(j6);
        }
        return a7;
    }

    @Override // j$.util.f1
    public final void forEachRemaining(LongConsumer longConsumer) {
        if (this.f12564h == null && !this.f12565i) {
            Objects.requireNonNull(longConsumer);
            c();
            Objects.requireNonNull(longConsumer);
            n7 n7Var = new n7(longConsumer, 0);
            this.f12558b.E0(this.f12560d, n7Var);
            this.f12565i = true;
            return;
        }
        do {
        } while (tryAdvance(longConsumer));
    }
}
