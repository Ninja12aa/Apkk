package K2;

import O2.S0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c extends e {

    /* renamed from: M, reason: collision with root package name */
    public final transient e f1655M;

    public c(e eVar) {
        this.f1655M = eVar;
    }

    @Override // K2.e, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f1655M.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i6) {
        e eVar = this.f1655M;
        S0.a(i6, eVar.size());
        return eVar.get((eVar.size() - 1) - i6);
    }

    @Override // K2.e
    public final e h() {
        return this.f1655M;
    }

    @Override // K2.e, java.util.List
    /* renamed from: i */
    public final e subList(int i6, int i7) {
        e eVar = this.f1655M;
        S0.b(i6, i7, eVar.size());
        return eVar.subList(eVar.size() - i7, eVar.size() - i6).h();
    }

    @Override // K2.e, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.f1655M.lastIndexOf(obj);
        if (lastIndexOf < 0) {
            return -1;
        }
        return (r0.size() - 1) - lastIndexOf;
    }

    @Override // K2.e, java.util.List
    public final int lastIndexOf(Object obj) {
        int indexOf = this.f1655M.indexOf(obj);
        if (indexOf < 0) {
            return -1;
        }
        return (r0.size() - 1) - indexOf;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f1655M.size();
    }
}
