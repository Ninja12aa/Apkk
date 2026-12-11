package io.flutter.plugins.googlemaps;

import com.google.android.gms.maps.model.LatLng;
import java.util.List;

/* loaded from: classes.dex */
interface PolygonOptionsSink {
    void setConsumeTapEvents(boolean z2);

    void setFillColor(int i5);

    void setGeodesic(boolean z2);

    void setHoles(List<List<LatLng>> list);

    void setPoints(List<LatLng> list);

    void setStrokeColor(int i5);

    void setStrokeWidth(float f6);

    void setVisible(boolean z2);

    void setZIndex(float f6);
}
