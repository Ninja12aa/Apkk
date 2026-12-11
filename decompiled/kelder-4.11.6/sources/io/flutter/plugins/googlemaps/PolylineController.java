package io.flutter.plugins.googlemaps;

import F2.C;
import V2.r;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;
import e3.C1310e;
import e3.q;
import e3.v;
import e3.x;
import java.util.List;

/* loaded from: classes.dex */
class PolylineController implements PolylineOptionsSink {
    private boolean consumeTapEvents;
    private final float density;
    private final String googleMapsPolylineId;
    private final v polyline;

    public PolylineController(v vVar, boolean z2, float f6) {
        this.polyline = vVar;
        this.consumeTapEvents = z2;
        this.density = f6;
        this.googleMapsPolylineId = vVar.a();
    }

    public boolean consumeTapEvents() {
        return this.consumeTapEvents;
    }

    public String getGoogleMapsPolylineId() {
        return this.googleMapsPolylineId;
    }

    public void remove() {
        v vVar = this.polyline;
        vVar.getClass();
        try {
            V2.j jVar = (V2.j) vVar.f8717a;
            jVar.M(jVar.K(), 1);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    @Override // io.flutter.plugins.googlemaps.PolylineOptionsSink
    public void setColor(int i5) {
        v vVar = this.polyline;
        vVar.getClass();
        try {
            V2.j jVar = (V2.j) vVar.f8717a;
            Parcel K5 = jVar.K();
            K5.writeInt(i5);
            jVar.M(K5, 7);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    @Override // io.flutter.plugins.googlemaps.PolylineOptionsSink
    public void setConsumeTapEvents(boolean z2) {
        this.consumeTapEvents = z2;
        v vVar = this.polyline;
        vVar.getClass();
        try {
            V2.j jVar = (V2.j) vVar.f8717a;
            Parcel K5 = jVar.K();
            int i5 = r.f3530a;
            K5.writeInt(z2 ? 1 : 0);
            jVar.M(K5, 17);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    @Override // io.flutter.plugins.googlemaps.PolylineOptionsSink
    public void setEndCap(C1310e c1310e) {
        v vVar = this.polyline;
        vVar.getClass();
        C.i(c1310e, "endCap must not be null");
        try {
            V2.j jVar = (V2.j) vVar.f8717a;
            Parcel K5 = jVar.K();
            r.c(K5, c1310e);
            jVar.M(K5, 21);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    @Override // io.flutter.plugins.googlemaps.PolylineOptionsSink
    public void setGeodesic(boolean z2) {
        v vVar = this.polyline;
        vVar.getClass();
        try {
            V2.j jVar = (V2.j) vVar.f8717a;
            Parcel K5 = jVar.K();
            int i5 = r.f3530a;
            K5.writeInt(z2 ? 1 : 0);
            jVar.M(K5, 13);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    @Override // io.flutter.plugins.googlemaps.PolylineOptionsSink
    public void setJointType(int i5) {
        v vVar = this.polyline;
        vVar.getClass();
        try {
            V2.j jVar = (V2.j) vVar.f8717a;
            Parcel K5 = jVar.K();
            K5.writeInt(i5);
            jVar.M(K5, 23);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    @Override // io.flutter.plugins.googlemaps.PolylineOptionsSink
    public void setPattern(List<q> list) {
        v vVar = this.polyline;
        vVar.getClass();
        try {
            V2.j jVar = (V2.j) vVar.f8717a;
            Parcel K5 = jVar.K();
            K5.writeTypedList(list);
            jVar.M(K5, 25);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    @Override // io.flutter.plugins.googlemaps.PolylineOptionsSink
    public void setPoints(List<LatLng> list) {
        v vVar = this.polyline;
        vVar.getClass();
        C.i(list, "points must not be null");
        try {
            V2.j jVar = (V2.j) vVar.f8717a;
            Parcel K5 = jVar.K();
            K5.writeTypedList(list);
            jVar.M(K5, 3);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    @Override // io.flutter.plugins.googlemaps.PolylineOptionsSink
    public void setStartCap(C1310e c1310e) {
        v vVar = this.polyline;
        vVar.getClass();
        C.i(c1310e, "startCap must not be null");
        try {
            V2.j jVar = (V2.j) vVar.f8717a;
            Parcel K5 = jVar.K();
            r.c(K5, c1310e);
            jVar.M(K5, 19);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    @Override // io.flutter.plugins.googlemaps.PolylineOptionsSink
    public void setVisible(boolean z2) {
        v vVar = this.polyline;
        vVar.getClass();
        try {
            V2.j jVar = (V2.j) vVar.f8717a;
            Parcel K5 = jVar.K();
            int i5 = r.f3530a;
            K5.writeInt(z2 ? 1 : 0);
            jVar.M(K5, 11);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    @Override // io.flutter.plugins.googlemaps.PolylineOptionsSink
    public void setWidth(float f6) {
        v vVar = this.polyline;
        float f7 = f6 * this.density;
        vVar.getClass();
        try {
            V2.j jVar = (V2.j) vVar.f8717a;
            Parcel K5 = jVar.K();
            K5.writeFloat(f7);
            jVar.M(K5, 5);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    @Override // io.flutter.plugins.googlemaps.PolylineOptionsSink
    public void setZIndex(float f6) {
        v vVar = this.polyline;
        vVar.getClass();
        try {
            V2.j jVar = (V2.j) vVar.f8717a;
            Parcel K5 = jVar.K();
            K5.writeFloat(f6);
            jVar.M(K5, 9);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }
}
