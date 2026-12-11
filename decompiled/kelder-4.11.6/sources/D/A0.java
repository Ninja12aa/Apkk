package D;

import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/* loaded from: classes.dex */
public final class A0 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f890a;

    /* renamed from: b, reason: collision with root package name */
    public final Set f891b;

    /* renamed from: c, reason: collision with root package name */
    public final Set f892c;

    public A0(boolean z2, HashSet hashSet, HashSet hashSet2) {
        this.f890a = z2;
        this.f891b = hashSet == null ? Collections.EMPTY_SET : new HashSet(hashSet);
        this.f892c = hashSet2 == null ? Collections.EMPTY_SET : new HashSet(hashSet2);
    }

    public final boolean a(Class cls, boolean z2) {
        if (this.f891b.contains(cls)) {
            return true;
        }
        return !this.f892c.contains(cls) && this.f890a && z2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof A0)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        A0 a02 = (A0) obj;
        return this.f890a == a02.f890a && Objects.equals(this.f891b, a02.f891b) && Objects.equals(this.f892c, a02.f892c);
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.f890a), this.f891b, this.f892c);
    }

    public final String toString() {
        return "QuirkSettings{enabledWhenDeviceHasQuirk=" + this.f890a + ", forceEnabledQuirks=" + this.f891b + ", forceDisabledQuirks=" + this.f892c + '}';
    }
}
