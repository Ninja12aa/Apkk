package j$.util;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.function.Consumer;

/* loaded from: classes2.dex */
public final class G implements Iterator, Consumer {

    /* renamed from: a, reason: collision with root package name */
    public boolean f10769a = false;

    /* renamed from: b, reason: collision with root package name */
    public Object f10770b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Spliterator f10771c;

    public G(Spliterator spliterator) {
        this.f10771c = spliterator;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f10769a = true;
        this.f10770b = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (!this.f10769a) {
            this.f10771c.tryAdvance(this);
        }
        return this.f10769a;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.f10769a && !hasNext()) {
            throw new NoSuchElementException();
        }
        this.f10769a = false;
        return this.f10770b;
    }
}
