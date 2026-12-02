package w5;

import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.sequences.DropTakeSequence;
import kotlin.sequences.Sequence;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class b implements Sequence, DropTakeSequence {

    /* renamed from: a, reason: collision with root package name */
    private final Sequence f15387a;

    /* renamed from: b, reason: collision with root package name */
    private final int f15388b;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a implements Iterator, KMappedMarker {

        /* renamed from: b, reason: collision with root package name */
        private final Iterator f15389b;

        /* renamed from: e, reason: collision with root package name */
        private int f15390e;

        a(b bVar) {
            this.f15389b = bVar.f15387a.iterator();
            this.f15390e = bVar.f15388b;
        }

        private final void a() {
            while (this.f15390e > 0 && this.f15389b.hasNext()) {
                this.f15389b.next();
                this.f15390e--;
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            a();
            return this.f15389b.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            a();
            return this.f15389b.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public b(Sequence sequence, int i6) {
        s5.h.f(sequence, "sequence");
        this.f15387a = sequence;
        this.f15388b = i6;
        if (i6 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("count must be non-negative, but was " + i6 + '.').toString());
    }

    @Override // kotlin.sequences.DropTakeSequence
    public Sequence a(int i6) {
        int i7 = this.f15388b + i6;
        if (i7 < 0) {
            return new b(this, i6);
        }
        return new b(this.f15387a, i7);
    }

    @Override // kotlin.sequences.Sequence
    public Iterator iterator() {
        return new a(this);
    }
}
