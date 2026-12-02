package j$.util.stream;

import j$.util.Spliterator;
import java.util.Objects;
import java.util.function.IntConsumer;

/* loaded from: classes2.dex */
public final class I3 extends AbstractC1334w3 implements j$.util.y {
    @Override // j$.util.stream.AbstractC1334w3
    public final AbstractC1334w3 e(Spliterator spliterator) {
        return new AbstractC1334w3(this.f11314b, spliterator, this.f11313a);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [j$.util.stream.j3, j$.util.stream.n3, j$.util.stream.e] */
    @Override // j$.util.stream.AbstractC1334w3
    public final void d() {
        ?? abstractC1290n3 = new AbstractC1290n3();
        this.f11320h = abstractC1290n3;
        this.f11317e = this.f11314b.N(new H3((C1270j3) abstractC1290n3));
        this.f11318f = new F3(this, 1);
    }

    @Override // j$.util.stream.AbstractC1334w3, j$.util.Spliterator
    public final j$.util.E trySplit() {
        return (j$.util.y) super.trySplit();
    }

    @Override // j$.util.stream.AbstractC1334w3, j$.util.Spliterator
    public final Spliterator trySplit() {
        return (j$.util.y) super.trySplit();
    }

    @Override // j$.util.stream.AbstractC1334w3, j$.util.Spliterator
    public final j$.util.y trySplit() {
        return (j$.util.y) super.trySplit();
    }

    @Override // j$.util.E
    public final boolean tryAdvance(IntConsumer intConsumer) {
        int i6;
        Objects.requireNonNull(intConsumer);
        boolean a6 = a();
        if (a6) {
            C1270j3 c1270j3 = (C1270j3) this.f11320h;
            long j = this.f11319g;
            int r6 = c1270j3.r(j);
            if (c1270j3.f11146c == 0 && r6 == 0) {
                i6 = ((int[]) c1270j3.f11230e)[(int) j];
            } else {
                i6 = ((int[][]) c1270j3.f11231f)[r6][(int) (j - c1270j3.f11147d[r6])];
            }
            intConsumer.accept(i6);
        }
        return a6;
    }

    @Override // j$.util.y, j$.util.E
    public final void forEachRemaining(IntConsumer intConsumer) {
        if (this.f11320h == null && !this.f11321i) {
            Objects.requireNonNull(intConsumer);
            c();
            H3 h32 = new H3(intConsumer);
            this.f11314b.M(this.f11316d, h32);
            this.f11321i = true;
            return;
        }
        do {
        } while (tryAdvance(intConsumer));
    }
}
