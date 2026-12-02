package j$.util.stream;

import j$.util.Spliterator;
import java.util.Objects;
import java.util.function.Consumer;

/* loaded from: classes2.dex */
public final class V3 extends X3 implements Spliterator, Consumer {

    /* renamed from: f, reason: collision with root package name */
    public Object f11059f;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f11059f = obj;
    }

    @Override // j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        Objects.requireNonNull(consumer);
        while (c() != W3.NO_MORE && this.f11069a.tryAdvance(this)) {
            if (a(1L) == 1) {
                consumer.accept(this.f11059f);
                this.f11059f = null;
                return true;
            }
        }
        return false;
    }

    @Override // j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        Objects.requireNonNull(consumer);
        B3 b32 = null;
        while (true) {
            W3 c6 = c();
            if (c6 == W3.NO_MORE) {
                return;
            }
            W3 w32 = W3.MAYBE_MORE;
            Spliterator spliterator = this.f11069a;
            if (c6 == w32) {
                int i6 = this.f11071c;
                if (b32 == null) {
                    b32 = new B3(i6);
                } else {
                    b32.f10922a = 0;
                }
                long j = 0;
                while (spliterator.tryAdvance(b32)) {
                    j++;
                    if (j >= i6) {
                        break;
                    }
                }
                if (j == 0) {
                    return;
                }
                long a6 = a(j);
                for (int i7 = 0; i7 < a6; i7++) {
                    consumer.accept(b32.f10913b[i7]);
                }
            } else {
                spliterator.forEachRemaining(consumer);
                return;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [j$.util.Spliterator, j$.util.stream.X3] */
    @Override // j$.util.stream.X3
    public final Spliterator b(Spliterator spliterator) {
        return new X3(spliterator, this);
    }
}
