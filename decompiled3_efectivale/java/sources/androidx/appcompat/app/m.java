package androidx.appcompat.app;

import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ServiceInfo;
import android.os.Build;
import androidx.annotation.DoNotInline;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class m extends Service {

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    private static class a {
        @DoNotInline
        static int a() {
            return 512;
        }
    }

    public static ServiceInfo a(Context context) {
        int i6;
        if (Build.VERSION.SDK_INT >= 24) {
            i6 = a.a() | 128;
        } else {
            i6 = 640;
        }
        return context.getPackageManager().getServiceInfo(new ComponentName(context, (Class<?>) m.class), i6);
    }
}
