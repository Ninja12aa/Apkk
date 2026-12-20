package u2;

import aa.k;
import android.content.Context;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.model.BitmapDescriptor;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.maps.android.clustering.ClusterManager;
import com.google.maps.android.clustering.view.DefaultClusterRenderer;

/* loaded from: classes.dex */
public final class d extends DefaultClusterRenderer {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context, GoogleMap googleMap, ClusterManager clusterManager) {
        super(context, googleMap, clusterManager);
        k.f(context, "context");
        k.f(googleMap, "map");
        k.f(clusterManager, "clusterManager");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.maps.android.clustering.view.DefaultClusterRenderer
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBeforeClusterItemRendered(a aVar, MarkerOptions markerOptions) {
        k.f(aVar, "item");
        k.f(markerOptions, "markerOptions");
        super.onBeforeClusterItemRendered(aVar, markerOptions);
        String title = aVar.getTitle();
        if (title != null) {
            markerOptions.title(title);
        }
        String snippet = aVar.getSnippet();
        if (snippet != null) {
            markerOptions.snippet(snippet);
        }
        BitmapDescriptor a10 = aVar.a();
        if (a10 != null) {
            markerOptions.icon(a10);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.maps.android.clustering.view.DefaultClusterRenderer
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onClusterItemRendered(a aVar, Marker marker) {
        k.f(aVar, "clusterItem");
        k.f(marker, "marker");
        super.onClusterItemRendered(aVar, marker);
        marker.setTag(aVar.b());
    }
}
