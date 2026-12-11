package k1;

import androidx.window.extensions.WindowExtensionsProvider;
import kotlin.jvm.internal.v;

/* loaded from: classes.dex */
public abstract class e {
    static {
        v.a(e.class).b();
    }

    public static int a() {
        try {
            return WindowExtensionsProvider.getWindowExtensions().getVendorApiLevel();
        } catch (NoClassDefFoundError | UnsupportedOperationException unused) {
            return 0;
        }
    }
}
