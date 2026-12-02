package okhttp3.internal.platform;

import android.content.Context;
import android.os.Build;
import kotlin.Metadata;
import okhttp3.internal.platform.android.AndroidLog;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public final class PlatformRegistry {

    @NotNull
    public static final PlatformRegistry INSTANCE = new PlatformRegistry();

    private PlatformRegistry() {
    }

    @NotNull
    public final Platform findPlatform() {
        AndroidLog.INSTANCE.enable();
        Platform buildIfSupported = Android10Platform.Companion.buildIfSupported();
        if (buildIfSupported == null) {
            buildIfSupported = AndroidPlatform.Companion.buildIfSupported();
        }
        if (buildIfSupported != null) {
            return buildIfSupported;
        }
        throw new IllegalStateException("Expected Android API level 21+ but was " + Build.VERSION.SDK_INT);
    }

    @Nullable
    public final Context getApplicationContext() {
        ContextAwarePlatform contextAwarePlatform;
        Object obj = Platform.Companion.get();
        if (obj instanceof ContextAwarePlatform) {
            contextAwarePlatform = (ContextAwarePlatform) obj;
        } else {
            contextAwarePlatform = null;
        }
        if (contextAwarePlatform == null) {
            return null;
        }
        return contextAwarePlatform.getApplicationContext();
    }

    public final boolean isAndroid() {
        return true;
    }

    public final void setApplicationContext(@Nullable Context context) {
        ContextAwarePlatform contextAwarePlatform;
        Object obj = Platform.Companion.get();
        if (obj instanceof ContextAwarePlatform) {
            contextAwarePlatform = (ContextAwarePlatform) obj;
        } else {
            contextAwarePlatform = null;
        }
        if (contextAwarePlatform != null) {
            contextAwarePlatform.setApplicationContext(context);
        }
    }
}
