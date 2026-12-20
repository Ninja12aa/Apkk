package p151j8;

import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: compiled from: SphericalMercatorProjection.java */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f30640a;

    public b(double d10) {
        this.f30640a = d10;
    }

    public final LatLng a(p119h8.b bVar) {
        double d10 = bVar.f28703a;
        double d11 = this.f30640a;
        return new LatLng(90.0d - Math.toDegrees(Math.atan(Math.exp(((-(0.5d - (bVar.f28704b / d11))) * 2.0d) * 3.141592653589793d)) * 2.0d), ((d10 / d11) - 0.5d) * 360.0d);
    }

    public final a b(LatLng latLng) {
        double d10 = (latLng.f19449b / 360.0d) + 0.5d;
        double dSin = Math.sin(Math.toRadians(latLng.f19448a));
        double dLog = ((Math.log((dSin + 1.0d) / (1.0d - dSin)) * 0.5d) / (-6.283185307179586d)) + 0.5d;
        double d11 = this.f30640a;
        return new a(d10 * d11, dLog * d11);
    }
}
