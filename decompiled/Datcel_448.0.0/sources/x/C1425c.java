package x;

import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

/* renamed from: x.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1425c implements Iterator, Map.Entry {

    /* renamed from: a, reason: collision with root package name */
    public int f17345a;

    /* renamed from: b, reason: collision with root package name */
    public int f17346b = -1;

    /* renamed from: c, reason: collision with root package name */
    public boolean f17347c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1427e f17348d;

    public C1425c(C1427e c1427e) {
        this.f17348d = c1427e;
        this.f17345a = c1427e.f17364c - 1;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!this.f17347c) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        int i9 = this.f17346b;
        C1427e c1427e = this.f17348d;
        return kotlin.jvm.internal.k.a(key, c1427e.f(i9)) && kotlin.jvm.internal.k.a(entry.getValue(), c1427e.j(this.f17346b));
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        if (this.f17347c) {
            return this.f17348d.f(this.f17346b);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.f17347c) {
            return this.f17348d.j(this.f17346b);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f17346b < this.f17345a;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        if (!this.f17347c) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        int i9 = this.f17346b;
        C1427e c1427e = this.f17348d;
        Object f9 = c1427e.f(i9);
        Object j9 = c1427e.j(this.f17346b);
        return (f9 == null ? 0 : f9.hashCode()) ^ (j9 != null ? j9.hashCode() : 0);
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f17346b++;
        this.f17347c = true;
        return this;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f17347c) {
            throw new IllegalStateException();
        }
        this.f17348d.g(this.f17346b);
        this.f17346b--;
        this.f17345a--;
        this.f17347c = false;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (this.f17347c) {
            return this.f17348d.h(this.f17346b, obj);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    public final String toString() {
        return getKey() + "=" + getValue();
    }
}
