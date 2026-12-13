package d5;

import java.util.AbstractMap;
import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.EmptyStackException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class d implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayDeque f11446a = new ArrayDeque();

    /* renamed from: b, reason: collision with root package name */
    public final boolean f11447b;

    public d(i iVar, Comparator comparator, boolean z8) {
        this.f11447b = z8;
        while (!iVar.isEmpty()) {
            this.f11446a.push((k) iVar);
            iVar = z8 ? iVar.f() : iVar.b();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f11446a.size() > 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        ArrayDeque arrayDeque = this.f11446a;
        try {
            k kVar = (k) arrayDeque.pop();
            AbstractMap.SimpleEntry simpleEntry = new AbstractMap.SimpleEntry(kVar.f11453a, kVar.f11454b);
            if (this.f11447b) {
                for (i iVar = kVar.f11455c; !iVar.isEmpty(); iVar = iVar.f()) {
                    arrayDeque.push((k) iVar);
                }
            } else {
                for (i iVar2 = kVar.f11456d; !iVar2.isEmpty(); iVar2 = iVar2.b()) {
                    arrayDeque.push((k) iVar2);
                }
            }
            return simpleEntry;
        } catch (EmptyStackException unused) {
            throw new NoSuchElementException();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("remove called on immutable collection");
    }
}
