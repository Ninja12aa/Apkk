package f7;

import java.util.Map;
import java.util.Objects;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public String f12034a;

    /* renamed from: b, reason: collision with root package name */
    public f f12035b;

    /* renamed from: c, reason: collision with root package name */
    public Boolean f12036c;

    /* renamed from: d, reason: collision with root package name */
    public Map f12037d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && g.class == obj.getClass()) {
            g gVar = (g) obj;
            if (this.f12034a.equals(gVar.f12034a) && this.f12035b.equals(gVar.f12035b) && Objects.equals(this.f12036c, gVar.f12036c) && this.f12037d.equals(gVar.f12037d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f12034a, this.f12035b, this.f12036c, this.f12037d);
    }
}
