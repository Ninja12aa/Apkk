package p252pe;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p174kotlin.Metadata;
import p219nd.a;

/* JADX INFO: compiled from: Sequences.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0010(\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u000f\u0010\u0004\u001a\u00028\u0000H\u0096\u0082\u0004¢\u0006\u0002\u0010\u0005J\n\u0010\u0006\u001a\u00020\u0003H\u0096\u0082\u0004R\u000f\u0010\u0002\u001a\u00020\u0003X\u0082\u008e\b¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"kotlin/sequences/SequencesKt__SequencesKt$sequenceOf$1$1", "", "_hasNext", "", "next", "()Ljava/lang/Object;", "hasNext", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class o implements Iterator<Object>, a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f34543a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f34544b;

    public o(Object obj) {
        this.f34544b = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f34543a;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.f34543a) {
            throw new NoSuchElementException();
        }
        this.f34543a = false;
        return this.f34544b;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
