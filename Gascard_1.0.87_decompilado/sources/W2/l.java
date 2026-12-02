package W2;

import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public double f4861a;

    /* renamed from: b, reason: collision with root package name */
    public double f4862b;

    /* renamed from: c, reason: collision with root package name */
    public double f4863c;

    /* renamed from: d, reason: collision with root package name */
    public double f4864d;

    public final LatLngBounds a() {
        v2.v.i("no included points", !Double.isNaN(this.f4863c));
        return new LatLngBounds(new LatLng(this.f4861a, this.f4863c), new LatLng(this.f4862b, this.f4864d));
    }

    public final void b(LatLng latLng) {
        v2.v.h("point must not be null", latLng);
        double d6 = this.f4861a;
        double d7 = latLng.f6961H;
        this.f4861a = Math.min(d6, d7);
        this.f4862b = Math.max(this.f4862b, d7);
        double d8 = latLng.f6962L;
        if (Double.isNaN(this.f4863c)) {
            this.f4863c = d8;
            this.f4864d = d8;
            return;
        }
        double d9 = this.f4863c;
        double d10 = this.f4864d;
        if (d9 <= d10) {
            if (d9 <= d8 && d8 <= d10) {
                return;
            }
        } else if (d9 <= d8 || d8 <= d10) {
            return;
        }
        if (((d9 - d8) + 360.0d) % 360.0d < ((d8 - d10) + 360.0d) % 360.0d) {
            this.f4863c = d8;
        } else {
            this.f4864d = d8;
        }
    }
}
