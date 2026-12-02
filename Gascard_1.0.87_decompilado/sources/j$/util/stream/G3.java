package j$.util.stream;

import j$.util.InterfaceC1352v;
import j$.util.Spliterator;
import java.util.Objects;
import java.util.function.DoubleConsumer;

/* loaded from: classes2.dex */
public final class G3 extends AbstractC1334w3 implements InterfaceC1352v {
    @Override // j$.util.stream.AbstractC1334w3
    public final AbstractC1334w3 e(Spliterator spliterator) {
        return new AbstractC1334w3(this.f11314b, spliterator, this.f11313a);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [j$.util.stream.n3, j$.util.stream.h3, j$.util.stream.e] */
    @Override // j$.util.stream.AbstractC1334w3
    public final void d() {
        ?? abstractC1290n3 = new AbstractC1290n3();
        this.f11320h = abstractC1290n3;
        this.f11317e = this.f11314b.N(new E3((C1260h3) abstractC1290n3));
        this.f11318f = new F3(this, 0);
    }

    @Override // j$.util.stream.AbstractC1334w3, j$.util.Spliterator
    public final j$.util.E trySplit() {
        return (InterfaceC1352v) super.trySplit();
    }

    @Override // j$.util.stream.AbstractC1334w3, j$.util.Spliterator
    public final Spliterator trySplit() {
        return (InterfaceC1352v) super.trySplit();
    }

    @Override // j$.util.stream.AbstractC1334w3, j$.util.Spliterator
    public final InterfaceC1352v trySplit() {
        return (InterfaceC1352v) super.trySplit();
    }

    @Override // j$.util.E
    public final boolean tryAdvance(DoubleConsumer doubleConsumer) {
        double d6;
        Objects.requireNonNull(doubleConsumer);
        boolean a6 = a();
        if (a6) {
            C1260h3 c1260h3 = (C1260h3) this.f11320h;
            long j = this.f11319g;
            int r6 = c1260h3.r(j);
            if (c1260h3.f11146c == 0 && r6 == 0) {
                d6 = ((double[]) c1260h3.f11230e)[(int) j];
            } else {
                d6 = ((double[][]) c1260h3.f11231f)[r6][(int) (j - c1260h3.f11147d[r6])];
            }
            doubleConsumer.accept(d6);
        }
        return a6;
    }

    @Override // j$.util.InterfaceC1352v, j$.util.E
    public final void forEachRemaining(DoubleConsumer doubleConsumer) {
        if (this.f11320h == null && !this.f11321i) {
            Objects.requireNonNull(doubleConsumer);
            c();
            E3 e32 = new E3(doubleConsumer);
            this.f11314b.M(this.f11316d, e32);
            this.f11321i = true;
            return;
        }
        do {
        } while (tryAdvance(doubleConsumer));
    }
}
