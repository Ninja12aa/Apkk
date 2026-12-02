package j$.util;

import java.util.NoSuchElementException;
import java.util.function.Consumer;
import java.util.function.LongConsumer;

/* loaded from: classes2.dex */
public final class l1 implements r0, LongConsumer, a0 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f12501a = false;

    /* renamed from: b, reason: collision with root package name */
    public long f12502b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c1 f12503c;

    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        return j$.com.android.tools.r8.a.h(this, longConsumer);
    }

    @Override // j$.util.s0
    public final void forEachRemaining(LongConsumer longConsumer) {
        Objects.requireNonNull(longConsumer);
        while (hasNext()) {
            longConsumer.accept(nextLong());
        }
    }

    @Override // java.util.Iterator
    public final Long next() {
        if (y1.f12960a) {
            y1.a(l1.class, "{0} calling PrimitiveIterator.OfLong.nextLong()");
            throw null;
        }
        return Long.valueOf(nextLong());
    }

    @Override // j$.util.r0, java.util.Iterator, j$.util.a0
    public final void forEachRemaining(Consumer consumer) {
        if (consumer instanceof LongConsumer) {
            forEachRemaining((LongConsumer) consumer);
            return;
        }
        Objects.requireNonNull(consumer);
        if (y1.f12960a) {
            y1.a(l1.class, "{0} calling PrimitiveIterator.OfLong.forEachRemainingLong(action::accept)");
            throw null;
        }
        Objects.requireNonNull(consumer);
        forEachRemaining((LongConsumer) new o0(consumer, 0));
    }

    public l1(c1 c1Var) {
        this.f12503c = c1Var;
    }

    @Override // java.util.function.LongConsumer
    public final void accept(long j6) {
        this.f12501a = true;
        this.f12502b = j6;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (!this.f12501a) {
            this.f12503c.tryAdvance((LongConsumer) this);
        }
        return this.f12501a;
    }

    @Override // j$.util.r0
    public final long nextLong() {
        if (!this.f12501a && !hasNext()) {
            throw new NoSuchElementException();
        }
        this.f12501a = false;
        return this.f12502b;
    }
}
