package io.flutter.plugins.googlemaps;

import F2.C;
import e3.D;
import e3.E;
import e3.G;

/* loaded from: classes.dex */
class TileOverlayBuilder implements TileOverlaySink {
    private final D tileOverlayOptions = new D();

    public D build() {
        return this.tileOverlayOptions;
    }

    @Override // io.flutter.plugins.googlemaps.TileOverlaySink
    public void setFadeIn(boolean z2) {
        this.tileOverlayOptions.f8629V = z2;
    }

    @Override // io.flutter.plugins.googlemaps.TileOverlaySink
    public void setTileProvider(E e6) {
        D d4 = this.tileOverlayOptions;
        d4.getClass();
        C.i(e6, "tileProvider must not be null.");
        d4.f8626S = new G(d4, e6);
    }

    @Override // io.flutter.plugins.googlemaps.TileOverlaySink
    public void setTransparency(float f6) {
        D d4 = this.tileOverlayOptions;
        d4.getClass();
        boolean z2 = false;
        if (f6 >= 0.0f && f6 <= 1.0f) {
            z2 = true;
        }
        C.b(z2, "Transparency must be in the range [0..1]");
        d4.f8630W = f6;
    }

    @Override // io.flutter.plugins.googlemaps.TileOverlaySink
    public void setVisible(boolean z2) {
        this.tileOverlayOptions.f8627T = z2;
    }

    @Override // io.flutter.plugins.googlemaps.TileOverlaySink
    public void setZIndex(float f6) {
        this.tileOverlayOptions.f8628U = f6;
    }
}
