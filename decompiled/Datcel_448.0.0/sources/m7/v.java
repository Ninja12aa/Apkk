package m7;

import java.util.Objects;

/* loaded from: classes.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public Long f14326a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || v.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.f14326a, ((v) obj).f14326a);
    }

    public final int hashCode() {
        return Objects.hash(this.f14326a);
    }
}
