package U1;

import java.util.Set;
import t1.C1696b;
import t1.C1701g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class G {

    /* renamed from: a, reason: collision with root package name */
    public final C1696b f4314a;

    /* renamed from: b, reason: collision with root package name */
    public final C1701g f4315b;

    /* renamed from: c, reason: collision with root package name */
    public final Set f4316c;

    /* renamed from: d, reason: collision with root package name */
    public final Set f4317d;

    public G(C1696b c1696b, C1701g c1701g, Set set, Set set2) {
        this.f4314a = c1696b;
        this.f4315b = c1701g;
        this.f4316c = set;
        this.f4317d = set2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof G)) {
            return false;
        }
        G g6 = (G) obj;
        if (G5.i.a(this.f4314a, g6.f4314a) && G5.i.a(this.f4315b, g6.f4315b) && G5.i.a(this.f4316c, g6.f4316c) && G5.i.a(this.f4317d, g6.f4317d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.f4314a.hashCode() * 31;
        C1701g c1701g = this.f4315b;
        if (c1701g == null) {
            hashCode = 0;
        } else {
            hashCode = c1701g.hashCode();
        }
        return this.f4317d.hashCode() + ((this.f4316c.hashCode() + ((hashCode2 + hashCode) * 31)) * 31);
    }

    public final String toString() {
        return "LoginResult(accessToken=" + this.f4314a + ", authenticationToken=" + this.f4315b + ", recentlyGrantedPermissions=" + this.f4316c + ", recentlyDeniedPermissions=" + this.f4317d + ')';
    }
}
