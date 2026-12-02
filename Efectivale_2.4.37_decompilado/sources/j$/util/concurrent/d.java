package j$.util.concurrent;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes2.dex */
public final class d extends a implements Iterator {
    @Override // java.util.Iterator
    public final Object next() {
        l lVar = this.f12415b;
        if (lVar == null) {
            throw new NoSuchElementException();
        }
        Object obj = lVar.f12407b;
        Object obj2 = lVar.f12408c;
        this.f12395j = lVar;
        a();
        return new k(obj, obj2, this.f12394i);
    }
}
