package n3;

import X2.E4;
import java.util.Iterator;
import java.util.ListIterator;

/* renamed from: n3.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1654e extends h {

    /* renamed from: U, reason: collision with root package name */
    public final transient h f11350U;

    public C1654e(h hVar) {
        this.f11350U = hVar;
    }

    @Override // n3.h, n3.AbstractC1651b, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f11350U.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i5) {
        h hVar = this.f11350U;
        E4.d(i5, hVar.size());
        return hVar.get((hVar.size() - 1) - i5);
    }

    @Override // n3.h, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.f11350U.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (r0.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // n3.h, n3.AbstractC1651b, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // n3.AbstractC1651b
    public final boolean j() {
        return this.f11350U.j();
    }

    @Override // n3.h, java.util.List
    public final int lastIndexOf(Object obj) {
        int indexOf = this.f11350U.indexOf(obj);
        if (indexOf >= 0) {
            return (r0.size() - 1) - indexOf;
        }
        return -1;
    }

    @Override // n3.h, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // n3.h
    public final h s() {
        return this.f11350U;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f11350U.size();
    }

    @Override // n3.h, java.util.List
    /* renamed from: t */
    public final h subList(int i5, int i6) {
        h hVar = this.f11350U;
        E4.h(i5, i6, hVar.size());
        return hVar.subList(hVar.size() - i6, hVar.size() - i5).s();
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
