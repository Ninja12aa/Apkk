package j$.util.stream;

import java.util.Deque;
import java.util.function.DoubleConsumer;
import java.util.function.IntConsumer;
import java.util.function.LongConsumer;

/* loaded from: classes2.dex */
public abstract class g3 extends i3 implements j$.util.f1 {
    @Override // j$.util.f1
    public final boolean tryAdvance(Object obj) {
        d2 d2Var;
        if (!c()) {
            return false;
        }
        boolean tryAdvance = ((j$.util.f1) this.f12658d).tryAdvance(obj);
        if (!tryAdvance) {
            if (this.f12657c == null && (d2Var = (d2) i3.a(this.f12659e)) != null) {
                j$.util.f1 spliterator = d2Var.spliterator();
                this.f12658d = spliterator;
                return spliterator.tryAdvance(obj);
            }
            this.f12655a = null;
        }
        return tryAdvance;
    }

    @Override // j$.util.f1
    public final void forEachRemaining(Object obj) {
        if (this.f12655a == null) {
            return;
        }
        if (this.f12658d == null) {
            j$.util.i1 i1Var = this.f12657c;
            if (i1Var == null) {
                Deque b7 = b();
                while (true) {
                    d2 d2Var = (d2) i3.a(b7);
                    if (d2Var != null) {
                        d2Var.g(obj);
                    } else {
                        this.f12655a = null;
                        return;
                    }
                }
            } else {
                ((j$.util.f1) i1Var).forEachRemaining(obj);
                return;
            }
        }
        do {
        } while (tryAdvance(obj));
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
