package j$.util.stream;

import j$.util.Spliterator;
import java.util.Objects;
import java.util.function.LongConsumer;

/* loaded from: classes2.dex */
public final class K3 extends AbstractC1334w3 implements j$.util.B {
    @Override // j$.util.stream.AbstractC1334w3
    public final AbstractC1334w3 e(Spliterator spliterator) {
        return new AbstractC1334w3(this.f11314b, spliterator, this.f11313a);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [j$.util.stream.l3, j$.util.stream.n3, j$.util.stream.e] */
    @Override // j$.util.stream.AbstractC1334w3
    public final void d() {
        ?? abstractC1290n3 = new AbstractC1290n3();
        this.f11320h = abstractC1290n3;
        this.f11317e = this.f11314b.N(new J3((C1280l3) abstractC1290n3));
        this.f11318f = new F3(this, 2);
    }

    @Override // j$.util.stream.AbstractC1334w3, j$.util.Spliterator
    public final j$.util.B trySplit() {
        return (j$.util.B) super.trySplit();
    }

    @Override // j$.util.stream.AbstractC1334w3, j$.util.Spliterator
    public final j$.util.E trySplit() {
        return (j$.util.B) super.trySplit();
    }

    @Override // j$.util.stream.AbstractC1334w3, j$.util.Spliterator
    public final Spliterator trySplit() {
        return (j$.util.B) super.trySplit();
    }

    @Override // j$.util.E
    public final boolean tryAdvance(LongConsumer longConsumer) {
        long j;
        Objects.requireNonNull(longConsumer);
        boolean a6 = a();
        if (a6) {
            C1280l3 c1280l3 = (C1280l3) this.f11320h;
            long j6 = this.f11319g;
            int r6 = c1280l3.r(j6);
            if (c1280l3.f11146c == 0 && r6 == 0) {
                j = ((long[]) c1280l3.f11230e)[(int) j6];
            } else {
                j = ((long[][]) c1280l3.f11231f)[r6][(int) (j6 - c1280l3.f11147d[r6])];
            }
            longConsumer.accept(j);
        }
        return a6;
    }

    @Override // j$.util.B, j$.util.E
    public final void forEachRemaining(LongConsumer longConsumer) {
        if (this.f11320h == null && !this.f11321i) {
            Objects.requireNonNull(longConsumer);
            c();
            J3 j32 = new J3(longConsumer);
            this.f11314b.M(this.f11316d, j32);
            this.f11321i = true;
            return;
        }
        do {
        } while (tryAdvance(longConsumer));
    }
}
