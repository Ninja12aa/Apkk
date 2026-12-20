package com.google.common.collect;

import java.util.Set;

/* JADX INFO: renamed from: com.google.common.collect.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ForwardingMultiset.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2391o<E> extends AbstractC2390n<E> implements J<E> {
    @Override // com.google.common.collect.J
    public final boolean M(int i10, Object obj) {
        return d().M(i10, obj);
    }

    @Override // com.google.common.collect.J
    public final int Z0(Object obj) {
        return d().Z0(obj);
    }

    @Override // com.google.common.collect.J
    public final int add(int i10, Object obj) {
        return d().add(i10, obj);
    }

    public Set<J.a<E>> entrySet() {
        return d().entrySet();
    }

    @Override // java.util.Collection, com.google.common.collect.J
    public final boolean equals(Object obj) {
        return obj == this || d().equals(obj);
    }

    @Override // com.google.common.collect.J
    public final int f0(Object obj) {
        return d().f0(obj);
    }

    @Override // com.google.common.collect.J
    public final int g0(int i10, Object obj) {
        return d().g0(i10, obj);
    }

    @Override // java.util.Collection, com.google.common.collect.J
    public final int hashCode() {
        return d().hashCode();
    }

    public Set<E> l() {
        return d().l();
    }

    @Override // com.google.common.collect.AbstractC2390n
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public abstract g0 d();
}
