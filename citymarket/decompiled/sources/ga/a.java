package ga;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class a implements d {

    /* renamed from: a, reason: collision with root package name */
    private final AtomicReference f28208a;

    public a(d dVar) {
        aa.k.f(dVar, "sequence");
        this.f28208a = new AtomicReference(dVar);
    }

    @Override // ga.d
    public Iterator iterator() {
        d dVar = (d) this.f28208a.getAndSet(null);
        if (dVar != null) {
            return dVar.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
