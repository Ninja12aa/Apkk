package D3;

import com.google.android.gms.maps.model.LatLng;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final double f1212a;

    public b(double d4) {
        this.f1212a = d4;
    }

    public final LatLng a(a aVar) {
        double d4 = aVar.f1210a;
        double d6 = this.f1212a;
        return new LatLng(90.0d - Math.toDegrees(Math.atan(Math.exp(((-(0.5d - (aVar.f1211b / d6))) * 2.0d) * 3.141592653589793d)) * 2.0d), ((d4 / d6) - 0.5d) * 360.0d);
    }

    public final a b(LatLng latLng) {
        double d4 = (latLng.f8014T / 360.0d) + 0.5d;
        double sin = Math.sin(Math.toRadians(latLng.f8013S));
        double log = ((Math.log((sin + 1.0d) / (1.0d - sin)) * 0.5d) / (-6.283185307179586d)) + 0.5d;
        double d6 = this.f1212a;
        return new a(d4 * d6, log * d6);
    }
}
