package io.flutter.plugins.googlemaps;

import com.google.android.gms.maps.model.LatLng;
import e3.C1308c;

/* loaded from: classes.dex */
interface MarkerOptionsSink {
    void setAlpha(float f6);

    void setAnchor(float f6, float f7);

    void setCollisionBehavior(int i5);

    void setConsumeTapEvents(boolean z2);

    void setDraggable(boolean z2);

    void setFlat(boolean z2);

    void setIcon(C1308c c1308c);

    void setInfoWindowAnchor(float f6, float f7);

    void setInfoWindowText(String str, String str2);

    void setPosition(LatLng latLng);

    void setRotation(float f6);

    void setVisible(boolean z2);

    void setZIndex(float f6);
}
