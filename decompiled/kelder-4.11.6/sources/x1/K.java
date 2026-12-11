package x1;

import java.util.List;

/* loaded from: classes.dex */
public final class K {

    /* renamed from: a, reason: collision with root package name */
    public final J f12447a;

    /* renamed from: b, reason: collision with root package name */
    public final I f12448b;

    /* renamed from: c, reason: collision with root package name */
    public final Long f12449c;

    public K(J j, I i5, Long l6) {
        this.f12447a = j;
        this.f12448b = i5;
        this.f12449c = l6;
    }

    public final List a() {
        J j = this.f12447a;
        Integer valueOf = j != null ? Integer.valueOf(j.f12446S) : null;
        I i5 = this.f12448b;
        return G4.l.f(valueOf, i5 != null ? Integer.valueOf(i5.f12443S) : null, this.f12449c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof K)) {
            return false;
        }
        K k6 = (K) obj;
        return this.f12447a == k6.f12447a && this.f12448b == k6.f12448b && kotlin.jvm.internal.l.a(this.f12449c, k6.f12449c);
    }

    public final int hashCode() {
        J j = this.f12447a;
        int hashCode = (j == null ? 0 : j.hashCode()) * 31;
        I i5 = this.f12448b;
        int hashCode2 = (hashCode + (i5 == null ? 0 : i5.hashCode())) * 31;
        Long l6 = this.f12449c;
        return hashCode2 + (l6 != null ? l6.hashCode() : 0);
    }

    public final String toString() {
        return "CupertinoVideoOptions(fileType=" + this.f12447a + ", codec=" + this.f12448b + ", fps=" + this.f12449c + ')';
    }
}
