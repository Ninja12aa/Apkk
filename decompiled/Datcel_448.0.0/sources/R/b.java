package R;

import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public String f5627a;

    /* renamed from: b, reason: collision with root package name */
    public String f5628b;

    /* renamed from: c, reason: collision with root package name */
    public List f5629c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Objects.equals(this.f5627a, bVar.f5627a) && Objects.equals(this.f5628b, bVar.f5628b) && Objects.equals(this.f5629c, bVar.f5629c);
    }

    public final int hashCode() {
        return Objects.hash(this.f5627a, this.f5628b, this.f5629c);
    }
}
