package e3;

import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;

/* loaded from: classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public double f8672a;

    /* renamed from: b, reason: collision with root package name */
    public double f8673b;

    /* renamed from: c, reason: collision with root package name */
    public double f8674c;

    /* renamed from: d, reason: collision with root package name */
    public double f8675d;

    public final LatLngBounds a() {
        F2.C.k(!Double.isNaN(this.f8674c), "no included points");
        return new LatLngBounds(new LatLng(this.f8672a, this.f8674c), new LatLng(this.f8673b, this.f8675d));
    }

    public final void b(LatLng latLng) {
        F2.C.i(latLng, "point must not be null");
        double d4 = this.f8672a;
        double d6 = latLng.f8013S;
        this.f8672a = Math.min(d4, d6);
        this.f8673b = Math.max(this.f8673b, d6);
        boolean isNaN = Double.isNaN(this.f8674c);
        double d7 = latLng.f8014T;
        if (isNaN) {
            this.f8674c = d7;
            this.f8675d = d7;
            return;
        }
        double d8 = this.f8674c;
        double d9 = this.f8675d;
        if (d8 <= d9) {
            if (d8 <= d7 && d7 <= d9) {
                return;
            }
        } else if (d8 <= d7 || d7 <= d9) {
            return;
        }
        if (((d8 - d7) + 360.0d) % 360.0d < ((d7 - d9) + 360.0d) % 360.0d) {
            this.f8674c = d7;
        } else {
            this.f8675d = d7;
        }
    }
}
