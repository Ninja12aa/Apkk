package H;

import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: H.v0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0105v0 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f1369a;

    /* renamed from: b, reason: collision with root package name */
    public final Set f1370b;

    /* renamed from: c, reason: collision with root package name */
    public final Set f1371c;

    public C0105v0(boolean z3, HashSet hashSet, HashSet hashSet2) {
        Set hashSet3;
        Set hashSet4;
        this.f1369a = z3;
        if (hashSet == null) {
            hashSet3 = Collections.EMPTY_SET;
        } else {
            hashSet3 = new HashSet(hashSet);
        }
        this.f1370b = hashSet3;
        if (hashSet2 == null) {
            hashSet4 = Collections.EMPTY_SET;
        } else {
            hashSet4 = new HashSet(hashSet2);
        }
        this.f1371c = hashSet4;
    }

    public final boolean a(Class cls, boolean z3) {
        if (!this.f1370b.contains(cls)) {
            if (!this.f1371c.contains(cls) && this.f1369a && z3) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0105v0)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C0105v0 c0105v0 = (C0105v0) obj;
        if (this.f1369a != c0105v0.f1369a || !Objects.equals(this.f1370b, c0105v0.f1370b) || !Objects.equals(this.f1371c, c0105v0.f1371c)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.f1369a), this.f1370b, this.f1371c);
    }

    public final String toString() {
        return "QuirkSettings{enabledWhenDeviceHasQuirk=" + this.f1369a + ", forceEnabledQuirks=" + this.f1370b + ", forceDisabledQuirks=" + this.f1371c + '}';
    }
}
