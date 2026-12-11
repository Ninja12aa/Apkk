package h0;

import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.l;

/* renamed from: h0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1432c implements Iterator, Map.Entry {

    /* renamed from: S, reason: collision with root package name */
    public int f9874S;

    /* renamed from: T, reason: collision with root package name */
    public int f9875T = -1;

    /* renamed from: U, reason: collision with root package name */
    public boolean f9876U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ C1434e f9877V;

    public C1432c(C1434e c1434e) {
        this.f9877V = c1434e;
        this.f9874S = c1434e.f9899U - 1;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!this.f9876U) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        int i5 = this.f9875T;
        C1434e c1434e = this.f9877V;
        return l.a(key, c1434e.f(i5)) && l.a(entry.getValue(), c1434e.i(this.f9875T));
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        if (this.f9876U) {
            return this.f9877V.f(this.f9875T);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.f9876U) {
            return this.f9877V.i(this.f9875T);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f9875T < this.f9874S;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        if (!this.f9876U) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        int i5 = this.f9875T;
        C1434e c1434e = this.f9877V;
        Object f6 = c1434e.f(i5);
        Object i6 = c1434e.i(this.f9875T);
        return (f6 == null ? 0 : f6.hashCode()) ^ (i6 != null ? i6.hashCode() : 0);
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f9875T++;
        this.f9876U = true;
        return this;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f9876U) {
            throw new IllegalStateException();
        }
        this.f9877V.g(this.f9875T);
        this.f9875T--;
        this.f9874S--;
        this.f9876U = false;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (this.f9876U) {
            return this.f9877V.h(this.f9875T, obj);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    public final String toString() {
        return getKey() + "=" + getValue();
    }
}
