package x4;

import java.util.Iterator;
import java.util.ListIterator;

/* renamed from: x4.K, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1450K extends AbstractC1451L {

    /* renamed from: c, reason: collision with root package name */
    public final transient int f17496c;

    /* renamed from: d, reason: collision with root package name */
    public final transient int f17497d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AbstractC1451L f17498e;

    public C1450K(AbstractC1451L abstractC1451L, int i9, int i10) {
        this.f17498e = abstractC1451L;
        this.f17496c = i9;
        this.f17497d = i10;
    }

    @Override // x4.AbstractC1451L, java.util.List
    /* renamed from: K */
    public final AbstractC1451L subList(int i9, int i10) {
        u2.i.l(i9, i10, this.f17497d);
        int i11 = this.f17496c;
        return this.f17498e.subList(i9 + i11, i10 + i11);
    }

    @Override // java.util.List
    public final Object get(int i9) {
        u2.i.j(i9, this.f17497d);
        return this.f17498e.get(i9 + this.f17496c);
    }

    @Override // x4.AbstractC1451L, x4.AbstractC1445F, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // x4.AbstractC1451L, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f17497d;
    }

    @Override // x4.AbstractC1445F
    public final Object[] w() {
        return this.f17498e.w();
    }

    @Override // x4.AbstractC1451L, x4.AbstractC1445F
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // x4.AbstractC1445F
    public final int x() {
        return this.f17498e.y() + this.f17496c + this.f17497d;
    }

    @Override // x4.AbstractC1445F
    public final int y() {
        return this.f17498e.y() + this.f17496c;
    }

    @Override // x4.AbstractC1445F
    public final boolean z() {
        return true;
    }

    @Override // x4.AbstractC1451L, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i9) {
        return listIterator(i9);
    }
}
