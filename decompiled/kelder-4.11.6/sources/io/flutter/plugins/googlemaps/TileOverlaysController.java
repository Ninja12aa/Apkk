package io.flutter.plugins.googlemaps;

import c3.o;
import e3.C;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
class TileOverlaysController {
    private final MapsCallbackApi flutterApi;
    private o googleMap;
    private final Map<String, TileOverlayController> tileOverlayIdToController = new HashMap();

    public TileOverlaysController(MapsCallbackApi mapsCallbackApi) {
        this.flutterApi = mapsCallbackApi;
    }

    private void addTileOverlay(PlatformTileOverlay platformTileOverlay) {
        TileOverlayBuilder tileOverlayBuilder = new TileOverlayBuilder();
        String interpretTileOverlayOptions = Convert.interpretTileOverlayOptions(platformTileOverlay, tileOverlayBuilder);
        tileOverlayBuilder.setTileProvider(new TileProviderController(this.flutterApi, interpretTileOverlayOptions));
        this.tileOverlayIdToController.put(interpretTileOverlayOptions, new TileOverlayController(this.googleMap.b(tileOverlayBuilder.build())));
    }

    private void changeTileOverlay(PlatformTileOverlay platformTileOverlay) {
        TileOverlayController tileOverlayController = this.tileOverlayIdToController.get(platformTileOverlay.getTileOverlayId());
        if (tileOverlayController != null) {
            Convert.interpretTileOverlayOptions(platformTileOverlay, tileOverlayController);
        }
    }

    private void removeTileOverlay(String str) {
        TileOverlayController tileOverlayController = this.tileOverlayIdToController.get(str);
        if (tileOverlayController != null) {
            tileOverlayController.remove();
            this.tileOverlayIdToController.remove(str);
        }
    }

    public void addTileOverlays(List<PlatformTileOverlay> list) {
        Iterator<PlatformTileOverlay> it = list.iterator();
        while (it.hasNext()) {
            addTileOverlay(it.next());
        }
    }

    public void changeTileOverlays(List<PlatformTileOverlay> list) {
        Iterator<PlatformTileOverlay> it = list.iterator();
        while (it.hasNext()) {
            changeTileOverlay(it.next());
        }
    }

    public void clearTileCache(String str) {
        TileOverlayController tileOverlayController;
        if (str == null || (tileOverlayController = this.tileOverlayIdToController.get(str)) == null) {
            return;
        }
        tileOverlayController.clearTileCache();
    }

    public C getTileOverlay(String str) {
        TileOverlayController tileOverlayController;
        if (str == null || (tileOverlayController = this.tileOverlayIdToController.get(str)) == null) {
            return null;
        }
        return tileOverlayController.getTileOverlay();
    }

    public void removeTileOverlays(List<String> list) {
        if (list == null) {
            return;
        }
        for (String str : list) {
            if (str != null) {
                removeTileOverlay(str);
            }
        }
    }

    public void setGoogleMap(o oVar) {
        this.googleMap = oVar;
    }
}
