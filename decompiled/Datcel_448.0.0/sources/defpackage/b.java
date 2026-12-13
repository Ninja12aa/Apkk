package defpackage;

import r2.AbstractC1198l;
import w0.AbstractC1404c;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final Boolean f9297a;

    public b(Boolean bool) {
        this.f9297a = bool;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return AbstractC1404c.g(AbstractC1198l.m(this.f9297a), AbstractC1198l.m(((b) obj).f9297a));
    }

    public final int hashCode() {
        return AbstractC1198l.m(this.f9297a).hashCode();
    }

    public final String toString() {
        return "ToggleMessage(enable=" + this.f9297a + ")";
    }
}
