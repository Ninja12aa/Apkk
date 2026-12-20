package com.alphasoluciones.appsflyereo;

import aa.k;
import android.content.Context;
import android.util.Log;
import com.appsflyer.AppsFlyerConversionListener;
import com.appsflyer.AppsFlyerLib;
import com.genexus.android.core.externalapi.l;
import ha.q;
import java.util.ArrayList;
import java.util.Map;
import x3.v;

/* loaded from: classes.dex */
public final class AppsflyerModule implements t4.a {
    public static final int $stable = 0;
    private final String logTAG = "AppsflyerModule";
    private final AppsflyerModule$conversionDataListener$1 conversionDataListener = new AppsFlyerConversionListener() { // from class: com.alphasoluciones.appsflyereo.AppsflyerModule$conversionDataListener$1
        @Override // com.appsflyer.AppsFlyerConversionListener
        public void onAppOpenAttribution(Map<String, String> map) {
            if (map != null) {
                AppsflyerModule appsflyerModule = AppsflyerModule.this;
                ArrayList arrayList = new ArrayList(map.size());
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    arrayList.add(Integer.valueOf(Log.d(appsflyerModule.getLogTAG(), "onAppOpen_attribute: " + ((Object) entry.getKey()) + " = " + ((Object) entry.getValue()))));
                }
            }
        }

        @Override // com.appsflyer.AppsFlyerConversionListener
        public void onAttributionFailure(String str) {
            Log.e(AppsflyerModule.this.getLogTAG(), "error onAttributionFailure :  " + str);
        }

        @Override // com.appsflyer.AppsFlyerConversionListener
        public void onConversionDataFail(String str) {
            Log.e(AppsflyerModule.this.getLogTAG(), "error onAttributionFailure :  " + str);
        }

        @Override // com.appsflyer.AppsFlyerConversionListener
        public void onConversionDataSuccess(Map<String, Object> map) {
        }
    };

    public final String getLogTAG() {
        return this.logTAG;
    }

    @Override // t4.a
    public void initialize(Context context) {
        k.f(context, "context");
        l.a(new com.genexus.android.core.externalapi.k(AppsflyerEO.OBJECT_NAME, AppsflyerEO.class));
        String string = context.getString(R.string.af_devKey);
        k.e(string, "context.getString(R.string.af_devKey)");
        if (!v.d(string)) {
            Log.e("AppsflyerModule", "Failed to set up AppsFlyerLib, because 'DevKey' is missing in the configuration file!");
            return;
        }
        AppsFlyerLib.getInstance().init(string, this.conversionDataListener, context);
        AppsFlyerLib.getInstance().start(context);
        if (q.n(context.getString(R.string.af_debug), "ON", true)) {
            AppsFlyerLib.getInstance().setDebugLog(true);
        }
    }
}
