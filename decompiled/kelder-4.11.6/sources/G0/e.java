package G0;

import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final String f1696a;

    public e(String name) {
        l.f(name, "name");
        this.f1696a = name;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        return l.a(this.f1696a, ((e) obj).f1696a);
    }

    public final int hashCode() {
        return this.f1696a.hashCode();
    }

    public final String toString() {
        return this.f1696a;
    }
}
