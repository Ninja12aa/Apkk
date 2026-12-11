package n3;

import X2.E4;
import java.util.Iterator;
import java.util.ListIterator;

/* renamed from: n3.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1656g extends h {

    /* renamed from: U, reason: collision with root package name */
    public final transient int f11352U;

    /* renamed from: V, reason: collision with root package name */
    public final transient int f11353V;

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ h f11354W;

    public C1656g(h hVar, int i5, int i6) {
        this.f11354W = hVar;
        this.f11352U = i5;
        this.f11353V = i6;
    }

    @Override // n3.AbstractC1651b
    public final Object[] c() {
        return this.f11354W.c();
    }

    @Override // n3.AbstractC1651b
    public final int f() {
        return this.f11354W.i() + this.f11352U + this.f11353V;
    }

    @Override // java.util.List
    public final Object get(int i5) {
        E4.d(i5, this.f11353V);
        return this.f11354W.get(i5 + this.f11352U);
    }

    @Override // n3.AbstractC1651b
    public final int i() {
        return this.f11354W.i() + this.f11352U;
    }

    @Override // n3.h, n3.AbstractC1651b, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // n3.AbstractC1651b
    public final boolean j() {
        return true;
    }

    @Override // n3.h, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f11353V;
    }

    @Override // n3.h, java.util.List
    /* renamed from: t */
    public final h subList(int i5, int i6) {
        E4.h(i5, i6, this.f11353V);
        int i7 = this.f11352U;
        return this.f11354W.subList(i5 + i7, i6 + i7);
    }

    @Override // n3.h, n3.AbstractC1651b
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // n3.h, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i5) {
        return listIterator(i5);
    }
}
