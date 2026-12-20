package io.flutter.plugins.googlemaps;

import Q5.C1015c;
import Q5.C1026n;
import androidx.annotation.NonNull;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import p275r5.C3247p;

/* JADX INFO: loaded from: classes3.dex */
class GroundOverlayBuilder implements GroundOverlaySink {

    @NonNull
    private final C1026n groundOverlayOptions = new C1026n();

    public C1026n build() {
        return this.groundOverlayOptions;
    }

    @Override // io.flutter.plugins.googlemaps.GroundOverlaySink
    public void setAnchor(float f10, float f11) {
        C1026n c1026n = this.groundOverlayOptions;
        c1026n.f6256j = f10;
        c1026n.f6257k = f11;
    }

    @Override // io.flutter.plugins.googlemaps.GroundOverlaySink
    public void setBearing(float f10) {
        this.groundOverlayOptions.f6252f = ((f10 % 360.0f) + 360.0f) % 360.0f;
    }

    @Override // io.flutter.plugins.googlemaps.GroundOverlaySink
    public void setClickable(boolean z10) {
        this.groundOverlayOptions.f6258l = z10;
    }

    @Override // io.flutter.plugins.googlemaps.GroundOverlaySink
    public void setImage(@NonNull C1015c c1015c) {
        C1026n c1026n = this.groundOverlayOptions;
        c1026n.getClass();
        C3247p.i(c1015c, "imageDescriptor must not be null");
        c1026n.f6247a = c1015c;
    }

    @Override // io.flutter.plugins.googlemaps.GroundOverlaySink
    public void setPosition(@NonNull LatLng latLng, @NonNull Float f10, Float f11) {
        if (f11 == null) {
            C1026n c1026n = this.groundOverlayOptions;
            float fFloatValue = f10.floatValue();
            C3247p.j("Position has already been set using positionFromBounds", c1026n.f6251e == null);
            C3247p.a("Location must be specified", latLng != null);
            C3247p.a("Width must be non-negative", fFloatValue >= 0.0f);
            c1026n.f6248b = latLng;
            c1026n.f6249c = fFloatValue;
            c1026n.f6250d = -1.0f;
            return;
        }
        C1026n c1026n2 = this.groundOverlayOptions;
        float fFloatValue2 = f10.floatValue();
        float fFloatValue3 = f11.floatValue();
        C3247p.j("Position has already been set using positionFromBounds", c1026n2.f6251e == null);
        C3247p.a("Location must be specified", latLng != null);
        C3247p.a("Width must be non-negative", fFloatValue2 >= 0.0f);
        C3247p.a("Height must be non-negative", fFloatValue3 >= 0.0f);
        c1026n2.f6248b = latLng;
        c1026n2.f6249c = fFloatValue2;
        c1026n2.f6250d = fFloatValue3;
    }

    @Override // io.flutter.plugins.googlemaps.GroundOverlaySink
    public void setPositionFromBounds(@NonNull LatLngBounds latLngBounds) {
        C1026n c1026n = this.groundOverlayOptions;
        LatLng latLng = c1026n.f6248b;
        C3247p.j("Position has already been set using position: ".concat(String.valueOf(latLng)), latLng == null);
        c1026n.f6251e = latLngBounds;
    }

    @Override // io.flutter.plugins.googlemaps.GroundOverlaySink
    public void setTransparency(float f10) {
        C1026n c1026n = this.groundOverlayOptions;
        c1026n.getClass();
        boolean z10 = false;
        if (f10 >= 0.0f && f10 <= 1.0f) {
            z10 = true;
        }
        C3247p.a("Transparency must be in the range [0..1]", z10);
        c1026n.f6255i = f10;
    }

    @Override // io.flutter.plugins.googlemaps.GroundOverlaySink
    public void setVisible(boolean z10) {
        this.groundOverlayOptions.f6254h = z10;
    }

    @Override // io.flutter.plugins.googlemaps.GroundOverlaySink
    public void setZIndex(float f10) {
        this.groundOverlayOptions.f6253g = f10;
    }
}
