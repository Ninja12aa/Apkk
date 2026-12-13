package r7;

import r2.AbstractC1198l;
import w0.AbstractC1404c;

/* loaded from: classes.dex */
public final class t extends p {

    /* renamed from: a, reason: collision with root package name */
    public final o f15808a;

    public t(o oVar) {
        this.f15808a = oVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof t)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return AbstractC1404c.f(AbstractC1198l.m(this.f15808a), AbstractC1198l.m(((t) obj).f15808a));
    }

    public final int hashCode() {
        return AbstractC1198l.m(this.f15808a).hashCode();
    }

    public final String toString() {
        return "PlaybackStateChangeEvent(state=" + this.f15808a + ")";
    }
}
