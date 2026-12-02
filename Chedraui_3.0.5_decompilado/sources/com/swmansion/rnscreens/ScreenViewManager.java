package com.swmansion.rnscreens;

import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.common.MapBuilder;
import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.uimanager.annotations.ReactProp;
import com.swmansion.rnscreens.Screen;
import java.util.Map;
import javax.annotation.Nullable;

@ReactModule(name = ScreenViewManager.REACT_CLASS)
/* loaded from: classes2.dex */
public class ScreenViewManager extends ViewGroupManager<Screen> {
    protected static final String REACT_CLASS = "RNSScreen";

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public Screen createViewInstance(ThemedReactContext reactContext) {
        return new Screen(reactContext);
    }

    @ReactProp(name = "activityState")
    public void setActivityState(Screen view, Integer activityState) {
        if (activityState == null) {
            return;
        }
        if (activityState.intValue() == 0) {
            view.setActivityState(Screen.ActivityState.INACTIVE);
        } else if (activityState.intValue() == 1) {
            view.setActivityState(Screen.ActivityState.TRANSITIONING_OR_BELOW_TOP);
        } else if (activityState.intValue() == 2) {
            view.setActivityState(Screen.ActivityState.ON_TOP);
        }
    }

    @ReactProp(name = "stackPresentation")
    public void setStackPresentation(Screen view, String presentation) {
        if ("push".equals(presentation)) {
            view.setStackPresentation(Screen.StackPresentation.PUSH);
            return;
        }
        if ("modal".equals(presentation) || "containedModal".equals(presentation) || "fullScreenModal".equals(presentation) || "formSheet".equals(presentation)) {
            view.setStackPresentation(Screen.StackPresentation.MODAL);
            return;
        }
        if ("transparentModal".equals(presentation) || "containedTransparentModal".equals(presentation)) {
            view.setStackPresentation(Screen.StackPresentation.TRANSPARENT_MODAL);
            return;
        }
        throw new JSApplicationIllegalArgumentException("Unknown presentation type " + presentation);
    }

    @ReactProp(name = "stackAnimation")
    public void setStackAnimation(Screen view, String animation) {
        if (animation == null || "default".equals(animation)) {
            view.setStackAnimation(Screen.StackAnimation.DEFAULT);
            return;
        }
        if (ViewProps.NONE.equals(animation)) {
            view.setStackAnimation(Screen.StackAnimation.NONE);
            return;
        }
        if ("fade".equals(animation)) {
            view.setStackAnimation(Screen.StackAnimation.FADE);
        } else if ("slide_from_right".equals(animation)) {
            view.setStackAnimation(Screen.StackAnimation.SLIDE_FROM_RIGHT);
        } else if ("slide_from_left".equals(animation)) {
            view.setStackAnimation(Screen.StackAnimation.SLIDE_FROM_LEFT);
        }
    }

    @ReactProp(defaultBoolean = true, name = "gestureEnabled")
    public void setGestureEnabled(Screen view, boolean gestureEnabled) {
        view.setGestureEnabled(gestureEnabled);
    }

    @ReactProp(name = "replaceAnimation")
    public void setReplaceAnimation(Screen view, String animation) {
        if (animation == null || "pop".equals(animation)) {
            view.setReplaceAnimation(Screen.ReplaceAnimation.POP);
        } else if ("push".equals(animation)) {
            view.setReplaceAnimation(Screen.ReplaceAnimation.PUSH);
        }
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    @Nullable
    public Map getExportedCustomDirectEventTypeConstants() {
        return MapBuilder.of(ScreenDismissedEvent.EVENT_NAME, MapBuilder.of("registrationName", "onDismissed"), ScreenWillAppearEvent.EVENT_NAME, MapBuilder.of("registrationName", "onWillAppear"), ScreenAppearEvent.EVENT_NAME, MapBuilder.of("registrationName", "onAppear"), ScreenWillDisappearEvent.EVENT_NAME, MapBuilder.of("registrationName", "onWillDisappear"), ScreenDisappearEvent.EVENT_NAME, MapBuilder.of("registrationName", "onDisappear"), StackFinishTransitioningEvent.EVENT_NAME, MapBuilder.of("registrationName", "onFinishTransitioning"));
    }
}
