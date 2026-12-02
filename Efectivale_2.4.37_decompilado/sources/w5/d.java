package w5;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.sequences.Sequence;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class d implements Sequence {

    /* renamed from: a, reason: collision with root package name */
    private final Function0 f15392a;

    /* renamed from: b, reason: collision with root package name */
    private final Function1 f15393b;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a implements Iterator, KMappedMarker {

        /* renamed from: b, reason: collision with root package name */
        private Object f15394b;

        /* renamed from: e, reason: collision with root package name */
        private int f15395e = -2;

        a() {
        }

        private final void a() {
            Object invoke;
            int i6;
            if (this.f15395e != -2) {
                Function1 function1 = d.this.f15393b;
                Object obj = this.f15394b;
                s5.h.c(obj);
                invoke = function1.invoke(obj);
            } else {
                invoke = d.this.f15392a.invoke();
            }
            this.f15394b = invoke;
            if (invoke == null) {
                i6 = 0;
            } else {
                i6 = 1;
            }
            this.f15395e = i6;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f15395e < 0) {
                a();
            }
            if (this.f15395e == 1) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.f15395e < 0) {
                a();
            }
            if (this.f15395e != 0) {
                Object obj = this.f15394b;
                s5.h.d(obj, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
                this.f15395e = -1;
                return obj;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public d(Function0 function0, Function1 function1) {
        s5.h.f(function0, "getInitialValue");
        s5.h.f(function1, "getNextValue");
        this.f15392a = function0;
        this.f15393b = function1;
    }

    @Override // kotlin.sequences.Sequence
    public Iterator iterator() {
        return new a();
    }
}
