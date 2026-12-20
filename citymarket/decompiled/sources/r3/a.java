package r3;

import g3.q;
import java.util.ArrayList;
import java.util.Iterator;
import u3.g0;

/* loaded from: classes.dex */
public abstract class a extends ArrayList {

    /* renamed from: a, reason: collision with root package name */
    private Object f33380a;

    public void m(t3.a aVar, short s10) {
        clear();
        for (int i10 = 0; i10 < aVar.length(); i10++) {
            add(o(aVar, i10, s10));
        }
    }

    protected abstract Object o(t3.a aVar, int i10, short s10);

    public Object q() {
        return this.f33380a;
    }

    public abstract q.a s();

    public t3.a t(short s10) {
        t3.a b10 = g0.f34472q.b();
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            x(b10, it.next(), s10);
        }
        return b10;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return t((short) 2).toString();
    }

    protected abstract void x(t3.a aVar, Object obj, short s10);

    public void y(Object obj) {
        this.f33380a = obj;
    }
}
