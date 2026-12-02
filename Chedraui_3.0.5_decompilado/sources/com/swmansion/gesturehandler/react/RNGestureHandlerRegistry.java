package com.swmansion.gesturehandler.react;

import android.util.SparseArray;
import android.view.View;
import com.facebook.react.bridge.UiThreadUtil;
import com.swmansion.gesturehandler.GestureHandler;
import com.swmansion.gesturehandler.GestureHandlerRegistry;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class RNGestureHandlerRegistry implements GestureHandlerRegistry {
    private final SparseArray<GestureHandler> mHandlers = new SparseArray<>();
    private final SparseArray<Integer> mAttachedTo = new SparseArray<>();
    private final SparseArray<ArrayList<GestureHandler>> mHandlersForView = new SparseArray<>();

    public synchronized void registerHandler(GestureHandler handler) {
        this.mHandlers.put(handler.getTag(), handler);
    }

    public synchronized GestureHandler getHandler(int handlerTag) {
        return this.mHandlers.get(handlerTag);
    }

    public synchronized boolean attachHandlerToView(int handlerTag, int viewTag) {
        GestureHandler gestureHandler = this.mHandlers.get(handlerTag);
        if (gestureHandler == null) {
            return false;
        }
        detachHandler(gestureHandler);
        registerHandlerForViewWithTag(viewTag, gestureHandler);
        return true;
    }

    private synchronized void registerHandlerForViewWithTag(int viewTag, GestureHandler handler) {
        if (this.mAttachedTo.get(handler.getTag()) != null) {
            throw new IllegalStateException("Handler " + handler + " already attached");
        }
        this.mAttachedTo.put(handler.getTag(), Integer.valueOf(viewTag));
        ArrayList<GestureHandler> arrayList = this.mHandlersForView.get(viewTag);
        if (arrayList == null) {
            ArrayList<GestureHandler> arrayList2 = new ArrayList<>(1);
            arrayList2.add(handler);
            this.mHandlersForView.put(viewTag, arrayList2);
        } else {
            arrayList.add(handler);
        }
    }

    private synchronized void detachHandler(final GestureHandler handler) {
        Integer num = this.mAttachedTo.get(handler.getTag());
        if (num != null) {
            this.mAttachedTo.remove(handler.getTag());
            ArrayList<GestureHandler> arrayList = this.mHandlersForView.get(num.intValue());
            if (arrayList != null) {
                arrayList.remove(handler);
                if (arrayList.size() == 0) {
                    this.mHandlersForView.remove(num.intValue());
                }
            }
        }
        if (handler.getView() != null) {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.swmansion.gesturehandler.react.RNGestureHandlerRegistry.1
                @Override // java.lang.Runnable
                public void run() {
                    handler.cancel();
                }
            });
        }
    }

    public synchronized void dropHandler(int handlerTag) {
        GestureHandler gestureHandler = this.mHandlers.get(handlerTag);
        if (gestureHandler != null) {
            detachHandler(gestureHandler);
            this.mHandlers.remove(handlerTag);
        }
    }

    public synchronized void dropAllHandlers() {
        this.mHandlers.clear();
        this.mAttachedTo.clear();
        this.mHandlersForView.clear();
    }

    public synchronized ArrayList<GestureHandler> getHandlersForViewWithTag(int viewTag) {
        return this.mHandlersForView.get(viewTag);
    }

    @Override // com.swmansion.gesturehandler.GestureHandlerRegistry
    public synchronized ArrayList<GestureHandler> getHandlersForView(View view) {
        return getHandlersForViewWithTag(view.getId());
    }
}
