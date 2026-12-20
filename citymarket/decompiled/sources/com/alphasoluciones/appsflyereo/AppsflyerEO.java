package com.alphasoluciones.appsflyereo;

import aa.g;
import aa.k;
import android.util.Log;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.genexus.android.core.externalapi.h;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import o9.o;
import r3.f;
import x2.m;
import x2.n0;

/* loaded from: classes.dex */
public final class AppsflyerEO extends h {
    private static final String EVENT_LOG_EVENT_COMPLETION = "onCompletionHandler";
    private static final String EVENT_LOG_EVENT_CUSTOM_COMPLETION = "onCompletionHandler";
    private static final String LOG_TAG = "AppsflyerEOAPI";
    private static final String METHOD_LOG_EVENT = "logEvent";
    private static final String METHOD_LOG_EVENT_CUSTOM = "logEventCustom";
    public static final String OBJECT_NAME = "AppsFlyerSDK.AppsFlyerApi";
    private static final String PROPERTY_AF_DEV_KEY = "AF_DEV_KEY";
    private static final String PROPERTY_APP_ID = "APP_ID";
    private h.d getDevKey;
    private final h.d mLogEvent;
    private final h.d mLogEventCustom;
    private h.d setDevKey;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public static final class AFRequestListener implements AppsFlyerRequestListener {
        public static final int $stable = 0;
        private final String eventName;

        public AFRequestListener(String str) {
            k.f(str, "eventName");
            this.eventName = str;
        }

        @Override // com.appsflyer.attribution.AppsFlyerRequestListener
        public void onError(int i10, String str) {
            k.f(str, "errorDesc");
            AppsflyerEO.Companion.fireEvent(this.eventName, Integer.valueOf(i10), str);
        }

        @Override // com.appsflyer.attribution.AppsFlyerRequestListener
        public void onSuccess() {
            String str = this.eventName + ": Sent successfully.";
            Log.i(AppsflyerEO.LOG_TAG, str);
            AppsflyerEO.Companion.fireEvent(this.eventName, 0, str);
        }
    }

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        public final void fireEvent(String str, Object... objArr) {
            List l10;
            k.f(str, "eventName");
            k.f(objArr, "eventArgs");
            n0 n0Var = new n0(AppsflyerEO.OBJECT_NAME, str);
            l10 = o.l(Arrays.copyOf(objArr, objArr.length));
            n0Var.c(l10);
        }
    }

    public AppsflyerEO(m mVar) {
        super(mVar);
        h.d dVar = new h.d() { // from class: com.alphasoluciones.appsflyereo.a
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m mLogEvent$lambda$0;
                mLogEvent$lambda$0 = AppsflyerEO.mLogEvent$lambda$0(AppsflyerEO.this, list);
                return mLogEvent$lambda$0;
            }
        };
        this.mLogEvent = dVar;
        h.d dVar2 = new h.d() { // from class: com.alphasoluciones.appsflyereo.b
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m mLogEventCustom$lambda$1;
                mLogEventCustom$lambda$1 = AppsflyerEO.mLogEventCustom$lambda$1(AppsflyerEO.this, list);
                return mLogEventCustom$lambda$1;
            }
        };
        this.mLogEventCustom = dVar2;
        this.getDevKey = new h.d() { // from class: com.alphasoluciones.appsflyereo.c
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m devKey$lambda$2;
                devKey$lambda$2 = AppsflyerEO.getDevKey$lambda$2(list);
                return devKey$lambda$2;
            }
        };
        h.d dVar3 = new h.d() { // from class: com.alphasoluciones.appsflyereo.d
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m devKey$lambda$3;
                devKey$lambda$3 = AppsflyerEO.setDevKey$lambda$3(list);
                return devKey$lambda$3;
            }
        };
        this.setDevKey = dVar3;
        addPropertyHandler(PROPERTY_AF_DEV_KEY, this.getDevKey, dVar3);
        addPropertyHandler(PROPERTY_APP_ID, this.getDevKey, this.setDevKey);
        addMethodHandler(METHOD_LOG_EVENT, 2, dVar);
        addMethodHandler(METHOD_LOG_EVENT_CUSTOM, 2, dVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.genexus.android.core.externalapi.m getDevKey$lambda$2(List list) {
        return com.genexus.android.core.externalapi.m.f7135e.i(AFSingleton.INSTANCE.getAF_DEV_KEY());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.genexus.android.core.externalapi.m mLogEvent$lambda$0(AppsflyerEO appsflyerEO, List list) {
        k.f(appsflyerEO, "this$0");
        String obj = list.get(0).toString();
        f fVar = (f) list.get(1);
        Log.d(LOG_TAG, "eventData: " + fVar);
        appsflyerEO.sendAFLogEvent("onCompletionHandler", obj, fVar);
        return com.genexus.android.core.externalapi.m.f7136f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.genexus.android.core.externalapi.m mLogEventCustom$lambda$1(AppsflyerEO appsflyerEO, List list) {
        k.f(appsflyerEO, "this$0");
        String obj = list.get(0).toString();
        f fVar = (f) list.get(1);
        Log.d(LOG_TAG, "eventData: " + fVar);
        appsflyerEO.sendAFLogEvent("onCompletionHandler", obj, fVar);
        return com.genexus.android.core.externalapi.m.f7136f;
    }

    private final boolean sendAFLogEvent(String str, String str2, f fVar) {
        if (str2 == null || str2.length() == 0) {
            Companion.fireEvent(str, Boolean.FALSE, "eventName is empty");
            return false;
        }
        if (fVar == null || fVar.isEmpty()) {
            Companion.fireEvent(str, Boolean.FALSE, "event values are empty");
            return false;
        }
        HashMap hashMap = new HashMap();
        Log.d(LOG_TAG, "eventParameters: " + fVar);
        Iterator<E> it = fVar.iterator();
        while (it.hasNext()) {
            r3.b bVar = (r3.b) it.next();
            Log.d(LOG_TAG, "parameter: " + bVar);
            Object a10 = bVar != null ? bVar.a("parameterName") : null;
            k.d(a10, "null cannot be cast to non-null type kotlin.String");
            Object a11 = bVar.a("parameterValue");
            k.e(a11, "value");
            hashMap.put((String) a10, a11);
        }
        AppsFlyerLib.getInstance().logEvent(getContext(), str2, hashMap, new AFRequestListener(str));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.genexus.android.core.externalapi.m setDevKey$lambda$3(List list) {
        AFSingleton.INSTANCE.setAF_DEV_KEY(list.get(0).toString());
        return com.genexus.android.core.externalapi.m.f7136f;
    }
}
