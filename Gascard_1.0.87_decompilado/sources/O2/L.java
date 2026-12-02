package O2;

import java.util.AbstractMap;
import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class L extends G {

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ M f2475M;

    public L(M m6) {
        this.f2475M = m6;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i6) {
        M m6 = this.f2475M;
        AbstractC0236i1.a(i6, m6.f2489X);
        Object[] objArr = m6.f2488Q;
        int i7 = i6 + i6;
        Object obj = objArr[i7];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i7 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f2475M.f2489X;
    }
}
