package io.flutter.plugins.googlemaps;

import Q5.C1018f;
import Q5.C1030s;
import Q5.C1034w;
import Q5.C1037z;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;
import java.util.List;
import p275r5.C3247p;

/* JADX INFO: loaded from: classes3.dex */
class PolylineController implements PolylineOptionsSink {
    private boolean consumeTapEvents;
    private final float density;
    private final String googleMapsPolylineId;
    private final C1034w polyline;

    public PolylineController(C1034w c1034w, boolean z10, float f10) {
        this.polyline = c1034w;
        this.consumeTapEvents = z10;
        this.density = f10;
        c1034w.getClass();
        try {
            this.googleMapsPolylineId = c1034w.f6304a.d();
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    public boolean consumeTapEvents() {
        return this.consumeTapEvents;
    }

    public String getGoogleMapsPolylineId() {
        return this.googleMapsPolylineId;
    }

    public void remove() {
        C1034w c1034w = this.polyline;
        c1034w.getClass();
        try {
            c1034w.f6304a.b();
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.PolylineOptionsSink
    public void setColor(int i10) {
        C1034w c1034w = this.polyline;
        c1034w.getClass();
        try {
            c1034w.f6304a.A2(i10);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.PolylineOptionsSink
    public void setConsumeTapEvents(boolean z10) {
        this.consumeTapEvents = z10;
        C1034w c1034w = this.polyline;
        c1034w.getClass();
        try {
            c1034w.f6304a.i2(z10);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.PolylineOptionsSink
    public void setEndCap(C1018f c1018f) {
        C1034w c1034w = this.polyline;
        c1034w.getClass();
        C3247p.i(c1018f, "endCap must not be null");
        try {
            c1034w.f6304a.b3(c1018f);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.PolylineOptionsSink
    public void setGeodesic(boolean z10) {
        C1034w c1034w = this.polyline;
        c1034w.getClass();
        try {
            c1034w.f6304a.E1(z10);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.PolylineOptionsSink
    public void setJointType(int i10) {
        C1034w c1034w = this.polyline;
        c1034w.getClass();
        try {
            c1034w.f6304a.o(i10);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.PolylineOptionsSink
    public void setPattern(List<C1030s> list) {
        C1034w c1034w = this.polyline;
        c1034w.getClass();
        try {
            c1034w.f6304a.g3(list);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.PolylineOptionsSink
    public void setPoints(List<LatLng> list) {
        C1034w c1034w = this.polyline;
        c1034w.getClass();
        C3247p.i(list, "points must not be null");
        try {
            c1034w.f6304a.v0(list);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.PolylineOptionsSink
    public void setStartCap(C1018f c1018f) {
        C1034w c1034w = this.polyline;
        c1034w.getClass();
        C3247p.i(c1018f, "startCap must not be null");
        try {
            c1034w.f6304a.Z1(c1018f);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.PolylineOptionsSink
    public void setVisible(boolean z10) {
        C1034w c1034w = this.polyline;
        c1034w.getClass();
        try {
            c1034w.f6304a.C1(z10);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.PolylineOptionsSink
    public void setWidth(float f10) {
        C1034w c1034w = this.polyline;
        float f11 = f10 * this.density;
        c1034w.getClass();
        try {
            c1034w.f6304a.C(f11);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.PolylineOptionsSink
    public void setZIndex(float f10) {
        C1034w c1034w = this.polyline;
        c1034w.getClass();
        try {
            c1034w.f6304a.m(f10);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }
}
