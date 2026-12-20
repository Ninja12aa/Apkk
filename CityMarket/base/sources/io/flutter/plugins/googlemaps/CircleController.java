package io.flutter.plugins.googlemaps;

import Q5.C1019g;
import Q5.C1037z;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;
import p275r5.C3247p;

/* JADX INFO: loaded from: classes3.dex */
class CircleController implements CircleOptionsSink {
    private final C1019g circle;
    private boolean consumeTapEvents;
    private final float density;
    private final String googleMapsCircleId;

    public CircleController(C1019g c1019g, boolean z10, float f10) {
        this.circle = c1019g;
        this.consumeTapEvents = z10;
        this.density = f10;
        c1019g.getClass();
        try {
            this.googleMapsCircleId = c1019g.f6232a.d();
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    public boolean consumeTapEvents() {
        return this.consumeTapEvents;
    }

    public String getGoogleMapsCircleId() {
        return this.googleMapsCircleId;
    }

    public void remove() {
        C1019g c1019g = this.circle;
        c1019g.getClass();
        try {
            c1019g.f6232a.f();
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.CircleOptionsSink
    public void setCenter(LatLng latLng) {
        C1019g c1019g = this.circle;
        c1019g.getClass();
        try {
            C3247p.i(latLng, "center must not be null.");
            c1019g.f6232a.G0(latLng);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.CircleOptionsSink
    public void setConsumeTapEvents(boolean z10) {
        this.consumeTapEvents = z10;
        C1019g c1019g = this.circle;
        c1019g.getClass();
        try {
            c1019g.f6232a.c(z10);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.CircleOptionsSink
    public void setFillColor(int i10) {
        C1019g c1019g = this.circle;
        c1019g.getClass();
        try {
            c1019g.f6232a.p(i10);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.CircleOptionsSink
    public void setRadius(double d10) {
        C1019g c1019g = this.circle;
        c1019g.getClass();
        try {
            c1019g.f6232a.q2(d10);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.CircleOptionsSink
    public void setStrokeColor(int i10) {
        C1019g c1019g = this.circle;
        c1019g.getClass();
        try {
            c1019g.f6232a.T0(i10);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.CircleOptionsSink
    public void setStrokeWidth(float f10) {
        C1019g c1019g = this.circle;
        float f11 = f10 * this.density;
        c1019g.getClass();
        try {
            c1019g.f6232a.N1(f11);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.CircleOptionsSink
    public void setVisible(boolean z10) {
        C1019g c1019g = this.circle;
        c1019g.getClass();
        try {
            c1019g.f6232a.d3(z10);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.CircleOptionsSink
    public void setZIndex(float f10) {
        C1019g c1019g = this.circle;
        c1019g.getClass();
        try {
            c1019g.f6232a.k(f10);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }
}
