package defpackage;

import r2.AbstractC1198l;
import w0.AbstractC1404c;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final Boolean f8249a;

    public a(Boolean bool) {
        this.f8249a = bool;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return AbstractC1404c.g(AbstractC1198l.m(this.f8249a), AbstractC1198l.m(((a) obj).f8249a));
    }

    public final int hashCode() {
        return AbstractC1198l.m(this.f8249a).hashCode();
    }

    public final String toString() {
        return "IsEnabledMessage(enabled=" + this.f8249a + ")";
    }
}
