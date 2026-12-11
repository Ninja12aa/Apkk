package io.flutter.plugins.googlemaps;

import F2.C;
import com.google.android.gms.maps.model.LatLng;
import e3.C1312g;

/* loaded from: classes.dex */
class CircleBuilder implements CircleOptionsSink {
    private final C1312g circleOptions;
    private boolean consumeTapEvents;
    private final float density;

    public CircleBuilder(float f6) {
        C1312g c1312g = new C1312g();
        c1312g.f8646S = null;
        c1312g.f8647T = 0.0d;
        c1312g.f8648U = 10.0f;
        c1312g.f8649V = -16777216;
        c1312g.f8650W = 0;
        c1312g.f8651X = 0.0f;
        c1312g.f8652Y = true;
        c1312g.f8653Z = false;
        c1312g.f8654a0 = null;
        this.circleOptions = c1312g;
        this.density = f6;
    }

    public C1312g build() {
        return this.circleOptions;
    }

    public boolean consumeTapEvents() {
        return this.consumeTapEvents;
    }

    @Override // io.flutter.plugins.googlemaps.CircleOptionsSink
    public void setCenter(LatLng latLng) {
        C1312g c1312g = this.circleOptions;
        c1312g.getClass();
        C.i(latLng, "center must not be null.");
        c1312g.f8646S = latLng;
    }

    @Override // io.flutter.plugins.googlemaps.CircleOptionsSink
    public void setConsumeTapEvents(boolean z2) {
        this.consumeTapEvents = z2;
        this.circleOptions.f8653Z = z2;
    }

    @Override // io.flutter.plugins.googlemaps.CircleOptionsSink
    public void setFillColor(int i5) {
        this.circleOptions.f8650W = i5;
    }

    @Override // io.flutter.plugins.googlemaps.CircleOptionsSink
    public void setRadius(double d4) {
        this.circleOptions.f8647T = d4;
    }

    @Override // io.flutter.plugins.googlemaps.CircleOptionsSink
    public void setStrokeColor(int i5) {
        this.circleOptions.f8649V = i5;
    }

    @Override // io.flutter.plugins.googlemaps.CircleOptionsSink
    public void setStrokeWidth(float f6) {
        this.circleOptions.f8648U = f6 * this.density;
    }

    @Override // io.flutter.plugins.googlemaps.CircleOptionsSink
    public void setVisible(boolean z2) {
        this.circleOptions.f8652Y = z2;
    }

    @Override // io.flutter.plugins.googlemaps.CircleOptionsSink
    public void setZIndex(float f6) {
        this.circleOptions.f8651X = f6;
    }
}
