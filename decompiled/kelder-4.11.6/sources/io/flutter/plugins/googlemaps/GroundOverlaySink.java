package io.flutter.plugins.googlemaps;

import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import e3.C1308c;

/* loaded from: classes.dex */
interface GroundOverlaySink {
    void setAnchor(float f6, float f7);

    void setBearing(float f6);

    void setClickable(boolean z2);

    void setImage(C1308c c1308c);

    void setPosition(LatLng latLng, Float f6, Float f7);

    void setPositionFromBounds(LatLngBounds latLngBounds);

    void setTransparency(float f6);

    void setVisible(boolean z2);

    void setZIndex(float f6);
}
