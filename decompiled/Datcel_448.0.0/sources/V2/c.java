package V2;

import B2.v;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f7028a;

    public c(String str) {
        if (str == null) {
            throw new NullPointerException("name is null");
        }
        this.f7028a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        return this.f7028a.equals(((c) obj).f7028a);
    }

    public final int hashCode() {
        return this.f7028a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return v.n(new StringBuilder("Encoding{name=\""), this.f7028a, "\"}");
    }
}
