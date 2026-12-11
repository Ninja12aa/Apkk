package n3;

import java.util.Map;

/* loaded from: classes.dex */
public final class y extends m {

    /* renamed from: V, reason: collision with root package name */
    public final transient k f11384V;

    /* renamed from: W, reason: collision with root package name */
    public final transient Object[] f11385W;

    /* renamed from: X, reason: collision with root package name */
    public final transient int f11386X;

    public y(k kVar, Object[] objArr, int i5) {
        this.f11384V = kVar;
        this.f11385W = objArr;
        this.f11386X = i5;
    }

    @Override // n3.AbstractC1651b
    public final int b(Object[] objArr) {
        return a().b(objArr);
    }

    @Override // n3.AbstractC1651b, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f11384V.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // n3.AbstractC1651b
    public final boolean j() {
        return true;
    }

    @Override // n3.AbstractC1651b
    /* renamed from: l */
    public final T2.g iterator() {
        return a().listIterator(0);
    }

    @Override // n3.m
    public final h q() {
        return new x(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f11386X;
    }

    @Override // n3.m, n3.AbstractC1651b
    public Object writeReplace() {
        return super.writeReplace();
    }
}
