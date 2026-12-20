package u2;

import aa.k;
import android.content.Context;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.model.LatLng;
import com.google.maps.android.collections.MarkerManager;
import i4.a0;
import i4.m;
import i4.w;
import z5.o;

/* loaded from: classes.dex */
public final class b extends com.genexus.android.controls.maps.google.a implements o {

    /* renamed from: o, reason: collision with root package name */
    private final MarkerManager f34446o;

    /* renamed from: p, reason: collision with root package name */
    private final c f34447p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(GoogleMap googleMap, MapView mapView, h4.b bVar) {
        super(googleMap, mapView, bVar);
        k.f(googleMap, "googleMap");
        k.f(mapView, "mapView");
        k.f(bVar, "definition");
        MarkerManager markerManager = new MarkerManager(googleMap);
        this.f34446o = markerManager;
        Context context = mapView.getContext();
        k.e(context, "mapView.context");
        this.f34447p = new c(context, googleMap, markerManager);
    }

    public final c F0() {
        return this.f34447p;
    }

    @Override // z5.d
    public boolean K() {
        return true;
    }

    @Override // com.genexus.android.controls.maps.google.a, z5.d
    public void Q(a0 a0Var) {
        k.f(a0Var, "clickListener");
        super.Q(a0Var);
        r0().setOnInfoWindowClickListener(this.f34447p);
    }

    @Override // z5.o
    public void j() {
        this.f34447p.cluster();
    }

    @Override // z5.o
    public void m(String str, m mVar, boolean z10, w.a aVar) {
        k.f(str, "id");
        k.f(mVar, "mapLocation");
        this.f34447p.addItem(new a(new LatLng(mVar.b(), mVar.a()), null, null, str, s0(aVar)));
    }
}
