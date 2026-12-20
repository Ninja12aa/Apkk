package com.huawei.agconnect.core.impl;

import android.content.Context;
import android.util.Log;
import com.huawei.agconnect.AGCInitFinishManager;
import com.huawei.agconnect.AGCRoutePolicy;
import com.huawei.agconnect.AGConnectInstance;
import com.huawei.agconnect.AGConnectOptions;
import com.huawei.agconnect.JsonProcessingFactory;
import com.huawei.agconnect.config.AGConnectServicesConfig;
import com.huawei.agconnect.config.impl.AGConnectOptionsImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class AGConnectInstanceImpl extends AGConnectInstance {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static ArrayList f22508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HashMap f22509c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f22510d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AGConnectOptions f22511a;

    public AGConnectInstanceImpl(AGConnectOptions aGConnectOptions) {
        Log.d("AGC_Instance", "AGConnectInstanceImpl init");
        this.f22511a = aGConnectOptions;
        if (f22508b == null) {
            Log.e("AGC_Instance", "please call `initialize()` first");
        }
        new ServiceRepository(f22508b, aGConnectOptions.getContext());
        ServiceRepository serviceRepository = new ServiceRepository(null, aGConnectOptions.getContext());
        if (aGConnectOptions instanceof AGConnectOptionsImpl) {
            serviceRepository.a(((AGConnectOptionsImpl) aGConnectOptions).f22472h);
        }
        Log.d("AGC_Instance", "AGConnectInstanceImpl init end");
    }

    public static synchronized AGConnectInstance c(AGConnectOptions aGConnectOptions, boolean z10) {
        AGConnectInstance aGConnectInstanceImpl;
        HashMap map = f22509c;
        aGConnectInstanceImpl = (AGConnectInstance) map.get(aGConnectOptions.b());
        if (aGConnectInstanceImpl == null || z10) {
            aGConnectInstanceImpl = new AGConnectInstanceImpl(aGConnectOptions);
            map.put(aGConnectOptions.b(), aGConnectInstanceImpl);
        }
        return aGConnectInstanceImpl;
    }

    public static synchronized void d(Context context, AGConnectServicesConfig aGConnectServicesConfig) {
        try {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext == null) {
                Log.w("AGC_Instance", "context.getApplicationContext null");
            } else {
                context = applicationContext;
            }
            JsonProcessingFactory.JsonProcessor jsonProcessor = new JsonProcessingFactory.JsonProcessor() { // from class: com.huawei.agconnect.core.impl.AGConnectInstanceImpl.1
                @Override // com.huawei.agconnect.JsonProcessingFactory.JsonProcessor
                public final String a(AGConnectOptions aGConnectOptions) {
                    if (aGConnectOptions.c().equals(AGCRoutePolicy.f22453c)) {
                        return aGConnectOptions.a("/agcgw_all/CN");
                    }
                    if (aGConnectOptions.c().equals(AGCRoutePolicy.f22455e)) {
                        return aGConnectOptions.a("/agcgw_all/RU");
                    }
                    if (aGConnectOptions.c().equals(AGCRoutePolicy.f22454d)) {
                        return aGConnectOptions.a("/agcgw_all/DE");
                    }
                    if (aGConnectOptions.c().equals(AGCRoutePolicy.f22456f)) {
                        return aGConnectOptions.a("/agcgw_all/SG");
                    }
                    Log.e("AGC_Instance", "region is error, please check region");
                    return null;
                }
            };
            HashMap map = JsonProcessingFactory.f22462a;
            map.put("/agcgw/url", jsonProcessor);
            map.put("/agcgw/backurl", new JsonProcessingFactory.JsonProcessor() { // from class: com.huawei.agconnect.core.impl.AGConnectInstanceImpl.2
                @Override // com.huawei.agconnect.JsonProcessingFactory.JsonProcessor
                public final String a(AGConnectOptions aGConnectOptions) {
                    if (aGConnectOptions.c().equals(AGCRoutePolicy.f22453c)) {
                        return aGConnectOptions.a("/agcgw_all/CN_back");
                    }
                    if (aGConnectOptions.c().equals(AGCRoutePolicy.f22455e)) {
                        return aGConnectOptions.a("/agcgw_all/RU_back");
                    }
                    if (aGConnectOptions.c().equals(AGCRoutePolicy.f22454d)) {
                        return aGConnectOptions.a("/agcgw_all/DE_back");
                    }
                    if (aGConnectOptions.c().equals(AGCRoutePolicy.f22456f)) {
                        return aGConnectOptions.a("/agcgw_all/SG_back");
                    }
                    Log.e("AGC_Instance", "region is error, please check region");
                    return null;
                }
            });
            if (f22508b == null) {
                f22508b = new ServiceRegistrarParser(context).a();
            }
            c(aGConnectServicesConfig, true);
            f22510d = "DEFAULT_INSTANCE";
            Log.i("AGC_Instance", "initFinish callback start");
            Iterator it = AGCInitFinishManagerImpl.f22507a.iterator();
            while (it.hasNext()) {
                ((AGCInitFinishManager.AGCInitFinishCallback) it.next()).a();
            }
            Log.i("AGC_Instance", "AGC SDK initialize end");
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized AGConnectInstance e(String str) {
        AGConnectInstance aGConnectInstance;
        try {
            aGConnectInstance = (AGConnectInstance) f22509c.get(str);
            if (aGConnectInstance == null) {
                if ("DEFAULT_INSTANCE".equals(str)) {
                    Log.w("AGC_Instance", "please call `initialize()` first");
                } else {
                    Log.w("AGC_Instance", "not find instance for : " + str);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return aGConnectInstance;
    }

    @Override // com.huawei.agconnect.AGConnectInstance
    public final Context a() {
        return this.f22511a.getContext();
    }

    @Override // com.huawei.agconnect.AGConnectInstance
    public final AGConnectOptions b() {
        return this.f22511a;
    }
}
