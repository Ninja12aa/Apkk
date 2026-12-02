package j$.util;

import java.util.Iterator;
import java.util.Map;
import java.util.function.Consumer;

/* loaded from: classes2.dex */
public final class n implements Iterator, a0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12508a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final Iterator f12509b;

    public n(o oVar) {
        this.f12509b = oVar.f12514a.iterator();
    }

    public n(u uVar) {
        this.f12509b = uVar.f12514a.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f12508a) {
            case 0:
                return this.f12509b.hasNext();
            default:
                return this.f12509b.hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f12508a) {
            case 0:
                return this.f12509b.next();
            default:
                return new s((Map.Entry) this.f12509b.next());
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f12508a) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Iterator, j$.util.a0
    public final void forEachRemaining(Consumer consumer) {
        switch (this.f12508a) {
            case 0:
                c.u(this.f12509b, consumer);
                return;
            default:
                c.u(this.f12509b, new r(0, consumer));
                return;
        }
    }
}
