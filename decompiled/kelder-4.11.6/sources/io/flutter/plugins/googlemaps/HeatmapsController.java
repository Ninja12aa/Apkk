package io.flutter.plugins.googlemaps;

import F2.C;
import c3.o;
import e3.D;
import e3.G;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class HeatmapsController {
    private o googleMap;
    private final Map<String, HeatmapController> heatmapIdToController = new HashMap();

    private void addHeatmap(String str, C3.e eVar) {
        o oVar = this.googleMap;
        D d4 = new D();
        C.i(eVar, "tileProvider must not be null.");
        d4.f8626S = new G(d4, eVar);
        this.heatmapIdToController.put(str, new HeatmapController(eVar, oVar.b(d4)));
    }

    public void addHeatmaps(List<PlatformHeatmap> list) {
        for (PlatformHeatmap platformHeatmap : list) {
            HeatmapBuilder heatmapBuilder = new HeatmapBuilder();
            addHeatmap(Convert.interpretHeatmapOptions(platformHeatmap, heatmapBuilder), buildHeatmap(heatmapBuilder));
        }
    }

    public C3.e buildHeatmap(HeatmapBuilder heatmapBuilder) {
        return heatmapBuilder.build();
    }

    public void changeHeatmaps(List<PlatformHeatmap> list) {
        for (PlatformHeatmap platformHeatmap : list) {
            HeatmapController heatmapController = this.heatmapIdToController.get(platformHeatmap.getHeatmapId());
            if (heatmapController != null) {
                Convert.interpretHeatmapOptions(platformHeatmap, heatmapController);
                heatmapController.clearTileCache();
            }
        }
    }

    public void removeHeatmaps(List<String> list) {
        for (String str : list) {
            HeatmapController remove = this.heatmapIdToController.remove(str);
            if (remove != null) {
                remove.remove();
                this.heatmapIdToController.remove(str);
            }
        }
    }

    public void setGoogleMap(o oVar) {
        this.googleMap = oVar;
    }
}
