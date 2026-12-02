package j$.util.stream;

import j$.util.Spliterator;
import java.util.Objects;
import java.util.function.Consumer;

/* loaded from: classes2.dex */
public final class Z3 extends AbstractC1334w3 {
    @Override // j$.util.stream.AbstractC1334w3
    public final AbstractC1334w3 e(Spliterator spliterator) {
        return new AbstractC1334w3(this.f11314b, spliterator, this.f11313a);
    }

    @Override // j$.util.stream.AbstractC1334w3
    public final void d() {
        C1295o3 c1295o3 = new C1295o3();
        this.f11320h = c1295o3;
        this.f11317e = this.f11314b.N(new Y3(c1295o3));
        this.f11318f = new F3(this, 3);
    }

    @Override // j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        Object obj;
        Objects.requireNonNull(consumer);
        boolean a6 = a();
        if (!a6) {
            return a6;
        }
        C1295o3 c1295o3 = (C1295o3) this.f11320h;
        long j = this.f11319g;
        if (c1295o3.f11146c != 0) {
            if (j >= c1295o3.count()) {
                throw new IndexOutOfBoundsException(Long.toString(j));
            }
            for (int i6 = 0; i6 <= c1295o3.f11146c; i6++) {
                long j6 = c1295o3.f11147d[i6];
                Object[] objArr = c1295o3.f11238f[i6];
                if (j < objArr.length + j6) {
                    obj = objArr[(int) (j - j6)];
                }
            }
            throw new IndexOutOfBoundsException(Long.toString(j));
        }
        if (j < c1295o3.f11145b) {
            obj = c1295o3.f11237e[(int) j];
        } else {
            throw new IndexOutOfBoundsException(Long.toString(j));
        }
        consumer.accept(obj);
        return a6;
    }

    @Override // j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        if (this.f11320h == null && !this.f11321i) {
            Objects.requireNonNull(consumer);
            c();
            Y3 y32 = new Y3(consumer);
            this.f11314b.M(this.f11316d, y32);
            this.f11321i = true;
            return;
        }
        do {
        } while (tryAdvance(consumer));
    }
}
