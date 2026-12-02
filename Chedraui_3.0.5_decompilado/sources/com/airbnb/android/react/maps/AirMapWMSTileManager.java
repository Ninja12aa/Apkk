package com.airbnb.android.react.maps;

import android.os.Build;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.uimanager.annotations.ReactProp;

/* loaded from: classes.dex */
public class AirMapWMSTileManager extends ViewGroupManager<AirMapWMSTile> {
    private DisplayMetrics metrics;

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "AIRMapWMSTile";
    }

    public AirMapWMSTileManager(ReactApplicationContext reactContext) {
        if (Build.VERSION.SDK_INT >= 17) {
            this.metrics = new DisplayMetrics();
            ((WindowManager) reactContext.getSystemService("window")).getDefaultDisplay().getRealMetrics(this.metrics);
        } else {
            this.metrics = reactContext.getResources().getDisplayMetrics();
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public AirMapWMSTile createViewInstance(ThemedReactContext context) {
        return new AirMapWMSTile(context);
    }

    @ReactProp(name = "urlTemplate")
    public void setUrlTemplate(AirMapWMSTile view, String urlTemplate) {
        view.setUrlTemplate(urlTemplate);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.BaseViewManagerInterface
    @ReactProp(defaultFloat = -1.0f, name = ViewProps.Z_INDEX)
    public void setZIndex(AirMapWMSTile view, float zIndex) {
        view.setZIndex(zIndex);
    }

    @ReactProp(defaultFloat = 0.0f, name = "minimumZ")
    public void setMinimumZ(AirMapWMSTile view, float minimumZ) {
        view.setMinimumZ(minimumZ);
    }

    @ReactProp(defaultFloat = 100.0f, name = "maximumZ")
    public void setMaximumZ(AirMapWMSTile view, float maximumZ) {
        view.setMaximumZ(maximumZ);
    }

    @ReactProp(defaultInt = 512, name = "tileSize")
    public void setTileSize(AirMapWMSTile view, int tileSize) {
        view.setTileSize(tileSize);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.BaseViewManagerInterface
    @ReactProp(defaultFloat = 1.0f, name = ViewProps.OPACITY)
    public void setOpacity(AirMapWMSTile view, float opacity) {
        view.setOpacity(opacity);
    }
}
