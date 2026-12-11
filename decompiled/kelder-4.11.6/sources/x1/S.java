package x1;

import java.util.List;

/* loaded from: classes.dex */
public final class S {

    /* renamed from: a, reason: collision with root package name */
    public final String f12471a;

    /* renamed from: b, reason: collision with root package name */
    public final List f12472b;

    /* renamed from: c, reason: collision with root package name */
    public final C f12473c;

    public S(String str, List permissionsAsked, C c6) {
        kotlin.jvm.internal.l.f(permissionsAsked, "permissionsAsked");
        this.f12471a = str;
        this.f12472b = permissionsAsked;
        this.f12473c = c6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof S)) {
            return false;
        }
        S s6 = (S) obj;
        return this.f12471a.equals(s6.f12471a) && kotlin.jvm.internal.l.a(this.f12472b, s6.f12472b) && this.f12473c.equals(s6.f12473c);
    }

    public final int hashCode() {
        return this.f12473c.hashCode() + ((this.f12472b.hashCode() + (this.f12471a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "PermissionRequest(id=" + this.f12471a + ", permissionsAsked=" + this.f12472b + ", callback=" + this.f12473c + ')';
    }
}
