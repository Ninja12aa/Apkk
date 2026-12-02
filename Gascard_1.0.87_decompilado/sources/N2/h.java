package N2;

import O2.Z0;
import java.util.AbstractMap;
import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class h extends d {

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ i f2220M;

    public h(i iVar) {
        this.f2220M = iVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i6) {
        i iVar = this.f2220M;
        Z0.a(i6, iVar.f2223X);
        Object[] objArr = iVar.f2222Q;
        int i7 = i6 + i6;
        Object obj = objArr[i7];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i7 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f2220M.f2223X;
    }
}
