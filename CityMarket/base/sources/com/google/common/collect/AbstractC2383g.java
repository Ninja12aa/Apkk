package com.google.common.collect;

import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.Set;

/* JADX INFO: renamed from: com.google.common.collect.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractSortedMultiset.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2383g<E> extends AbstractC2380d<E> implements g0<E> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Comparator<? super E> f20848c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient C2382f f20849d;

    public AbstractC2383g() {
        this(Q.f20773a);
    }

    public AbstractC2383g(Comparator<? super E> comparator) {
        comparator.getClass();
        this.f20848c = comparator;
    }

    @Override // com.google.common.collect.g0
    public final g0<E> L() {
        C2382f c2382f = this.f20849d;
        if (c2382f != null) {
            return c2382f;
        }
        C2382f c2382f2 = new C2382f(this);
        this.f20849d = c2382f2;
        return c2382f2;
    }

    @Override // com.google.common.collect.g0
    public final g0<E> Y0(E e10, BoundType boundType, E e11, BoundType boundType2) {
        boundType.getClass();
        boundType2.getClass();
        return ((TreeMultiset) ((TreeMultiset) this).o0(e10, boundType)).b0(e11, boundType2);
    }

    @Override // com.google.common.collect.AbstractC2380d
    public final Set b() {
        return new h0.b(this);
    }

    @Override // com.google.common.collect.g0, com.google.common.collect.d0
    public final Comparator<? super E> comparator() {
        return this.f20848c;
    }

    public abstract k0 f();

    @Override // com.google.common.collect.g0
    public final J.a<E> firstEntry() {
        Iterator<J.a<E>> itE = e();
        if (itE.hasNext()) {
            return itE.next();
        }
        return null;
    }

    @Override // com.google.common.collect.AbstractC2380d, com.google.common.collect.J
    public final NavigableSet<E> l() {
        return (NavigableSet) super.l();
    }

    @Override // com.google.common.collect.AbstractC2380d, com.google.common.collect.J
    public final Set l() {
        return (NavigableSet) super.l();
    }

    @Override // com.google.common.collect.g0
    public final J.a<E> lastEntry() {
        k0 k0VarF = f();
        if (k0VarF.hasNext()) {
            return (J.a) k0VarF.next();
        }
        return null;
    }

    @Override // com.google.common.collect.g0
    public final J.a<E> pollFirstEntry() {
        Iterator<J.a<E>> itE = e();
        if (!itE.hasNext()) {
            return null;
        }
        J.a<E> next = itE.next();
        O o10 = new O(next.a(), next.getCount());
        itE.remove();
        return o10;
    }

    @Override // com.google.common.collect.g0
    public final J.a<E> pollLastEntry() {
        k0 k0VarF = f();
        if (!k0VarF.hasNext()) {
            return null;
        }
        J.a<Object> next = k0VarF.next();
        O o10 = new O(next.a(), next.getCount());
        k0VarF.remove();
        return o10;
    }
}
