package t0;

import java.util.List;
import java.util.Objects;

/* renamed from: t0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1738a {

    /* renamed from: a, reason: collision with root package name */
    public String f11779a;

    /* renamed from: b, reason: collision with root package name */
    public String f11780b;

    /* renamed from: c, reason: collision with root package name */
    public List f11781c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1738a)) {
            return false;
        }
        C1738a c1738a = (C1738a) obj;
        return Objects.equals(this.f11779a, c1738a.f11779a) && Objects.equals(this.f11780b, c1738a.f11780b) && Objects.equals(this.f11781c, c1738a.f11781c);
    }

    public final int hashCode() {
        return Objects.hash(this.f11779a, this.f11780b, this.f11781c);
    }
}
