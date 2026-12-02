package j$.util.stream;

import java.util.Deque;
import java.util.function.Consumer;

/* loaded from: classes2.dex */
public final class h3 extends i3 {
    @Override // j$.util.i1
    public final boolean tryAdvance(Consumer consumer) {
        e2 a7;
        if (!c()) {
            return false;
        }
        boolean tryAdvance = this.f12658d.tryAdvance(consumer);
        if (!tryAdvance) {
            if (this.f12657c == null && (a7 = i3.a(this.f12659e)) != null) {
                j$.util.i1 spliterator = a7.spliterator();
                this.f12658d = spliterator;
                return spliterator.tryAdvance(consumer);
            }
            this.f12655a = null;
        }
        return tryAdvance;
    }

    @Override // j$.util.i1
    public final void forEachRemaining(Consumer consumer) {
        if (this.f12655a == null) {
            return;
        }
        if (this.f12658d == null) {
            j$.util.i1 i1Var = this.f12657c;
            if (i1Var == null) {
                Deque b7 = b();
                while (true) {
                    e2 a7 = i3.a(b7);
                    if (a7 != null) {
                        a7.forEach(consumer);
                    } else {
                        this.f12655a = null;
                        return;
                    }
                }
            } else {
                i1Var.forEachRemaining(consumer);
                return;
            }
        }
        do {
        } while (tryAdvance(consumer));
    }
}
