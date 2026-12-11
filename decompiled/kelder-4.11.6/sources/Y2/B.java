package Y2;

import java.util.AbstractMap;
import java.util.Objects;

/* loaded from: classes.dex */
public final class B extends AbstractC0535t {

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ C f4184U;

    public B(C c6) {
        this.f4184U = c6;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i5) {
        C c6 = this.f4184U;
        X2.C3.a(i5, c6.f4449W);
        int i6 = i5 + i5;
        Object[] objArr = c6.f4448V;
        Object obj = objArr[i6];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i6 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f4184U.f4449W;
    }
}
