package j$.util.stream;

import j$.util.Objects;
import java.util.Comparator;
import java.util.function.DoubleConsumer;
import java.util.function.IntConsumer;
import java.util.function.LongConsumer;

/* loaded from: classes2.dex */
public abstract class y7 extends b8 implements j$.util.f1 {
    public abstract void g(Object obj);

    @Override // j$.util.i1
    public final /* synthetic */ long getExactSizeIfKnown() {
        return j$.util.c.d(this);
    }

    @Override // j$.util.i1
    public final /* synthetic */ boolean hasCharacteristics(int i6) {
        return j$.util.c.e(this, i6);
    }

    public abstract f7 j(int i6);

    @Override // j$.util.i1
    public final Comparator getComparator() {
        throw new IllegalStateException();
    }

    @Override // j$.util.f1
    public final boolean tryAdvance(Object obj) {
        Objects.requireNonNull(obj);
        while (f() != a8.NO_MORE && ((j$.util.f1) this.f12566a).tryAdvance(this)) {
            if (a(1L) == 1) {
                g(obj);
                return true;
            }
        }
        return false;
    }

    @Override // j$.util.f1
    public final void forEachRemaining(Object obj) {
        Objects.requireNonNull(obj);
        f7 f7Var = null;
        while (true) {
            a8 f6 = f();
            if (f6 == a8.NO_MORE) {
                return;
            }
            a8 a8Var = a8.MAYBE_MORE;
            j$.util.i1 i1Var = this.f12566a;
            if (f6 == a8Var) {
                int i6 = this.f12568c;
                if (f7Var == null) {
                    f7Var = j(i6);
                } else {
                    f7Var.f12625b = 0;
                }
                long j6 = 0;
                while (((j$.util.f1) i1Var).tryAdvance(f7Var)) {
                    j6++;
                    if (j6 >= i6) {
                        break;
                    }
                }
                if (j6 == 0) {
                    return;
                } else {
                    f7Var.a(obj, a(j6));
                }
            } else {
                ((j$.util.f1) i1Var).forEachRemaining(obj);
                return;
            }
        }
    }

    public /* bridge */ /* synthetic */ void forEachRemaining(IntConsumer intConsumer) {
        forEachRemaining((Object) intConsumer);
    }

    public /* bridge */ /* synthetic */ boolean tryAdvance(IntConsumer intConsumer) {
        return tryAdvance((Object) intConsumer);
    }

    public /* bridge */ /* synthetic */ void forEachRemaining(LongConsumer longConsumer) {
        forEachRemaining((Object) longConsumer);
    }

    public /* bridge */ /* synthetic */ boolean tryAdvance(LongConsumer longConsumer) {
        return tryAdvance((Object) longConsumer);
    }

    public /* bridge */ /* synthetic */ void forEachRemaining(DoubleConsumer doubleConsumer) {
        forEachRemaining((Object) doubleConsumer);
    }

    public /* bridge */ /* synthetic */ boolean tryAdvance(DoubleConsumer doubleConsumer) {
        return tryAdvance((Object) doubleConsumer);
    }
}
