package Z4;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class a implements e {

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReference f5101a;

    public a(e eVar) {
        this.f5101a = new AtomicReference(eVar);
    }

    @Override // Z4.e
    public final Iterator iterator() {
        e eVar = (e) this.f5101a.getAndSet(null);
        if (eVar != null) {
            return eVar.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
