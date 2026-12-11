package C3;

import com.google.android.gms.maps.model.LatLng;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class f implements E3.a {

    /* renamed from: d, reason: collision with root package name */
    public static final D3.b f886d = new D3.b(1.0d);

    /* renamed from: a, reason: collision with root package name */
    public final LatLng f887a;

    /* renamed from: b, reason: collision with root package name */
    public final D3.a f888b;

    /* renamed from: c, reason: collision with root package name */
    public final double f889c;

    public f(LatLng latLng, double d4) {
        l.f(latLng, "latLng");
        D3.a b2 = f886d.b(latLng);
        d4 = d4 < 0.0d ? 1.0d : d4;
        this.f887a = latLng;
        this.f888b = b2;
        this.f889c = d4;
    }

    @Override // E3.a
    public final D3.a a() {
        return this.f888b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return l.a(this.f887a, fVar.f887a) && l.a(this.f888b, fVar.f888b) && Double.compare(this.f889c, fVar.f889c) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f889c) + ((this.f888b.hashCode() + (this.f887a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "WeightedLatLng(latLng=" + this.f887a + ", point=" + this.f888b + ", intensity=" + this.f889c + ")";
    }
}
