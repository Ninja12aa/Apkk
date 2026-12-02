package io.invertase.firebase.common;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import io.invertase.firebase.interfaces.NativeEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class ReactNativeFirebaseEventEmitter {
    private static ReactNativeFirebaseEventEmitter sharedInstance = new ReactNativeFirebaseEventEmitter();
    private int jsListenerCount;
    private ReactContext reactContext;
    private final List<NativeEvent> queuedEvents = new ArrayList();
    private final Handler handler = new Handler(Looper.getMainLooper());
    private final HashMap<String, Integer> jsListeners = new HashMap<>();
    private Boolean jsReady = false;

    public static ReactNativeFirebaseEventEmitter getSharedInstance() {
        return sharedInstance;
    }

    public void attachReactContext(final ReactContext reactContext) {
        this.handler.post(new Runnable() { // from class: io.invertase.firebase.common.-$$Lambda$ReactNativeFirebaseEventEmitter$1bqhAxfj0bqGkUadeL_n1EpP_co
            @Override // java.lang.Runnable
            public final void run() {
                ReactNativeFirebaseEventEmitter.this.lambda$attachReactContext$0$ReactNativeFirebaseEventEmitter(reactContext);
            }
        });
    }

    public /* synthetic */ void lambda$attachReactContext$0$ReactNativeFirebaseEventEmitter(ReactContext reactContext) {
        this.reactContext = reactContext;
        sendQueuedEvents();
    }

    public void notifyJsReady(final Boolean ready) {
        this.handler.post(new Runnable() { // from class: io.invertase.firebase.common.-$$Lambda$ReactNativeFirebaseEventEmitter$kdhZFoHR4kxZN-4BVvTnjoB8Uh4
            @Override // java.lang.Runnable
            public final void run() {
                ReactNativeFirebaseEventEmitter.this.lambda$notifyJsReady$1$ReactNativeFirebaseEventEmitter(ready);
            }
        });
    }

    public /* synthetic */ void lambda$notifyJsReady$1$ReactNativeFirebaseEventEmitter(Boolean bool) {
        this.jsReady = bool;
        sendQueuedEvents();
    }

    public void sendEvent(final NativeEvent event) {
        this.handler.post(new Runnable() { // from class: io.invertase.firebase.common.-$$Lambda$ReactNativeFirebaseEventEmitter$EGkWhE0VejpNYg_xR-UKt0FHEBw
            @Override // java.lang.Runnable
            public final void run() {
                ReactNativeFirebaseEventEmitter.this.lambda$sendEvent$2$ReactNativeFirebaseEventEmitter(event);
            }
        });
    }

    public /* synthetic */ void lambda$sendEvent$2$ReactNativeFirebaseEventEmitter(NativeEvent nativeEvent) {
        synchronized (this.jsListeners) {
            if (!this.jsListeners.containsKey(nativeEvent.getEventName()) || !emit(nativeEvent)) {
                this.queuedEvents.add(nativeEvent);
            }
        }
    }

    public void addListener(String eventName) {
        synchronized (this.jsListeners) {
            this.jsListenerCount++;
            if (!this.jsListeners.containsKey(eventName)) {
                this.jsListeners.put(eventName, 1);
            } else {
                this.jsListeners.put(eventName, Integer.valueOf(this.jsListeners.get(eventName).intValue() + 1));
            }
        }
        this.handler.post(new Runnable() { // from class: io.invertase.firebase.common.-$$Lambda$ReactNativeFirebaseEventEmitter$gFzvpHcLI_sMGNrbt00UbLD0Gxw
            @Override // java.lang.Runnable
            public final void run() {
                ReactNativeFirebaseEventEmitter.this.sendQueuedEvents();
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void removeListener(String eventName, Boolean all) {
        synchronized (this.jsListeners) {
            if (this.jsListeners.containsKey(eventName)) {
                int intValue = this.jsListeners.get(eventName).intValue();
                if (intValue > 1 && !all.booleanValue()) {
                    this.jsListeners.put(eventName, Integer.valueOf(intValue - 1));
                    int i = this.jsListenerCount;
                    if (all.booleanValue()) {
                        intValue = 1;
                    }
                    this.jsListenerCount = i - intValue;
                }
                this.jsListeners.remove(eventName);
                int i2 = this.jsListenerCount;
                if (all.booleanValue()) {
                }
                this.jsListenerCount = i2 - intValue;
            }
        }
    }

    public WritableMap getListenersMap() {
        WritableMap createMap = Arguments.createMap();
        WritableMap createMap2 = Arguments.createMap();
        createMap.putInt("listeners", this.jsListenerCount);
        createMap.putInt("queued", this.queuedEvents.size());
        synchronized (this.jsListeners) {
            for (Map.Entry<String, Integer> entry : this.jsListeners.entrySet()) {
                createMap2.putInt(entry.getKey(), entry.getValue().intValue());
            }
        }
        createMap.putMap("events", createMap2);
        return createMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendQueuedEvents() {
        synchronized (this.jsListeners) {
            Iterator it = new ArrayList(this.queuedEvents).iterator();
            while (it.hasNext()) {
                NativeEvent nativeEvent = (NativeEvent) it.next();
                if (this.jsListeners.containsKey(nativeEvent.getEventName())) {
                    this.queuedEvents.remove(nativeEvent);
                    sendEvent(nativeEvent);
                }
            }
        }
    }

    private boolean emit(final NativeEvent event) {
        ReactContext reactContext;
        if (this.jsReady.booleanValue() && (reactContext = this.reactContext) != null && reactContext.hasActiveCatalystInstance()) {
            try {
                ((DeviceEventManagerModule.RCTDeviceEventEmitter) this.reactContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("rnfb_" + event.getEventName(), event.getEventBody());
                return true;
            } catch (Exception e) {
                Log.wtf("RNFB_EMITTER", "Error sending Event " + event.getEventName(), e);
            }
        }
        return false;
    }
}
