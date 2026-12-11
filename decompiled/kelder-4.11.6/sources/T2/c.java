package T2;

import X2.Y2;

/* loaded from: classes.dex */
public final class c extends e {

    /* renamed from: U, reason: collision with root package name */
    public final transient e f3082U;

    public c(e eVar) {
        this.f3082U = eVar;
    }

    @Override // T2.e, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f3082U.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i5) {
        e eVar = this.f3082U;
        Y2.a(i5, eVar.size());
        return eVar.get((eVar.size() - 1) - i5);
    }

    @Override // T2.e
    public final e i() {
        return this.f3082U;
    }

    @Override // T2.e, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.f3082U.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (r0.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // T2.e, java.util.List
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public final e subList(int i5, int i6) {
        e eVar = this.f3082U;
        Y2.b(i5, i6, eVar.size());
        return eVar.subList(eVar.size() - i6, eVar.size() - i5).i();
    }

    @Override // T2.e, java.util.List
    public final int lastIndexOf(Object obj) {
        int indexOf = this.f3082U.indexOf(obj);
        if (indexOf >= 0) {
            return (r0.size() - 1) - indexOf;
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f3082U.size();
    }
}
