package io.flutter.plugins.googlemaps;

import Q5.C1015c;
import Q5.C1025m;
import Q5.C1037z;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import p275r5.C3247p;

/* JADX INFO: loaded from: classes3.dex */
class GroundOverlayController implements GroundOverlaySink {
    private final String googleMapsGroundOverlayId;
    private final C1025m groundOverlay;
    private final boolean isCreatedWithBounds;

    public GroundOverlayController(@NonNull C1025m c1025m, boolean z10) {
        this.groundOverlay = c1025m;
        c1025m.getClass();
        try {
            this.googleMapsGroundOverlayId = c1025m.f6246a.j();
            this.isCreatedWithBounds = z10;
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    public String getGoogleMapsGroundOverlayId() {
        return this.googleMapsGroundOverlayId;
    }

    public C1025m getGroundOverlay() {
        return this.groundOverlay;
    }

    public boolean isCreatedWithBounds() {
        return this.isCreatedWithBounds;
    }

    public void remove() {
        C1025m c1025m = this.groundOverlay;
        c1025m.getClass();
        try {
            c1025m.f6246a.f();
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.GroundOverlaySink
    public void setAnchor(float f10, float f11) {
    }

    @Override // io.flutter.plugins.googlemaps.GroundOverlaySink
    public void setBearing(float f10) {
        C1025m c1025m = this.groundOverlay;
        c1025m.getClass();
        try {
            c1025m.f6246a.Z2(f10);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.GroundOverlaySink
    public void setClickable(boolean z10) {
        C1025m c1025m = this.groundOverlay;
        c1025m.getClass();
        try {
            c1025m.f6246a.c(z10);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.GroundOverlaySink
    public void setImage(@NonNull C1015c c1015c) {
        C1025m c1025m = this.groundOverlay;
        c1025m.getClass();
        C3247p.i(c1015c, "imageDescriptor must not be null");
        try {
            c1025m.f6246a.p1(c1015c.f6227a);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.GroundOverlaySink
    public void setPosition(@NonNull LatLng latLng, @NonNull Float f10, Float f11) {
        C1025m c1025m = this.groundOverlay;
        c1025m.getClass();
        try {
            c1025m.f6246a.c2(latLng);
            if (f11 == null) {
                C1025m c1025m2 = this.groundOverlay;
                float fFloatValue = f10.floatValue();
                c1025m2.getClass();
                try {
                    c1025m2.f6246a.W1(fFloatValue);
                    return;
                } catch (RemoteException e10) {
                    throw new C1037z(e10);
                }
            }
            C1025m c1025m3 = this.groundOverlay;
            float fFloatValue2 = f10.floatValue();
            float fFloatValue3 = f11.floatValue();
            c1025m3.getClass();
            try {
                c1025m3.f6246a.u2(fFloatValue2, fFloatValue3);
            } catch (RemoteException e11) {
                throw new C1037z(e11);
            }
        } catch (RemoteException e12) {
            throw new C1037z(e12);
        }
    }

    @Override // io.flutter.plugins.googlemaps.GroundOverlaySink
    public void setPositionFromBounds(@NonNull LatLngBounds latLngBounds) {
        C1025m c1025m = this.groundOverlay;
        c1025m.getClass();
        try {
            c1025m.f6246a.N(latLngBounds);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.GroundOverlaySink
    public void setTransparency(float f10) {
        C1025m c1025m = this.groundOverlay;
        c1025m.getClass();
        try {
            c1025m.f6246a.F0(f10);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.GroundOverlaySink
    public void setVisible(boolean z10) {
        C1025m c1025m = this.groundOverlay;
        c1025m.getClass();
        try {
            c1025m.f6246a.E3(z10);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.GroundOverlaySink
    public void setZIndex(float f10) {
        C1025m c1025m = this.groundOverlay;
        c1025m.getClass();
        try {
            c1025m.f6246a.G3(f10);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }
}
