package com.appsflyer.internal;

import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageItemInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import com.appsflyer.AFLogger;
import com.appsflyer.internal.AFe1dSDK;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Map;

/* loaded from: classes.dex */
public final class AFe1bSDK extends AFe1dSDK {
    private final AFb1aSDK AFInAppEventType;
    final ProviderInfo values;

    public AFe1bSDK(ProviderInfo providerInfo, Runnable runnable, AFb1aSDK aFb1aSDK) {
        super("af_referrer", providerInfo.authority, runnable);
        this.AFInAppEventType = aFb1aSDK;
        this.values = providerInfo;
    }

    @Override // com.appsflyer.internal.AFe1dSDK
    public final void AFInAppEventType(final Context context) {
        this.AFInAppEventType.AFKeystoreWrapper().execute(new Runnable() { // from class: com.appsflyer.internal.AFe1bSDK.4
            @Override // java.lang.Runnable
            public final void run() {
                Map<String, Object> map;
                String str;
                AFe1bSDK aFe1bSDK = AFe1bSDK.this;
                aFe1bSDK.afDebugLog = System.currentTimeMillis();
                aFe1bSDK.afErrorLog = AFe1dSDK.AFa1zSDK.STARTED;
                aFe1bSDK.addObserver(new AFe1dSDK.AnonymousClass2());
                StringBuilder sb2 = new StringBuilder("content://");
                sb2.append(AFe1bSDK.this.values.authority);
                sb2.append("/transaction_id");
                Uri parse = Uri.parse(sb2.toString());
                ContentResolver contentResolver = context.getContentResolver();
                StringBuilder sb3 = new StringBuilder("app_id=");
                sb3.append(context.getPackageName());
                Cursor query = contentResolver.query(parse, null, sb3.toString(), null, null);
                if (query != null) {
                    int columnIndex = query.getColumnIndex(FirebaseAnalytics.Param.TRANSACTION_ID);
                    if (columnIndex != -1) {
                        AFe1bSDK.this.AFKeystoreWrapper.put("response", "OK");
                        if (query.moveToFirst()) {
                            String string = query.getString(columnIndex);
                            query.close();
                            if (string != null && !string.isEmpty()) {
                                AFe1bSDK.this.AFKeystoreWrapper.put("referrer", string);
                            }
                        }
                        AFe1bSDK aFe1bSDK2 = AFe1bSDK.this;
                        aFe1bSDK2.AFKeystoreWrapper.put("api_ver", Long.valueOf(AFb1wSDK.values(context, ((PackageItemInfo) aFe1bSDK2.values).packageName)));
                        AFe1bSDK aFe1bSDK3 = AFe1bSDK.this;
                        aFe1bSDK3.AFKeystoreWrapper.put("api_ver_name", AFb1wSDK.AFInAppEventType(context, ((PackageItemInfo) aFe1bSDK3.values).packageName));
                        AFe1bSDK.this.values();
                    }
                    AFLogger.afWarnLog("[Preinstall]: Wrong column name");
                    map = AFe1bSDK.this.AFKeystoreWrapper;
                    str = "FEATURE_NOT_SUPPORTED";
                } else {
                    AFLogger.afWarnLog("[Preinstall]: ContentProvider query failed, got null Cursor");
                    map = AFe1bSDK.this.AFKeystoreWrapper;
                    str = "SERVICE_UNAVAILABLE";
                }
                map.put("response", str);
                AFe1bSDK aFe1bSDK22 = AFe1bSDK.this;
                aFe1bSDK22.AFKeystoreWrapper.put("api_ver", Long.valueOf(AFb1wSDK.values(context, ((PackageItemInfo) aFe1bSDK22.values).packageName)));
                AFe1bSDK aFe1bSDK32 = AFe1bSDK.this;
                aFe1bSDK32.AFKeystoreWrapper.put("api_ver_name", AFb1wSDK.AFInAppEventType(context, ((PackageItemInfo) aFe1bSDK32.values).packageName));
                AFe1bSDK.this.values();
            }
        });
    }
}
