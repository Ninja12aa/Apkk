package io.flutter.plugins.googlemaps;

import V2.m;
import android.os.RemoteException;
import e3.C;
import e3.x;
import java.util.List;

/* loaded from: classes.dex */
public class HeatmapController implements HeatmapOptionsSink {
    private final C3.e heatmap;
    private final C heatmapTileOverlay;

    public HeatmapController(C3.e eVar, C c6) {
        this.heatmap = eVar;
        this.heatmapTileOverlay = c6;
    }

    public void clearTileCache() {
        C c6 = this.heatmapTileOverlay;
        c6.getClass();
        try {
            m mVar = (m) c6.f8625a;
            mVar.M(mVar.K(), 2);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    public void remove() {
        C c6 = this.heatmapTileOverlay;
        c6.getClass();
        try {
            m mVar = (m) c6.f8625a;
            mVar.M(mVar.K(), 1);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    @Override // io.flutter.plugins.googlemaps.HeatmapOptionsSink
    public void setGradient(C3.b bVar) {
        this.heatmap.b(bVar);
    }

    @Override // io.flutter.plugins.googlemaps.HeatmapOptionsSink
    public void setMaxIntensity(double d4) {
        C3.e eVar = this.heatmap;
        eVar.f881f = d4;
        eVar.c(eVar.f877b);
    }

    @Override // io.flutter.plugins.googlemaps.HeatmapOptionsSink
    public void setOpacity(double d4) {
        C3.e eVar = this.heatmap;
        eVar.f880e = d4;
        eVar.b(eVar.f879d);
    }

    @Override // io.flutter.plugins.googlemaps.HeatmapOptionsSink
    public void setRadius(int i5) {
        C3.e eVar = this.heatmap;
        eVar.f878c = i5;
        C3.b bVar = C3.e.f876l;
        eVar.j = P2.h.a(i5, i5 / 3.0d);
        eVar.f885k = eVar.a(eVar.f878c);
    }

    @Override // io.flutter.plugins.googlemaps.HeatmapOptionsSink
    public void setWeightedData(List<C3.f> list) {
        this.heatmap.c(list);
    }
}
