package l7;

import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public List f14215a;

    /* renamed from: b, reason: collision with root package name */
    public h f14216b;

    /* renamed from: c, reason: collision with root package name */
    public String f14217c;

    /* renamed from: d, reason: collision with root package name */
    public String f14218d;

    /* renamed from: e, reason: collision with root package name */
    public String f14219e;

    /* renamed from: f, reason: collision with root package name */
    public Boolean f14220f;

    /* renamed from: g, reason: collision with root package name */
    public String f14221g;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && f.class == obj.getClass()) {
            f fVar = (f) obj;
            if (this.f14215a.equals(fVar.f14215a) && this.f14216b.equals(fVar.f14216b) && Objects.equals(this.f14217c, fVar.f14217c) && Objects.equals(this.f14218d, fVar.f14218d) && Objects.equals(this.f14219e, fVar.f14219e) && this.f14220f.equals(fVar.f14220f) && Objects.equals(this.f14221g, fVar.f14221g)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f14215a, this.f14216b, this.f14217c, this.f14218d, this.f14219e, this.f14220f, this.f14221g);
    }
}
