package org.reactnative.camera.events;

import androidx.core.util.Pools;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.Event;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import com.facebook.react.uimanager.events.TouchesHelper;
import org.reactnative.camera.CameraViewManager;

/* loaded from: classes3.dex */
public class TouchEvent extends Event<TouchEvent> {
    private static final Pools.SynchronizedPool<TouchEvent> EVENTS_POOL = new Pools.SynchronizedPool<>(3);
    private boolean mIsDoubleTap;
    private int mX;
    private int mY;

    @Override // com.facebook.react.uimanager.events.Event
    public short getCoalescingKey() {
        return (short) 0;
    }

    private TouchEvent() {
    }

    public static TouchEvent obtain(int viewTag, boolean isDoubleTap, int x, int y) {
        TouchEvent acquire = EVENTS_POOL.acquire();
        if (acquire == null) {
            acquire = new TouchEvent();
        }
        acquire.init(viewTag, isDoubleTap, x, y);
        return acquire;
    }

    private void init(int viewTag, boolean isDoubleTap, int x, int y) {
        super.init(viewTag);
        this.mX = x;
        this.mY = y;
        this.mIsDoubleTap = isDoubleTap;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public String getEventName() {
        return CameraViewManager.Events.EVENT_ON_TOUCH.toString();
    }

    @Override // com.facebook.react.uimanager.events.Event
    public void dispatch(RCTEventEmitter rctEventEmitter) {
        rctEventEmitter.receiveEvent(getViewTag(), getEventName(), serializeEventData());
    }

    private WritableMap serializeEventData() {
        WritableMap createMap = Arguments.createMap();
        createMap.putInt(TouchesHelper.TARGET_KEY, getViewTag());
        WritableMap createMap2 = Arguments.createMap();
        createMap2.putInt("x", this.mX);
        createMap2.putInt("y", this.mY);
        createMap.putBoolean("isDoubleTap", this.mIsDoubleTap);
        createMap.putMap("touchOrigin", createMap2);
        return createMap;
    }
}
