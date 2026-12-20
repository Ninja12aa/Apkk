package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Z implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Iterator f17850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Iterator f17851b;

    public Z(X0 x10, Iterator it, Iterator it2) {
        this.f17850a = it;
        this.f17851b = it2;
        Objects.requireNonNull(x10);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f17850a.hasNext()) {
            return true;
        }
        return this.f17851b.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        Iterator it = this.f17850a;
        if (it.hasNext()) {
            return new C1926w4(((Integer) it.next()).toString());
        }
        Iterator it2 = this.f17851b;
        if (it2.hasNext()) {
            return new C1926w4((String) it2.next());
        }
        throw new NoSuchElementException();
    }
}
