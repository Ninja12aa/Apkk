package io.flutter.plugins.googlemaps;

import Q5.C1032u;
import Q5.C1037z;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;
import java.util.List;
import p275r5.C3247p;

/* JADX INFO: loaded from: classes3.dex */
class PolygonController implements PolygonOptionsSink {
    private boolean consumeTapEvents;
    private final float density;
    private final String googleMapsPolygonId;
    private final C1032u polygon;

    public PolygonController(C1032u c1032u, boolean z10, float f10) {
        this.polygon = c1032u;
        this.density = f10;
        this.consumeTapEvents = z10;
        c1032u.getClass();
        try {
            this.googleMapsPolygonId = c1032u.f6292a.e();
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    public boolean consumeTapEvents() {
        return this.consumeTapEvents;
    }

    public String getGoogleMapsPolygonId() {
        return this.googleMapsPolygonId;
    }

    public void remove() {
        C1032u c1032u = this.polygon;
        c1032u.getClass();
        try {
            c1032u.f6292a.g();
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.PolygonOptionsSink
    public void setConsumeTapEvents(boolean z10) {
        this.consumeTapEvents = z10;
        C1032u c1032u = this.polygon;
        c1032u.getClass();
        try {
            c1032u.f6292a.c(z10);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.PolygonOptionsSink
    public void setFillColor(int i10) {
        C1032u c1032u = this.polygon;
        c1032u.getClass();
        try {
            c1032u.f6292a.p(i10);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.PolygonOptionsSink
    public void setGeodesic(boolean z10) {
        C1032u c1032u = this.polygon;
        c1032u.getClass();
        try {
            c1032u.f6292a.t(z10);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.PolygonOptionsSink
    public void setHoles(List<List<LatLng>> list) {
        C1032u c1032u = this.polygon;
        c1032u.getClass();
        try {
            c1032u.f6292a.R2(list);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.PolygonOptionsSink
    public void setPoints(List<LatLng> list) {
        C1032u c1032u = this.polygon;
        c1032u.getClass();
        try {
            C3247p.i(list, "points must not be null.");
            c1032u.f6292a.l2(list);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.PolygonOptionsSink
    public void setStrokeColor(int i10) {
        C1032u c1032u = this.polygon;
        c1032u.getClass();
        try {
            c1032u.f6292a.o(i10);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.PolygonOptionsSink
    public void setStrokeWidth(float f10) {
        C1032u c1032u = this.polygon;
        float f11 = f10 * this.density;
        c1032u.getClass();
        try {
            c1032u.f6292a.k(f11);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.PolygonOptionsSink
    public void setVisible(boolean z10) {
        C1032u c1032u = this.polygon;
        c1032u.getClass();
        try {
            c1032u.f6292a.y2(z10);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.PolygonOptionsSink
    public void setZIndex(float f10) {
        C1032u c1032u = this.polygon;
        c1032u.getClass();
        try {
            c1032u.f6292a.x1(f10);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }
}
