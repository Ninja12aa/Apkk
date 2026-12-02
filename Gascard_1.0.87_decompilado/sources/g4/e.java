package g4;

import G5.i;
import com.google.android.gms.maps.model.LatLng;
import h4.C1037a;
import h4.C1038b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e implements i4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final C1038b f7635d = new C1038b(1.0d);

    /* renamed from: a, reason: collision with root package name */
    public final LatLng f7636a;

    /* renamed from: b, reason: collision with root package name */
    public final C1037a f7637b;

    /* renamed from: c, reason: collision with root package name */
    public final double f7638c;

    public e(LatLng latLng, double d6) {
        C1037a b6 = f7635d.b(latLng);
        d6 = d6 < 0.0d ? 1.0d : d6;
        this.f7636a = latLng;
        this.f7637b = b6;
        this.f7638c = d6;
    }

    @Override // i4.a
    public final C1037a a() {
        return this.f7637b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (i.a(this.f7636a, eVar.f7636a) && i.a(this.f7637b, eVar.f7637b) && Double.compare(this.f7638c, eVar.f7638c) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Double.hashCode(this.f7638c) + ((this.f7637b.hashCode() + (this.f7636a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "WeightedLatLng(latLng=" + this.f7636a + ", point=" + this.f7637b + ", intensity=" + this.f7638c + ")";
    }
}
