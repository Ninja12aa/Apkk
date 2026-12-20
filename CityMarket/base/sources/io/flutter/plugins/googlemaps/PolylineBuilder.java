package io.flutter.plugins.googlemaps;

import Q5.C1018f;
import Q5.C1030s;
import Q5.C1035x;
import androidx.annotation.NonNull;
import com.google.android.gms.maps.model.LatLng;
import java.util.Iterator;
import java.util.List;
import p275r5.C3247p;

/* JADX INFO: loaded from: classes3.dex */
class PolylineBuilder implements PolylineOptionsSink {
    private boolean consumeTapEvents;
    private final float density;

    @NonNull
    private final C1035x polylineOptions = new C1035x();

    public PolylineBuilder(float f10) {
        this.density = f10;
    }

    public C1035x build() {
        return this.polylineOptions;
    }

    public boolean consumeTapEvents() {
        return this.consumeTapEvents;
    }

    @Override // io.flutter.plugins.googlemaps.PolylineOptionsSink
    public void setColor(int i10) {
        this.polylineOptions.f6307c = i10;
    }

    @Override // io.flutter.plugins.googlemaps.PolylineOptionsSink
    public void setConsumeTapEvents(boolean z10) {
        this.consumeTapEvents = z10;
        this.polylineOptions.f6311g = z10;
    }

    @Override // io.flutter.plugins.googlemaps.PolylineOptionsSink
    public void setEndCap(C1018f c1018f) {
        C1035x c1035x = this.polylineOptions;
        c1035x.getClass();
        C3247p.i(c1018f, "endCap must not be null");
        c1035x.f6313i = c1018f;
    }

    @Override // io.flutter.plugins.googlemaps.PolylineOptionsSink
    public void setGeodesic(boolean z10) {
        this.polylineOptions.f6310f = z10;
    }

    @Override // io.flutter.plugins.googlemaps.PolylineOptionsSink
    public void setJointType(int i10) {
        this.polylineOptions.f6314j = i10;
    }

    @Override // io.flutter.plugins.googlemaps.PolylineOptionsSink
    public void setPattern(List<C1030s> list) {
        this.polylineOptions.f6315k = list;
    }

    @Override // io.flutter.plugins.googlemaps.PolylineOptionsSink
    public void setPoints(List<LatLng> list) {
        C1035x c1035x = this.polylineOptions;
        c1035x.getClass();
        C3247p.i(list, "points must not be null.");
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            c1035x.f6305a.add((LatLng) it.next());
        }
    }

    @Override // io.flutter.plugins.googlemaps.PolylineOptionsSink
    public void setStartCap(C1018f c1018f) {
        C1035x c1035x = this.polylineOptions;
        c1035x.getClass();
        C3247p.i(c1018f, "startCap must not be null");
        c1035x.f6312h = c1018f;
    }

    @Override // io.flutter.plugins.googlemaps.PolylineOptionsSink
    public void setVisible(boolean z10) {
        this.polylineOptions.f6309e = z10;
    }

    @Override // io.flutter.plugins.googlemaps.PolylineOptionsSink
    public void setWidth(float f10) {
        this.polylineOptions.f6306b = f10 * this.density;
    }

    @Override // io.flutter.plugins.googlemaps.PolylineOptionsSink
    public void setZIndex(float f10) {
        this.polylineOptions.f6308d = f10;
    }
}
