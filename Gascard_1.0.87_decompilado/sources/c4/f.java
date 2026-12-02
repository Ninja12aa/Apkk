package c4;

import b4.InterfaceC0735a;
import com.google.android.gms.maps.model.LatLng;
import java.util.Collection;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class f implements InterfaceC0735a {

    /* renamed from: a, reason: collision with root package name */
    public final LatLng f6444a;

    /* renamed from: b, reason: collision with root package name */
    public final LinkedHashSet f6445b = new LinkedHashSet();

    public f(LatLng latLng) {
        this.f6444a = latLng;
    }

    @Override // b4.InterfaceC0735a
    public final Collection b() {
        return this.f6445b;
    }

    @Override // b4.InterfaceC0735a
    public final int c() {
        return this.f6445b.size();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (fVar.f6444a.equals(this.f6444a) && fVar.f6445b.equals(this.f6445b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // b4.InterfaceC0735a
    public final LatLng getPosition() {
        return this.f6444a;
    }

    public final int hashCode() {
        return this.f6445b.hashCode() + this.f6444a.hashCode();
    }

    public final String toString() {
        return "StaticCluster{mCenter=" + this.f6444a + ", mItems.size=" + this.f6445b.size() + '}';
    }
}
