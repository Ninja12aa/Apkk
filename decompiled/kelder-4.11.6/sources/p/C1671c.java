package p;

import java.util.Map;

/* renamed from: p.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1671c implements Map.Entry {

    /* renamed from: S, reason: collision with root package name */
    public final Object f11460S;

    /* renamed from: T, reason: collision with root package name */
    public final Object f11461T;

    /* renamed from: U, reason: collision with root package name */
    public C1671c f11462U;

    /* renamed from: V, reason: collision with root package name */
    public C1671c f11463V;

    public C1671c(Object obj, Object obj2) {
        this.f11460S = obj;
        this.f11461T = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1671c)) {
            return false;
        }
        C1671c c1671c = (C1671c) obj;
        return this.f11460S.equals(c1671c.f11460S) && this.f11461T.equals(c1671c.f11461T);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f11460S;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f11461T;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f11460S.hashCode() ^ this.f11461T.hashCode();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("An entry modification is not supported");
    }

    public final String toString() {
        return this.f11460S + "=" + this.f11461T;
    }
}
