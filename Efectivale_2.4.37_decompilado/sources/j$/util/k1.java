package j$.util;

import java.util.NoSuchElementException;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* loaded from: classes2.dex */
public final class k1 implements n0, IntConsumer, a0 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f12497a = false;

    /* renamed from: b, reason: collision with root package name */
    public int f12498b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ z0 f12499c;

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        return j$.com.android.tools.r8.a.g(this, intConsumer);
    }

    @Override // j$.util.s0
    public final void forEachRemaining(IntConsumer intConsumer) {
        Objects.requireNonNull(intConsumer);
        while (hasNext()) {
            intConsumer.accept(nextInt());
        }
    }

    @Override // java.util.Iterator
    public final Integer next() {
        if (y1.f12960a) {
            y1.a(k1.class, "{0} calling PrimitiveIterator.OfInt.nextInt()");
            throw null;
        }
        return Integer.valueOf(nextInt());
    }

    @Override // j$.util.n0, java.util.Iterator, j$.util.a0
    public final void forEachRemaining(Consumer consumer) {
        if (consumer instanceof IntConsumer) {
            forEachRemaining((IntConsumer) consumer);
            return;
        }
        Objects.requireNonNull(consumer);
        if (y1.f12960a) {
            y1.a(k1.class, "{0} calling PrimitiveIterator.OfInt.forEachRemainingInt(action::accept)");
            throw null;
        }
        Objects.requireNonNull(consumer);
        forEachRemaining((IntConsumer) new k0(consumer, 0));
    }

    public k1(z0 z0Var) {
        this.f12499c = z0Var;
    }

    @Override // java.util.function.IntConsumer
    public final void accept(int i6) {
        this.f12497a = true;
        this.f12498b = i6;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (!this.f12497a) {
            this.f12499c.tryAdvance((IntConsumer) this);
        }
        return this.f12497a;
    }

    @Override // j$.util.n0
    public final int nextInt() {
        if (!this.f12497a && !hasNext()) {
            throw new NoSuchElementException();
        }
        this.f12497a = false;
        return this.f12498b;
    }
}
