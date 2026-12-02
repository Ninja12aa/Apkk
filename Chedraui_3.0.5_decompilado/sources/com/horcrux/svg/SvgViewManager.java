package com.horcrux.svg;

import android.util.SparseArray;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.uimanager.annotations.ReactProp;
import com.facebook.react.views.view.ReactViewGroup;
import com.facebook.react.views.view.ReactViewManager;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/* loaded from: classes2.dex */
class SvgViewManager extends ReactViewManager {
    private static final String REACT_CLASS = "RNSVGSvgView";
    private static final SparseArray<SvgView> mTagToSvgView = new SparseArray<>();
    private static final SparseArray<Runnable> mTagToRunnable = new SparseArray<>();

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    @Nonnull
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.IViewManagerWithChildren
    public boolean needsCustomLayoutForChildren() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void setSvgView(int tag, SvgView svg) {
        mTagToSvgView.put(tag, svg);
        SparseArray<Runnable> sparseArray = mTagToRunnable;
        Runnable runnable = sparseArray.get(tag);
        if (runnable != null) {
            runnable.run();
            sparseArray.delete(tag);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void runWhenViewIsAvailable(int tag, Runnable task) {
        mTagToRunnable.put(tag, task);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    public static SvgView getSvgViewByTag(int tag) {
        return mTagToSvgView.get(tag);
    }

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.ViewManager
    @Nonnull
    public SvgView createViewInstance(ThemedReactContext reactContext) {
        return new SvgView(reactContext);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void updateExtraData(ReactViewGroup root, Object extraData) {
        super.updateExtraData((SvgViewManager) root, extraData);
        root.invalidate();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(@Nonnull ReactViewGroup view) {
        super.onDropViewInstance((SvgViewManager) view);
        mTagToSvgView.remove(view.getId());
    }

    @ReactProp(name = "tintColor")
    public void setTintColor(SvgView node, @Nullable Dynamic tintColor) {
        node.setTintColor(tintColor);
    }

    @ReactProp(name = ViewProps.COLOR)
    public void setColor(SvgView node, @Nullable Dynamic color) {
        node.setTintColor(color);
    }

    @ReactProp(name = "minX")
    public void setMinX(SvgView node, float minX) {
        node.setMinX(minX);
    }

    @ReactProp(name = "minY")
    public void setMinY(SvgView node, float minY) {
        node.setMinY(minY);
    }

    @ReactProp(name = "vbWidth")
    public void setVbWidth(SvgView node, float vbWidth) {
        node.setVbWidth(vbWidth);
    }

    @ReactProp(name = "vbHeight")
    public void setVbHeight(SvgView node, float vbHeight) {
        node.setVbHeight(vbHeight);
    }

    @ReactProp(name = "bbWidth")
    public void setBbWidth(SvgView node, Dynamic bbWidth) {
        node.setBbWidth(bbWidth);
    }

    @ReactProp(name = "bbHeight")
    public void setBbHeight(SvgView node, Dynamic bbHeight) {
        node.setBbHeight(bbHeight);
    }

    @ReactProp(name = "align")
    public void setAlign(SvgView node, String align) {
        node.setAlign(align);
    }

    @ReactProp(name = "meetOrSlice")
    public void setMeetOrSlice(SvgView node, int meetOrSlice) {
        node.setMeetOrSlice(meetOrSlice);
    }
}
