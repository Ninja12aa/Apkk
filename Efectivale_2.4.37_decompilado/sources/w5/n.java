package w5;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.sequences.Sequence;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class n implements Sequence {

    /* renamed from: a, reason: collision with root package name */
    private final Sequence f15405a;

    /* renamed from: b, reason: collision with root package name */
    private final Function1 f15406b;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a implements Iterator, KMappedMarker {

        /* renamed from: b, reason: collision with root package name */
        private final Iterator f15407b;

        a() {
            this.f15407b = n.this.f15405a.iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f15407b.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            return n.this.f15406b.invoke(this.f15407b.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public n(Sequence sequence, Function1 function1) {
        s5.h.f(sequence, "sequence");
        s5.h.f(function1, "transformer");
        this.f15405a = sequence;
        this.f15406b = function1;
    }

    @Override // kotlin.sequences.Sequence
    public Iterator iterator() {
        return new a();
    }
}
