package com.swmansion.reanimated.transitions;

import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.transition.ChangeBounds;
import androidx.transition.ChangeTransform;
import androidx.transition.Fade;
import androidx.transition.Slide;
import androidx.transition.Transition;
import androidx.transition.TransitionSet;
import androidx.transition.Visibility;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.ViewProps;
import javax.annotation.Nullable;

/* loaded from: classes2.dex */
class TransitionUtils {
    TransitionUtils() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    public static Transition inflate(ReadableMap config) {
        String string = config.getString("type");
        if ("group".equals(string)) {
            return inflateGroup(config);
        }
        if ("in".equals(string)) {
            return inflateIn(config);
        }
        if ("out".equals(string)) {
            return inflateOut(config);
        }
        if ("change".equals(string)) {
            return inflateChange(config);
        }
        throw new JSApplicationIllegalArgumentException("Unrecognized transition type " + string);
    }

    @Nullable
    private static Transition inflateGroup(ReadableMap config) {
        TransitionSet transitionSet = new TransitionSet();
        if (config.hasKey("sequence") && config.getBoolean("sequence")) {
            transitionSet.setOrdering(1);
        } else {
            transitionSet.setOrdering(0);
        }
        ReadableArray array = config.getArray("transitions");
        int size = array.size();
        for (int i = 0; i < size; i++) {
            Transition inflate = inflate(array.getMap(i));
            if (inflate != null) {
                transitionSet.addTransition(inflate);
            }
        }
        return transitionSet;
    }

    static Visibility createVisibilityTransition(String type) {
        if (type == null || ViewProps.NONE.equals(type)) {
            return null;
        }
        if ("fade".equals(type)) {
            return new Fade(3);
        }
        if ("scale".equals(type)) {
            return new Scale();
        }
        if ("slide-top".equals(type)) {
            return new Slide(48);
        }
        if ("slide-bottom".equals(type)) {
            return new Slide(80);
        }
        if ("slide-right".equals(type)) {
            return new Slide(5);
        }
        if ("slide-left".equals(type)) {
            return new Slide(3);
        }
        throw new JSApplicationIllegalArgumentException("Invalid transition type " + type);
    }

    private static Transition inflateIn(ReadableMap config) {
        Visibility createTransition = createTransition(config.getString("animation"));
        if (createTransition == null) {
            return null;
        }
        createTransition.setMode(1);
        configureTransition(createTransition, config);
        return createTransition;
    }

    private static Transition inflateOut(ReadableMap config) {
        Visibility createTransition = createTransition(config.getString("animation"));
        if (createTransition == null) {
            return null;
        }
        createTransition.setMode(2);
        configureTransition(createTransition, config);
        return createTransition;
    }

    private static Transition inflateChange(ReadableMap config) {
        ChangeBounds changeBounds = new ChangeBounds();
        ChangeTransform changeTransform = new ChangeTransform();
        configureTransition(changeBounds, config);
        configureTransition(changeTransform, config);
        return new TransitionSet().addTransition(changeBounds).addTransition(changeTransform);
    }

    private static Visibility createTransition(String type) {
        if (type == null || ViewProps.NONE.equals(type)) {
            return null;
        }
        if ("fade".equals(type)) {
            return new Fade(3);
        }
        if ("scale".equals(type)) {
            return new Scale();
        }
        if ("slide-top".equals(type)) {
            return new Slide(48);
        }
        if ("slide-bottom".equals(type)) {
            return new Slide(80);
        }
        if ("slide-right".equals(type)) {
            return new Slide(5);
        }
        if ("slide-left".equals(type)) {
            return new Slide(3);
        }
        throw new JSApplicationIllegalArgumentException("Invalid transition type " + type);
    }

    private static void configureTransition(Transition transition, ReadableMap params) {
        if (params.hasKey("durationMs")) {
            transition.setDuration(params.getInt("durationMs"));
        }
        if (params.hasKey("interpolation")) {
            String string = params.getString("interpolation");
            if (string.equals("easeIn")) {
                transition.setInterpolator(new AccelerateInterpolator());
            } else if (string.equals("easeOut")) {
                transition.setInterpolator(new DecelerateInterpolator());
            } else if (string.equals("easeInOut")) {
                transition.setInterpolator(new AccelerateDecelerateInterpolator());
            } else if (string.equals("linear")) {
                transition.setInterpolator(new LinearInterpolator());
            } else {
                throw new JSApplicationIllegalArgumentException("Invalid interpolation type " + string);
            }
        }
        if (params.hasKey("propagation")) {
            String string2 = params.getString("propagation");
            SaneSidePropagation saneSidePropagation = new SaneSidePropagation();
            if (ViewProps.TOP.equals(string2)) {
                saneSidePropagation.setSide(80);
            } else if (ViewProps.BOTTOM.equals(string2)) {
                saneSidePropagation.setSide(48);
            } else if (ViewProps.LEFT.equals(string2)) {
                saneSidePropagation.setSide(5);
            } else if (ViewProps.RIGHT.equals(string2)) {
                saneSidePropagation.setSide(3);
            }
            transition.setPropagation(saneSidePropagation);
        } else {
            transition.setPropagation(null);
        }
        if (params.hasKey("delayMs")) {
            transition.setStartDelay(params.getInt("delayMs"));
        }
    }
}
