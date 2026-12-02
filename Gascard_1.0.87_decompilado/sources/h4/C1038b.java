package h4;

import com.google.android.gms.maps.model.LatLng;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: h4.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1038b {

    /* renamed from: a, reason: collision with root package name */
    public final double f7679a;

    public C1038b(double d6) {
        this.f7679a = d6;
    }

    public final LatLng a(C1037a c1037a) {
        double d6 = c1037a.f7677a;
        double d7 = this.f7679a;
        return new LatLng(90.0d - Math.toDegrees(Math.atan(Math.exp(((-(0.5d - (c1037a.f7678b / d7))) * 2.0d) * 3.141592653589793d)) * 2.0d), ((d6 / d7) - 0.5d) * 360.0d);
    }

    public final C1037a b(LatLng latLng) {
        double d6 = (latLng.f6962L / 360.0d) + 0.5d;
        double sin = Math.sin(Math.toRadians(latLng.f6961H));
        double log = ((Math.log((sin + 1.0d) / (1.0d - sin)) * 0.5d) / (-6.283185307179586d)) + 0.5d;
        double d7 = this.f7679a;
        return new C1037a(d6 * d7, log * d7);
    }
}
