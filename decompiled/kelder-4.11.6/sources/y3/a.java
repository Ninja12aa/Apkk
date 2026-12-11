package y3;

import com.google.android.gms.maps.model.LatLng;
import java.util.Collection;
import java.util.Collections;
import java.util.Set;
import x3.InterfaceC1882a;
import x3.InterfaceC1883b;

/* loaded from: classes.dex */
public final class a implements E3.a, InterfaceC1882a {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1883b f12655a;

    /* renamed from: b, reason: collision with root package name */
    public final D3.a f12656b;

    /* renamed from: c, reason: collision with root package name */
    public final LatLng f12657c;

    /* renamed from: d, reason: collision with root package name */
    public final Set f12658d;

    public a(InterfaceC1883b interfaceC1883b) {
        this.f12655a = interfaceC1883b;
        LatLng position = interfaceC1883b.getPosition();
        this.f12657c = position;
        double d4 = (position.f8014T / 360.0d) + 0.5d;
        double sin = Math.sin(Math.toRadians(position.f8013S));
        this.f12656b = new D3.a(d4 * 1.0d, (((Math.log((sin + 1.0d) / (1.0d - sin)) * 0.5d) / (-6.283185307179586d)) + 0.5d) * 1.0d);
        this.f12658d = Collections.singleton(interfaceC1883b);
    }

    @Override // E3.a
    public final D3.a a() {
        return this.f12656b;
    }

    @Override // x3.InterfaceC1882a
    public final Collection b() {
        return this.f12658d;
    }

    @Override // x3.InterfaceC1882a
    public final int c() {
        return 1;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            return ((a) obj).f12655a.equals(this.f12655a);
        }
        return false;
    }

    @Override // x3.InterfaceC1882a
    public final LatLng getPosition() {
        return this.f12657c;
    }

    public final int hashCode() {
        return this.f12655a.hashCode();
    }
}
