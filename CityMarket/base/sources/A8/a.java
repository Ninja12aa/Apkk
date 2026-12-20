package A8;

import B8.h;
import J5.w5;
import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.framework.network.grs.GrsApp;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.medallia.digital.mobilesdk.W0;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public H8.a f169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f170b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f171c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f172d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashSet f173e = new HashSet(16);

    /* JADX WARN: Code duplicated, block: B:11:0x0042 A[PHI: r6
      0x0042: PHI (r6v10 java.lang.String) = (r6v6 java.lang.String), (r6v7 java.lang.String) binds: [B:10:0x0040, B:13:0x004d] A[DONT_GENERATE, DONT_INLINE]] */
    public static ArrayList b(JSONArray jSONArray) throws JSONException {
        JSONArray jSONArray2;
        if (jSONArray == null || jSONArray.length() == 0) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList(16);
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i10);
            H8.b bVar = new H8.b();
            bVar.f2830a = jSONObject.getString("id");
            bVar.f2831b = jSONObject.getString(Constants.NAME);
            bVar.f2833d = jSONObject.getString("description");
            String str = "countriesOrAreas";
            if (jSONObject.has("countriesOrAreas")) {
                jSONArray2 = jSONObject.getJSONArray(str);
            } else {
                str = "countries";
                if (jSONObject.has("countries")) {
                    jSONArray2 = jSONObject.getJSONArray(str);
                } else {
                    Logger.w("AbstractLocalManager", "current country or area group has not config countries or areas.");
                    jSONArray2 = null;
                }
            }
            HashSet hashSet = new HashSet(16);
            if (jSONArray2 == null || jSONArray2.length() == 0) {
                return new ArrayList();
            }
            for (int i11 = 0; i11 < jSONArray2.length(); i11++) {
                hashSet.add((String) jSONArray2.get(i11));
            }
            bVar.f2832c = hashSet;
            arrayList.add(bVar);
        }
        return arrayList;
    }

    public final int a(Context context, String str) {
        int iE;
        String str2 = GrsApp.getInstance().getBrand(W0.f24417c) + str;
        String strA = h.a(context, str2);
        if (TextUtils.isEmpty(strA)) {
            iE = -1;
        } else if ((!this.f172d || (iE = g(strA)) == 0) && (iE = e(strA)) == 0) {
            iE = i(strA);
        }
        if (iE != 0) {
            return -1;
        }
        Logger.i("AbstractLocalManager", "load APP_CONFIG_FILE success{%s}.", str2);
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:111:0x02df A[EDGE_INSN: B:111:0x02df->B:126:0x0310 BREAK  A[LOOP:1: B:121:0x02fa->B:146:?]] */
    public final Map<String, String> c(Context context, p405z8.a aVar, GrsBaseInfo grsBaseInfo, String str, boolean z10) {
        H8.c cVar;
        String serCountry;
        String strC;
        String str2;
        Object obj;
        H8.d dVar;
        H8.a aVar2 = this.f169a;
        if (aVar2 == null) {
            Logger.w("AbstractLocalManager", "application data is null.");
            return null;
        }
        if (TextUtils.isEmpty(str)) {
            Logger.w("ApplicationBean", "In getServing(String serviceName), the serviceName is Empty or null");
            cVar = null;
        } else {
            cVar = (H8.c) aVar2.f2829c.get(str);
        }
        if (cVar == null) {
            Logger.w("AbstractLocalManager", "service not found in local config{%s}", str);
            return null;
        }
        String str3 = cVar.f2835b;
        Set<String> set = e.f177a;
        if (TextUtils.isEmpty(str3)) {
            Logger.w("e", "routeBy must be not empty string or null.");
            serCountry = null;
        } else if ("no_route".equals(str3) || "unconditional".equals(str3)) {
            Logger.v("e", "routeBy equals NO_ROUTE_POLICY");
            serCountry = "no_route_country";
        } else {
            serCountry = grsBaseInfo.getSerCountry();
            String regCountry = grsBaseInfo.getRegCountry();
            String issueCountry = grsBaseInfo.getIssueCountry();
            String[] strArrSplit = str3.split(">");
            int length = strArrSplit.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    serCountry = "";
                    break;
                }
                String str4 = strArrSplit[i10];
                if (e.f177a.contains(str4.trim())) {
                    if ("ser_country".equals(str4.trim()) && !TextUtils.isEmpty(serCountry) && !GrsBaseInfo.CountryCodeSource.UNKNOWN.equals(serCountry)) {
                        Logger.i("e", "current route_by is serCountry and routerCountry is: " + serCountry);
                        break;
                    }
                    if ("reg_country".equals(str4.trim()) && !TextUtils.isEmpty(regCountry) && !GrsBaseInfo.CountryCodeSource.UNKNOWN.equals(regCountry)) {
                        Logger.i("e", "current route_by is regCountry and routerCountry is: " + regCountry);
                        serCountry = regCountry;
                        break;
                    }
                    if ("issue_country".equals(str4.trim()) && !TextUtils.isEmpty(issueCountry) && !GrsBaseInfo.CountryCodeSource.UNKNOWN.equals(issueCountry)) {
                        Logger.i("e", "current route_by is issueCountry and routerCountry is: " + issueCountry);
                        serCountry = issueCountry;
                        break;
                    }
                    if ("geo_ip".equals(str4.trim())) {
                        B8.b bVar = new B8.b(context, aVar, grsBaseInfo);
                        p405z8.a aVar3 = bVar.f517c;
                        String str5 = (String) p389y8.a.b(aVar3.f38280b.a("geoipCountryCode", ""), "geoip.countrycode").get("ROOT");
                        Logger.i("GeoipCountry", "geoIpCountry is: " + str5);
                        String strA = aVar3.f38280b.a("geoipCountryCodetime", "0");
                        long j10 = 0;
                        if (!TextUtils.isEmpty(strA) && strA.matches("\\d+")) {
                            try {
                                j10 = Long.parseLong(strA);
                            } catch (NumberFormatException e10) {
                                Logger.w("GeoipCountry", "convert urlParamKey from String to Long catch NumberFormatException.", e10);
                            }
                        }
                        if (TextUtils.isEmpty(str5) || w5.b(Long.valueOf(j10))) {
                            D8.c cVar2 = new D8.c(bVar.f516b, bVar.f515a);
                            cVar2.f1181c.add("geoip.countrycode");
                            p405z8.c cVar3 = aVar3.f38281c;
                            if (cVar3 != null) {
                                try {
                                    strC = h.c(cVar3.a("services", ""), cVar2.a());
                                } catch (JSONException e11) {
                                    Logger.w("GeoipCountry", "getGeoipCountry merge services occure jsonException. %s", StringUtils.anonymizeMessage(e11.getMessage()));
                                    strC = null;
                                }
                                if (!TextUtils.isEmpty(strC)) {
                                    cVar3.c("services", strC);
                                }
                            }
                            if (z10) {
                                B8.d dVarA = aVar3.f38282d.a(cVar2, "geoip.countrycode", cVar3, -1);
                                if (dVarA != null) {
                                    str5 = (String) p389y8.a.b(dVarA.f535g, "geoip.countrycode").get("ROOT");
                                }
                                Logger.i("GeoipCountry", "sync request to query geoip.countrycode is:" + str5);
                            } else {
                                Logger.i("GeoipCountry", "async request to query geoip.countrycode");
                                aVar3.f38282d.b(cVar2, null, "geoip.countrycode", cVar3, -1);
                            }
                        }
                        serCountry = str5;
                        Logger.i("e", "current route_by is geo_ip and routerCountry is: " + serCountry);
                        break;
                    }
                }
                i10++;
            }
        }
        if (serCountry == null) {
            Logger.w("AbstractLocalManager", "country not found by routeby in local config{%s}", cVar.f2835b);
            return null;
        }
        ArrayList<H8.b> arrayList = cVar.f2837d;
        ConcurrentHashMap concurrentHashMap = cVar.f2836c;
        if (arrayList == null || arrayList.size() == 0) {
            if (TextUtils.isEmpty(serCountry)) {
                str2 = null;
                break;
            }
            if (!"no_route_country".equals(serCountry)) {
                ArrayList arrayList2 = this.f170b;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    Iterator it = this.f170b.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            str2 = null;
                            break;
                        }
                        H8.b bVar2 = (H8.b) it.next();
                        if (bVar2.f2832c.contains(serCountry)) {
                            str2 = bVar2.f2830a;
                            break;
                        }
                    }
                } else {
                    str2 = null;
                    break;
                }
            } else {
                str2 = "no-country";
            }
            if (TextUtils.isEmpty(str2)) {
                Logger.w("Service", "In servings.getServing(String groupId), the groupId is Empty or null");
                dVar = null;
            } else {
                obj = concurrentHashMap.get(str2);
                dVar = (H8.d) obj;
            }
        } else {
            ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap(16);
            concurrentHashMap2.put("no_route_country", "no-country");
            for (H8.b bVar3 : arrayList) {
                if (bVar3.f2832c.contains(grsBaseInfo.getIssueCountry())) {
                    concurrentHashMap2.put(grsBaseInfo.getIssueCountry(), bVar3.f2830a);
                }
                if (bVar3.f2832c.contains(grsBaseInfo.getRegCountry())) {
                    concurrentHashMap2.put(grsBaseInfo.getRegCountry(), bVar3.f2830a);
                }
                if (bVar3.f2832c.contains(grsBaseInfo.getSerCountry())) {
                    concurrentHashMap2.put(grsBaseInfo.getSerCountry(), bVar3.f2830a);
                }
                if (bVar3.f2832c.contains(serCountry)) {
                    Logger.v("AbstractLocalManager", "get countryGroupID from geoIp");
                    concurrentHashMap2.put(serCountry, bVar3.f2830a);
                }
            }
            String str6 = (String) concurrentHashMap2.get(serCountry);
            if (TextUtils.isEmpty(str6)) {
                Logger.w("Service", "In servings.getServing(String groupId), the groupId is Empty or null");
                dVar = null;
            } else {
                obj = concurrentHashMap.get(str6);
                dVar = (H8.d) obj;
            }
        }
        if (dVar == null) {
            return null;
        }
        return dVar.f2839b;
    }

    public final JSONObject d() throws JSONException {
        H8.a aVar = this.f169a;
        aVar.getClass();
        JSONObject jSONObject = new JSONObject();
        Object obj = TextUtils.isEmpty(aVar.f2827a) ? "" : aVar.f2827a;
        String str = Constants.NAME;
        jSONObject.put(Constants.NAME, obj);
        jSONObject.put("cacheControl", aVar.f2828b);
        JSONArray jSONArray = new JSONArray();
        ConcurrentHashMap concurrentHashMap = aVar.f2829c;
        Iterator it = concurrentHashMap.keySet().iterator();
        while (it.hasNext()) {
            H8.c cVar = (H8.c) concurrentHashMap.get((String) it.next());
            if (cVar != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(str, cVar.f2834a);
                jSONObject2.put("routeBy", cVar.f2835b);
                JSONArray jSONArray2 = new JSONArray();
                ConcurrentHashMap concurrentHashMap2 = cVar.f2836c;
                Iterator it2 = concurrentHashMap2.keySet().iterator();
                while (it2.hasNext()) {
                    H8.d dVar = (H8.d) concurrentHashMap2.get((String) it2.next());
                    if (dVar != null) {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("countryGroup", dVar.f2838a);
                        JSONObject jSONObject4 = new JSONObject();
                        for (String str2 : dVar.f2839b.keySet()) {
                            ConcurrentHashMap concurrentHashMap3 = concurrentHashMap;
                            jSONObject4.put(str2, (String) dVar.f2839b.get(str2));
                            str = str;
                            concurrentHashMap = concurrentHashMap3;
                        }
                        jSONObject3.put("addresses", jSONObject4);
                        jSONArray2.put(jSONObject3);
                        str = str;
                        concurrentHashMap = concurrentHashMap;
                    }
                }
                ConcurrentHashMap concurrentHashMap4 = concurrentHashMap;
                String str3 = str;
                jSONObject2.put("servings", jSONArray2);
                if (cVar.f2837d != null) {
                    JSONArray jSONArray3 = new JSONArray();
                    Iterator it3 = cVar.f2837d.iterator();
                    while (it3.hasNext()) {
                        jSONArray3.put(((H8.b) it3.next()).a());
                    }
                    jSONObject2.put("countryGroups", jSONArray3);
                }
                jSONArray.put(jSONObject2);
                str = str3;
                concurrentHashMap = concurrentHashMap4;
            }
        }
        Logger.i("ApplicationBean", "local config save to sp, services count:" + jSONArray.length());
        jSONObject.put("services", jSONArray);
        if (this.f170b != null) {
            JSONArray jSONArray4 = new JSONArray();
            Iterator it4 = this.f170b.iterator();
            while (it4.hasNext()) {
                jSONArray4.put(((H8.b) it4.next()).a());
            }
            jSONObject.put("countryGroups", jSONArray4);
        }
        return jSONObject;
    }

    public abstract int e(String str);

    /* JADX WARN: Code duplicated, block: B:18:0x005c A[PHI: r10
      0x005c: PHI (r10v5 java.lang.String) = (r10v0 java.lang.String), (r10v1 java.lang.String) binds: [B:17:0x005a, B:20:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:37:0x00c6 A[PHI: r5
      0x00c6: PHI (r5v9 java.lang.String) = (r5v6 java.lang.String), (r5v7 java.lang.String) binds: [B:36:0x00c4, B:39:0x00d5] A[DONT_GENERATE, DONT_INLINE]] */
    public final void f(JSONArray jSONArray) throws JSONException {
        ArrayList arrayListB;
        String string;
        if (jSONArray == null || jSONArray.length() == 0) {
            return;
        }
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i10);
            H8.c cVar = new H8.c();
            String string2 = jSONObject.getString(Constants.NAME);
            cVar.f2834a = string2;
            HashSet hashSet = this.f173e;
            if (!hashSet.contains(string2)) {
                hashSet.add(string2);
                if (this.f172d) {
                    cVar.f2835b = jSONObject.getString("routeBy");
                    JSONArray jSONArray2 = jSONObject.getJSONArray("servings");
                    for (int i11 = 0; i11 < jSONArray2.length(); i11++) {
                        JSONObject jSONObject2 = (JSONObject) jSONArray2.get(i11);
                        H8.d dVar = new H8.d();
                        String str = "countryOrAreaGroup";
                        if (jSONObject2.has("countryOrAreaGroup")) {
                            string = jSONObject2.getString(str);
                        } else {
                            str = "countryGroup";
                            if (jSONObject2.has("countryGroup")) {
                                string = jSONObject2.getString(str);
                            } else {
                                Logger.v("AbstractLocalManager", "maybe this service{%s} routeBy is unconditional.", string2);
                                string = "no-country";
                            }
                        }
                        dVar.f2838a = string;
                        JSONObject jSONObject3 = jSONObject2.getJSONObject("addresses");
                        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(16);
                        Iterator<String> itKeys = jSONObject3.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            String string3 = jSONObject3.getString(next);
                            if (!TextUtils.isEmpty(next) && !TextUtils.isEmpty(string3)) {
                                concurrentHashMap.put(next, jSONObject3.getString(next));
                            }
                        }
                        dVar.f2839b = concurrentHashMap;
                        String str2 = dVar.f2838a;
                        if (!TextUtils.isEmpty(str2)) {
                            cVar.f2836c.put(str2, dVar);
                        }
                    }
                    String str3 = "countryOrAreaGroups";
                    if (jSONObject.has("countryOrAreaGroups")) {
                        arrayListB = b(jSONObject.getJSONArray(str3));
                    } else {
                        str3 = "countryGroups";
                        if (jSONObject.has("countryGroups")) {
                            arrayListB = b(jSONObject.getJSONArray(str3));
                        } else {
                            Logger.i("AbstractLocalManager", "service use default countryOrAreaGroup");
                            arrayListB = null;
                        }
                    }
                    cVar.f2837d = arrayListB;
                    if (this.f169a == null) {
                        this.f169a = new H8.a();
                    }
                    H8.a aVar = this.f169a;
                    aVar.getClass();
                    if (!TextUtils.isEmpty(string2)) {
                        aVar.f2829c.put(string2, cVar);
                    }
                }
            }
        }
    }

    public abstract int g(String str);

    public final int h(String str) {
        try {
            f(new JSONObject(str).getJSONArray("services"));
            return 0;
        } catch (JSONException e10) {
            Logger.w("AbstractLocalManager", "parse 2.0 services failed maybe because of json style.please check! %s", StringUtils.anonymizeMessage(e10.getMessage()));
            return -1;
        }
    }

    public abstract int i(String str);
}
