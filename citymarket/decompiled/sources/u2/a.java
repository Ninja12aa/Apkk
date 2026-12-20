package u2;

import aa.k;
import com.google.android.gms.maps.model.BitmapDescriptor;
import com.google.android.gms.maps.model.LatLng;
import com.google.maps.android.clustering.ClusterItem;

/* loaded from: classes.dex */
public final class a implements ClusterItem {

    /* renamed from: a, reason: collision with root package name */
    private final LatLng f34441a;

    /* renamed from: b, reason: collision with root package name */
    private final String f34442b;

    /* renamed from: c, reason: collision with root package name */
    private final String f34443c;

    /* renamed from: d, reason: collision with root package name */
    private final String f34444d;

    /* renamed from: e, reason: collision with root package name */
    private final BitmapDescriptor f34445e;

    public a(LatLng latLng, String str, String str2, String str3, BitmapDescriptor bitmapDescriptor) {
        k.f(latLng, "position");
        this.f34441a = latLng;
        this.f34442b = str;
        this.f34443c = str2;
        this.f34444d = str3;
        this.f34445e = bitmapDescriptor;
    }

    public final BitmapDescriptor a() {
        return this.f34445e;
    }

    public final String b() {
        return this.f34444d;
    }

    @Override // com.google.maps.android.clustering.ClusterItem
    public LatLng getPosition() {
        return this.f34441a;
    }

    @Override // com.google.maps.android.clustering.ClusterItem
    public String getSnippet() {
        return this.f34443c;
    }

    @Override // com.google.maps.android.clustering.ClusterItem
    public String getTitle() {
        return this.f34442b;
    }
}
