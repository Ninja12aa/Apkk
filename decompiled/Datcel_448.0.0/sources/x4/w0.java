package x4;

import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class w0 implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    public final Iterator f17612a;

    public w0(Iterator it) {
        it.getClass();
        this.f17612a = it;
    }

    public abstract Object a(Object obj);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f17612a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return a(this.f17612a.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f17612a.remove();
    }
}
