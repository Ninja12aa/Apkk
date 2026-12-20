package io.flutter.plugins.googlemaps;

import Q5.C1015c;
import androidx.annotation.NonNull;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;

/* JADX INFO: loaded from: classes3.dex */
interface GroundOverlaySink {
    void setAnchor(float f10, float f11);

    void setBearing(float f10);

    void setClickable(boolean z10);

    void setImage(@NonNull C1015c c1015c);

    void setPosition(@NonNull LatLng latLng, @NonNull Float f10, Float f11);

    void setPositionFromBounds(@NonNull LatLngBounds latLngBounds);

    void setTransparency(float f10);

    void setVisible(boolean z10);

    void setZIndex(float f10);
}
