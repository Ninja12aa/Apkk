package j$.util;

import java.util.NoSuchElementException;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;

/* loaded from: classes2.dex */
public final class m1 implements j0, DoubleConsumer, a0 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f12505a = false;

    /* renamed from: b, reason: collision with root package name */
    public double f12506b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ w0 f12507c;

    public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
        return j$.com.android.tools.r8.a.f(this, doubleConsumer);
    }

    @Override // j$.util.s0
    public final void forEachRemaining(DoubleConsumer doubleConsumer) {
        Objects.requireNonNull(doubleConsumer);
        while (hasNext()) {
            doubleConsumer.accept(nextDouble());
        }
    }

    @Override // java.util.Iterator
    public final Double next() {
        if (y1.f12960a) {
            y1.a(m1.class, "{0} calling PrimitiveIterator.OfDouble.nextLong()");
            throw null;
        }
        return Double.valueOf(nextDouble());
    }

    @Override // j$.util.j0, java.util.Iterator, j$.util.a0
    public final void forEachRemaining(Consumer consumer) {
        if (consumer instanceof DoubleConsumer) {
            forEachRemaining((DoubleConsumer) consumer);
            return;
        }
        Objects.requireNonNull(consumer);
        if (y1.f12960a) {
            y1.a(m1.class, "{0} calling PrimitiveIterator.OfDouble.forEachRemainingDouble(action::accept)");
            throw null;
        }
        Objects.requireNonNull(consumer);
        forEachRemaining((DoubleConsumer) new g0(consumer, 0));
    }

    public m1(w0 w0Var) {
        this.f12507c = w0Var;
    }

    @Override // java.util.function.DoubleConsumer
    public final void accept(double d6) {
        this.f12505a = true;
        this.f12506b = d6;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (!this.f12505a) {
            this.f12507c.tryAdvance((DoubleConsumer) this);
        }
        return this.f12505a;
    }

    @Override // j$.util.j0
    public final double nextDouble() {
        if (!this.f12505a && !hasNext()) {
            throw new NoSuchElementException();
        }
        this.f12505a = false;
        return this.f12506b;
    }
}
