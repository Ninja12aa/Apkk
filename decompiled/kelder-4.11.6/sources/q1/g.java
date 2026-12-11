package q1;

import X2.AbstractC0340v4;
import android.content.Context;
import android.text.TextUtils;
import androidx.window.sidecar.SidecarInterface;
import androidx.window.sidecar.SidecarProvider;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public abstract class g {
    public static SidecarInterface a(Context context) {
        l.f(context, "context");
        return SidecarProvider.getSidecarImpl(context.getApplicationContext());
    }

    public static k1.h b() {
        try {
            String apiVersion = SidecarProvider.getApiVersion();
            if (TextUtils.isEmpty(apiVersion)) {
                return null;
            }
            k1.h hVar = k1.h.f10473X;
            return AbstractC0340v4.a(apiVersion);
        } catch (NoClassDefFoundError | UnsupportedOperationException unused) {
            return null;
        }
    }
}
