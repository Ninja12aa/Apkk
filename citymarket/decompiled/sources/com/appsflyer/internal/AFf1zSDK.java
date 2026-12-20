package com.appsflyer.internal;

import android.content.Context;
import b7.a;
import com.appsflyer.AFLogger;
import com.appsflyer.internal.AFe1dSDK;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class AFf1zSDK extends AFe1hSDK {
    public AFf1zSDK(Runnable runnable) {
        super("store", "xiaomi", runnable);
    }

    private static boolean values(Context context) {
        if (!AFe1hSDK.AFKeystoreWrapper(context)) {
            return false;
        }
        try {
            a.b bVar = b7.a.f5258a;
            AFLogger.afDebugLog("Xiaomi Install Referrer is allowed");
            return true;
        } catch (ClassNotFoundException unused) {
            StringBuilder sb2 = new StringBuilder("Class ");
            sb2.append("com.miui.referrer.api.GetAppsReferrerClient");
            sb2.append(" not found");
            AFLogger.afRDLog(sb2.toString());
            return false;
        } catch (Throwable th) {
            AFLogger.afErrorLog("An error occurred while trying to access GetAppsReferrerClient", th);
            return false;
        }
    }

    @Override // com.appsflyer.internal.AFe1dSDK
    public final void AFInAppEventType(final Context context) {
        if (values(context)) {
            this.afDebugLog = System.currentTimeMillis();
            this.afErrorLog = AFe1dSDK.AFa1zSDK.STARTED;
            addObserver(new AFe1dSDK.AnonymousClass2());
            final b7.a a10 = b7.a.f5258a.a(context).a();
            a10.d(new b7.d() { // from class: com.appsflyer.internal.AFf1zSDK.1
                @Override // b7.d
                public final void onGetAppsReferrerSetupFinished(int i10) {
                    Map<String, Object> map;
                    String str;
                    String obj;
                    AFf1zSDK.this.AFKeystoreWrapper.put("api_ver", Long.valueOf(AFb1wSDK.values(context, "com.xiaomi.mipicks")));
                    AFf1zSDK.this.AFKeystoreWrapper.put("api_ver_name", AFb1wSDK.AFInAppEventType(context, "com.xiaomi.mipicks"));
                    if (i10 != -1) {
                        if (i10 == 0) {
                            AFf1zSDK aFf1zSDK = AFf1zSDK.this;
                            b7.a aVar = a10;
                            aFf1zSDK.AFKeystoreWrapper.put("response", "OK");
                            try {
                                AFLogger.afDebugLog("XiaomiInstallReferrer connected");
                                if (aVar.c()) {
                                    b7.c b10 = aVar.b();
                                    String c10 = b10.c();
                                    if (c10 != null) {
                                        aFf1zSDK.AFKeystoreWrapper.put("referrer", c10);
                                    }
                                    aFf1zSDK.AFKeystoreWrapper.put("click_ts", Long.valueOf(b10.e()));
                                    aFf1zSDK.AFKeystoreWrapper.put("install_begin_ts", Long.valueOf(b10.a()));
                                    HashMap hashMap = new HashMap();
                                    hashMap.put("click_server_ts", Long.valueOf(b10.f()));
                                    hashMap.put("install_begin_server_ts", Long.valueOf(b10.b()));
                                    hashMap.put("install_version", b10.d());
                                    aFf1zSDK.AFKeystoreWrapper.put("xiaomi_custom", hashMap);
                                } else {
                                    AFLogger.afWarnLog("XiaomiReferrerClient: XiaomiInstallReferrer is not ready");
                                }
                            } catch (Throwable th) {
                                StringBuilder sb2 = new StringBuilder("Failed to get Xiaomi install referrer: ");
                                sb2.append(th.getMessage());
                                obj = sb2.toString();
                            }
                            AFLogger.afDebugLog("Xiaomi Install Referrer collected locally");
                            AFf1zSDK.this.values();
                            a10.a();
                        }
                        if (i10 == 1) {
                            AFf1zSDK.this.AFKeystoreWrapper.put("response", "SERVICE_UNAVAILABLE");
                            obj = "XiaomiInstallReferrer not supported";
                        } else if (i10 == 2) {
                            AFLogger.afWarnLog("XiaomiInstallReferrer FEATURE_NOT_SUPPORTED");
                            map = AFf1zSDK.this.AFKeystoreWrapper;
                            str = "FEATURE_NOT_SUPPORTED";
                        } else if (i10 == 3) {
                            AFLogger.afWarnLog("XiaomiInstallReferrer DEVELOPER_ERROR");
                            map = AFf1zSDK.this.AFKeystoreWrapper;
                            str = "DEVELOPER_ERROR";
                        } else if (i10 != 4) {
                            obj = "responseCode not found.";
                        } else {
                            AFLogger.afWarnLog("XiaomiInstallReferrer DEVELOPER_ERROR");
                            map = AFf1zSDK.this.AFKeystoreWrapper;
                            str = "PERMISSION_ERROR";
                        }
                        AFLogger.afWarnLog(obj);
                        AFLogger.afDebugLog("Xiaomi Install Referrer collected locally");
                        AFf1zSDK.this.values();
                        a10.a();
                    }
                    AFLogger.afWarnLog("XiaomiInstallReferrer SERVICE_DISCONNECTED");
                    map = AFf1zSDK.this.AFKeystoreWrapper;
                    str = "SERVICE_DISCONNECTED";
                    map.put("response", str);
                    AFLogger.afDebugLog("Xiaomi Install Referrer collected locally");
                    AFf1zSDK.this.values();
                    a10.a();
                }

                @Override // b7.d
                public final void onGetAppsServiceDisconnected() {
                }
            });
        }
    }
}
