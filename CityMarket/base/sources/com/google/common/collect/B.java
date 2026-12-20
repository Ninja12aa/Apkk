package com.google.common.collect;

import java.util.Iterator;

/* JADX INFO: compiled from: Iterables.java */
/* JADX INFO: loaded from: classes.dex */
public class B extends AbstractC2389m<Object> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Iterable f20696b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.google.common.base.p f20697c;

    public B(Iterable iterable, com.google.common.base.p pVar) {
        this.f20696b = iterable;
        this.f20697c = pVar;
    }

    @Override // java.lang.Iterable
    public final Iterator<Object> iterator() {
        Iterator it = this.f20696b.iterator();
        it.getClass();
        com.google.common.base.p pVar = this.f20697c;
        pVar.getClass();
        return new E(it, pVar);
    }
}
