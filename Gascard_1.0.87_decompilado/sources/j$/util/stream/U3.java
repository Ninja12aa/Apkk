package j$.util.stream;

import j$.util.Spliterator;
import java.util.Objects;
import java.util.function.DoubleConsumer;
import java.util.function.IntConsumer;
import java.util.function.LongConsumer;

/* loaded from: classes2.dex */
public abstract class U3 extends X3 implements j$.util.E {
    public abstract void d(Object obj);

    public abstract A3 e(int i6);

    @Override // j$.util.E
    public final boolean tryAdvance(Object obj) {
        Objects.requireNonNull(obj);
        while (c() != W3.NO_MORE && ((j$.util.E) this.f11069a).tryAdvance(this)) {
            if (a(1L) == 1) {
                d(obj);
                return true;
            }
        }
        return false;
    }

    @Override // j$.util.E
    public final void forEachRemaining(Object obj) {
        Objects.requireNonNull(obj);
        A3 a32 = null;
        while (true) {
            W3 c6 = c();
            if (c6 == W3.NO_MORE) {
                return;
            }
            W3 w32 = W3.MAYBE_MORE;
            Spliterator spliterator = this.f11069a;
            if (c6 == w32) {
                int i6 = this.f11071c;
                if (a32 == null) {
                    a32 = e(i6);
                } else {
                    a32.f10905b = 0;
                }
                long j = 0;
                while (((j$.util.E) spliterator).tryAdvance(a32)) {
                    j++;
                    if (j >= i6) {
                        break;
                    }
                }
                if (j == 0) {
                    return;
                } else {
                    a32.a(obj, a(j));
                }
            } else {
                ((j$.util.E) spliterator).forEachRemaining(obj);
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
