package com.google.gson.internal;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class g implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    public i f11230a;

    /* renamed from: b, reason: collision with root package name */
    public i f11231b = null;

    /* renamed from: c, reason: collision with root package name */
    public int f11232c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f11233d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f11234e;

    public g(j jVar, int i9) {
        this.f11234e = i9;
        this.f11233d = jVar;
        this.f11230a = jVar.f11252f.f11240d;
        this.f11232c = jVar.f11251e;
    }

    public final Object a() {
        return b();
    }

    public final i b() {
        i iVar = this.f11230a;
        j jVar = this.f11233d;
        if (iVar == jVar.f11252f) {
            throw new NoSuchElementException();
        }
        if (jVar.f11251e != this.f11232c) {
            throw new ConcurrentModificationException();
        }
        this.f11230a = iVar.f11240d;
        this.f11231b = iVar;
        return iVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f11230a != this.f11233d.f11252f;
    }

    @Override // java.util.Iterator
    public Object next() {
        switch (this.f11234e) {
            case 1:
                return b().f11242f;
            default:
                return a();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        i iVar = this.f11231b;
        if (iVar == null) {
            throw new IllegalStateException();
        }
        j jVar = this.f11233d;
        jVar.c(iVar, true);
        this.f11231b = null;
        this.f11232c = jVar.f11251e;
    }
}
