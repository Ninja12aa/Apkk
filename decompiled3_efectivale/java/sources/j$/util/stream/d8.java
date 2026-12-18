package j$.util.stream;

import j$.util.Objects;
import java.util.function.Consumer;

/* loaded from: classes2.dex */
public final class d8 extends b7 {
    @Override // j$.util.stream.b7
    public final b7 e(j$.util.i1 i1Var) {
        return new b7(this.f12555b, i1Var, this.f12554a);
    }

    @Override // j$.util.stream.b7
    public final void d() {
        u6 u6Var = new u6();
        this.f12561h = u6Var;
        Objects.requireNonNull(u6Var);
        this.f12558e = this.f12555b.F0(new c8(u6Var, 0));
        this.f12559f = new j$.util.r(12, this);
    }

    @Override // j$.util.i1
    public final boolean tryAdvance(Consumer consumer) {
        Object obj;
        Objects.requireNonNull(consumer);
        boolean a7 = a();
        if (!a7) {
            return a7;
        }
        u6 u6Var = (u6) this.f12561h;
        long j6 = this.f12560g;
        if (u6Var.f12570c != 0) {
            if (j6 >= u6Var.count()) {
                throw new IndexOutOfBoundsException(Long.toString(j6));
            }
            for (int i6 = 0; i6 <= u6Var.f12570c; i6++) {
                long j7 = u6Var.f12571d[i6];
                Object[] objArr = u6Var.f12845f[i6];
                if (j6 < objArr.length + j7) {
                    obj = objArr[(int) (j6 - j7)];
                }
            }
            throw new IndexOutOfBoundsException(Long.toString(j6));
        }
        if (j6 < u6Var.f12569b) {
            obj = u6Var.f12844e[(int) j6];
        } else {
            throw new IndexOutOfBoundsException(Long.toString(j6));
        }
        consumer.n(obj);
        return a7;
    }

    @Override // j$.util.i1
    public final void forEachRemaining(Consumer consumer) {
        if (this.f12561h == null && !this.f12562i) {
            Objects.requireNonNull(consumer);
            c();
            Objects.requireNonNull(consumer);
            c8 c8Var = new c8(consumer, 1);
            this.f12555b.E0(this.f12557d, c8Var);
            this.f12562i = true;
            return;
        }
        do {
        } while (tryAdvance(consumer));
    }
}
