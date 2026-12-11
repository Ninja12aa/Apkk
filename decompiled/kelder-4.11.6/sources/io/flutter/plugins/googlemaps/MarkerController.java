package io.flutter.plugins.googlemaps;

import V2.r;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;
import e3.C1308c;
import e3.o;
import e3.x;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
class MarkerController implements MarkerOptionsSink {
    private boolean consumeTapEvents;
    private final String googleMapsMarkerId;
    private final WeakReference<o> weakMarker;

    public MarkerController(o oVar, boolean z2) {
        this.weakMarker = new WeakReference<>(oVar);
        this.consumeTapEvents = z2;
        this.googleMapsMarkerId = oVar.a();
    }

    public boolean consumeTapEvents() {
        return this.consumeTapEvents;
    }

    public String getGoogleMapsMarkerId() {
        return this.googleMapsMarkerId;
    }

    public void hideInfoWindow() {
        o oVar = this.weakMarker.get();
        if (oVar == null) {
            return;
        }
        try {
            V2.d dVar = (V2.d) oVar.f8677a;
            dVar.M(dVar.K(), 12);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    public boolean isInfoWindowShown() {
        o oVar = this.weakMarker.get();
        if (oVar == null) {
            return false;
        }
        return oVar.e();
    }

    public void removeFromCollection(A3.b bVar) {
        o oVar = this.weakMarker.get();
        if (oVar != null && bVar.f32a.remove(oVar)) {
            bVar.f33b.f40T.remove(oVar);
            A3.c.c(oVar);
        }
    }

    @Override // io.flutter.plugins.googlemaps.MarkerOptionsSink
    public void setAlpha(float f6) {
        o oVar = this.weakMarker.get();
        if (oVar == null) {
            return;
        }
        try {
            V2.d dVar = (V2.d) oVar.f8677a;
            Parcel K5 = dVar.K();
            K5.writeFloat(f6);
            dVar.M(K5, 25);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    @Override // io.flutter.plugins.googlemaps.MarkerOptionsSink
    public void setAnchor(float f6, float f7) {
        o oVar = this.weakMarker.get();
        if (oVar == null) {
            return;
        }
        try {
            V2.d dVar = (V2.d) oVar.f8677a;
            Parcel K5 = dVar.K();
            K5.writeFloat(f6);
            K5.writeFloat(f7);
            dVar.M(K5, 19);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    @Override // io.flutter.plugins.googlemaps.MarkerOptionsSink
    public void setCollisionBehavior(int i5) {
    }

    @Override // io.flutter.plugins.googlemaps.MarkerOptionsSink
    public void setConsumeTapEvents(boolean z2) {
        if (this.weakMarker.get() == null) {
            return;
        }
        this.consumeTapEvents = z2;
    }

    @Override // io.flutter.plugins.googlemaps.MarkerOptionsSink
    public void setDraggable(boolean z2) {
        o oVar = this.weakMarker.get();
        if (oVar == null) {
            return;
        }
        try {
            V2.d dVar = (V2.d) oVar.f8677a;
            Parcel K5 = dVar.K();
            int i5 = r.f3530a;
            K5.writeInt(z2 ? 1 : 0);
            dVar.M(K5, 9);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    @Override // io.flutter.plugins.googlemaps.MarkerOptionsSink
    public void setFlat(boolean z2) {
        o oVar = this.weakMarker.get();
        if (oVar == null) {
            return;
        }
        try {
            V2.d dVar = (V2.d) oVar.f8677a;
            Parcel K5 = dVar.K();
            int i5 = r.f3530a;
            K5.writeInt(z2 ? 1 : 0);
            dVar.M(K5, 20);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    @Override // io.flutter.plugins.googlemaps.MarkerOptionsSink
    public void setIcon(C1308c c1308c) {
        o oVar = this.weakMarker.get();
        if (oVar == null) {
            return;
        }
        oVar.f(c1308c);
    }

    @Override // io.flutter.plugins.googlemaps.MarkerOptionsSink
    public void setInfoWindowAnchor(float f6, float f7) {
        o oVar = this.weakMarker.get();
        if (oVar == null) {
            return;
        }
        try {
            V2.d dVar = (V2.d) oVar.f8677a;
            Parcel K5 = dVar.K();
            K5.writeFloat(f6);
            K5.writeFloat(f7);
            dVar.M(K5, 24);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    @Override // io.flutter.plugins.googlemaps.MarkerOptionsSink
    public void setInfoWindowText(String str, String str2) {
        o oVar = this.weakMarker.get();
        if (oVar == null) {
            return;
        }
        oVar.i(str);
        oVar.h(str2);
    }

    @Override // io.flutter.plugins.googlemaps.MarkerOptionsSink
    public void setPosition(LatLng latLng) {
        o oVar = this.weakMarker.get();
        if (oVar == null) {
            return;
        }
        oVar.g(latLng);
    }

    @Override // io.flutter.plugins.googlemaps.MarkerOptionsSink
    public void setRotation(float f6) {
        o oVar = this.weakMarker.get();
        if (oVar == null) {
            return;
        }
        try {
            V2.d dVar = (V2.d) oVar.f8677a;
            Parcel K5 = dVar.K();
            K5.writeFloat(f6);
            dVar.M(K5, 22);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    @Override // io.flutter.plugins.googlemaps.MarkerOptionsSink
    public void setVisible(boolean z2) {
        o oVar = this.weakMarker.get();
        if (oVar == null) {
            return;
        }
        try {
            V2.d dVar = (V2.d) oVar.f8677a;
            Parcel K5 = dVar.K();
            int i5 = r.f3530a;
            K5.writeInt(z2 ? 1 : 0);
            dVar.M(K5, 14);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    @Override // io.flutter.plugins.googlemaps.MarkerOptionsSink
    public void setZIndex(float f6) {
        o oVar = this.weakMarker.get();
        if (oVar == null) {
            return;
        }
        oVar.j(f6);
    }

    public void showInfoWindow() {
        o oVar = this.weakMarker.get();
        if (oVar == null) {
            return;
        }
        oVar.k();
    }
}
