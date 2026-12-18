package w5;

import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.sequences.DropTakeSequence;
import kotlin.sequences.Sequence;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class b implements Sequence, DropTakeSequence {

    /* renamed from: a, reason: collision with root package name */
    private final Sequence f15373a;

    /* renamed from: b, reason: collision with root package name */
    private final int f15374b;

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public static final class a implements Iterator, KMappedMarker {

        /* renamed from: b, reason: collision with root package name */
        private final Iterator f15375b;

        /* renamed from: e, reason: collision with root package name */
        private int f15376e;

        a(b bVar) {
            this.f15375b = bVar.f15373a.iterator();
            this.f15376e = bVar.f15374b;
        }

        private final void a() {
            while (this.f15376e > 0 && this.f15375b.hasNext()) {
                this.f15375b.next();
                this.f15376e--;
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            a();
            return this.f15375b.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            a();
            return this.f15375b.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public b(Sequence sequence, int i6) {
        s5.h.f(sequence, "sequence");
        this.f15373a = sequence;
        this.f15374b = i6;
        if (i6 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("count must be non-negative, but was " + i6 + '.').toString());
    }

    @Override // kotlin.sequences.DropTakeSequence
    public Sequence a(int i6) {
        int i7 = this.f15374b + i6;
        if (i7 < 0) {
            return new b(this, i6);
        }
        return new b(this.f15373a, i7);
    }

    @Override // kotlin.sequences.Sequence
    public Iterator iterator() {
        return new a(this);
    }
}
