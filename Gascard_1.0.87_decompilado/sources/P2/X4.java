package P2;

import O2.AbstractC0389x5;
import java.util.AbstractMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class X4 extends U4 {

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ Y4 f3501M;

    public X4(Y4 y42) {
        this.f3501M = y42;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i6) {
        Y4 y42 = this.f3501M;
        AbstractC0389x5.a(i6, y42.f3507X);
        Object[] objArr = y42.f3506Q;
        int i7 = i6 + i6;
        Object obj = objArr[i7];
        obj.getClass();
        Object obj2 = objArr[i7 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f3501M.f3507X;
    }
}
