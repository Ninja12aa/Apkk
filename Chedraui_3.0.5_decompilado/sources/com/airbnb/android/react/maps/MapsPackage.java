package com.airbnb.android.react.maps;

import android.app.Activity;
import com.facebook.react.ReactPackage;
import com.facebook.react.bridge.JavaScriptModule;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.uimanager.ViewManager;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class MapsPackage implements ReactPackage {
    public MapsPackage(Activity activity) {
    }

    public MapsPackage() {
    }

    @Override // com.facebook.react.ReactPackage
    public List<NativeModule> createNativeModules(ReactApplicationContext reactContext) {
        return Arrays.asList(new AirMapModule(reactContext));
    }

    public List<Class<? extends JavaScriptModule>> createJSModules() {
        return Collections.emptyList();
    }

    @Override // com.facebook.react.ReactPackage
    public List<ViewManager> createViewManagers(ReactApplicationContext reactContext) {
        AirMapCalloutManager airMapCalloutManager = new AirMapCalloutManager();
        AirMapMarkerManager airMapMarkerManager = new AirMapMarkerManager();
        AirMapPolylineManager airMapPolylineManager = new AirMapPolylineManager(reactContext);
        AirMapGradientPolylineManager airMapGradientPolylineManager = new AirMapGradientPolylineManager(reactContext);
        AirMapPolygonManager airMapPolygonManager = new AirMapPolygonManager(reactContext);
        AirMapCircleManager airMapCircleManager = new AirMapCircleManager(reactContext);
        AirMapManager airMapManager = new AirMapManager(reactContext);
        AirMapLiteManager airMapLiteManager = new AirMapLiteManager(reactContext);
        AirMapUrlTileManager airMapUrlTileManager = new AirMapUrlTileManager(reactContext);
        AirMapWMSTileManager airMapWMSTileManager = new AirMapWMSTileManager(reactContext);
        AirMapLocalTileManager airMapLocalTileManager = new AirMapLocalTileManager(reactContext);
        AirMapOverlayManager airMapOverlayManager = new AirMapOverlayManager(reactContext);
        AirMapHeatmapManager airMapHeatmapManager = new AirMapHeatmapManager();
        airMapManager.setMarkerManager(airMapMarkerManager);
        return Arrays.asList(airMapCalloutManager, airMapMarkerManager, airMapPolylineManager, airMapGradientPolylineManager, airMapPolygonManager, airMapCircleManager, airMapManager, airMapLiteManager, airMapUrlTileManager, airMapWMSTileManager, airMapLocalTileManager, airMapOverlayManager, airMapHeatmapManager);
    }
}
