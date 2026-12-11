package com.swmansion.rnscreens;

import android.view.ViewGroup;
import com.brentvatne.exoplayer.ReactExoplayerView;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.uimanager.StateWrapper;
import com.swmansion.rnscreens.utils.DimensionUtilsKt;
import kotlin.Metadata;

/* compiled from: FabricEnabledViewGroup.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007J \u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0007R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/swmansion/rnscreens/FabricEnabledViewGroup;", "Landroid/view/ViewGroup;", "context", "Lcom/facebook/react/bridge/ReactContext;", "<init>", "(Lcom/facebook/react/bridge/ReactContext;)V", "mStateWrapper", "Lcom/facebook/react/uimanager/StateWrapper;", "lastWidth", "", "lastHeight", "lastHeaderHeight", "setStateWrapper", "", "wrapper", "updateState", "width", "", "height", "headerHeight", "react-native-screens_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public abstract class FabricEnabledViewGroup extends ViewGroup {
    private float lastHeaderHeight;
    private float lastHeight;
    private float lastWidth;
    private StateWrapper mStateWrapper;

    public FabricEnabledViewGroup(ReactContext reactContext) {
        super(reactContext);
    }

    public final void setStateWrapper(StateWrapper wrapper) {
        this.mStateWrapper = wrapper;
    }

    public final void updateState(int width, int height, int headerHeight) {
        FabricEnabledViewGroup fabricEnabledViewGroup = this;
        float pxToDp = DimensionUtilsKt.pxToDp(fabricEnabledViewGroup, width);
        float pxToDp2 = DimensionUtilsKt.pxToDp(fabricEnabledViewGroup, height);
        float pxToDp3 = DimensionUtilsKt.pxToDp(fabricEnabledViewGroup, headerHeight);
        if (Math.abs(this.lastWidth - pxToDp) >= 0.9f || Math.abs(this.lastHeight - pxToDp2) >= 0.9f || Math.abs(this.lastHeaderHeight - pxToDp3) >= 0.9f) {
            this.lastWidth = pxToDp;
            this.lastHeight = pxToDp2;
            this.lastHeaderHeight = pxToDp3;
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            writableNativeMap.putDouble("frameWidth", pxToDp);
            writableNativeMap.putDouble("frameHeight", pxToDp2);
            writableNativeMap.putDouble("contentOffsetX", ReactExoplayerView.DEFAULT_MIN_BUFFER_MEMORY_RESERVE);
            writableNativeMap.putDouble("contentOffsetY", pxToDp3);
            WritableNativeMap writableNativeMap2 = writableNativeMap;
            StateWrapper stateWrapper = this.mStateWrapper;
            if (stateWrapper != null) {
                stateWrapper.updateState(writableNativeMap2);
            }
        }
    }
}
