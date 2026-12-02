package p;

import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: p.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1531c implements Map.Entry {

    /* renamed from: H, reason: collision with root package name */
    public final Object f12327H;

    /* renamed from: L, reason: collision with root package name */
    public final Object f12328L;

    /* renamed from: M, reason: collision with root package name */
    public C1531c f12329M;

    /* renamed from: Q, reason: collision with root package name */
    public C1531c f12330Q;

    public C1531c(Object obj, Object obj2) {
        this.f12327H = obj;
        this.f12328L = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1531c)) {
            return false;
        }
        C1531c c1531c = (C1531c) obj;
        if (this.f12327H.equals(c1531c.f12327H) && this.f12328L.equals(c1531c.f12328L)) {
            return true;
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f12327H;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f12328L;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f12327H.hashCode() ^ this.f12328L.hashCode();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("An entry modification is not supported");
    }

    public final String toString() {
        return this.f12327H + "=" + this.f12328L;
    }
}
