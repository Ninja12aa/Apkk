package io.flutter.plugins.googlemaps;

import O5.C0977c;
import Q5.F;
import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
class TileOverlaysController {
    private final MapsCallbackApi flutterApi;
    private C0977c googleMap;
    private final Map<String, TileOverlayController> tileOverlayIdToController = new HashMap();

    public TileOverlaysController(MapsCallbackApi mapsCallbackApi) {
        this.flutterApi = mapsCallbackApi;
    }

    private void addTileOverlay(@NonNull PlatformTileOverlay platformTileOverlay) {
        TileOverlayBuilder tileOverlayBuilder = new TileOverlayBuilder();
        String strInterpretTileOverlayOptions = Convert.interpretTileOverlayOptions(platformTileOverlay, tileOverlayBuilder);
        tileOverlayBuilder.setTileProvider(new TileProviderController(this.flutterApi, strInterpretTileOverlayOptions));
        this.tileOverlayIdToController.put(strInterpretTileOverlayOptions, new TileOverlayController(this.googleMap.b(tileOverlayBuilder.build())));
    }

    private void changeTileOverlay(@NonNull PlatformTileOverlay platformTileOverlay) {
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

    public void addTileOverlays(@NonNull List<PlatformTileOverlay> list) {
        Iterator<PlatformTileOverlay> it = list.iterator();
        while (it.hasNext()) {
            addTileOverlay(it.next());
        }
    }

    public void changeTileOverlays(@NonNull List<PlatformTileOverlay> list) {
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

    public F getTileOverlay(String str) {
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

    public void setGoogleMap(C0977c c0977c) {
        this.googleMap = c0977c;
    }
}
