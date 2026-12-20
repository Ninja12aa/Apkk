package com.huawei.agconnect.config.impl;

import android.content.Context;
import android.util.Log;
import com.huawei.agconnect.AGCRoutePolicy;
import com.huawei.agconnect.JsonProcessingFactory;
import com.huawei.agconnect.config.AGConnectServicesConfig;
import com.huawei.agconnect.config.ConfigReader;
import com.medallia.digital.mobilesdk.W0;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class AGConnectServicesConfigImpl extends AGConnectServicesConfig {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f22474c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f22475d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile ConfigReader f22476e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f22477f = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public AGCRoutePolicy f22478g = AGCRoutePolicy.f22452b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f22479h = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile DecryptExclamationMark f22480i;

    public AGConnectServicesConfigImpl(Context context, String str) {
        this.f22474c = context;
        this.f22475d = str;
    }

    @Override // com.huawei.agconnect.AGConnectOptions
    public final String a(String str) {
        JsonProcessingFactory.JsonProcessor jsonProcessor;
        String str2;
        if (this.f22476e == null) {
            e();
        }
        int i10 = 0;
        if (str.length() > 0) {
            while (str.charAt(i10) == '/') {
                i10++;
            }
        }
        String str3 = W0.f24417c + str.substring(i10);
        String strA = (String) this.f22479h.get(str3);
        if (strA != null) {
            str2 = "use customValue";
        } else {
            HashMap map = JsonProcessingFactory.f22462a;
            strA = (map.containsKey(str3) && (jsonProcessor = (JsonProcessingFactory.JsonProcessor) map.get(str3)) != null) ? jsonProcessor.a(this) : null;
            if (strA == null) {
                String string = this.f22476e.getString(str3, null);
                return DecryptExclamationMark.b(string) ? this.f22480i.c(string) : string;
            }
            str2 = "use processValue";
        }
        Log.i("AGC_ConfigImpl", str2);
        return strA;
    }

    @Override // com.huawei.agconnect.AGConnectOptions
    public final String b() {
        return "DEFAULT_INSTANCE";
    }

    @Override // com.huawei.agconnect.AGConnectOptions
    public final AGCRoutePolicy c() {
        Log.d("AGC_ConfigImpl", "getRoutePolicy");
        if (this.f22478g == null) {
            this.f22478g = AGCRoutePolicy.f22452b;
        }
        AGCRoutePolicy aGCRoutePolicy = this.f22478g;
        AGCRoutePolicy aGCRoutePolicy2 = AGCRoutePolicy.f22452b;
        if (aGCRoutePolicy == aGCRoutePolicy2 && this.f22476e == null) {
            e();
        }
        AGCRoutePolicy aGCRoutePolicy3 = this.f22478g;
        return aGCRoutePolicy3 == null ? aGCRoutePolicy2 : aGCRoutePolicy3;
    }

    public final void e() {
        Log.d("AGC_ConfigImpl", "initConfigReader");
        if (this.f22476e == null) {
            synchronized (this.f22477f) {
                try {
                    if (this.f22476e == null) {
                        this.f22476e = new SecurityResourcesReader(this.f22474c, this.f22475d);
                        this.f22480i = new DecryptExclamationMark(this.f22476e);
                    }
                    if (this.f22478g == AGCRoutePolicy.f22452b) {
                        if (this.f22476e != null) {
                            this.f22478g = Utils.b(this.f22476e.getString("/region", null), this.f22476e.getString("/agcgw/url", null));
                        } else {
                            Log.w("AGConnectServiceConfig", "get route fail , config not ready");
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // com.huawei.agconnect.AGConnectOptions
    public final Context getContext() {
        return this.f22474c;
    }
}
