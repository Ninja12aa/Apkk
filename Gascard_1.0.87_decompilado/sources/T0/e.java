package T0;

import G5.q;
import android.util.Log;
import androidx.window.extensions.WindowExtensionsProvider;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public static final String f4212a = q.a(e.class).b();

    public static int a() {
        String str = f4212a;
        try {
            return WindowExtensionsProvider.getWindowExtensions().getVendorApiLevel();
        } catch (NoClassDefFoundError unused) {
            if (c.f4208a == i.LOG) {
                Log.d(str, "Embedding extension version not found");
                return 0;
            }
            return 0;
        } catch (UnsupportedOperationException unused2) {
            if (c.f4208a == i.LOG) {
                Log.d(str, "Stub Extension");
                return 0;
            }
            return 0;
        }
    }
}
