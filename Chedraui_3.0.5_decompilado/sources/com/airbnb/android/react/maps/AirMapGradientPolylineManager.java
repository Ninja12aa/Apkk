package com.airbnb.android.react.maps;

import android.os.Build;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.uimanager.annotations.ReactProp;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class AirMapGradientPolylineManager extends ViewGroupManager<AirMapGradientPolyline> {
    private final DisplayMetrics metrics;

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "AIRMapGradientPolyline";
    }

    public AirMapGradientPolylineManager(ReactApplicationContext reactContext) {
        if (Build.VERSION.SDK_INT >= 17) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            this.metrics = displayMetrics;
            ((WindowManager) reactContext.getSystemService("window")).getDefaultDisplay().getRealMetrics(displayMetrics);
            return;
        }
        this.metrics = reactContext.getResources().getDisplayMetrics();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public AirMapGradientPolyline createViewInstance(ThemedReactContext context) {
        return new AirMapGradientPolyline(context);
    }

    @ReactProp(name = "coordinates")
    public void setCoordinates(AirMapGradientPolyline view, ReadableArray coordinates) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < coordinates.size(); i++) {
            ReadableMap map = coordinates.getMap(i);
            arrayList.add(new LatLng(map.getDouble("latitude"), map.getDouble("longitude")));
        }
        view.setCoordinates(arrayList);
    }

    @ReactProp(customType = "ColorArray", name = "strokeColors")
    public void setStrokeColors(AirMapGradientPolyline view, ReadableArray colors) {
        if (colors != null) {
            if (colors.size() == 0) {
                view.setStrokeColors(new int[]{0, 0});
                return;
            }
            if (colors.size() == 1) {
                view.setStrokeColors(new int[]{colors.getInt(0), colors.getInt(0)});
                return;
            }
            int[] iArr = new int[colors.size()];
            for (int i = 0; i < colors.size(); i++) {
                iArr[i] = colors.getInt(i);
            }
            view.setStrokeColors(iArr);
            return;
        }
        view.setStrokeColors(new int[]{0, 0});
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.BaseViewManagerInterface
    @ReactProp(defaultFloat = 1.0f, name = ViewProps.Z_INDEX)
    public void setZIndex(AirMapGradientPolyline view, float zIndex) {
        view.setZIndex(zIndex);
    }

    @ReactProp(defaultFloat = 1.0f, name = "strokeWidth")
    public void setStrokeWidth(AirMapGradientPolyline view, float widthInPoints) {
        view.setWidth(this.metrics.density * widthInPoints);
    }
}
