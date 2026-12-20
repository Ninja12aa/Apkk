package com.google.common.collect;

import java.util.Iterator;

/* JADX INFO: compiled from: Iterators.java */
/* JADX INFO: loaded from: classes.dex */
public class E extends AbstractIterator<Object> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Iterator f20700c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.google.common.base.p f20701d;

    public E(Iterator it, com.google.common.base.p pVar) {
        this.f20700c = it;
        this.f20701d = pVar;
    }

    @Override // com.google.common.collect.AbstractIterator
    public final Object a() {
        Object next;
        do {
            Iterator it = this.f20700c;
            if (!it.hasNext()) {
                this.f20693a = AbstractIterator.State.DONE;
                return null;
            }
            next = it.next();
        } while (!this.f20701d.apply(next));
        return next;
    }
}
