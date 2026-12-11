package io.flutter.plugins.webviewflutter;

import B.AbstractC0020i;
import android.util.Log;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.List;

/* loaded from: classes.dex */
final class AndroidWebkitLibraryPigeonUtils {
    public static final AndroidWebkitLibraryPigeonUtils INSTANCE = new AndroidWebkitLibraryPigeonUtils();

    private AndroidWebkitLibraryPigeonUtils() {
    }

    public final AndroidWebKitError createConnectionError(String channelName) {
        kotlin.jvm.internal.l.f(channelName, "channelName");
        return new AndroidWebKitError("channel-error", AbstractC0020i.j("Unable to establish connection on channel: '", channelName, "'."), FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
    }

    public final List<Object> wrapError(Throwable exception) {
        kotlin.jvm.internal.l.f(exception, "exception");
        if (exception instanceof AndroidWebKitError) {
            AndroidWebKitError androidWebKitError = (AndroidWebKitError) exception;
            return G4.l.f(androidWebKitError.getCode(), androidWebKitError.getMessage(), androidWebKitError.getDetails());
        }
        return G4.l.f(exception.getClass().getSimpleName(), exception.toString(), "Cause: " + exception.getCause() + ", Stacktrace: " + Log.getStackTraceString(exception));
    }

    public final List<Object> wrapResult(Object obj) {
        return G4.l.e(obj);
    }
}
