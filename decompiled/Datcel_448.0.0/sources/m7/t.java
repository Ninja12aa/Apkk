package m7;

import java.util.Objects;

/* loaded from: classes.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public u f14322a;

    /* renamed from: b, reason: collision with root package name */
    public s f14323b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && t.class == obj.getClass()) {
            t tVar = (t) obj;
            if (this.f14322a.equals(tVar.f14322a) && Objects.equals(this.f14323b, tVar.f14323b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f14322a, this.f14323b);
    }
}
