package j$.util;

import java.util.function.Consumer;

/* loaded from: classes2.dex */
public final class t implements i1 {

    /* renamed from: a, reason: collision with root package name */
    public final i1 f12930a;

    public t(i1 i1Var) {
        this.f12930a = i1Var;
    }

    @Override // j$.util.i1
    public final boolean tryAdvance(Consumer consumer) {
        Objects.requireNonNull(consumer);
        return this.f12930a.tryAdvance(new r(0, consumer));
    }

    @Override // j$.util.i1
    public final void forEachRemaining(Consumer consumer) {
        Objects.requireNonNull(consumer);
        this.f12930a.forEachRemaining(new r(0, consumer));
    }

    @Override // j$.util.i1
    public final i1 trySplit() {
        i1 trySplit = this.f12930a.trySplit();
        if (trySplit == null) {
            return null;
        }
        return new t(trySplit);
    }

    @Override // j$.util.i1
    public final long estimateSize() {
        return this.f12930a.estimateSize();
    }

    @Override // j$.util.i1
    public final long getExactSizeIfKnown() {
        return this.f12930a.getExactSizeIfKnown();
    }

    @Override // j$.util.i1
    public final int characteristics() {
        return this.f12930a.characteristics();
    }

    @Override // j$.util.i1
    public final boolean hasCharacteristics(int i6) {
        return this.f12930a.hasCharacteristics(i6);
    }

    @Override // j$.util.i1
    public final java.util.Comparator getComparator() {
        return this.f12930a.getComparator();
    }
}
