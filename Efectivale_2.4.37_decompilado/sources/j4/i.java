package j4;

import java.util.Set;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class i extends f {

    /* renamed from: b, reason: collision with root package name */
    private final k4.h f13051b = new k4.h();

    public boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof i) || !((i) obj).f13051b.equals(this.f13051b)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public void h(String str, f fVar) {
        k4.h hVar = this.f13051b;
        if (fVar == null) {
            fVar = h.f13050b;
        }
        hVar.put(str, fVar);
    }

    public int hashCode() {
        return this.f13051b.hashCode();
    }

    public Set i() {
        return this.f13051b.entrySet();
    }
}
