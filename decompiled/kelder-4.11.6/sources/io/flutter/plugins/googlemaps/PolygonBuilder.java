package io.flutter.plugins.googlemaps;

import F2.C;
import com.google.android.gms.maps.model.LatLng;
import e3.u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
class PolygonBuilder implements PolygonOptionsSink {
    private boolean consumeTapEvents;
    private final float density;
    private final u polygonOptions = new u();

    public PolygonBuilder(float f6) {
        this.density = f6;
    }

    public u build() {
        return this.polygonOptions;
    }

    public boolean consumeTapEvents() {
        return this.consumeTapEvents;
    }

    @Override // io.flutter.plugins.googlemaps.PolygonOptionsSink
    public void setConsumeTapEvents(boolean z2) {
        this.consumeTapEvents = z2;
        this.polygonOptions.f8714a0 = z2;
    }

    @Override // io.flutter.plugins.googlemaps.PolygonOptionsSink
    public void setFillColor(int i5) {
        this.polygonOptions.f8710W = i5;
    }

    @Override // io.flutter.plugins.googlemaps.PolygonOptionsSink
    public void setGeodesic(boolean z2) {
        this.polygonOptions.f8713Z = z2;
    }

    @Override // io.flutter.plugins.googlemaps.PolygonOptionsSink
    public void setHoles(List<List<LatLng>> list) {
        for (List<LatLng> list2 : list) {
            u uVar = this.polygonOptions;
            uVar.getClass();
            C.i(list2, "points must not be null.");
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add((LatLng) it.next());
            }
            uVar.f8707T.add(arrayList);
        }
    }

    @Override // io.flutter.plugins.googlemaps.PolygonOptionsSink
    public void setPoints(List<LatLng> list) {
        u uVar = this.polygonOptions;
        uVar.getClass();
        C.i(list, "points must not be null.");
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            uVar.f8706S.add((LatLng) it.next());
        }
    }

    @Override // io.flutter.plugins.googlemaps.PolygonOptionsSink
    public void setStrokeColor(int i5) {
        this.polygonOptions.f8709V = i5;
    }

    @Override // io.flutter.plugins.googlemaps.PolygonOptionsSink
    public void setStrokeWidth(float f6) {
        this.polygonOptions.f8708U = f6 * this.density;
    }

    @Override // io.flutter.plugins.googlemaps.PolygonOptionsSink
    public void setVisible(boolean z2) {
        this.polygonOptions.f8712Y = z2;
    }

    @Override // io.flutter.plugins.googlemaps.PolygonOptionsSink
    public void setZIndex(float f6) {
        this.polygonOptions.f8711X = f6;
    }
}
