package u2;

import aa.k;
import android.content.Context;
import com.google.android.gms.maps.GoogleMap;
import com.google.maps.android.clustering.ClusterManager;
import com.google.maps.android.collections.MarkerManager;

/* loaded from: classes.dex */
public final class c extends ClusterManager {

    /* renamed from: a, reason: collision with root package name */
    private final d f34448a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context, GoogleMap googleMap, MarkerManager markerManager) {
        super(context, googleMap, markerManager);
        k.f(context, "context");
        k.f(googleMap, "map");
        k.f(markerManager, "markerManager");
        d dVar = new d(context, googleMap, this);
        this.f34448a = dVar;
        setRenderer(dVar);
    }
}
