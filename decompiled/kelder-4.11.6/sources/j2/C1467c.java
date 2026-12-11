package j2;

import B.AbstractC0020i;

/* renamed from: j2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1467c {

    /* renamed from: a, reason: collision with root package name */
    public final String f10265a;

    public C1467c(String str) {
        if (str == null) {
            throw new NullPointerException("name is null");
        }
        this.f10265a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1467c)) {
            return false;
        }
        return this.f10265a.equals(((C1467c) obj).f10265a);
    }

    public final int hashCode() {
        return this.f10265a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return AbstractC0020i.m(new StringBuilder("Encoding{name=\""), this.f10265a, "\"}");
    }
}
