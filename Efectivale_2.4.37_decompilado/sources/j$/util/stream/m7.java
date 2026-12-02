package j$.util.stream;

import j$.util.Objects;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* loaded from: classes2.dex */
public final class m7 extends b7 implements j$.util.z0 {
    @Override // j$.util.i1
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        j$.util.c.b(this, consumer);
    }

    @Override // j$.util.i1
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return j$.util.c.i(this, consumer);
    }

    @Override // j$.util.stream.b7
    public final b7 e(j$.util.i1 i1Var) {
        return new b7(this.f12558b, i1Var, this.f12557a);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [j$.util.stream.t6, java.util.function.IntConsumer, java.lang.Object, j$.util.stream.c] */
    @Override // j$.util.stream.b7
    public final void d() {
        ?? t6Var = new t6();
        this.f12564h = t6Var;
        Objects.requireNonNull(t6Var);
        this.f12561e = this.f12558b.F0(new l7(t6Var, 1));
        this.f12562f = new j$.util.r(10, this);
    }

    @Override // j$.util.stream.b7, j$.util.i1
    public final j$.util.f1 trySplit() {
        return (j$.util.z0) super.trySplit();
    }

    @Override // j$.util.stream.b7, j$.util.i1
    public final j$.util.i1 trySplit() {
        return (j$.util.z0) super.trySplit();
    }

    @Override // j$.util.stream.b7, j$.util.i1
    public final j$.util.z0 trySplit() {
        return (j$.util.z0) super.trySplit();
    }

    @Override // j$.util.f1
    public final boolean tryAdvance(IntConsumer intConsumer) {
        int i6;
        Objects.requireNonNull(intConsumer);
        boolean a7 = a();
        if (a7) {
            p6 p6Var = (p6) this.f12564h;
            long j6 = this.f12563g;
            int r6 = p6Var.r(j6);
            if (p6Var.f12573c == 0 && r6 == 0) {
                i6 = ((int[]) p6Var.f12823e)[(int) j6];
            } else {
                i6 = ((int[][]) p6Var.f12824f)[r6][(int) (j6 - p6Var.f12574d[r6])];
            }
            intConsumer.accept(i6);
        }
        return a7;
    }

    @Override // j$.util.f1
    public final void forEachRemaining(IntConsumer intConsumer) {
        if (this.f12564h == null && !this.f12565i) {
            Objects.requireNonNull(intConsumer);
            c();
            Objects.requireNonNull(intConsumer);
            l7 l7Var = new l7(intConsumer, 0);
            this.f12558b.E0(this.f12560d, l7Var);
            this.f12565i = true;
            return;
        }
        do {
        } while (tryAdvance(intConsumer));
    }
}
