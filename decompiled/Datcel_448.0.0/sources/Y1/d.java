package Y1;

import androidx.window.extensions.WindowExtensionsProvider;
import kotlin.jvm.internal.s;

/* loaded from: classes.dex */
public abstract class d {
    static {
        s.a(d.class).c();
    }

    public static int a() {
        try {
            return WindowExtensionsProvider.getWindowExtensions().getVendorApiLevel();
        } catch (NoClassDefFoundError | UnsupportedOperationException unused) {
            return 0;
        }
    }
}
