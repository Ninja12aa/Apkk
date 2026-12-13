package m7;

import java.util.Objects;

/* loaded from: classes.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public p f14318a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || q.class != obj.getClass()) {
            return false;
        }
        return this.f14318a.equals(((q) obj).f14318a);
    }

    public final int hashCode() {
        return Objects.hash(this.f14318a);
    }
}
