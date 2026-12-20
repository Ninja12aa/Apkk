package com.google.common.collect;

import java.util.Iterator;

/* JADX INFO: compiled from: Iterables.java */
/* JADX INFO: loaded from: classes.dex */
public class C extends AbstractC2389m<Object> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Iterable f20698b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.google.common.base.g f20699c;

    public C(Iterable iterable, com.google.common.base.g gVar) {
        this.f20698b = iterable;
        this.f20699c = gVar;
    }

    @Override // java.lang.Iterable
    public final Iterator<Object> iterator() {
        Iterator it = this.f20698b.iterator();
        com.google.common.base.g gVar = this.f20699c;
        gVar.getClass();
        return new F(it, gVar);
    }
}
