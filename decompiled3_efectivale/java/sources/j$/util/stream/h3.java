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
        boolean tryAdvance = this.f12655d.tryAdvance(consumer);
        if (!tryAdvance) {
            if (this.f12654c == null && (a7 = i3.a(this.f12656e)) != null) {
                j$.util.i1 spliterator = a7.spliterator();
                this.f12655d = spliterator;
                return spliterator.tryAdvance(consumer);
            }
            this.f12652a = null;
        }
        return tryAdvance;
    }

    @Override // j$.util.i1
    public final void forEachRemaining(Consumer consumer) {
        if (this.f12652a == null) {
            return;
        }
        if (this.f12655d == null) {
            j$.util.i1 i1Var = this.f12654c;
            if (i1Var == null) {
                Deque b7 = b();
                while (true) {
                    e2 a7 = i3.a(b7);
                    if (a7 != null) {
                        a7.forEach(consumer);
                    } else {
                        this.f12652a = null;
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
