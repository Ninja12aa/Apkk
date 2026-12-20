package r3;

import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public class g implements Serializable {

    /* renamed from: d, reason: collision with root package name */
    public static final g f33389d = new g(null, null, null);

    /* renamed from: a, reason: collision with root package name */
    private final b f33390a;

    /* renamed from: b, reason: collision with root package name */
    private final f f33391b;

    /* renamed from: c, reason: collision with root package name */
    private final String f33392c;

    private g(b bVar, f fVar, String str) {
        this.f33390a = bVar;
        this.f33391b = fVar;
        this.f33392c = str;
    }

    public static g a(b bVar, String str, f fVar) {
        return new g(bVar, fVar, str);
    }

    public static g f(b bVar, String str) {
        return new g(bVar, null, str);
    }

    public static g g(b bVar) {
        return new g(bVar, null, null);
    }

    public String b() {
        return this.f33392c;
    }

    public b c() {
        return this.f33390a;
    }

    public f d() {
        return this.f33391b;
    }

    public boolean e() {
        return this.f33392c != null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Objects.equals(this.f33390a, gVar.f33390a) && Objects.equals(this.f33391b, gVar.f33391b) && Objects.equals(this.f33392c, gVar.f33392c);
    }

    public int hashCode() {
        return Objects.hash(this.f33390a, this.f33391b, this.f33392c);
    }
}
