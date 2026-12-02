package m0;

import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: m0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1393b {

    /* renamed from: a, reason: collision with root package name */
    public final Object f11702a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f11703b;

    public C1393b(Object obj, Object obj2) {
        this.f11702a = obj;
        this.f11703b = obj2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1393b)) {
            return false;
        }
        C1393b c1393b = (C1393b) obj;
        if (!Objects.equals(c1393b.f11702a, this.f11702a) || !Objects.equals(c1393b.f11703b, this.f11703b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode;
        int i6 = 0;
        Object obj = this.f11702a;
        if (obj == null) {
            hashCode = 0;
        } else {
            hashCode = obj.hashCode();
        }
        Object obj2 = this.f11703b;
        if (obj2 != null) {
            i6 = obj2.hashCode();
        }
        return i6 ^ hashCode;
    }

    public final String toString() {
        return "Pair{" + this.f11702a + " " + this.f11703b + "}";
    }
}
