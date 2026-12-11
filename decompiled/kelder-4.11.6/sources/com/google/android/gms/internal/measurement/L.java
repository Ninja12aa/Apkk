package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* loaded from: classes.dex */
public final class L implements Iterator {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ Iterator f7014S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Iterator f7015T;

    public L(C0903n0 c0903n0, Iterator it, Iterator it2) {
        this.f7014S = it;
        this.f7015T = it2;
        Objects.requireNonNull(c0903n0);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f7014S.hasNext()) {
            return true;
        }
        return this.f7015T.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        Iterator it = this.f7014S;
        if (it.hasNext()) {
            return new D2(((Integer) it.next()).toString());
        }
        Iterator it2 = this.f7015T;
        if (it2.hasNext()) {
            return new D2((String) it2.next());
        }
        throw new NoSuchElementException();
    }
}
