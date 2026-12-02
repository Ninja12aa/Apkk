package com.swmansion.gesturehandler.react;

import android.util.SparseArray;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.swmansion.gesturehandler.GestureHandler;
import com.swmansion.gesturehandler.GestureHandlerInteractionController;

/* loaded from: classes2.dex */
public class RNGestureHandlerInteractionManager implements GestureHandlerInteractionController {
    private static final String KEY_SIMULTANEOUS_HANDLERS = "simultaneousHandlers";
    private static final String KEY_WAIT_FOR = "waitFor";
    private SparseArray<int[]> mWaitForRelations = new SparseArray<>();
    private SparseArray<int[]> mSimultaneousRelations = new SparseArray<>();

    @Override // com.swmansion.gesturehandler.GestureHandlerInteractionController
    public boolean shouldHandlerBeCancelledBy(GestureHandler handler, GestureHandler otherHandler) {
        return false;
    }

    @Override // com.swmansion.gesturehandler.GestureHandlerInteractionController
    public boolean shouldRequireHandlerToWaitForFailure(GestureHandler handler, GestureHandler otherHandler) {
        return false;
    }

    public void dropRelationsForHandlerWithTag(int handlerTag) {
        this.mWaitForRelations.remove(handlerTag);
        this.mSimultaneousRelations.remove(handlerTag);
    }

    private int[] convertHandlerTagsArray(ReadableMap config, String key) {
        ReadableArray array = config.getArray(key);
        int size = array.size();
        int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            iArr[i] = array.getInt(i);
        }
        return iArr;
    }

    public void configureInteractions(GestureHandler handler, ReadableMap config) {
        handler.setInteractionController(this);
        if (config.hasKey(KEY_WAIT_FOR)) {
            this.mWaitForRelations.put(handler.getTag(), convertHandlerTagsArray(config, KEY_WAIT_FOR));
        }
        if (config.hasKey(KEY_SIMULTANEOUS_HANDLERS)) {
            this.mSimultaneousRelations.put(handler.getTag(), convertHandlerTagsArray(config, KEY_SIMULTANEOUS_HANDLERS));
        }
    }

    @Override // com.swmansion.gesturehandler.GestureHandlerInteractionController
    public boolean shouldWaitForHandlerFailure(GestureHandler handler, GestureHandler otherHandler) {
        int[] iArr = this.mWaitForRelations.get(handler.getTag());
        if (iArr != null) {
            for (int i : iArr) {
                if (i == otherHandler.getTag()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.swmansion.gesturehandler.GestureHandlerInteractionController
    public boolean shouldRecognizeSimultaneously(GestureHandler handler, GestureHandler otherHandler) {
        int[] iArr = this.mSimultaneousRelations.get(handler.getTag());
        if (iArr != null) {
            for (int i : iArr) {
                if (i == otherHandler.getTag()) {
                    return true;
                }
            }
        }
        return false;
    }

    public void reset() {
        this.mWaitForRelations.clear();
        this.mSimultaneousRelations.clear();
    }
}
