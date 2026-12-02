package d4;

import W2.n;
import com.google.android.gms.maps.model.LatLng;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final n f7157a;

    /* renamed from: b, reason: collision with root package name */
    public LatLng f7158b;

    public f(n nVar) {
        this.f7157a = nVar;
        this.f7158b = nVar.b();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f7157a.equals(((f) obj).f7157a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f7157a.hashCode();
    }
}
