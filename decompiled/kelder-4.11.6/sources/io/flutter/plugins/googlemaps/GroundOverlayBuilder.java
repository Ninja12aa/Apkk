package io.flutter.plugins.googlemaps;

import F2.C;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import e3.C1308c;

/* loaded from: classes.dex */
class GroundOverlayBuilder implements GroundOverlaySink {
    private final e3.l groundOverlayOptions;

    public GroundOverlayBuilder() {
        e3.l lVar = new e3.l();
        lVar.f8667Z = true;
        lVar.f8668a0 = 0.0f;
        lVar.f8669b0 = 0.5f;
        lVar.f8670c0 = 0.5f;
        lVar.f8671d0 = false;
        this.groundOverlayOptions = lVar;
    }

    public e3.l build() {
        return this.groundOverlayOptions;
    }

    @Override // io.flutter.plugins.googlemaps.GroundOverlaySink
    public void setAnchor(float f6, float f7) {
        e3.l lVar = this.groundOverlayOptions;
        lVar.f8669b0 = f6;
        lVar.f8670c0 = f7;
    }

    @Override // io.flutter.plugins.googlemaps.GroundOverlaySink
    public void setBearing(float f6) {
        this.groundOverlayOptions.f8665X = ((f6 % 360.0f) + 360.0f) % 360.0f;
    }

    @Override // io.flutter.plugins.googlemaps.GroundOverlaySink
    public void setClickable(boolean z2) {
        this.groundOverlayOptions.f8671d0 = z2;
    }

    @Override // io.flutter.plugins.googlemaps.GroundOverlaySink
    public void setImage(C1308c c1308c) {
        e3.l lVar = this.groundOverlayOptions;
        lVar.getClass();
        C.i(c1308c, "imageDescriptor must not be null");
        lVar.f8660S = c1308c;
    }

    @Override // io.flutter.plugins.googlemaps.GroundOverlaySink
    public void setPosition(LatLng latLng, Float f6, Float f7) {
        if (f7 == null) {
            e3.l lVar = this.groundOverlayOptions;
            float floatValue = f6.floatValue();
            C.k(lVar.f8664W == null, "Position has already been set using positionFromBounds");
            C.b(latLng != null, "Location must be specified");
            C.b(floatValue >= 0.0f, "Width must be non-negative");
            lVar.f8661T = latLng;
            lVar.f8662U = floatValue;
            lVar.f8663V = -1.0f;
            return;
        }
        e3.l lVar2 = this.groundOverlayOptions;
        float floatValue2 = f6.floatValue();
        float floatValue3 = f7.floatValue();
        C.k(lVar2.f8664W == null, "Position has already been set using positionFromBounds");
        C.b(latLng != null, "Location must be specified");
        C.b(floatValue2 >= 0.0f, "Width must be non-negative");
        C.b(floatValue3 >= 0.0f, "Height must be non-negative");
        lVar2.f8661T = latLng;
        lVar2.f8662U = floatValue2;
        lVar2.f8663V = floatValue3;
    }

    @Override // io.flutter.plugins.googlemaps.GroundOverlaySink
    public void setPositionFromBounds(LatLngBounds latLngBounds) {
        e3.l lVar = this.groundOverlayOptions;
        LatLng latLng = lVar.f8661T;
        C.k(latLng == null, "Position has already been set using position: ".concat(String.valueOf(latLng)));
        lVar.f8664W = latLngBounds;
    }

    @Override // io.flutter.plugins.googlemaps.GroundOverlaySink
    public void setTransparency(float f6) {
        e3.l lVar = this.groundOverlayOptions;
        lVar.getClass();
        boolean z2 = false;
        if (f6 >= 0.0f && f6 <= 1.0f) {
            z2 = true;
        }
        C.b(z2, "Transparency must be in the range [0..1]");
        lVar.f8668a0 = f6;
    }

    @Override // io.flutter.plugins.googlemaps.GroundOverlaySink
    public void setVisible(boolean z2) {
        this.groundOverlayOptions.f8667Z = z2;
    }

    @Override // io.flutter.plugins.googlemaps.GroundOverlaySink
    public void setZIndex(float f6) {
        this.groundOverlayOptions.f8666Y = f6;
    }
}
