package A8;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class c extends a {
    public c(Context context, boolean z10) {
        this.f172d = z10;
        if (a(context, "grs_sdk_global_route_config.json") == 0) {
            this.f171c = true;
        }
    }

    public static ArrayList j(JSONObject jSONObject) {
        JSONArray jSONArray;
        try {
            ArrayList arrayList = new ArrayList(16);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                H8.b bVar = new H8.b();
                bVar.f2830a = next;
                JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                bVar.f2831b = jSONObject2.getString(Constants.NAME);
                bVar.f2833d = jSONObject2.getString("description");
                if (jSONObject2.has("countriesOrAreas")) {
                    jSONArray = jSONObject2.getJSONArray("countriesOrAreas");
                } else if (jSONObject2.has("countries")) {
                    jSONArray = jSONObject2.getJSONArray("countries");
                } else {
                    Logger.w("LocalManagerV1", "current country or area group has not config countries or areas.");
                    jSONArray = null;
                }
                HashSet hashSet = new HashSet(16);
                if (jSONArray != null && jSONArray.length() != 0) {
                    for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                        hashSet.add((String) jSONArray.get(i10));
                    }
                    bVar.f2832c = hashSet;
                    arrayList.add(bVar);
                }
                return new ArrayList();
            }
            return arrayList;
        } catch (JSONException e10) {
            Logger.w("LocalManagerV1", "parse countryGroups failed maybe json style is wrong. %s", StringUtils.anonymizeMessage(e10.getMessage()));
            return new ArrayList();
        }
    }

    @Override // A8.a
    public final int e(String str) {
        this.f169a = new H8.a();
        try {
            JSONObject jSONObject = new JSONObject(str).getJSONObject("application");
            String string = jSONObject.getString(Constants.NAME);
            long j10 = jSONObject.getLong("cacheControl");
            JSONArray jSONArray = jSONObject.getJSONArray("services");
            H8.a aVar = this.f169a;
            aVar.f2827a = string;
            aVar.f2828b = j10;
            return (jSONArray == null || jSONArray.length() == 0) ? -1 : 0;
        } catch (JSONException e10) {
            Logger.w("LocalManagerV1", "parse appbean failed maybe json style is wrong. %s", StringUtils.anonymizeMessage(e10.getMessage()));
            return -1;
        }
    }

    @Override // A8.a
    public final int g(String str) {
        JSONObject jSONObject;
        this.f170b = new ArrayList(16);
        try {
            JSONObject jSONObject2 = new JSONObject(str);
            if (jSONObject2.has("countryOrAreaGroups")) {
                jSONObject = jSONObject2.getJSONObject("countryOrAreaGroups");
            } else if (jSONObject2.has("countryGroups")) {
                jSONObject = jSONObject2.getJSONObject("countryGroups");
            } else {
                Logger.e("LocalManagerV1", "maybe local config json is wrong because the default countryOrAreaGroups isn't config.");
                jSONObject = null;
            }
            if (jSONObject == null) {
                return -1;
            }
            if (jSONObject.length() == 0) {
                return 0;
            }
            this.f170b.addAll(j(jSONObject));
            return 0;
        } catch (JSONException e10) {
            Logger.w("LocalManagerV1", "parse countrygroup failed maybe json style is wrong. %s", StringUtils.anonymizeMessage(e10.getMessage()));
            return -1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x011b A[Catch: JSONException -> 0x006e, TryCatch #0 {JSONException -> 0x006e, blocks: (B:3:0x000c, B:4:0x001d, B:6:0x0024, B:8:0x0033, B:10:0x0039, B:12:0x0040, B:13:0x0052, B:15:0x0058, B:17:0x0069, B:25:0x0083, B:26:0x0098, B:28:0x009e, B:30:0x00b2, B:32:0x00b8, B:34:0x00c9, B:36:0x00d5, B:37:0x00da, B:20:0x0071, B:22:0x0077, B:23:0x007c, B:38:0x00e2, B:40:0x00ec, B:45:0x00fd, B:48:0x0104, B:51:0x0115, B:53:0x011b, B:54:0x0122, B:56:0x012d, B:49:0x0109, B:41:0x00f1, B:43:0x00f7, B:50:0x010f), top: B:61:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:56:0x012d A[Catch: JSONException -> 0x006e, TRY_LEAVE, TryCatch #0 {JSONException -> 0x006e, blocks: (B:3:0x000c, B:4:0x001d, B:6:0x0024, B:8:0x0033, B:10:0x0039, B:12:0x0040, B:13:0x0052, B:15:0x0058, B:17:0x0069, B:25:0x0083, B:26:0x0098, B:28:0x009e, B:30:0x00b2, B:32:0x00b8, B:34:0x00c9, B:36:0x00d5, B:37:0x00da, B:20:0x0071, B:22:0x0077, B:23:0x007c, B:38:0x00e2, B:40:0x00ec, B:45:0x00fd, B:48:0x0104, B:51:0x0115, B:53:0x011b, B:54:0x0122, B:56:0x012d, B:49:0x0109, B:41:0x00f1, B:43:0x00f7, B:50:0x010f), top: B:61:0x000c }] */
    @Override // A8.a
    public final int i(String str) {
        ArrayList arrayList;
        JSONObject jSONObject;
        H8.a aVar;
        String string;
        String str2 = "countryGroup";
        String str3 = "countryOrAreaGroup";
        try {
            JSONObject jSONObject2 = new JSONObject(str).getJSONObject("services");
            Iterator<String> itKeys = jSONObject2.keys();
            while (true) {
                int i10 = 0;
                if (!itKeys.hasNext()) {
                    return 0;
                }
                String next = itKeys.next();
                H8.c cVar = new H8.c();
                cVar.f2834a = next;
                HashSet hashSet = this.f173e;
                if (!hashSet.contains(next)) {
                    hashSet.add(next);
                    if (this.f172d) {
                        JSONObject jSONObject3 = jSONObject2.getJSONObject(next);
                        cVar.f2835b = jSONObject3.getString("routeBy");
                        JSONArray jSONArray = jSONObject3.getJSONArray("servings");
                        while (i10 < jSONArray.length()) {
                            JSONObject jSONObject4 = (JSONObject) jSONArray.get(i10);
                            H8.d dVar = new H8.d();
                            if (jSONObject4.has(str3)) {
                                string = jSONObject4.getString(str3);
                            } else if (jSONObject4.has(str2)) {
                                string = jSONObject4.getString(str2);
                            } else {
                                Logger.v("LocalManagerV1", "maybe this service routeBy is unconditional.");
                                string = "no-country";
                            }
                            dVar.f2838a = string;
                            JSONObject jSONObject5 = jSONObject4.getJSONObject("addresses");
                            String str4 = str2;
                            ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(16);
                            Iterator<String> itKeys2 = jSONObject5.keys();
                            while (itKeys2.hasNext()) {
                                itKeys2 = itKeys2;
                                String next2 = itKeys2.next();
                                String string2 = jSONObject5.getString(next2);
                                if (!TextUtils.isEmpty(next2) && !TextUtils.isEmpty(string2)) {
                                    concurrentHashMap.put(next2, jSONObject5.getString(next2));
                                    str3 = str3;
                                }
                            }
                            String str5 = str3;
                            dVar.f2839b = concurrentHashMap;
                            String str6 = dVar.f2838a;
                            if (!TextUtils.isEmpty(str6)) {
                                cVar.f2836c.put(str6, dVar);
                            }
                            i10++;
                            str2 = str4;
                            str3 = str5;
                        }
                        String str7 = str2;
                        String str8 = str3;
                        if (jSONObject3.has("countryOrAreaGroups")) {
                            jSONObject = jSONObject3.getJSONObject("countryOrAreaGroups");
                        } else {
                            if (jSONObject3.has("countryGroups")) {
                                jSONObject = jSONObject3.getJSONObject("countryGroups");
                            } else {
                                Logger.v("LocalManagerV1", "service use default countryOrAreaGroup");
                                arrayList = null;
                            }
                            cVar.f2837d = arrayList;
                            if (this.f169a == null) {
                                this.f169a = new H8.a();
                            }
                            aVar = this.f169a;
                            aVar.getClass();
                            if (!TextUtils.isEmpty(next)) {
                                aVar.f2829c.put(next, cVar);
                            }
                            str2 = str7;
                            str3 = str8;
                        }
                        arrayList = (jSONObject == null || jSONObject.length() == 0) ? new ArrayList() : j(jSONObject);
                        cVar.f2837d = arrayList;
                        if (this.f169a == null) {
                            this.f169a = new H8.a();
                        }
                        aVar = this.f169a;
                        aVar.getClass();
                        if (!TextUtils.isEmpty(next)) {
                            aVar.f2829c.put(next, cVar);
                        }
                        str2 = str7;
                        str3 = str8;
                    }
                }
            }
        } catch (JSONException e10) {
            Logger.w("LocalManagerV1", "parse 1.0 services failed maybe because of json style.please check! %s", StringUtils.anonymizeMessage(e10.getMessage()));
            return -1;
        }
    }
}
