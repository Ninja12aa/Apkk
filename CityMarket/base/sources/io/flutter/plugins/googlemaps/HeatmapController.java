package io.flutter.plugins.googlemaps;

import Q5.C1037z;
import Q5.F;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class HeatmapController implements HeatmapOptionsSink {

    @NonNull
    private final p135i8.b heatmap;

    @NonNull
    private final F heatmapTileOverlay;

    public HeatmapController(@NonNull p135i8.b bVar, @NonNull F f10) {
        this.heatmap = bVar;
        this.heatmapTileOverlay = f10;
    }

    public void clearTileCache() {
        F f10 = this.heatmapTileOverlay;
        f10.getClass();
        try {
            f10.f6213a.zzh();
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    public void remove() {
        F f10 = this.heatmapTileOverlay;
        f10.getClass();
        try {
            f10.f6213a.a();
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.HeatmapOptionsSink
    public void setGradient(@NonNull p135i8.a aVar) {
        this.heatmap.b(aVar);
    }

    @Override // io.flutter.plugins.googlemaps.HeatmapOptionsSink
    public void setMaxIntensity(double d10) {
        p135i8.b bVar = this.heatmap;
        bVar.f28792f = d10;
        bVar.c(bVar.f28788b);
    }

    @Override // io.flutter.plugins.googlemaps.HeatmapOptionsSink
    public void setOpacity(double d10) {
        p135i8.b bVar = this.heatmap;
        bVar.f28791e = d10;
        bVar.b(bVar.f28790d);
    }

    @Override // io.flutter.plugins.googlemaps.HeatmapOptionsSink
    public void setRadius(int i10) {
        p135i8.b bVar = this.heatmap;
        bVar.f28789c = i10;
        p135i8.b.f28786l.getClass();
        bVar.f28796j = p135i8.b.C0345b.a(i10, ((double) i10) / 3.0d);
        bVar.f28797k = bVar.a(bVar.f28789c);
    }

    @Override // io.flutter.plugins.googlemaps.HeatmapOptionsSink
    public void setWeightedData(@NonNull List<p135i8.c> list) {
        this.heatmap.c(list);
    }
}
