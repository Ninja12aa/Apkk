package c4;

import b4.InterfaceC0735a;
import com.google.android.gms.maps.model.LatLng;
import h4.C1037a;
import io.flutter.plugins.googlemaps.C1093u;
import java.util.Collection;
import java.util.Collections;
import java.util.Set;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: c4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0781a implements i4.a, InterfaceC0735a {

    /* renamed from: a, reason: collision with root package name */
    public final C1093u f6429a;

    /* renamed from: b, reason: collision with root package name */
    public final C1037a f6430b;

    /* renamed from: c, reason: collision with root package name */
    public final LatLng f6431c;

    /* renamed from: d, reason: collision with root package name */
    public final Set f6432d;

    public C0781a(C1093u c1093u) {
        this.f6429a = c1093u;
        LatLng latLng = c1093u.f8269a.f4867H;
        this.f6431c = latLng;
        double d6 = (latLng.f6962L / 360.0d) + 0.5d;
        double sin = Math.sin(Math.toRadians(latLng.f6961H));
        this.f6430b = new C1037a(d6 * 1.0d, (((Math.log((sin + 1.0d) / (1.0d - sin)) * 0.5d) / (-6.283185307179586d)) + 0.5d) * 1.0d);
        this.f6432d = Collections.singleton(c1093u);
    }

    @Override // i4.a
    public final C1037a a() {
        return this.f6430b;
    }

    @Override // b4.InterfaceC0735a
    public final Collection b() {
        return this.f6432d;
    }

    @Override // b4.InterfaceC0735a
    public final int c() {
        return 1;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0781a)) {
            return false;
        }
        return ((C0781a) obj).f6429a.equals(this.f6429a);
    }

    @Override // b4.InterfaceC0735a
    public final LatLng getPosition() {
        return this.f6431c;
    }

    public final int hashCode() {
        return this.f6429a.hashCode();
    }
}
