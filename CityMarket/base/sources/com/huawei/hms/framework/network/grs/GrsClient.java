package com.huawei.hms.framework.network.grs;

import B8.g;
import D8.c;
import android.content.Context;
import android.text.TextUtils;
import androidx.camera.camera2.pipe.internal.j;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;
import p389y8.a;
import p389y8.d;
import p389y8.e;
import p405z8.b;

/* JADX INFO: loaded from: classes3.dex */
public class GrsClient {
    private static final String EMPTY_STRING = "";
    private final d grsClientGlobal;
    private int queryTimeout;

    public GrsClient(Context context, GrsBaseInfo grsBaseInfo) {
        d dVar;
        if (context == null || grsBaseInfo == null) {
            throw new NullPointerException("invalid init params for context is null or GrsBaseInfo instance is null Object.");
        }
        synchronized (e.f37887b) {
            try {
                int iUniqueCode = grsBaseInfo.uniqueCode();
                ConcurrentHashMap concurrentHashMap = e.f37886a;
                dVar = (d) concurrentHashMap.get(context.getPackageName() + iUniqueCode);
                if (dVar != null) {
                    d dVar2 = new d(grsBaseInfo);
                    if (!(dVar == dVar2 ? true : dVar.f37875a.compare(dVar2.f37875a))) {
                        Logger.i("GrsClientManager", "The app_name, ser_country, reg_country and issue_country is equal, but other not.");
                        dVar = new d(context, grsBaseInfo);
                        concurrentHashMap.put(context.getPackageName() + iUniqueCode, dVar);
                    }
                } else {
                    Logger.i("GrsClientManager", "grsClientImpl == null, and new GrsClientImpl");
                    dVar = new d(context, grsBaseInfo);
                    concurrentHashMap.put(context.getPackageName() + iUniqueCode, dVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.grsClientGlobal = dVar;
        this.queryTimeout = grsBaseInfo.getQueryTimeout();
    }

    public void ayncGetGrsUrl(String str, String str2, IQueryUrlCallBack iQueryUrlCallBack) {
        int i10;
        d dVar = this.grsClientGlobal;
        if (dVar == null) {
            iQueryUrlCallBack.onCallBackFail(-8);
            return;
        }
        int i11 = this.queryTimeout;
        if (iQueryUrlCallBack == null) {
            Logger.w("c", "IQueryUrlCallBack is must not null for process continue.");
            return;
        }
        if (dVar.f37875a == null || str == null || str2 == null) {
            i10 = -6;
        } else {
            if (dVar.a()) {
                a aVar = dVar.f37881g;
                aVar.getClass();
                b bVar = new b();
                Context context = dVar.f37876b;
                String str3 = aVar.c(str, bVar, context).get(str2);
                if (bVar.f38283a != 1) {
                    aVar.f37855c.b(new c(aVar.f37853a, context), new a.b(str, str2, iQueryUrlCallBack, str3, context, aVar.f37853a, aVar.f37854b), str, aVar.f37856d, i11);
                    return;
                }
                if (TextUtils.isEmpty(str3)) {
                    Logger.i("a", "GrsClientManager.ayncGetGrsUrl：Return [%s][%s] Url is Empty", str, str2);
                    iQueryUrlCallBack.onCallBackFail(-5);
                    return;
                } else {
                    Logger.i("a", "GrsClientManager.ayncGetGrsUrl：Return [%s][%s] Url: %s", str, str2, StringUtils.anonymizeMessage(str3));
                    iQueryUrlCallBack.onCallBackSuccess(str3);
                    return;
                }
            }
            Logger.i("c", "grs init task has not completed.");
            i10 = -7;
        }
        iQueryUrlCallBack.onCallBackFail(i10);
    }

    public void ayncGetGrsUrls(String str, IQueryUrlsCallBack iQueryUrlsCallBack) {
        int i10;
        d dVar = this.grsClientGlobal;
        if (dVar == null) {
            iQueryUrlsCallBack.onCallBackFail(-8);
            return;
        }
        int i11 = this.queryTimeout;
        if (iQueryUrlsCallBack == null) {
            Logger.w("c", "IQueryUrlsCallBack is must not null for process continue.");
            return;
        }
        if (dVar.f37875a == null || str == null) {
            i10 = -6;
        } else {
            if (dVar.a()) {
                a aVar = dVar.f37881g;
                aVar.getClass();
                b bVar = new b();
                Context context = dVar.f37876b;
                Map<String, String> mapC = aVar.c(str, bVar, context);
                if (bVar.f38283a != 1) {
                    aVar.f37855c.b(new c(aVar.f37853a, context), new a.C0504a(str, mapC, iQueryUrlsCallBack, context, aVar.f37853a, aVar.f37854b), str, aVar.f37856d, i11);
                    return;
                }
                if (mapC.isEmpty()) {
                    Logger.i("a", "GrsClientManager.ayncGetGrsUrls：Return [%s] Urls is Empty", str);
                    iQueryUrlsCallBack.onCallBackFail(-5);
                    return;
                } else {
                    Logger.i("a", "GrsClientManager.ayncGetGrsUrls：Return [%s] Urls: %s", str, StringUtils.anonymizeMessage(new JSONObject(mapC).toString()));
                    Logger.i("a", "ayncGetGrsUrls: %s", StringUtils.anonymizeMessage(new JSONObject(mapC).toString()));
                    iQueryUrlsCallBack.onCallBackSuccess(mapC);
                    return;
                }
            }
            Logger.i("c", "grs init task has not completed.");
            i10 = -7;
        }
        iQueryUrlsCallBack.onCallBackFail(i10);
    }

    public void clearSp() {
        d dVar = this.grsClientGlobal;
        if (dVar != null && dVar.a()) {
            String grsParasKey = dVar.f37875a.getGrsParasKey(true, true, dVar.f37876b);
            dVar.f37879e.b(grsParasKey);
            dVar.f37879e.b(grsParasKey + CrashHianalyticsData.TIME);
            dVar.f37879e.b(grsParasKey + "ETag");
            dVar.f37877c.getClass();
            g.c(grsParasKey);
        }
    }

    public boolean forceExpire() {
        GrsBaseInfo grsBaseInfo;
        Context context;
        d dVar = this.grsClientGlobal;
        if (dVar == null || !dVar.a() || (grsBaseInfo = dVar.f37875a) == null || (context = dVar.f37876b) == null) {
            return false;
        }
        p405z8.a aVar = dVar.f37878d;
        aVar.getClass();
        String grsParasKey = grsBaseInfo.getGrsParasKey(true, true, context);
        aVar.f38280b.c(j.l(grsParasKey, CrashHianalyticsData.TIME), "0");
        aVar.f38279a.remove(grsParasKey + CrashHianalyticsData.TIME);
        ConcurrentHashMap concurrentHashMap = p405z8.a.f38278e;
        concurrentHashMap.remove(grsParasKey);
        Logger.d("a", "Cache size is: " + concurrentHashMap.size());
        aVar.f38282d.getClass();
        g.c(grsParasKey);
        return true;
    }

    public String synGetGrsUrl(String str, String str2) {
        d dVar = this.grsClientGlobal;
        if (dVar == null) {
            return "";
        }
        int i10 = this.queryTimeout;
        if (dVar.f37875a == null || str == null || str2 == null) {
            Logger.w("c", "invalid para!");
            return null;
        }
        if (!dVar.a()) {
            return null;
        }
        a aVar = dVar.f37881g;
        aVar.getClass();
        b bVar = new b();
        Context context = dVar.f37876b;
        String strB = aVar.c(str, bVar, context).get(str2);
        if (!(bVar.f38283a == 1) || TextUtils.isEmpty(strB)) {
            String strA = aVar.a(context, i10, str);
            String str3 = (String) a.b(strA, str).get(str2);
            if (!TextUtils.isEmpty(str3)) {
                Logger.i("a", "GrsClientManager.synGetGrsUrl: Get URL from Current Called GRS Server, Return [%s][%s] Url: %s", str, str2, StringUtils.anonymizeMessage(str3));
                return str3;
            }
            if (TextUtils.isEmpty(strB)) {
                if (!TextUtils.isEmpty(strA)) {
                    Logger.e("a", "The serviceName[%s][%s] is not configured on the GRS server.", str, str2);
                }
                Logger.i("a", "GrsClientManager.synGetGrsUrl: Get URL from Local JSON File.");
                strB = A8.b.a(context.getPackageName()).b(context, aVar.f37854b, aVar.f37853a, str, str2);
                if (strB == null || strB.isEmpty()) {
                    Logger.e("a", "The serviceName[%s][%s] is not configured in the JSON configuration files to reveal all the details", str, str2);
                }
            }
            Logger.i("a", "GrsClientManager.synGetGrsUrl: Return [%s][%s] Url: %s", str, str2, StringUtils.anonymizeMessage(strB));
        } else {
            Logger.i("a", "GrsClientManager.synGetGrsUrl: Return [%s][%s] Url: %s", str, str2, StringUtils.anonymizeMessage(strB));
        }
        return strB;
    }

    public Map<String, String> synGetGrsUrls(String str) {
        d dVar = this.grsClientGlobal;
        if (dVar == null) {
            return new HashMap();
        }
        int i10 = this.queryTimeout;
        if (dVar.f37875a == null || str == null) {
            Logger.w("c", "invalid para!");
            return new HashMap();
        }
        if (!dVar.a()) {
            return new HashMap();
        }
        a aVar = dVar.f37881g;
        aVar.getClass();
        b bVar = new b();
        Context context = dVar.f37876b;
        Map<String, String> mapC = aVar.c(str, bVar, context);
        if ((bVar.f38283a == 1) && !mapC.isEmpty()) {
            Logger.i("a", "Return [%s] Urls: %s", str, StringUtils.anonymizeMessage(new JSONObject(mapC).toString()));
            return mapC;
        }
        String strA = aVar.a(context, i10, str);
        HashMap mapB = a.b(strA, str);
        if (!mapB.isEmpty()) {
            Logger.i("a", "GrsClientManager.synGetGrsUrls: Get URL from Current Called GRS Server Return [%s] Urls: %s", str, StringUtils.anonymizeMessage(new JSONObject(mapB).toString()));
            return mapB;
        }
        if (mapC.isEmpty()) {
            if (!TextUtils.isEmpty(strA)) {
                Logger.e("a", "The serviceName[%s] is not configured on the GRS server.", str);
            }
            Logger.i("a", "GrsClientManager.synGetGrsUrls: Get URL from Local JSON File.");
            mapC = A8.b.a(context.getPackageName()).c(context, aVar.f37854b, aVar.f37853a, str, true);
            if (mapC == null || ((ConcurrentHashMap) mapC).isEmpty()) {
                Logger.e("a", "The serviceName[%s] is not configured in the JSON configuration files to reveal all the details", str);
            }
        }
        Logger.i("a", "GrsClientManager.synGetGrsUrls: Return [%s] Urls: %s", str, StringUtils.anonymizeMessage(mapC != null ? new JSONObject(mapC).toString() : ""));
        return mapC;
    }
}
