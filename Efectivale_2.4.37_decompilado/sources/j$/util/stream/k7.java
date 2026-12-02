package j$.util.stream;

import j$.util.Objects;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;

/* loaded from: classes2.dex */
public final class k7 extends b7 implements j$.util.w0 {
    @Override // j$.util.i1
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        j$.util.c.a(this, consumer);
    }

    @Override // j$.util.i1
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return j$.util.c.h(this, consumer);
    }

    @Override // j$.util.stream.b7
    public final b7 e(j$.util.i1 i1Var) {
        return new b7(this.f12558b, i1Var, this.f12557a);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [j$.util.stream.t6, java.lang.Object, j$.util.stream.c, java.util.function.DoubleConsumer] */
    @Override // j$.util.stream.b7
    public final void d() {
        ?? t6Var = new t6();
        this.f12564h = t6Var;
        Objects.requireNonNull(t6Var);
        this.f12561e = this.f12558b.F0(new j7(t6Var, 1));
        this.f12562f = new j$.util.r(9, this);
    }

    @Override // j$.util.stream.b7, j$.util.i1
    public final j$.util.f1 trySplit() {
        return (j$.util.w0) super.trySplit();
    }

    @Override // j$.util.stream.b7, j$.util.i1
    public final j$.util.i1 trySplit() {
        return (j$.util.w0) super.trySplit();
    }

    @Override // j$.util.stream.b7, j$.util.i1
    public final j$.util.w0 trySplit() {
        return (j$.util.w0) super.trySplit();
    }

    @Override // j$.util.f1
    public final boolean tryAdvance(DoubleConsumer doubleConsumer) {
        double d6;
        Objects.requireNonNull(doubleConsumer);
        boolean a7 = a();
        if (a7) {
            n6 n6Var = (n6) this.f12564h;
            long j6 = this.f12563g;
            int r6 = n6Var.r(j6);
            if (n6Var.f12573c == 0 && r6 == 0) {
                d6 = ((double[]) n6Var.f12823e)[(int) j6];
            } else {
                d6 = ((double[][]) n6Var.f12824f)[r6][(int) (j6 - n6Var.f12574d[r6])];
            }
            doubleConsumer.accept(d6);
        }
        return a7;
    }

    @Override // j$.util.f1
    public final void forEachRemaining(DoubleConsumer doubleConsumer) {
        if (this.f12564h == null && !this.f12565i) {
            Objects.requireNonNull(doubleConsumer);
            c();
            Objects.requireNonNull(doubleConsumer);
            j7 j7Var = new j7(doubleConsumer, 0);
            this.f12558b.E0(this.f12560d, j7Var);
            this.f12565i = true;
            return;
        }
        do {
        } while (tryAdvance(doubleConsumer));
    }
}
