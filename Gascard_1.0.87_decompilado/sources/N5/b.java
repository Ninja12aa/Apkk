package N5;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b implements Iterator, H5.a {

    /* renamed from: H, reason: collision with root package name */
    public final Iterator f2259H;

    /* renamed from: L, reason: collision with root package name */
    public int f2260L = -1;

    /* renamed from: M, reason: collision with root package name */
    public Object f2261M;

    /* renamed from: Q, reason: collision with root package name */
    public final /* synthetic */ c f2262Q;

    public b(c cVar) {
        this.f2262Q = cVar;
        this.f2259H = new j((c) cVar.f2264b);
    }

    public final void a() {
        Object next;
        do {
            Iterator it = this.f2259H;
            if (it.hasNext()) {
                next = it.next();
            } else {
                this.f2260L = 0;
                return;
            }
        } while (((Boolean) ((h) this.f2262Q.f2265c).invoke(next)).booleanValue());
        this.f2261M = next;
        this.f2260L = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f2260L == -1) {
            a();
        }
        if (this.f2260L == 1) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f2260L == -1) {
            a();
        }
        if (this.f2260L != 0) {
            Object obj = this.f2261M;
            this.f2261M = null;
            this.f2260L = -1;
            return obj;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
