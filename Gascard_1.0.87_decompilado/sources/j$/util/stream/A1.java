package j$.util.stream;

import j$.util.Spliterator;
import java.util.Deque;
import java.util.function.Consumer;

/* loaded from: classes2.dex */
public final class A1 extends B1 {
    @Override // j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        W0 a6;
        if (!c()) {
            return false;
        }
        boolean tryAdvance = this.f10911d.tryAdvance(consumer);
        if (!tryAdvance) {
            if (this.f10910c == null && (a6 = B1.a(this.f10912e)) != null) {
                Spliterator spliterator = a6.spliterator();
                this.f10911d = spliterator;
                return spliterator.tryAdvance(consumer);
            }
            this.f10908a = null;
        }
        return tryAdvance;
    }

    @Override // j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        if (this.f10908a == null) {
            return;
        }
        if (this.f10911d == null) {
            Spliterator spliterator = this.f10910c;
            if (spliterator == null) {
                Deque b6 = b();
                while (true) {
                    W0 a6 = B1.a(b6);
                    if (a6 != null) {
                        a6.forEach(consumer);
                    } else {
                        this.f10908a = null;
                        return;
                    }
                }
            } else {
                spliterator.forEachRemaining(consumer);
                return;
            }
        }
        do {
        } while (tryAdvance(consumer));
    }
}
