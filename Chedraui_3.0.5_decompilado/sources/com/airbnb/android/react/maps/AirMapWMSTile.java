package com.airbnb.android.react.maps;

import android.content.Context;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.model.TileOverlay;
import com.google.android.gms.maps.model.TileOverlayOptions;
import com.google.android.gms.maps.model.UrlTileProvider;
import java.net.MalformedURLException;
import java.net.URL;

/* loaded from: classes.dex */
public class AirMapWMSTile extends AirMapFeature {
    private static final double FULL = 4.007501669578488E7d;
    private static final double[] mapBound = {-2.003750834789244E7d, 2.003750834789244E7d};
    private float maximumZ;
    private float minimumZ;
    private float opacity;
    private TileOverlay tileOverlay;
    private TileOverlayOptions tileOverlayOptions;
    private AIRMapGSUrlTileProvider tileProvider;
    private int tileSize;
    private String urlTemplate;
    private float zIndex;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class AIRMapGSUrlTileProvider extends UrlTileProvider {
        private int height;
        private String urlTemplate;
        private int width;

        public AIRMapGSUrlTileProvider(int width, int height, String urlTemplate) {
            super(width, height);
            this.urlTemplate = urlTemplate;
            this.width = width;
            this.height = height;
        }

        @Override // com.google.android.gms.maps.model.UrlTileProvider
        public synchronized URL getTileUrl(int x, int y, int zoom) {
            if (AirMapWMSTile.this.maximumZ > 0.0f && zoom > AirMapWMSTile.this.maximumZ) {
                return null;
            }
            if (AirMapWMSTile.this.minimumZ > 0.0f && zoom < AirMapWMSTile.this.minimumZ) {
                return null;
            }
            double[] boundingBox = getBoundingBox(x, y, zoom);
            try {
                return new URL(this.urlTemplate.replace("{minX}", Double.toString(boundingBox[0])).replace("{minY}", Double.toString(boundingBox[1])).replace("{maxX}", Double.toString(boundingBox[2])).replace("{maxY}", Double.toString(boundingBox[3])).replace("{width}", Integer.toString(this.width)).replace("{height}", Integer.toString(this.height)));
            } catch (MalformedURLException e) {
                throw new AssertionError(e);
            }
        }

        private double[] getBoundingBox(int x, int y, int zoom) {
            double pow = AirMapWMSTile.FULL / Math.pow(2.0d, zoom);
            return new double[]{AirMapWMSTile.mapBound[0] + (x * pow), AirMapWMSTile.mapBound[1] - ((y + 1) * pow), AirMapWMSTile.mapBound[0] + ((x + 1) * pow), AirMapWMSTile.mapBound[1] - (y * pow)};
        }

        public void setUrlTemplate(String urlTemplate) {
            this.urlTemplate = urlTemplate;
        }
    }

    public AirMapWMSTile(Context context) {
        super(context);
    }

    public void setUrlTemplate(String urlTemplate) {
        this.urlTemplate = urlTemplate;
        AIRMapGSUrlTileProvider aIRMapGSUrlTileProvider = this.tileProvider;
        if (aIRMapGSUrlTileProvider != null) {
            aIRMapGSUrlTileProvider.setUrlTemplate(urlTemplate);
        }
        TileOverlay tileOverlay = this.tileOverlay;
        if (tileOverlay != null) {
            tileOverlay.clearTileCache();
        }
    }

    public void setZIndex(float zIndex) {
        this.zIndex = zIndex;
        TileOverlay tileOverlay = this.tileOverlay;
        if (tileOverlay != null) {
            tileOverlay.setZIndex(zIndex);
        }
    }

    public void setMaximumZ(float maximumZ) {
        this.maximumZ = maximumZ;
        TileOverlay tileOverlay = this.tileOverlay;
        if (tileOverlay != null) {
            tileOverlay.clearTileCache();
        }
    }

    public void setMinimumZ(float minimumZ) {
        this.minimumZ = minimumZ;
        TileOverlay tileOverlay = this.tileOverlay;
        if (tileOverlay != null) {
            tileOverlay.clearTileCache();
        }
    }

    public void setTileSize(int tileSize) {
        this.tileSize = tileSize;
        TileOverlay tileOverlay = this.tileOverlay;
        if (tileOverlay != null) {
            tileOverlay.clearTileCache();
        }
    }

    public void setOpacity(float opacity) {
        this.opacity = opacity;
        TileOverlay tileOverlay = this.tileOverlay;
        if (tileOverlay != null) {
            tileOverlay.setTransparency(1.0f - opacity);
        }
    }

    public TileOverlayOptions getTileOverlayOptions() {
        if (this.tileOverlayOptions == null) {
            this.tileOverlayOptions = createTileOverlayOptions();
        }
        return this.tileOverlayOptions;
    }

    private TileOverlayOptions createTileOverlayOptions() {
        TileOverlayOptions tileOverlayOptions = new TileOverlayOptions();
        tileOverlayOptions.zIndex(this.zIndex);
        tileOverlayOptions.transparency(1.0f - this.opacity);
        int i = this.tileSize;
        AIRMapGSUrlTileProvider aIRMapGSUrlTileProvider = new AIRMapGSUrlTileProvider(i, i, this.urlTemplate);
        this.tileProvider = aIRMapGSUrlTileProvider;
        tileOverlayOptions.tileProvider(aIRMapGSUrlTileProvider);
        return tileOverlayOptions;
    }

    @Override // com.airbnb.android.react.maps.AirMapFeature
    public Object getFeature() {
        return this.tileOverlay;
    }

    @Override // com.airbnb.android.react.maps.AirMapFeature
    public void addToMap(GoogleMap map) {
        this.tileOverlay = map.addTileOverlay(getTileOverlayOptions());
    }

    @Override // com.airbnb.android.react.maps.AirMapFeature
    public void removeFromMap(GoogleMap map) {
        this.tileOverlay.remove();
    }
}
