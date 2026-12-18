package j4;

import java.util.Set;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class i extends f {

    /* renamed from: b, reason: collision with root package name */
    private final k4.h f13048b = new k4.h();

    public boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof i) || !((i) obj).f13048b.equals(this.f13048b)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public void h(String str, f fVar) {
        k4.h hVar = this.f13048b;
        if (fVar == null) {
            fVar = h.f13047b;
        }
        hVar.put(str, fVar);
    }

    public int hashCode() {
        return this.f13048b.hashCode();
    }

    public Set i() {
        return this.f13048b.entrySet();
    }
}
