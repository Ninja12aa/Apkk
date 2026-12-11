package io.flutter.plugins.googlemaps;

import F2.C;
import V2.r;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;
import e3.t;
import e3.x;
import java.util.List;

/* loaded from: classes.dex */
class PolygonController implements PolygonOptionsSink {
    private boolean consumeTapEvents;
    private final float density;
    private final String googleMapsPolygonId;
    private final t polygon;

    public PolygonController(t tVar, boolean z2, float f6) {
        this.polygon = tVar;
        this.density = f6;
        this.consumeTapEvents = z2;
        this.googleMapsPolygonId = tVar.a();
    }

    public boolean consumeTapEvents() {
        return this.consumeTapEvents;
    }

    public String getGoogleMapsPolygonId() {
        return this.googleMapsPolygonId;
    }

    public void remove() {
        t tVar = this.polygon;
        tVar.getClass();
        try {
            V2.g gVar = (V2.g) tVar.f8705a;
            gVar.M(gVar.K(), 1);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    @Override // io.flutter.plugins.googlemaps.PolygonOptionsSink
    public void setConsumeTapEvents(boolean z2) {
        this.consumeTapEvents = z2;
        t tVar = this.polygon;
        tVar.getClass();
        try {
            V2.g gVar = (V2.g) tVar.f8705a;
            Parcel K5 = gVar.K();
            int i5 = r.f3530a;
            K5.writeInt(z2 ? 1 : 0);
            gVar.M(K5, 21);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    @Override // io.flutter.plugins.googlemaps.PolygonOptionsSink
    public void setFillColor(int i5) {
        t tVar = this.polygon;
        tVar.getClass();
        try {
            V2.g gVar = (V2.g) tVar.f8705a;
            Parcel K5 = gVar.K();
            K5.writeInt(i5);
            gVar.M(K5, 11);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    @Override // io.flutter.plugins.googlemaps.PolygonOptionsSink
    public void setGeodesic(boolean z2) {
        t tVar = this.polygon;
        tVar.getClass();
        try {
            V2.g gVar = (V2.g) tVar.f8705a;
            Parcel K5 = gVar.K();
            int i5 = r.f3530a;
            K5.writeInt(z2 ? 1 : 0);
            gVar.M(K5, 17);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    @Override // io.flutter.plugins.googlemaps.PolygonOptionsSink
    public void setHoles(List<List<LatLng>> list) {
        t tVar = this.polygon;
        tVar.getClass();
        try {
            V2.g gVar = (V2.g) tVar.f8705a;
            Parcel K5 = gVar.K();
            K5.writeList(list);
            gVar.M(K5, 5);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    @Override // io.flutter.plugins.googlemaps.PolygonOptionsSink
    public void setPoints(List<LatLng> list) {
        t tVar = this.polygon;
        tVar.getClass();
        try {
            C.i(list, "points must not be null.");
            V2.g gVar = (V2.g) tVar.f8705a;
            Parcel K5 = gVar.K();
            K5.writeTypedList(list);
            gVar.M(K5, 3);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    @Override // io.flutter.plugins.googlemaps.PolygonOptionsSink
    public void setStrokeColor(int i5) {
        t tVar = this.polygon;
        tVar.getClass();
        try {
            V2.g gVar = (V2.g) tVar.f8705a;
            Parcel K5 = gVar.K();
            K5.writeInt(i5);
            gVar.M(K5, 9);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    @Override // io.flutter.plugins.googlemaps.PolygonOptionsSink
    public void setStrokeWidth(float f6) {
        t tVar = this.polygon;
        float f7 = f6 * this.density;
        tVar.getClass();
        try {
            V2.g gVar = (V2.g) tVar.f8705a;
            Parcel K5 = gVar.K();
            K5.writeFloat(f7);
            gVar.M(K5, 7);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    @Override // io.flutter.plugins.googlemaps.PolygonOptionsSink
    public void setVisible(boolean z2) {
        t tVar = this.polygon;
        tVar.getClass();
        try {
            V2.g gVar = (V2.g) tVar.f8705a;
            Parcel K5 = gVar.K();
            int i5 = r.f3530a;
            K5.writeInt(z2 ? 1 : 0);
            gVar.M(K5, 15);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    @Override // io.flutter.plugins.googlemaps.PolygonOptionsSink
    public void setZIndex(float f6) {
        t tVar = this.polygon;
        tVar.getClass();
        try {
            V2.g gVar = (V2.g) tVar.f8705a;
            Parcel K5 = gVar.K();
            K5.writeFloat(f6);
            gVar.M(K5, 13);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }
}
