package io.flutter.plugins.googlemaps;

import F2.C;
import V2.r;
import V2.y;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import e3.C1308c;
import e3.x;

/* loaded from: classes.dex */
class GroundOverlayController implements GroundOverlaySink {
    private final String googleMapsGroundOverlayId;
    private final e3.k groundOverlay;
    private final boolean isCreatedWithBounds;

    public GroundOverlayController(e3.k kVar, boolean z2) {
        this.groundOverlay = kVar;
        this.googleMapsGroundOverlayId = kVar.b();
        this.isCreatedWithBounds = z2;
    }

    public String getGoogleMapsGroundOverlayId() {
        return this.googleMapsGroundOverlayId;
    }

    public e3.k getGroundOverlay() {
        return this.groundOverlay;
    }

    public boolean isCreatedWithBounds() {
        return this.isCreatedWithBounds;
    }

    public void remove() {
        e3.k kVar = this.groundOverlay;
        kVar.getClass();
        try {
            y yVar = (y) kVar.f8659a;
            yVar.M(yVar.K(), 1);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    @Override // io.flutter.plugins.googlemaps.GroundOverlaySink
    public void setAnchor(float f6, float f7) {
    }

    @Override // io.flutter.plugins.googlemaps.GroundOverlaySink
    public void setBearing(float f6) {
        e3.k kVar = this.groundOverlay;
        kVar.getClass();
        try {
            y yVar = (y) kVar.f8659a;
            Parcel K5 = yVar.K();
            K5.writeFloat(f6);
            yVar.M(K5, 11);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    @Override // io.flutter.plugins.googlemaps.GroundOverlaySink
    public void setClickable(boolean z2) {
        e3.k kVar = this.groundOverlay;
        kVar.getClass();
        try {
            y yVar = (y) kVar.f8659a;
            Parcel K5 = yVar.K();
            int i5 = r.f3530a;
            K5.writeInt(z2 ? 1 : 0);
            yVar.M(K5, 22);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    @Override // io.flutter.plugins.googlemaps.GroundOverlaySink
    public void setImage(C1308c c1308c) {
        e3.k kVar = this.groundOverlay;
        kVar.getClass();
        C.i(c1308c, "imageDescriptor must not be null");
        try {
            O2.a aVar = c1308c.f8640a;
            y yVar = (y) kVar.f8659a;
            Parcel K5 = yVar.K();
            r.d(K5, aVar);
            yVar.M(K5, 21);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    @Override // io.flutter.plugins.googlemaps.GroundOverlaySink
    public void setPosition(LatLng latLng, Float f6, Float f7) {
        e3.k kVar = this.groundOverlay;
        kVar.getClass();
        try {
            y yVar = (y) kVar.f8659a;
            Parcel K5 = yVar.K();
            r.c(K5, latLng);
            yVar.M(K5, 3);
            if (f7 == null) {
                e3.k kVar2 = this.groundOverlay;
                float floatValue = f6.floatValue();
                kVar2.getClass();
                try {
                    y yVar2 = (y) kVar2.f8659a;
                    Parcel K6 = yVar2.K();
                    K6.writeFloat(floatValue);
                    yVar2.M(K6, 5);
                    return;
                } catch (RemoteException e6) {
                    throw new x(e6);
                }
            }
            e3.k kVar3 = this.groundOverlay;
            float floatValue2 = f6.floatValue();
            float floatValue3 = f7.floatValue();
            kVar3.getClass();
            try {
                y yVar3 = (y) kVar3.f8659a;
                Parcel K7 = yVar3.K();
                K7.writeFloat(floatValue2);
                K7.writeFloat(floatValue3);
                yVar3.M(K7, 6);
            } catch (RemoteException e7) {
                throw new x(e7);
            }
        } catch (RemoteException e8) {
            throw new x(e8);
        }
    }

    @Override // io.flutter.plugins.googlemaps.GroundOverlaySink
    public void setPositionFromBounds(LatLngBounds latLngBounds) {
        e3.k kVar = this.groundOverlay;
        kVar.getClass();
        try {
            y yVar = (y) kVar.f8659a;
            Parcel K5 = yVar.K();
            r.c(K5, latLngBounds);
            yVar.M(K5, 9);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    @Override // io.flutter.plugins.googlemaps.GroundOverlaySink
    public void setTransparency(float f6) {
        e3.k kVar = this.groundOverlay;
        kVar.getClass();
        try {
            y yVar = (y) kVar.f8659a;
            Parcel K5 = yVar.K();
            K5.writeFloat(f6);
            yVar.M(K5, 17);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    @Override // io.flutter.plugins.googlemaps.GroundOverlaySink
    public void setVisible(boolean z2) {
        e3.k kVar = this.groundOverlay;
        kVar.getClass();
        try {
            y yVar = (y) kVar.f8659a;
            Parcel K5 = yVar.K();
            int i5 = r.f3530a;
            K5.writeInt(z2 ? 1 : 0);
            yVar.M(K5, 15);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    @Override // io.flutter.plugins.googlemaps.GroundOverlaySink
    public void setZIndex(float f6) {
        e3.k kVar = this.groundOverlay;
        kVar.getClass();
        try {
            y yVar = (y) kVar.f8659a;
            Parcel K5 = yVar.K();
            K5.writeFloat(f6);
            yVar.M(K5, 13);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }
}
