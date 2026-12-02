package com.huawei.hms.maps;

import android.content.Context;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.huawei.hms.maps.utils.MapsAdvUtil;

/* loaded from: classes5.dex */
public final class MapsInitializer {
    private static boolean a = false;
    private static String b;

    /* JADX INFO: Access modifiers changed from: protected */
    public static boolean a() {
        return a;
    }

    public static synchronized void initialize(Context context) {
        synchronized (MapsInitializer.class) {
            BitmapDescriptorFactory.setContext(context);
            if (context != null) {
                if (!a) {
                    com.huawei.hms.maps.common.util.maa.a(context, b);
                }
                a = true;
            }
        }
    }

    public static synchronized void initialize(Context context, String str) {
        synchronized (MapsInitializer.class) {
            b = str;
            initialize(context);
        }
    }

    public static void setAccessToken(String str) {
        MapsAdvUtil.setAccessToken(str);
    }

    public static void setApiKey(String str) {
        MapClientIdentify.setApiKey(str);
    }

    public static void setAppId(String str) {
        MapClientIdentify.setAppId(str);
    }
}
