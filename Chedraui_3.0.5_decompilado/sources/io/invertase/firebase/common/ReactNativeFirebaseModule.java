package io.invertase.firebase.common;

import android.app.Activity;
import android.content.Context;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.WritableMap;
import io.invertase.firebase.interfaces.ContextProvider;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;

/* loaded from: classes2.dex */
public class ReactNativeFirebaseModule extends ReactContextBaseJavaModule implements ContextProvider {
    private final TaskExecutorService executorService;
    private String moduleName;

    public ReactNativeFirebaseModule(ReactApplicationContext reactContext, String moduleName) {
        super(reactContext);
        this.moduleName = moduleName;
        this.executorService = new TaskExecutorService(getName());
    }

    public static void rejectPromiseWithExceptionMap(Promise promise, Exception exception) {
        promise.reject(exception, SharedUtils.getExceptionMap(exception));
    }

    public static void rejectPromiseWithCodeAndMessage(Promise promise, String code, String message) {
        WritableMap createMap = Arguments.createMap();
        createMap.putString("code", code);
        createMap.putString("message", message);
        promise.reject(code, message, createMap);
    }

    public static void rejectPromiseWithCodeAndMessage(Promise promise, String code, String message, String nativeErrorMessage) {
        WritableMap createMap = Arguments.createMap();
        createMap.putString("code", code);
        createMap.putString("message", message);
        createMap.putString("nativeErrorMessage", nativeErrorMessage);
        promise.reject(code, message, createMap);
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void initialize() {
        super.initialize();
    }

    @Override // io.invertase.firebase.interfaces.ContextProvider
    public ReactContext getContext() {
        return getReactApplicationContext();
    }

    public final ExecutorService getExecutor() {
        return this.executorService.getExecutor();
    }

    public final ExecutorService getTransactionalExecutor() {
        return this.executorService.getTransactionalExecutor();
    }

    public final ExecutorService getTransactionalExecutor(String identifier) {
        return this.executorService.getTransactionalExecutor(identifier);
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void onCatalystInstanceDestroy() {
        this.executorService.shutdown();
    }

    public final void removeEventListeningExecutor(String identifier) {
        this.executorService.removeExecutor(this.executorService.getExecutorName(true, identifier));
    }

    @Override // io.invertase.firebase.interfaces.ContextProvider
    public Context getApplicationContext() {
        return getReactApplicationContext().getApplicationContext();
    }

    @Override // io.invertase.firebase.interfaces.ContextProvider
    public Activity getActivity() {
        return getCurrentActivity();
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RNFB" + this.moduleName + "Module";
    }

    @Override // com.facebook.react.bridge.BaseJavaModule
    public Map<String, Object> getConstants() {
        return new HashMap();
    }
}
