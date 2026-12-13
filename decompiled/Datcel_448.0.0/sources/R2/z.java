package R2;

import java.util.Set;
import q2.C1156a;
import q2.C1161f;

/* loaded from: classes.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public final C1156a f5835a;

    /* renamed from: b, reason: collision with root package name */
    public final C1161f f5836b;

    /* renamed from: c, reason: collision with root package name */
    public final Set f5837c;

    /* renamed from: d, reason: collision with root package name */
    public final Set f5838d;

    public z(C1156a c1156a, C1161f c1161f, Set set, Set set2) {
        this.f5835a = c1156a;
        this.f5836b = c1161f;
        this.f5837c = set;
        this.f5838d = set2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return kotlin.jvm.internal.k.a(this.f5835a, zVar.f5835a) && kotlin.jvm.internal.k.a(this.f5836b, zVar.f5836b) && kotlin.jvm.internal.k.a(this.f5837c, zVar.f5837c) && kotlin.jvm.internal.k.a(this.f5838d, zVar.f5838d);
    }

    public final int hashCode() {
        int hashCode = this.f5835a.hashCode() * 31;
        C1161f c1161f = this.f5836b;
        return this.f5838d.hashCode() + ((this.f5837c.hashCode() + ((hashCode + (c1161f == null ? 0 : c1161f.hashCode())) * 31)) * 31);
    }

    public final String toString() {
        return "LoginResult(accessToken=" + this.f5835a + ", authenticationToken=" + this.f5836b + ", recentlyGrantedPermissions=" + this.f5837c + ", recentlyDeniedPermissions=" + this.f5838d + ')';
    }
}
