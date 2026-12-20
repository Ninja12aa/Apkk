package com.huawei.agconnect.config;

import android.content.Context;
import android.util.Log;
import com.huawei.agconnect.AGConnectOptions;
import com.huawei.agconnect.config.impl.AGConnectServicesConfigImpl;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class AGConnectServicesConfig implements AGConnectOptions {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f22463a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f22464b = new Object();

    public static AGConnectServicesConfig d(Context context) {
        AGConnectServicesConfig aGConnectServicesConfigImpl;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        String packageName = context.getPackageName();
        synchronized (f22464b) {
            try {
                HashMap map = f22463a;
                aGConnectServicesConfigImpl = (AGConnectServicesConfig) map.get(packageName);
                if (aGConnectServicesConfigImpl == null) {
                    aGConnectServicesConfigImpl = new AGConnectServicesConfigImpl(context, packageName);
                    map.put(packageName, aGConnectServicesConfigImpl);
                    Log.w("AGConnectServicesConfig", "config is null, create new config");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return aGConnectServicesConfigImpl;
    }
}
