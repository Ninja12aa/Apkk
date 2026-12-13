package m7;

import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public l f14302a;

    /* renamed from: b, reason: collision with root package name */
    public j f14303b;

    /* renamed from: c, reason: collision with root package name */
    public List f14304c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && k.class == obj.getClass()) {
            k kVar = (k) obj;
            if (this.f14302a.equals(kVar.f14302a) && Objects.equals(this.f14303b, kVar.f14303b) && this.f14304c.equals(kVar.f14304c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f14302a, this.f14303b, this.f14304c);
    }
}
