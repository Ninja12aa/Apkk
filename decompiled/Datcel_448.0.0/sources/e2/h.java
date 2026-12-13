package e2;

import android.content.Context;
import android.text.TextUtils;
import androidx.window.sidecar.SidecarInterface;
import androidx.window.sidecar.SidecarProvider;

/* loaded from: classes.dex */
public abstract class h {
    public static SidecarInterface a(Context context) {
        kotlin.jvm.internal.k.f(context, "context");
        return SidecarProvider.getSidecarImpl(context.getApplicationContext());
    }

    public static Y1.h b() {
        try {
            String apiVersion = SidecarProvider.getApiVersion();
            if (TextUtils.isEmpty(apiVersion)) {
                return null;
            }
            Y1.h hVar = Y1.h.f7832f;
            return p8.a.s(apiVersion);
        } catch (NoClassDefFoundError | UnsupportedOperationException unused) {
            return null;
        }
    }
}
