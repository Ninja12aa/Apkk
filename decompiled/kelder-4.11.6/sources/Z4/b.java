package Z4;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class b implements Iterator, S4.a {

    /* renamed from: S, reason: collision with root package name */
    public final Iterator f5102S;

    /* renamed from: T, reason: collision with root package name */
    public int f5103T = -1;

    /* renamed from: U, reason: collision with root package name */
    public Object f5104U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ c f5105V;

    public b(c cVar) {
        this.f5105V = cVar;
        this.f5102S = new k((c) cVar.f5107b);
    }

    public final void a() {
        Object next;
        do {
            Iterator it = this.f5102S;
            if (!it.hasNext()) {
                this.f5103T = 0;
                return;
            }
            next = it.next();
        } while (((Boolean) ((i) this.f5105V.f5108c).invoke(next)).booleanValue());
        this.f5104U = next;
        this.f5103T = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f5103T == -1) {
            a();
        }
        return this.f5103T == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f5103T == -1) {
            a();
        }
        if (this.f5103T == 0) {
            throw new NoSuchElementException();
        }
        Object obj = this.f5104U;
        this.f5104U = null;
        this.f5103T = -1;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
