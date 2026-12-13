package m7;

import java.util.Objects;

/* loaded from: classes.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public Double f14315a;

    /* renamed from: b, reason: collision with root package name */
    public Double f14316b;

    /* renamed from: c, reason: collision with root package name */
    public Long f14317c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && p.class == obj.getClass()) {
            p pVar = (p) obj;
            if (Objects.equals(this.f14315a, pVar.f14315a) && Objects.equals(this.f14316b, pVar.f14316b) && this.f14317c.equals(pVar.f14317c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f14315a, this.f14316b, this.f14317c);
    }
}
