package r7;

import r2.AbstractC1198l;
import w0.AbstractC1404c;

/* loaded from: classes.dex */
public final class k extends p {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f15790a;

    public k(boolean z8) {
        this.f15790a = z8;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return AbstractC1404c.f(AbstractC1198l.m(Boolean.valueOf(this.f15790a)), AbstractC1198l.m(Boolean.valueOf(((k) obj).f15790a)));
    }

    public final int hashCode() {
        return AbstractC1198l.m(Boolean.valueOf(this.f15790a)).hashCode();
    }

    public final String toString() {
        return "IsPlayingStateEvent(isPlaying=" + this.f15790a + ")";
    }
}
