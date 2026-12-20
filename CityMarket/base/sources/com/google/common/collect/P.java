package com.google.common.collect;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: compiled from: Multisets.java */
/* JADX INFO: loaded from: classes.dex */
public final class P<E> implements Iterator<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final J<E> f20767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Iterator<J.a<E>> f20768b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public J.a<E> f20769c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f20770d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f20771e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f20772f;

    public P(J<E> j10, Iterator<J.a<E>> it) {
        this.f20767a = j10;
        this.f20768b = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f20770d > 0 || this.f20768b.hasNext();
    }

    @Override // java.util.Iterator
    public final E next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        if (this.f20770d == 0) {
            J.a<E> next = this.f20768b.next();
            this.f20769c = next;
            int count = next.getCount();
            this.f20770d = count;
            this.f20771e = count;
        }
        this.f20770d--;
        this.f20772f = true;
        J.a<E> aVar = this.f20769c;
        Objects.requireNonNull(aVar);
        return aVar.a();
    }

    @Override // java.util.Iterator
    public final void remove() {
        com.google.common.base.o.m("no calls to next() since the last call to remove()", this.f20772f);
        if (this.f20771e == 1) {
            this.f20768b.remove();
        } else {
            J.a<E> aVar = this.f20769c;
            Objects.requireNonNull(aVar);
            this.f20767a.remove(aVar.a());
        }
        this.f20771e--;
        this.f20772f = false;
    }
}
