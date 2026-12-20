package p389y8;

import B8.d;
import B8.g;
import J5.w5;
import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.framework.network.grs.IQueryUrlCallBack;
import com.huawei.hms.framework.network.grs.IQueryUrlsCallBack;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;
import p405z8.c;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final GrsBaseInfo f37853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p405z8.a f37854b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f37855c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f37856d;

    /* JADX INFO: renamed from: y8.a$a, reason: collision with other inner class name */
    public static class C0504a implements p389y8.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f37857a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Map<String, String> f37858b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final IQueryUrlsCallBack f37859c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Context f37860d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final GrsBaseInfo f37861e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final p405z8.a f37862f;

        public C0504a(String str, Map<String, String> map, IQueryUrlsCallBack iQueryUrlsCallBack, Context context, GrsBaseInfo grsBaseInfo, p405z8.a aVar) {
            this.f37857a = str;
            this.f37858b = map;
            this.f37859c = iQueryUrlsCallBack;
            this.f37860d = context;
            this.f37861e = grsBaseInfo;
            this.f37862f = aVar;
        }

        @Override // p389y8.b
        public final void a() {
            IQueryUrlsCallBack iQueryUrlsCallBack = this.f37859c;
            String str = this.f37857a;
            Map<String, String> mapC = this.f37858b;
            if (mapC != null && !mapC.isEmpty()) {
                Logger.i("a", "GrsClientManager.ayncGetGrsUrls: Return [%s] Urls: %s", str, StringUtils.anonymizeMessage(new JSONObject(mapC).toString()));
            } else {
                if (mapC != null) {
                    Logger.i("a", "GrsClientManager.ayncGetGrsUrls：Return [%s] Urls is Empty", str);
                    iQueryUrlsCallBack.onCallBackFail(-3);
                    return;
                }
                Logger.i("a", "GrsClientManager.ayncGetGrsUrls: Get URL from Local JSON File");
                mapC = A8.b.a(this.f37860d.getPackageName()).c(this.f37860d, this.f37862f, this.f37861e, this.f37857a, true);
                if (mapC == null || ((ConcurrentHashMap) mapC).isEmpty()) {
                    Logger.e("a", "The serviceName[%s] is not configured in the JSON configuration files to reveal all the details", str);
                }
                if (mapC == null) {
                    mapC = new ConcurrentHashMap<>();
                }
                Logger.i("a", "GrsClientManager.ayncGetGrsUrls: Return [%s] Urls: %s", str, StringUtils.anonymizeMessage(new JSONObject(mapC).toString()));
            }
            iQueryUrlsCallBack.onCallBackSuccess(mapC);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // p389y8.b
        public final void a(d dVar) {
            Map<String, String> map;
            String str = dVar.f535g;
            String str2 = this.f37857a;
            HashMap mapB = a.b(str, str2);
            boolean zIsEmpty = mapB.isEmpty();
            IQueryUrlsCallBack iQueryUrlsCallBack = this.f37859c;
            if (zIsEmpty) {
                Map<String, String> map2 = this.f37858b;
                if (map2 == null || map2.isEmpty()) {
                    if (map2 != null) {
                        Logger.i("a", "GrsClientManager.ayncGetGrsUrls：Return [%s] Urls is Empty", str2);
                        iQueryUrlsCallBack.onCallBackFail(-5);
                        return;
                    }
                    if (!TextUtils.isEmpty(str)) {
                        Logger.e("a", "The serviceName[%s] is not configured on the GRS server.", str2);
                    }
                    Logger.i("a", "GrsClientManager.ayncGetGrsUrls: Get URL from Local JSON File");
                    Map<String, String> mapC = A8.b.a(this.f37860d.getPackageName()).c(this.f37860d, this.f37862f, this.f37861e, this.f37857a, true);
                    if (mapC == null || ((ConcurrentHashMap) mapC).isEmpty()) {
                        Logger.e("a", "The serviceName[%s] is not configured in the JSON configuration files to reveal all the details", str2);
                    }
                    if (mapC == null) {
                        mapC = new ConcurrentHashMap<>();
                    }
                    Logger.i("a", "GrsClientManager.ayncGetGrsUrls: Return [%s] Urls: %s", str2, StringUtils.anonymizeMessage(new JSONObject(mapC).toString()));
                    iQueryUrlsCallBack.onCallBackSuccess(mapC);
                    return;
                }
                Logger.i("a", "GrsClientManager.ayncGetGrsUrls: Return [%s][%s] Url: %s", str2, StringUtils.anonymizeMessage(new JSONObject(map2).toString()));
                map = map2;
            } else {
                Logger.i("a", "GrsClientManager.ayncGetGrsUrls: Get URL from Current Called GRS Server Return [%s] Urls: %s", str2, StringUtils.anonymizeMessage(new JSONObject(mapB).toString()));
                map = mapB;
            }
            iQueryUrlsCallBack.onCallBackSuccess(map);
        }
    }

    public static class b implements p389y8.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f37863a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f37864b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final IQueryUrlCallBack f37865c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f37866d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Context f37867e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final GrsBaseInfo f37868f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final p405z8.a f37869g;

        public b(String str, String str2, IQueryUrlCallBack iQueryUrlCallBack, String str3, Context context, GrsBaseInfo grsBaseInfo, p405z8.a aVar) {
            this.f37863a = str;
            this.f37864b = str2;
            this.f37865c = iQueryUrlCallBack;
            this.f37866d = str3;
            this.f37867e = context;
            this.f37868f = grsBaseInfo;
            this.f37869g = aVar;
        }

        @Override // p389y8.b
        public final void a() {
            String strB = this.f37866d;
            boolean zIsEmpty = TextUtils.isEmpty(strB);
            IQueryUrlCallBack iQueryUrlCallBack = this.f37865c;
            String str = this.f37864b;
            String str2 = this.f37863a;
            if (!zIsEmpty) {
                Logger.i("a", "GrsClientManager.ayncGetGrsUrl: Return [%s][%s] Url: %s", str2, str, StringUtils.anonymizeMessage(strB));
            } else {
                if (!TextUtils.isEmpty(strB)) {
                    Logger.i("a", "GrsClientManager.ayncGetGrsUrl：Return [%s][%s] Url is Empty", str2, str);
                    iQueryUrlCallBack.onCallBackFail(-3);
                    return;
                }
                Logger.i("a", "GrsClientManager.ayncGetGrsUrl: Get URL from Local JSON File");
                strB = A8.b.a(this.f37867e.getPackageName()).b(this.f37867e, this.f37869g, this.f37868f, this.f37863a, this.f37864b);
                if (strB == null || strB.isEmpty()) {
                    Logger.e("a", "The serviceName[%s][%s] is not configured in the JSON configuration files to reveal all the details", str2, str);
                }
                Logger.i("a", "GrsClientManager.ayncGetGrsUrl: Return [%s][%s] Url: %s", str2, str, StringUtils.anonymizeMessage(strB));
            }
            iQueryUrlCallBack.onCallBackSuccess(strB);
        }

        @Override // p389y8.b
        public final void a(d dVar) {
            String strB;
            String str = dVar.f535g;
            String str2 = this.f37863a;
            HashMap mapB = a.b(str, str2);
            String str3 = this.f37864b;
            boolean zContainsKey = mapB.containsKey(str3);
            IQueryUrlCallBack iQueryUrlCallBack = this.f37865c;
            if (zContainsKey) {
                Logger.i("a", "GrsClientManager.ayncGetGrsUrl: Get URL from Current Called GRS Server, Return [%s][%s] Url: %s", str2, str3, StringUtils.anonymizeMessage((String) mapB.get(str3)));
                strB = (String) mapB.get(str3);
            } else {
                String str4 = this.f37866d;
                if (!TextUtils.isEmpty(str4)) {
                    Logger.i("a", "GrsClientManager.ayncGetGrsUrl: Return [%s][%s] Url: %s", str2, str3, StringUtils.anonymizeMessage((String) mapB.get(str3)));
                    iQueryUrlCallBack.onCallBackSuccess(str4);
                    return;
                }
                if (!TextUtils.isEmpty(str4)) {
                    Logger.i("a", "GrsClientManager.ayncGetGrsUrl：Return [%s][%s] Url is Empty", str2, str3);
                    iQueryUrlCallBack.onCallBackFail(-5);
                    return;
                }
                if (!TextUtils.isEmpty(str)) {
                    Logger.e("a", "The serviceName[%s][%s] is not configured on the GRS server.", str2, str3);
                }
                Logger.i("a", "GrsClientManager.ayncGetGrsUrl: Get URL from Local JSON File");
                strB = A8.b.a(this.f37867e.getPackageName()).b(this.f37867e, this.f37869g, this.f37868f, this.f37863a, this.f37864b);
                if (strB == null || strB.isEmpty()) {
                    Logger.e("a", "The serviceName[%s][%s] is not configured in the JSON configuration files to reveal all the details", str2, str3);
                }
                Logger.i("a", "GrsClientManager.ayncGetGrsUrl: Return [%s][%s] Url: %s", str2, str3, StringUtils.anonymizeMessage(strB));
            }
            iQueryUrlCallBack.onCallBackSuccess(strB);
        }
    }

    public a(GrsBaseInfo grsBaseInfo, p405z8.a aVar, g gVar, c cVar) {
        this.f37853a = grsBaseInfo;
        this.f37854b = aVar;
        this.f37855c = gVar;
        this.f37856d = cVar;
    }

    public static HashMap b(String str, String str2) {
        HashMap map = new HashMap();
        if (TextUtils.isEmpty(str)) {
            Logger.w("a", "isSpExpire jsonValue from server is null.");
            return map;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObject2 = jSONObject.has(str2) ? jSONObject.getJSONObject(str2) : null;
            if (jSONObject2 == null) {
                Logger.w("a", "getServiceNameUrls: paser null from server json data by {%s}.", str2);
                return map;
            }
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject2.get(next).toString());
            }
            return map;
        } catch (JSONException e10) {
            Logger.w("a", "Method{getServiceNameUrls} query url from SP occur an JSONException: %s", StringUtils.anonymizeMessage(e10.getMessage()));
            return map;
        }
    }

    public static ConcurrentHashMap d(String str) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(16);
        if (TextUtils.isEmpty(str)) {
            Logger.v("a", "isSpExpire jsonValue is null.");
            return concurrentHashMap;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                if (!TextUtils.isEmpty(next)) {
                    concurrentHashMap.put(next, e(jSONObject2));
                }
            }
            return concurrentHashMap;
        } catch (JSONException e10) {
            Logger.w("a", "getServicesUrlsMap occur a JSONException: %s", StringUtils.anonymizeMessage(e10.getMessage()));
            return concurrentHashMap;
        }
    }

    public static ConcurrentHashMap e(JSONObject jSONObject) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(16);
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String string = jSONObject.get(next).toString();
                if (!TextUtils.isEmpty(next) && !TextUtils.isEmpty(string)) {
                    concurrentHashMap.put(next, string);
                }
            }
            return concurrentHashMap;
        } catch (JSONException e10) {
            Logger.w("a", "getServiceUrls occur a JSONException: %s", StringUtils.anonymizeMessage(e10.getMessage()));
            return concurrentHashMap;
        }
    }

    public final String a(Context context, int i10, String str) {
        GrsBaseInfo grsBaseInfo = this.f37853a;
        d dVarA = this.f37855c.a(new D8.c(grsBaseInfo, context), str, this.f37856d, i10);
        if (dVarA == null) {
            return "";
        }
        return dVarA.b() ? this.f37854b.f38280b.a(grsBaseInfo.getGrsParasKey(true, true, context), "") : dVarA.f535g;
    }

    public final Map<String, String> c(String str, p405z8.b bVar, Context context) {
        Map<String, String> map;
        p405z8.a aVar = this.f37854b;
        aVar.getClass();
        GrsBaseInfo grsBaseInfo = this.f37853a;
        String grsParasKey = grsBaseInfo.getGrsParasKey(true, true, context);
        ConcurrentHashMap concurrentHashMap = p405z8.a.f38278e;
        Map map2 = (Map) concurrentHashMap.get(grsParasKey);
        if (map2 == null || map2.isEmpty()) {
            Logger.d("a", "Cache size is: " + concurrentHashMap.size());
            map = new HashMap<>();
        } else {
            Long l9 = (Long) aVar.f38279a.get(grsBaseInfo.getGrsParasKey(true, true, context));
            if (w5.b(l9)) {
                bVar.f38283a = 2;
            } else {
                if (w5.c(l9)) {
                    aVar.f38282d.b(new D8.c(grsBaseInfo, context), null, str, aVar.f38281c, -1);
                }
                bVar.f38283a = 1;
            }
            map = (Map) map2.get(str);
        }
        if (map != null && !map.isEmpty()) {
            Logger.i("a", "GrsClientManager.getUrlsLocal: Get URL from GRS Server Cache");
            return map;
        }
        Map<String, String> mapC = A8.b.a(context.getPackageName()).c(context, this.f37854b, this.f37853a, str, false);
        Logger.i("a", "GrsClientManager.getUrlsLocal: Get URL from Local JSON File");
        return mapC != null ? mapC : new HashMap();
    }
}
