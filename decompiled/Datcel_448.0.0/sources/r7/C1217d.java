package r7;

import r2.AbstractC1198l;
import w0.AbstractC1404c;

/* renamed from: r7.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1217d extends p {

    /* renamed from: a, reason: collision with root package name */
    public final String f15758a;

    public C1217d(String str) {
        this.f15758a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1217d)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return AbstractC1404c.f(AbstractC1198l.m(this.f15758a), AbstractC1198l.m(((C1217d) obj).f15758a));
    }

    public final int hashCode() {
        return AbstractC1198l.m(this.f15758a).hashCode();
    }

    public final String toString() {
        return B2.v.n(new StringBuilder("AudioTrackChangedEvent(selectedTrackId="), this.f15758a, ")");
    }
}
