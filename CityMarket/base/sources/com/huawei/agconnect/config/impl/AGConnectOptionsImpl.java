package com.huawei.agconnect.config.impl;

import android.content.Context;
import android.util.Log;
import com.huawei.agconnect.AGCRoutePolicy;
import com.huawei.agconnect.AGConnectOptions;
import com.huawei.agconnect.JsonProcessingFactory;
import com.huawei.agconnect.config.ConfigReader;
import com.huawei.agconnect.core.Service;
import com.medallia.digital.mobilesdk.BaseFormCommunicator;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class AGConnectOptionsImpl implements AGConnectOptions {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f22465a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f22466b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f22467c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AGCRoutePolicy f22468d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ConfigReader f22469e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final DecryptExclamationMark f22470f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f22471g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List<Service> f22472h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashMap f22473i = new HashMap();

    public AGConnectOptionsImpl(Context context, String str, AGCRoutePolicy aGCRoutePolicy, InputStream inputStream, Map<String, String> map, List<Service> list, String str2) {
        String str3;
        context = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.f22466b = context;
        str = str == null ? context.getPackageName() : str;
        this.f22467c = str;
        if (inputStream != null) {
            this.f22469e = new InputStreamReader(inputStream, str);
            try {
                inputStream.close();
            } catch (IOException unused) {
                Log.e("Utils", "Exception when closing the 'Closeable'.");
            }
            str3 = "use InputStreamReader";
        } else {
            this.f22469e = new SecurityResourcesReader(context, str);
            str3 = "use SecurityResourcesReader";
        }
        Log.i("AGConnectOptionsImpl", str3);
        this.f22470f = new DecryptExclamationMark(this.f22469e);
        AGCRoutePolicy aGCRoutePolicy2 = AGCRoutePolicy.f22452b;
        if (aGCRoutePolicy != aGCRoutePolicy2 && BaseFormCommunicator.DEFAULT_FONT_SCALE.equals(this.f22469e.getString("/configuration_version", null))) {
            throw new RuntimeException("The file version does not match,please download the latest agconnect-services.json from the AGC website.");
        }
        if (aGCRoutePolicy == null || aGCRoutePolicy == aGCRoutePolicy2) {
            aGCRoutePolicy = Utils.b(this.f22469e.getString("/region", null), this.f22469e.getString("/agcgw/url", null));
            Log.i("AGConnectOptionsImpl", "getRoutePolicyFromJson");
        }
        this.f22468d = aGCRoutePolicy;
        HashMap map2 = new HashMap();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            map2.put(Utils.a(entry.getKey()), entry.getValue());
        }
        this.f22471g = map2;
        this.f22472h = list;
        this.f22465a = str2 == null ? String.valueOf(("{packageName='" + this.f22467c + "', routePolicy=" + this.f22468d + ", reader=" + this.f22469e.toString().hashCode() + ", customConfigMap=" + new JSONObject(map2).toString().hashCode() + '}').hashCode()) : str2;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005c  */
    /* JADX WARN: Code duplicated, block: B:19:0x005f  */
    /* JADX WARN: Code duplicated, block: B:21:0x006c  */
    /* JADX WARN: Code duplicated, block: B:24:? A[RETURN, SYNTHETIC] */
    @Override // com.huawei.agconnect.AGConnectOptions
    public final String a(String str) {
        StringBuilder sb2;
        String string;
        String str2;
        String strA = Utils.a(str);
        String strA2 = (String) this.f22471g.get(strA);
        if (strA2 != null) {
            str2 = "use customValue";
        } else {
            HashMap map = JsonProcessingFactory.f22462a;
            if (map.containsKey(strA)) {
                HashMap map2 = this.f22473i;
                if (map2.containsKey(strA)) {
                    strA2 = (String) map2.get(strA);
                } else {
                    JsonProcessingFactory.JsonProcessor jsonProcessor = (JsonProcessingFactory.JsonProcessor) map.get(strA);
                    if (jsonProcessor == null) {
                        sb2 = new StringBuilder("processors is null: ");
                    } else {
                        strA2 = jsonProcessor.a(this);
                        map2.put(strA, strA2);
                    }
                }
                if (strA2 != null) {
                    string = this.f22469e.getString(strA, null);
                    if (DecryptExclamationMark.b(string)) {
                        return this.f22470f.c(string);
                    }
                    return string;
                }
                str2 = "use processValue";
            } else {
                sb2 = new StringBuilder("processors not containsKey: ");
            }
            sb2.append(strA);
            Log.w("AGConnectOptionsImpl", sb2.toString());
            strA2 = null;
            if (strA2 != null) {
                string = this.f22469e.getString(strA, null);
                if (DecryptExclamationMark.b(string)) {
                    return this.f22470f.c(string);
                }
                return string;
            }
            str2 = "use processValue";
        }
        Log.i("AGConnectOptionsImpl", str2);
        return strA2;
    }

    @Override // com.huawei.agconnect.AGConnectOptions
    public final String b() {
        return this.f22465a;
    }

    @Override // com.huawei.agconnect.AGConnectOptions
    public final AGCRoutePolicy c() {
        AGCRoutePolicy aGCRoutePolicy = this.f22468d;
        return aGCRoutePolicy == null ? AGCRoutePolicy.f22452b : aGCRoutePolicy;
    }

    @Override // com.huawei.agconnect.AGConnectOptions
    public final Context getContext() {
        return this.f22466b;
    }
}
