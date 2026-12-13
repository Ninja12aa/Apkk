package x4;

import java.util.Objects;

/* loaded from: classes.dex */
public final class m0 extends AbstractC1451L {

    /* renamed from: c, reason: collision with root package name */
    public final transient Object[] f17571c;

    /* renamed from: d, reason: collision with root package name */
    public final transient int f17572d;

    /* renamed from: e, reason: collision with root package name */
    public final transient int f17573e;

    public m0(Object[] objArr, int i9, int i10) {
        this.f17571c = objArr;
        this.f17572d = i9;
        this.f17573e = i10;
    }

    @Override // java.util.List
    public final Object get(int i9) {
        u2.i.j(i9, this.f17573e);
        Object obj = this.f17571c[(i9 * 2) + this.f17572d];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f17573e;
    }

    @Override // x4.AbstractC1451L, x4.AbstractC1445F
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // x4.AbstractC1445F
    public final boolean z() {
        return true;
    }
}
