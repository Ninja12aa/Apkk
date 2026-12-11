package io.flutter.plugins.googlemaps;

import com.google.android.gms.maps.model.LatLng;
import e3.C1310e;
import e3.q;
import java.util.List;

/* loaded from: classes.dex */
interface PolylineOptionsSink {
    void setColor(int i5);

    void setConsumeTapEvents(boolean z2);

    void setEndCap(C1310e c1310e);

    void setGeodesic(boolean z2);

    void setJointType(int i5);

    void setPattern(List<q> list);

    void setPoints(List<LatLng> list);

    void setStartCap(C1310e c1310e);

    void setVisible(boolean z2);

    void setWidth(float f6);

    void setZIndex(float f6);
}
