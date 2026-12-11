package X2;

import java.util.AbstractMap;

/* loaded from: classes.dex */
public final class V4 extends S4 {

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ W4 f3741U;

    public V4(W4 w42) {
        this.f3741U = w42;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i5) {
        W4 w42 = this.f3741U;
        AbstractC0321s3.a(i5, w42.f3747W);
        int i6 = i5 + i5;
        Object[] objArr = w42.f3746V;
        Object obj = objArr[i6];
        obj.getClass();
        Object obj2 = objArr[i6 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f3741U.f3747W;
    }
}
