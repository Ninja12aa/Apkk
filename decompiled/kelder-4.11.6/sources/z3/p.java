package z3;

import com.google.android.gms.maps.model.LatLng;

/* loaded from: classes.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final e3.o f12759a;

    /* renamed from: b, reason: collision with root package name */
    public LatLng f12760b;

    public p(e3.o oVar) {
        this.f12759a = oVar;
        this.f12760b = oVar.b();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof p)) {
            return false;
        }
        return this.f12759a.equals(((p) obj).f12759a);
    }

    public final int hashCode() {
        return this.f12759a.hashCode();
    }
}
