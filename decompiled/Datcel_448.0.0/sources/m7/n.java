package m7;

import java.util.Objects;

/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public Boolean f14310a;

    /* renamed from: b, reason: collision with root package name */
    public Boolean f14311b;

    /* renamed from: c, reason: collision with root package name */
    public Long f14312c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && n.class == obj.getClass()) {
            n nVar = (n) obj;
            if (this.f14310a.equals(nVar.f14310a) && this.f14311b.equals(nVar.f14311b) && Objects.equals(this.f14312c, nVar.f14312c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f14310a, this.f14311b, this.f14312c);
    }
}
