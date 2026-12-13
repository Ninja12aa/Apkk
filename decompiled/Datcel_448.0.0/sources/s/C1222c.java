package s;

import java.util.Map;

/* renamed from: s.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1222c implements Map.Entry {

    /* renamed from: a, reason: collision with root package name */
    public final Object f15832a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f15833b;

    /* renamed from: c, reason: collision with root package name */
    public C1222c f15834c;

    /* renamed from: d, reason: collision with root package name */
    public C1222c f15835d;

    public C1222c(Object obj, Object obj2) {
        this.f15832a = obj;
        this.f15833b = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1222c)) {
            return false;
        }
        C1222c c1222c = (C1222c) obj;
        return this.f15832a.equals(c1222c.f15832a) && this.f15833b.equals(c1222c.f15833b);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f15832a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f15833b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f15832a.hashCode() ^ this.f15833b.hashCode();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("An entry modification is not supported");
    }

    public final String toString() {
        return this.f15832a + "=" + this.f15833b;
    }
}
