package org.reactnative.camera.events;

import androidx.core.util.Pools;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.Event;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import org.reactnative.camera.CameraViewManager;

/* loaded from: classes3.dex */
public class RecordingStartEvent extends Event<RecordingStartEvent> {
    private static final Pools.SynchronizedPool<RecordingStartEvent> EVENTS_POOL = new Pools.SynchronizedPool<>(3);
    private WritableMap mResponse;

    private RecordingStartEvent() {
    }

    public static RecordingStartEvent obtain(int viewTag, WritableMap response) {
        RecordingStartEvent acquire = EVENTS_POOL.acquire();
        if (acquire == null) {
            acquire = new RecordingStartEvent();
        }
        acquire.init(viewTag, response);
        return acquire;
    }

    private void init(int viewTag, WritableMap response) {
        super.init(viewTag);
        this.mResponse = response;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public String getEventName() {
        return CameraViewManager.Events.EVENT_ON_RECORDING_START.toString();
    }

    @Override // com.facebook.react.uimanager.events.Event
    public void dispatch(RCTEventEmitter rctEventEmitter) {
        rctEventEmitter.receiveEvent(getViewTag(), getEventName(), this.mResponse);
    }
}
