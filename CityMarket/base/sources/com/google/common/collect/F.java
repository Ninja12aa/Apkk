package com.google.common.collect;

import java.util.Iterator;

/* JADX INFO: compiled from: Iterators.java */
/* JADX INFO: loaded from: classes.dex */
public class F extends i0<Object, Object> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.google.common.base.g f20702b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(Iterator it, com.google.common.base.g gVar) {
        super(it);
        this.f20702b = gVar;
    }

    @Override // com.google.common.collect.i0
    public final Object a(Object obj) {
        return this.f20702b.apply(obj);
    }
}
