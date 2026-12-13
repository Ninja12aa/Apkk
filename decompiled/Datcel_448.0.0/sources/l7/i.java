package l7;

import java.util.Objects;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public String f14225a;

    /* renamed from: b, reason: collision with root package name */
    public String f14226b;

    /* renamed from: c, reason: collision with root package name */
    public String f14227c;

    /* renamed from: d, reason: collision with root package name */
    public String f14228d;

    /* renamed from: e, reason: collision with root package name */
    public String f14229e;

    /* renamed from: f, reason: collision with root package name */
    public String f14230f;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && i.class == obj.getClass()) {
            i iVar = (i) obj;
            if (Objects.equals(this.f14225a, iVar.f14225a) && this.f14226b.equals(iVar.f14226b) && this.f14227c.equals(iVar.f14227c) && Objects.equals(this.f14228d, iVar.f14228d) && Objects.equals(this.f14229e, iVar.f14229e) && Objects.equals(this.f14230f, iVar.f14230f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f14225a, this.f14226b, this.f14227c, this.f14228d, this.f14229e, this.f14230f);
    }
}
