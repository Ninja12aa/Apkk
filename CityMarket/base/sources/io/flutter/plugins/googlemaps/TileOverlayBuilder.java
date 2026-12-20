package io.flutter.plugins.googlemaps;

import Q5.G;
import Q5.H;
import Q5.P;
import androidx.annotation.NonNull;
import p275r5.C3247p;

/* JADX INFO: loaded from: classes3.dex */
class TileOverlayBuilder implements TileOverlaySink {

    @NonNull
    private final G tileOverlayOptions = new G();

    public G build() {
        return this.tileOverlayOptions;
    }

    @Override // io.flutter.plugins.googlemaps.TileOverlaySink
    public void setFadeIn(boolean z10) {
        this.tileOverlayOptions.f6217d = z10;
    }

    @Override // io.flutter.plugins.googlemaps.TileOverlaySink
    public void setTileProvider(H h10) {
        G g10 = this.tileOverlayOptions;
        g10.getClass();
        C3247p.i(h10, "tileProvider must not be null.");
        g10.f6214a = new P(g10, h10);
    }

    @Override // io.flutter.plugins.googlemaps.TileOverlaySink
    public void setTransparency(float f10) {
        G g10 = this.tileOverlayOptions;
        g10.getClass();
        boolean z10 = false;
        if (f10 >= 0.0f && f10 <= 1.0f) {
            z10 = true;
        }
        C3247p.a("Transparency must be in the range [0..1]", z10);
        g10.f6218e = f10;
    }

    @Override // io.flutter.plugins.googlemaps.TileOverlaySink
    public void setVisible(boolean z10) {
        this.tileOverlayOptions.f6215b = z10;
    }

    @Override // io.flutter.plugins.googlemaps.TileOverlaySink
    public void setZIndex(float f10) {
        this.tileOverlayOptions.f6216c = f10;
    }
}
