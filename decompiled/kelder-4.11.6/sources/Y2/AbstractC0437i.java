package Y2;

import java.util.Map;
import java.util.Set;

/* renamed from: Y2.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0437i {

    /* renamed from: S, reason: collision with root package name */
    public transient C0365a f4741S;

    /* renamed from: T, reason: collision with root package name */
    public transient C0383c f4742T;

    public final Map a() {
        C0383c c0383c = this.f4742T;
        if (c0383c != null) {
            return c0383c;
        }
        C0446j c0446j = (C0446j) this;
        C0383c c0383c2 = new C0383c(c0446j, c0446j.f4753U);
        this.f4742T = c0383c2;
        return c0383c2;
    }

    public final Set b() {
        C0365a c0365a = this.f4741S;
        if (c0365a != null) {
            return c0365a;
        }
        C0446j c0446j = (C0446j) this;
        C0365a c0365a2 = new C0365a(c0446j, c0446j.f4753U);
        this.f4741S = c0365a2;
        return c0365a2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC0437i) {
            return a().equals(((AbstractC0437i) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return ((C0383c) a()).f4661U.hashCode();
    }

    public final String toString() {
        return ((C0383c) a()).f4661U.toString();
    }
}
