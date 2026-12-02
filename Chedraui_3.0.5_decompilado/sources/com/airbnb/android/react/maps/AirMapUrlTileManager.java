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
public class AirMapUrlTileManager extends ViewGroupManager<AirMapUrlTile> {
    private DisplayMetrics metrics;

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "AIRMapUrlTile";
    }

    public AirMapUrlTileManager(ReactApplicationContext reactContext) {
        if (Build.VERSION.SDK_INT >= 17) {
            this.metrics = new DisplayMetrics();
            ((WindowManager) reactContext.getSystemService("window")).getDefaultDisplay().getRealMetrics(this.metrics);
        } else {
            this.metrics = reactContext.getResources().getDisplayMetrics();
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public AirMapUrlTile createViewInstance(ThemedReactContext context) {
        return new AirMapUrlTile(context);
    }

    @ReactProp(name = "urlTemplate")
    public void setUrlTemplate(AirMapUrlTile view, String urlTemplate) {
        view.setUrlTemplate(urlTemplate);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.BaseViewManagerInterface
    @ReactProp(defaultFloat = -1.0f, name = ViewProps.Z_INDEX)
    public void setZIndex(AirMapUrlTile view, float zIndex) {
        view.setZIndex(zIndex);
    }

    @ReactProp(defaultFloat = 0.0f, name = "minimumZ")
    public void setMinimumZ(AirMapUrlTile view, float minimumZ) {
        view.setMinimumZ(minimumZ);
    }

    @ReactProp(defaultFloat = 100.0f, name = "maximumZ")
    public void setMaximumZ(AirMapUrlTile view, float maximumZ) {
        view.setMaximumZ(maximumZ);
    }

    @ReactProp(defaultBoolean = false, name = "flipY")
    public void setFlipY(AirMapUrlTile view, boolean flipY) {
        view.setFlipY(flipY);
    }
}
