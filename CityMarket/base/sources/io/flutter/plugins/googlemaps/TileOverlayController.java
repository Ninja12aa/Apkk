package io.flutter.plugins.googlemaps;

import Q5.C1037z;
import Q5.F;
import Q5.H;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
class TileOverlayController implements TileOverlaySink {
    private final F tileOverlay;

    public TileOverlayController(F f10) {
        this.tileOverlay = f10;
    }

    public void clearTileCache() {
        F f10 = this.tileOverlay;
        f10.getClass();
        try {
            f10.f6213a.zzh();
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    public F getTileOverlay() {
        return this.tileOverlay;
    }

    public void remove() {
        F f10 = this.tileOverlay;
        f10.getClass();
        try {
            f10.f6213a.a();
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.TileOverlaySink
    public void setFadeIn(boolean z10) {
        F f10 = this.tileOverlay;
        f10.getClass();
        try {
            f10.f6213a.N0(z10);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.TileOverlaySink
    public void setTileProvider(H h10) {
    }

    @Override // io.flutter.plugins.googlemaps.TileOverlaySink
    public void setTransparency(float f10) {
        F f11 = this.tileOverlay;
        f11.getClass();
        try {
            f11.f6213a.V0(f10);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.TileOverlaySink
    public void setVisible(boolean z10) {
        F f10 = this.tileOverlay;
        f10.getClass();
        try {
            f10.f6213a.z(z10);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.TileOverlaySink
    public void setZIndex(float f10) {
        F f11 = this.tileOverlay;
        f11.getClass();
        try {
            f11.f6213a.O(f10);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }
}
