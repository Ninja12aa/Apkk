package O7;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class b implements Iterator, J7.a {

    /* renamed from: a, reason: collision with root package name */
    public final Iterator f5188a;

    /* renamed from: b, reason: collision with root package name */
    public int f5189b = -1;

    /* renamed from: c, reason: collision with root package name */
    public Object f5190c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f5191d;

    public b(c cVar) {
        this.f5191d = cVar;
        this.f5188a = new m((c) cVar.f5193b);
    }

    public final void a() {
        Object next;
        do {
            Iterator it = this.f5188a;
            if (!it.hasNext()) {
                this.f5189b = 0;
                return;
            }
            next = it.next();
        } while (((Boolean) ((k) this.f5191d.f5194c).invoke(next)).booleanValue());
        this.f5190c = next;
        this.f5189b = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f5189b == -1) {
            a();
        }
        return this.f5189b == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f5189b == -1) {
            a();
        }
        if (this.f5189b == 0) {
            throw new NoSuchElementException();
        }
        Object obj = this.f5190c;
        this.f5190c = null;
        this.f5189b = -1;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
