package com.google.common.collect;

import java.util.Iterator;

/* JADX INFO: renamed from: com.google.common.collect.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractSortedMultiset.java */
/* JADX INFO: loaded from: classes.dex */
public class C2382f extends AbstractC2388l<Object> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractC2383g f20847d;

    public C2382f(AbstractC2383g abstractC2383g) {
        this.f20847d = abstractC2383g;
    }

    @Override // com.google.common.collect.AbstractC2388l, com.google.common.collect.AbstractC2390n, java.util.Collection, java.lang.Iterable
    public final Iterator<Object> iterator() {
        g0 g0VarL = this.f20847d.L();
        return new P(g0VarL, ((AbstractC2388l) g0VarL).entrySet().iterator());
    }

    @Override // com.google.common.collect.AbstractC2388l
    public final Iterator<J.a<Object>> t() {
        return this.f20847d.f();
    }

    @Override // com.google.common.collect.AbstractC2388l
    public final AbstractC2383g v() {
        return this.f20847d;
    }
}
