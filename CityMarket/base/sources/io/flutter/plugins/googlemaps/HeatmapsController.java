package io.flutter.plugins.googlemaps;

import O5.C0977c;
import Q5.G;
import Q5.P;
import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p275r5.C3247p;

/* JADX INFO: loaded from: classes3.dex */
public class HeatmapsController {
    private C0977c googleMap;
    private final Map<String, HeatmapController> heatmapIdToController = new HashMap();

    private void addHeatmap(String str, p135i8.b bVar) {
        C0977c c0977c = this.googleMap;
        G g10 = new G();
        C3247p.i(bVar, "tileProvider must not be null.");
        g10.f6214a = new P(g10, bVar);
        this.heatmapIdToController.put(str, new HeatmapController(bVar, c0977c.b(g10)));
    }

    public void addHeatmaps(@NonNull List<PlatformHeatmap> list) {
        for (PlatformHeatmap platformHeatmap : list) {
            HeatmapBuilder heatmapBuilder = new HeatmapBuilder();
            addHeatmap(Convert.interpretHeatmapOptions(platformHeatmap, heatmapBuilder), buildHeatmap(heatmapBuilder));
        }
    }

    @NonNull
    public p135i8.b buildHeatmap(@NonNull HeatmapBuilder heatmapBuilder) {
        return heatmapBuilder.build();
    }

    public void changeHeatmaps(@NonNull List<PlatformHeatmap> list) {
        for (PlatformHeatmap platformHeatmap : list) {
            HeatmapController heatmapController = this.heatmapIdToController.get(platformHeatmap.getHeatmapId());
            if (heatmapController != null) {
                Convert.interpretHeatmapOptions(platformHeatmap, heatmapController);
                heatmapController.clearTileCache();
            }
        }
    }

    public void removeHeatmaps(@NonNull List<String> list) {
        for (String str : list) {
            HeatmapController heatmapControllerRemove = this.heatmapIdToController.remove(str);
            if (heatmapControllerRemove != null) {
                heatmapControllerRemove.remove();
                this.heatmapIdToController.remove(str);
            }
        }
    }

    public void setGoogleMap(C0977c c0977c) {
        this.googleMap = c0977c;
    }
}
