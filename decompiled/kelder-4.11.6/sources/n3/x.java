package n3;

import X2.E4;
import java.util.AbstractMap;
import java.util.Objects;

/* loaded from: classes.dex */
public final class x extends h {

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ y f11383U;

    public x(y yVar) {
        this.f11383U = yVar;
    }

    @Override // java.util.List
    public final Object get(int i5) {
        y yVar = this.f11383U;
        E4.d(i5, yVar.f11386X);
        int i6 = i5 * 2;
        Object[] objArr = yVar.f11385W;
        Object obj = objArr[i6];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i6 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // n3.AbstractC1651b
    public final boolean j() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f11383U.f11386X;
    }

    @Override // n3.h, n3.AbstractC1651b
    public Object writeReplace() {
        return super.writeReplace();
    }
}
