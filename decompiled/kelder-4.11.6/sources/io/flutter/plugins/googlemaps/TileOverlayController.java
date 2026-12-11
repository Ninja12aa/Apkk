package io.flutter.plugins.googlemaps;

import V2.m;
import V2.r;
import android.os.Parcel;
import android.os.RemoteException;
import e3.C;
import e3.E;
import e3.x;

/* loaded from: classes.dex */
class TileOverlayController implements TileOverlaySink {
    private final C tileOverlay;

    public TileOverlayController(C c6) {
        this.tileOverlay = c6;
    }

    public void clearTileCache() {
        C c6 = this.tileOverlay;
        c6.getClass();
        try {
            m mVar = (m) c6.f8625a;
            mVar.M(mVar.K(), 2);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    public C getTileOverlay() {
        return this.tileOverlay;
    }

    public void remove() {
        C c6 = this.tileOverlay;
        c6.getClass();
        try {
            m mVar = (m) c6.f8625a;
            mVar.M(mVar.K(), 1);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    @Override // io.flutter.plugins.googlemaps.TileOverlaySink
    public void setFadeIn(boolean z2) {
        C c6 = this.tileOverlay;
        c6.getClass();
        try {
            m mVar = (m) c6.f8625a;
            Parcel K5 = mVar.K();
            int i5 = r.f3530a;
            K5.writeInt(z2 ? 1 : 0);
            mVar.M(K5, 10);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    @Override // io.flutter.plugins.googlemaps.TileOverlaySink
    public void setTransparency(float f6) {
        C c6 = this.tileOverlay;
        c6.getClass();
        try {
            m mVar = (m) c6.f8625a;
            Parcel K5 = mVar.K();
            K5.writeFloat(f6);
            mVar.M(K5, 12);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    @Override // io.flutter.plugins.googlemaps.TileOverlaySink
    public void setVisible(boolean z2) {
        C c6 = this.tileOverlay;
        c6.getClass();
        try {
            m mVar = (m) c6.f8625a;
            Parcel K5 = mVar.K();
            int i5 = r.f3530a;
            K5.writeInt(z2 ? 1 : 0);
            mVar.M(K5, 6);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    @Override // io.flutter.plugins.googlemaps.TileOverlaySink
    public void setZIndex(float f6) {
        C c6 = this.tileOverlay;
        c6.getClass();
        try {
            m mVar = (m) c6.f8625a;
            Parcel K5 = mVar.K();
            K5.writeFloat(f6);
            mVar.M(K5, 4);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    @Override // io.flutter.plugins.googlemaps.TileOverlaySink
    public void setTileProvider(E e6) {
    }
}
