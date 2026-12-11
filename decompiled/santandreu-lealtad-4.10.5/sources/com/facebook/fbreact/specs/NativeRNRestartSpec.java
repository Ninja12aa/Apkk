package com.facebook.fbreact.specs;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/* loaded from: classes2.dex */
public abstract class NativeRNRestartSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "RNRestart";

    @ReactMethod
    public abstract void Restart(@Nullable String str);

    @ReactMethod
    public abstract void getReason(Promise promise);

    @ReactMethod
    public abstract void restart(@Nullable String str);

    public NativeRNRestartSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @Override // com.facebook.react.bridge.NativeModule
    @Nonnull
    public String getName() {
        return NAME;
    }
}
