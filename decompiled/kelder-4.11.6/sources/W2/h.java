package W2;

import X2.AbstractC0292n3;
import java.util.AbstractMap;
import java.util.Objects;

/* loaded from: classes.dex */
public final class h extends d {

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ i f3585U;

    public h(i iVar) {
        this.f3585U = iVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i5) {
        i iVar = this.f3585U;
        AbstractC0292n3.a(i5, iVar.f3588W);
        int i6 = i5 + i5;
        Object[] objArr = iVar.f3587V;
        Object obj = objArr[i6];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i6 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f3585U.f3588W;
    }
}
