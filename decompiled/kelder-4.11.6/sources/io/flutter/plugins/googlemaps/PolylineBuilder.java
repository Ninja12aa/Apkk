package io.flutter.plugins.googlemaps;

import F2.C;
import com.google.android.gms.maps.model.LatLng;
import e3.C1310e;
import e3.q;
import e3.w;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
class PolylineBuilder implements PolylineOptionsSink {
    private boolean consumeTapEvents;
    private final float density;
    private final w polylineOptions = new w();

    public PolylineBuilder(float f6) {
        this.density = f6;
    }

    public w build() {
        return this.polylineOptions;
    }

    public boolean consumeTapEvents() {
        return this.consumeTapEvents;
    }

    @Override // io.flutter.plugins.googlemaps.PolylineOptionsSink
    public void setColor(int i5) {
        this.polylineOptions.f8720U = i5;
    }

    @Override // io.flutter.plugins.googlemaps.PolylineOptionsSink
    public void setConsumeTapEvents(boolean z2) {
        this.consumeTapEvents = z2;
        this.polylineOptions.f8724Y = z2;
    }

    @Override // io.flutter.plugins.googlemaps.PolylineOptionsSink
    public void setEndCap(C1310e c1310e) {
        w wVar = this.polylineOptions;
        wVar.getClass();
        C.i(c1310e, "endCap must not be null");
        wVar.f8726a0 = c1310e;
    }

    @Override // io.flutter.plugins.googlemaps.PolylineOptionsSink
    public void setGeodesic(boolean z2) {
        this.polylineOptions.f8723X = z2;
    }

    @Override // io.flutter.plugins.googlemaps.PolylineOptionsSink
    public void setJointType(int i5) {
        this.polylineOptions.f8727b0 = i5;
    }

    @Override // io.flutter.plugins.googlemaps.PolylineOptionsSink
    public void setPattern(List<q> list) {
        this.polylineOptions.f8728c0 = list;
    }

    @Override // io.flutter.plugins.googlemaps.PolylineOptionsSink
    public void setPoints(List<LatLng> list) {
        w wVar = this.polylineOptions;
        wVar.getClass();
        C.i(list, "points must not be null.");
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            wVar.f8718S.add((LatLng) it.next());
        }
    }

    @Override // io.flutter.plugins.googlemaps.PolylineOptionsSink
    public void setStartCap(C1310e c1310e) {
        w wVar = this.polylineOptions;
        wVar.getClass();
        C.i(c1310e, "startCap must not be null");
        wVar.f8725Z = c1310e;
    }

    @Override // io.flutter.plugins.googlemaps.PolylineOptionsSink
    public void setVisible(boolean z2) {
        this.polylineOptions.f8722W = z2;
    }

    @Override // io.flutter.plugins.googlemaps.PolylineOptionsSink
    public void setWidth(float f6) {
        this.polylineOptions.f8719T = f6 * this.density;
    }

    @Override // io.flutter.plugins.googlemaps.PolylineOptionsSink
    public void setZIndex(float f6) {
        this.polylineOptions.f8721V = f6;
    }
}
