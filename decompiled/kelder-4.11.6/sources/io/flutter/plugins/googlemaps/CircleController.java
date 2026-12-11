package io.flutter.plugins.googlemaps;

import F2.C;
import V2.r;
import V2.v;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;
import e3.C1311f;
import e3.x;

/* loaded from: classes.dex */
class CircleController implements CircleOptionsSink {
    private final C1311f circle;
    private boolean consumeTapEvents;
    private final float density;
    private final String googleMapsCircleId;

    public CircleController(C1311f c1311f, boolean z2, float f6) {
        this.circle = c1311f;
        this.consumeTapEvents = z2;
        this.density = f6;
        this.googleMapsCircleId = c1311f.a();
    }

    public boolean consumeTapEvents() {
        return this.consumeTapEvents;
    }

    public String getGoogleMapsCircleId() {
        return this.googleMapsCircleId;
    }

    public void remove() {
        C1311f c1311f = this.circle;
        c1311f.getClass();
        try {
            v vVar = (v) c1311f.f8645a;
            vVar.M(vVar.K(), 1);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    @Override // io.flutter.plugins.googlemaps.CircleOptionsSink
    public void setCenter(LatLng latLng) {
        C1311f c1311f = this.circle;
        c1311f.getClass();
        try {
            C.i(latLng, "center must not be null.");
            v vVar = (v) c1311f.f8645a;
            Parcel K5 = vVar.K();
            r.c(K5, latLng);
            vVar.M(K5, 3);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    @Override // io.flutter.plugins.googlemaps.CircleOptionsSink
    public void setConsumeTapEvents(boolean z2) {
        this.consumeTapEvents = z2;
        C1311f c1311f = this.circle;
        c1311f.getClass();
        try {
            v vVar = (v) c1311f.f8645a;
            Parcel K5 = vVar.K();
            int i5 = r.f3530a;
            K5.writeInt(z2 ? 1 : 0);
            vVar.M(K5, 19);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    @Override // io.flutter.plugins.googlemaps.CircleOptionsSink
    public void setFillColor(int i5) {
        C1311f c1311f = this.circle;
        c1311f.getClass();
        try {
            v vVar = (v) c1311f.f8645a;
            Parcel K5 = vVar.K();
            K5.writeInt(i5);
            vVar.M(K5, 11);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    @Override // io.flutter.plugins.googlemaps.CircleOptionsSink
    public void setRadius(double d4) {
        C1311f c1311f = this.circle;
        c1311f.getClass();
        try {
            v vVar = (v) c1311f.f8645a;
            Parcel K5 = vVar.K();
            K5.writeDouble(d4);
            vVar.M(K5, 5);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    @Override // io.flutter.plugins.googlemaps.CircleOptionsSink
    public void setStrokeColor(int i5) {
        C1311f c1311f = this.circle;
        c1311f.getClass();
        try {
            v vVar = (v) c1311f.f8645a;
            Parcel K5 = vVar.K();
            K5.writeInt(i5);
            vVar.M(K5, 9);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    @Override // io.flutter.plugins.googlemaps.CircleOptionsSink
    public void setStrokeWidth(float f6) {
        C1311f c1311f = this.circle;
        float f7 = f6 * this.density;
        c1311f.getClass();
        try {
            v vVar = (v) c1311f.f8645a;
            Parcel K5 = vVar.K();
            K5.writeFloat(f7);
            vVar.M(K5, 7);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    @Override // io.flutter.plugins.googlemaps.CircleOptionsSink
    public void setVisible(boolean z2) {
        C1311f c1311f = this.circle;
        c1311f.getClass();
        try {
            v vVar = (v) c1311f.f8645a;
            Parcel K5 = vVar.K();
            int i5 = r.f3530a;
            K5.writeInt(z2 ? 1 : 0);
            vVar.M(K5, 15);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    @Override // io.flutter.plugins.googlemaps.CircleOptionsSink
    public void setZIndex(float f6) {
        C1311f c1311f = this.circle;
        c1311f.getClass();
        try {
            v vVar = (v) c1311f.f8645a;
            Parcel K5 = vVar.K();
            K5.writeFloat(f6);
            vVar.M(K5, 13);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }
}
