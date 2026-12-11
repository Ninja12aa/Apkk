package io.sentry.react.expo;

import android.content.Context;
import expo.modules.core.interfaces.Package;
import expo.modules.core.interfaces.ReactNativeHostHandler;
import java.util.Collections;
import java.util.List;

/* loaded from: classes4.dex */
public class SentryExpoPackage implements Package {
    @Override // expo.modules.core.interfaces.Package
    public List<? extends ReactNativeHostHandler> createReactNativeHostHandlers(Context context) {
        return Collections.singletonList(new SentryReactNativeHostHandler());
    }
}
