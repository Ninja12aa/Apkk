package x4;

import java.util.AbstractMap;
import java.util.Objects;

/* loaded from: classes.dex */
public final class j0 extends AbstractC1451L {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k0 f17557c;

    public j0(k0 k0Var) {
        this.f17557c = k0Var;
    }

    @Override // java.util.List
    public final Object get(int i9) {
        k0 k0Var = this.f17557c;
        u2.i.j(i9, k0Var.f17561f);
        int i10 = i9 * 2;
        Object[] objArr = k0Var.f17560e;
        Object obj = objArr[i10];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i10 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f17557c.f17561f;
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
