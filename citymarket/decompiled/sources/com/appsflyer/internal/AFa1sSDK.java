package com.appsflyer.internal;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.appsflyer.AFLogger;
import com.appsflyer.deeplink.DeepLinkListener;
import com.appsflyer.internal.AFc1gSDK.AnonymousClass1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class AFa1sSDK {
    public static Intent AFKeystoreWrapper;
    private static AFa1sSDK AFLogger;
    public static String[] valueOf;
    static final List<String> values = new ArrayList();
    public String AFInAppEventParameterName;
    public DeepLinkListener AFInAppEventType;
    public List<List<String>> afInfoLog = new ArrayList();
    public Map<String, String> afRDLog;

    public static AFa1sSDK AFInAppEventType() {
        if (AFLogger == null) {
            AFLogger = new AFa1sSDK();
        }
        return AFLogger;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0076 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[LOOP:0: B:44:0x0048->B:53:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean AFKeystoreWrapper(Intent intent, Context context, Map<String, Object> map) {
        String string;
        Uri valueOf2;
        Uri uri = null;
        Uri data = (intent == null || !"android.intent.action.VIEW".equals(intent.getAction())) ? null : intent.getData();
        Intent intent2 = AFKeystoreWrapper;
        Uri data2 = (intent2 == null || !"android.intent.action.VIEW".equals(intent2.getAction())) ? null : intent2.getData();
        if (intent == null) {
            AFLogger.afDebugLog("Could not extract deeplink from null intent");
        } else {
            Bundle extras = intent.getExtras();
            List<List<String>> list = this.afInfoLog;
            if (list != null && !list.isEmpty() && extras != null) {
                Iterator<List<String>> it = this.afInfoLog.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    List<String> next = it.next();
                    if (next != null) {
                        Iterator<String> it2 = next.iterator();
                        if (it2.hasNext() && (string = extras.getString(it2.next())) != null) {
                            valueOf2 = valueOf(string, it2);
                            if (valueOf2 == null) {
                                StringBuilder sb2 = new StringBuilder("Found deeplink in push payload at ");
                                sb2.append(next.toString());
                                AFLogger.afDebugLog(sb2.toString());
                                AFb1zSDK.AFInAppEventType(map).put("payloadKey", this.afInfoLog);
                                uri = valueOf2;
                                break;
                            }
                        }
                    }
                    valueOf2 = null;
                    if (valueOf2 == null) {
                    }
                }
            }
        }
        if (data != null) {
            if (!intent.hasExtra("af_consumed")) {
                intent.putExtra("af_consumed", System.currentTimeMillis());
                valueOf(context, map, data);
                return true;
            }
            StringBuilder sb3 = new StringBuilder("skipping re-use of previously consumed deep link: ");
            sb3.append(data.toString());
            sb3.append(" w/af_consumed");
            AFLogger.afInfoLog(sb3.toString());
            return false;
        }
        if (data2 != null) {
            if (!AFKeystoreWrapper.hasExtra("af_consumed")) {
                AFKeystoreWrapper.putExtra("af_consumed", System.currentTimeMillis());
                valueOf(context, map, data2);
                return true;
            }
            StringBuilder sb4 = new StringBuilder("skipping re-use of previously consumed trampoline deep link: ");
            sb4.append(data2.toString());
            sb4.append(" w/af_consumed");
            AFLogger.afInfoLog(sb4.toString());
            return false;
        }
        if (uri == null) {
            AFLogger.afDebugLog("No deep link detected");
            return false;
        }
        if (!intent.hasExtra("af_consumed")) {
            intent.putExtra("af_consumed", System.currentTimeMillis());
            valueOf(context, map, uri);
            return true;
        }
        StringBuilder sb5 = new StringBuilder("skipping re-use of previously consumed deep link from push: ");
        sb5.append(uri.toString());
        sb5.append(" w/af_consumed");
        AFLogger.afInfoLog(sb5.toString());
        return false;
    }

    private Uri valueOf(Object obj, Iterator<String> it) {
        while (obj != JSONObject.NULL) {
            if (!it.hasNext()) {
                Uri parse = Uri.parse(obj.toString());
                if (parse == null || parse.getScheme() == null || parse.getHost() == null) {
                    return null;
                }
                return parse;
            }
            try {
                obj = new JSONObject(obj.toString()).get(it.next());
            } catch (JSONException e10) {
                AFLogger.afErrorLogForExcManagerOnly("recursiveSearch error", e10);
                return null;
            }
        }
        return null;
    }

    static Uri values(Intent intent) {
        if (intent == null || !"android.intent.action.VIEW".equals(intent.getAction())) {
            return null;
        }
        return intent.getData();
    }

    static void valueOf(Context context, Map<String, Object> map, Uri uri) {
        AFd1sSDK aFd1sSDK = new AFd1sSDK(context, map, uri, values);
        AFb1zSDK.AFInAppEventType().valueOf(context);
        AFc1gSDK afDebugLog = AFb1zSDK.AFInAppEventType().valueOf().afDebugLog();
        afDebugLog.valueOf.execute(afDebugLog.new AnonymousClass1(aFd1sSDK));
        AFKeystoreWrapper = null;
    }

    final void AFInAppEventType(Map<String, Object> map, Intent intent, Context context) {
        AFb1zSDK.AFInAppEventType().valueOf(context);
        AFb1aSDK valueOf2 = AFb1zSDK.AFInAppEventType().valueOf();
        AFd1mSDK afInfoLog = valueOf2.afInfoLog();
        if (!AFKeystoreWrapper(intent, context, map) && this.AFInAppEventType != null && valueOf2.values().valueOf.AFInAppEventType("appsFlyerCount") == 0 && !afInfoLog.values("ddl_sent")) {
            AFb1mSDK aFb1mSDK = new AFb1mSDK(context, valueOf2);
            AFc1gSDK afDebugLog = valueOf2.afDebugLog();
            afDebugLog.valueOf.execute(afDebugLog.new AnonymousClass1(new AFd1tSDK(aFb1mSDK)));
        }
        afInfoLog.AFInAppEventParameterName("ddl_sent", true);
    }
}
