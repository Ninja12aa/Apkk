package w5;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.sequences.Sequence;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class n implements Sequence {

    /* renamed from: a, reason: collision with root package name */
    private final Sequence f15391a;

    /* renamed from: b, reason: collision with root package name */
    private final Function1 f15392b;

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public static final class a implements Iterator, KMappedMarker {

        /* renamed from: b, reason: collision with root package name */
        private final Iterator f15393b;

        a() {
            this.f15393b = n.this.f15391a.iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f15393b.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            return n.this.f15392b.invoke(this.f15393b.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public n(Sequence sequence, Function1 function1) {
        s5.h.f(sequence, "sequence");
        s5.h.f(function1, "transformer");
        this.f15391a = sequence;
        this.f15392b = function1;
    }

    @Override // kotlin.sequences.Sequence
    public Iterator iterator() {
        return new a();
    }
}
