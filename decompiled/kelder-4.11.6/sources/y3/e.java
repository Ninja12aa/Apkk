package y3;

import com.google.android.gms.maps.model.LatLng;
import java.util.Collection;
import java.util.LinkedHashSet;
import x3.InterfaceC1882a;

/* loaded from: classes.dex */
public final class e implements InterfaceC1882a {

    /* renamed from: a, reason: collision with root package name */
    public final LatLng f12667a;

    /* renamed from: b, reason: collision with root package name */
    public final LinkedHashSet f12668b = new LinkedHashSet();

    public e(LatLng latLng) {
        this.f12667a = latLng;
    }

    @Override // x3.InterfaceC1882a
    public final Collection b() {
        return this.f12668b;
    }

    @Override // x3.InterfaceC1882a
    public final int c() {
        return this.f12668b.size();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return eVar.f12667a.equals(this.f12667a) && eVar.f12668b.equals(this.f12668b);
    }

    @Override // x3.InterfaceC1882a
    public final LatLng getPosition() {
        return this.f12667a;
    }

    public final int hashCode() {
        return this.f12668b.hashCode() + this.f12667a.hashCode();
    }

    public final String toString() {
        return "StaticCluster{mCenter=" + this.f12667a + ", mItems.size=" + this.f12668b.size() + '}';
    }
}
