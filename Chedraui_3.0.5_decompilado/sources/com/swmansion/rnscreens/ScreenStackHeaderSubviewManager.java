package com.swmansion.rnscreens;

import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.uimanager.annotations.ReactProp;
import com.facebook.react.views.view.ReactViewGroup;
import com.facebook.react.views.view.ReactViewManager;
import com.swmansion.rnscreens.ScreenStackHeaderSubview;

@ReactModule(name = ScreenStackHeaderSubviewManager.REACT_CLASS)
/* loaded from: classes2.dex */
public class ScreenStackHeaderSubviewManager extends ReactViewManager {
    protected static final String REACT_CLASS = "RNSScreenStackHeaderSubview";

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.ViewManager
    public ReactViewGroup createViewInstance(ThemedReactContext context) {
        return new ScreenStackHeaderSubview(context);
    }

    @ReactProp(name = "type")
    public void setType(ScreenStackHeaderSubview view, String type) {
        if (ViewProps.LEFT.equals(type)) {
            view.setType(ScreenStackHeaderSubview.Type.LEFT);
            return;
        }
        if ("center".equals(type)) {
            view.setType(ScreenStackHeaderSubview.Type.CENTER);
        } else if (ViewProps.RIGHT.equals(type)) {
            view.setType(ScreenStackHeaderSubview.Type.RIGHT);
        } else if ("back".equals(type)) {
            view.setType(ScreenStackHeaderSubview.Type.BACK);
        }
    }
}
