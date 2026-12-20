package io.flutter.plugins.googlemaps;

import Q5.C1015c;
import Q5.C1029q;
import Q5.C1037z;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
class MarkerController implements MarkerOptionsSink {
    private boolean consumeTapEvents;
    private final String googleMapsMarkerId;
    private final WeakReference<C1029q> weakMarker;

    public MarkerController(C1029q c1029q, boolean z10) {
        this.weakMarker = new WeakReference<>(c1029q);
        this.consumeTapEvents = z10;
        this.googleMapsMarkerId = c1029q.a();
    }

    public boolean consumeTapEvents() {
        return this.consumeTapEvents;
    }

    public String getGoogleMapsMarkerId() {
        return this.googleMapsMarkerId;
    }

    public void hideInfoWindow() {
        C1029q c1029q = this.weakMarker.get();
        if (c1029q == null) {
            return;
        }
        try {
            c1029q.f6261a.f();
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    public boolean isInfoWindowShown() {
        C1029q c1029q = this.weakMarker.get();
        if (c1029q == null) {
            return false;
        }
        try {
            return c1029q.f6261a.w();
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    public void removeFromCollection(g8.b.a aVar) {
        C1029q c1029q = this.weakMarker.get();
        if (c1029q != null && aVar.f27535a.remove(c1029q)) {
            p103g8.a aVar2 = p103g8.a.this;
            aVar2.f27533b.remove(c1029q);
            aVar2.c(c1029q);
        }
    }

    @Override // io.flutter.plugins.googlemaps.MarkerOptionsSink
    public void setAlpha(float f10) {
        C1029q c1029q = this.weakMarker.get();
        if (c1029q == null) {
            return;
        }
        try {
            c1029q.f6261a.v3(f10);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.MarkerOptionsSink
    public void setAnchor(float f10, float f11) {
        C1029q c1029q = this.weakMarker.get();
        if (c1029q == null) {
            return;
        }
        try {
            c1029q.f6261a.V1(f10, f11);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.MarkerOptionsSink
    public void setCollisionBehavior(int i10) {
    }

    @Override // io.flutter.plugins.googlemaps.MarkerOptionsSink
    public void setConsumeTapEvents(boolean z10) {
        if (this.weakMarker.get() == null) {
            return;
        }
        this.consumeTapEvents = z10;
    }

    @Override // io.flutter.plugins.googlemaps.MarkerOptionsSink
    public void setDraggable(boolean z10) {
        C1029q c1029q = this.weakMarker.get();
        if (c1029q == null) {
            return;
        }
        try {
            c1029q.f6261a.t(z10);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.MarkerOptionsSink
    public void setFlat(boolean z10) {
        C1029q c1029q = this.weakMarker.get();
        if (c1029q == null) {
            return;
        }
        try {
            c1029q.f6261a.j1(z10);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.MarkerOptionsSink
    public void setIcon(C1015c c1015c) {
        C1029q c1029q = this.weakMarker.get();
        if (c1029q == null) {
            return;
        }
        c1029q.d(c1015c);
    }

    @Override // io.flutter.plugins.googlemaps.MarkerOptionsSink
    public void setInfoWindowAnchor(float f10, float f11) {
        C1029q c1029q = this.weakMarker.get();
        if (c1029q == null) {
            return;
        }
        try {
            c1029q.f6261a.Q(f10, f11);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.MarkerOptionsSink
    public void setInfoWindowText(String str, String str2) {
        C1029q c1029q = this.weakMarker.get();
        if (c1029q == null) {
            return;
        }
        c1029q.f(str);
        try {
            c1029q.f6261a.o2(str2);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.MarkerOptionsSink
    public void setPosition(LatLng latLng) {
        C1029q c1029q = this.weakMarker.get();
        if (c1029q == null) {
            return;
        }
        c1029q.e(latLng);
    }

    @Override // io.flutter.plugins.googlemaps.MarkerOptionsSink
    public void setRotation(float f10) {
        C1029q c1029q = this.weakMarker.get();
        if (c1029q == null) {
            return;
        }
        try {
            c1029q.f6261a.k(f10);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.MarkerOptionsSink
    public void setVisible(boolean z10) {
        C1029q c1029q = this.weakMarker.get();
        if (c1029q == null) {
            return;
        }
        try {
            c1029q.f6261a.V(z10);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.MarkerOptionsSink
    public void setZIndex(float f10) {
        C1029q c1029q = this.weakMarker.get();
        if (c1029q == null) {
            return;
        }
        try {
            c1029q.f6261a.m(f10);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    public void showInfoWindow() {
        C1029q c1029q = this.weakMarker.get();
        if (c1029q == null) {
            return;
        }
        try {
            c1029q.f6261a.n();
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }
}
