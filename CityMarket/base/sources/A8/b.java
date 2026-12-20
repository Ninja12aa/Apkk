package A8;

import B8.h;
import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.AssetsUtil;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.framework.network.grs.GrsApp;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.medallia.digital.mobilesdk.W0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap f174b = new ConcurrentHashMap(16);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f175c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f176a;

    public b() {
        this.f176a = new d(true, true);
    }

    /* JADX WARN: Code duplicated, block: B:54:0x016e  */
    public b(Context context, boolean z10) {
        String[] strArrSplit;
        ArrayList arrayList;
        JSONArray jSONArray;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strA = h.a(context, "grs_route_config_files_list.txt");
        Logger.i("LocalManagerProxy", "initLocalManager configFileListContent TimeCost:%d  Content:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), strA);
        if (TextUtils.isEmpty(strA)) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            strArrSplit = AssetsUtil.list(context, GrsApp.getInstance().getBrand(""));
            Logger.i("LocalManagerProxy", "list by AssetsManager, timeCost:" + (System.currentTimeMillis() - jCurrentTimeMillis2));
        } else {
            strArrSplit = strA.split("#");
        }
        List<String> arrayList2 = strArrSplit == null ? new ArrayList() : Arrays.asList(strArrSplit);
        String appConfigName = GrsApp.getInstance().getAppConfigName();
        Logger.i("LocalManagerProxy", "appConfigName is: " + appConfigName);
        this.f176a = new d(false, z10);
        if (arrayList2.contains("grs_app_global_route_config.json") || !TextUtils.isEmpty(appConfigName)) {
            this.f176a = new d(context, appConfigName, z10);
        }
        if (!this.f176a.f171c && arrayList2.contains("grs_sdk_global_route_config.json")) {
            this.f176a = new c(context, z10);
        }
        a aVar = this.f176a;
        aVar.getClass();
        if (arrayList2.size() > 0) {
            for (String str : arrayList2) {
                Logger.d("AbstractLocalManager", "getBatchLoadSdkSuccessFlag file:" + str);
                if (TextUtils.isEmpty(str) || !Pattern.matches("^grs_sdk_global_route_config_[a-zA-Z]+\\.json$", str)) {
                    Logger.d("AbstractLocalManager", "load SDK_CONFIG_FILE: %s, skipped.", str);
                } else {
                    String strA2 = h.a(context, GrsApp.getInstance().getBrand(W0.f24417c) + str);
                    int iH = -1;
                    if (!TextUtils.isEmpty(strA2)) {
                        if (aVar.f172d && ((arrayList = aVar.f170b) == null || arrayList.isEmpty())) {
                            aVar.f170b = new ArrayList(16);
                            try {
                                JSONObject jSONObject = new JSONObject(strA2);
                                if (jSONObject.has("countryOrAreaGroups")) {
                                    jSONArray = jSONObject.getJSONArray("countryOrAreaGroups");
                                } else if (jSONObject.has("countryGroups")) {
                                    jSONArray = jSONObject.getJSONArray("countryGroups");
                                } else {
                                    Logger.e("AbstractLocalManager", "maybe local config json is wrong because the default countryOrAreaGroups isn't config.");
                                    jSONArray = null;
                                }
                                if (jSONArray != null) {
                                    aVar.f170b.addAll(a.b(jSONArray));
                                    iH = 0;
                                }
                            } catch (JSONException e10) {
                                Logger.w("AbstractLocalManager", "parse countrygroup failed maybe json style is wrong. %s", StringUtils.anonymizeMessage(e10.getMessage()));
                            }
                            if (iH == 0) {
                                iH = aVar.h(strA2);
                            }
                        } else {
                            iH = aVar.h(strA2);
                        }
                    }
                    Object[] objArr = {str};
                    if (iH == 0) {
                        Logger.d("AbstractLocalManager", "load SDK_CONFIG_FILE: %s, sucess.", objArr);
                    } else {
                        Logger.w("AbstractLocalManager", "load SDK_CONFIG_FILE: %s, failure.", objArr);
                    }
                }
            }
        }
        StringBuilder sb2 = new StringBuilder("on initLocalManager finish, check appGrs: ");
        sb2.append(this.f176a.f169a == null);
        Logger.i("LocalManagerProxy", sb2.toString());
        f174b.put(context.getPackageName(), this);
    }

    public static b a(String str) {
        return (b) f174b.get(str);
    }

    public final String b(Context context, p405z8.a aVar, GrsBaseInfo grsBaseInfo, String str, String str2) {
        String str3;
        synchronized (f175c) {
            Map<String, String> mapC = this.f176a.c(context, aVar, grsBaseInfo, str, true);
            if (mapC == null) {
                Logger.w("AbstractLocalManager", "addresses not found by routeby in local config{%s}", str);
                str3 = null;
            } else {
                str3 = (String) ((ConcurrentHashMap) mapC).get(str2);
            }
        }
        return str3;
    }

    public final Map<String, String> c(Context context, p405z8.a aVar, GrsBaseInfo grsBaseInfo, String str, boolean z10) {
        Map<String, String> mapC;
        synchronized (f175c) {
            mapC = this.f176a.c(context, aVar, grsBaseInfo, str, z10);
        }
        return mapC;
    }
}
