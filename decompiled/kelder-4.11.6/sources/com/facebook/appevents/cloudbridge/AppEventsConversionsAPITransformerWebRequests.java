package com.facebook.appevents.cloudbridge;

import F4.h;
import F4.o;
import G4.k;
import G4.s;
import G4.v;
import H1.F;
import N1.A;
import N1.K;
import R4.p;
import X2.C;
import X4.c;
import com.facebook.appevents.b;
import com.google.firebase.messaging.Constants;
import com.google.firebase.perf.FirebasePerformance;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.y;
import org.json.JSONArray;
import org.json.JSONObject;
import x1.W;

/* loaded from: classes.dex */
public final class AppEventsConversionsAPITransformerWebRequests {
    public static final int MAX_CACHED_TRANSFORMED_EVENTS = 1000;
    private static final int MAX_PROCESSED_TRANSFORMED_EVENTS = 10;
    public static final int MAX_RETRY_COUNT = 5;
    private static final String TAG = "CAPITransformerWebRequests";
    private static final int TIMEOUT_INTERVAL = 60000;
    public static CloudBridgeCredentials credentials;
    private static int currentRetryCount;
    public static List<Map<String, Object>> transformedEvents;
    public static final AppEventsConversionsAPITransformerWebRequests INSTANCE = new AppEventsConversionsAPITransformerWebRequests();
    private static final HashSet<Integer> ACCEPTABLE_HTTP_RESPONSE = C.a(200, 202);
    private static final HashSet<Integer> RETRY_EVENTS_HTTP_RESPONSE = C.a(503, 504, 429);

    public static final class CloudBridgeCredentials {
        private final String accessKey;
        private final String cloudBridgeURL;
        private final String datasetID;

        public CloudBridgeCredentials(String datasetID, String cloudBridgeURL, String accessKey) {
            l.f(datasetID, "datasetID");
            l.f(cloudBridgeURL, "cloudBridgeURL");
            l.f(accessKey, "accessKey");
            this.datasetID = datasetID;
            this.cloudBridgeURL = cloudBridgeURL;
            this.accessKey = accessKey;
        }

        public static /* synthetic */ CloudBridgeCredentials copy$default(CloudBridgeCredentials cloudBridgeCredentials, String str, String str2, String str3, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                str = cloudBridgeCredentials.datasetID;
            }
            if ((i5 & 2) != 0) {
                str2 = cloudBridgeCredentials.cloudBridgeURL;
            }
            if ((i5 & 4) != 0) {
                str3 = cloudBridgeCredentials.accessKey;
            }
            return cloudBridgeCredentials.copy(str, str2, str3);
        }

        public final String component1() {
            return this.datasetID;
        }

        public final String component2() {
            return this.cloudBridgeURL;
        }

        public final String component3() {
            return this.accessKey;
        }

        public final CloudBridgeCredentials copy(String datasetID, String cloudBridgeURL, String accessKey) {
            l.f(datasetID, "datasetID");
            l.f(cloudBridgeURL, "cloudBridgeURL");
            l.f(accessKey, "accessKey");
            return new CloudBridgeCredentials(datasetID, cloudBridgeURL, accessKey);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CloudBridgeCredentials)) {
                return false;
            }
            CloudBridgeCredentials cloudBridgeCredentials = (CloudBridgeCredentials) obj;
            return l.a(this.datasetID, cloudBridgeCredentials.datasetID) && l.a(this.cloudBridgeURL, cloudBridgeCredentials.cloudBridgeURL) && l.a(this.accessKey, cloudBridgeCredentials.accessKey);
        }

        public final String getAccessKey() {
            return this.accessKey;
        }

        public final String getCloudBridgeURL() {
            return this.cloudBridgeURL;
        }

        public final String getDatasetID() {
            return this.datasetID;
        }

        public int hashCode() {
            return this.accessKey.hashCode() + W.a(this.datasetID.hashCode() * 31, this.cloudBridgeURL, 31);
        }

        public String toString() {
            return "CloudBridgeCredentials(datasetID=" + this.datasetID + ", cloudBridgeURL=" + this.cloudBridgeURL + ", accessKey=" + this.accessKey + ')';
        }
    }

    private AppEventsConversionsAPITransformerWebRequests() {
    }

    public static final void configure(String datasetID, String url, String accessKey) {
        l.f(datasetID, "datasetID");
        l.f(url, "url");
        l.f(accessKey, "accessKey");
        AppEventsConversionsAPITransformerWebRequests appEventsConversionsAPITransformerWebRequests = INSTANCE;
        appEventsConversionsAPITransformerWebRequests.setCredentials$facebook_core_release(new CloudBridgeCredentials(datasetID, url, accessKey));
        appEventsConversionsAPITransformerWebRequests.setTransformedEvents$facebook_core_release(new ArrayList());
    }

    public static final String getCredentials() {
        try {
            CloudBridgeCredentials credentials$facebook_core_release = INSTANCE.getCredentials$facebook_core_release();
            if (credentials$facebook_core_release != null) {
                return credentials$facebook_core_release.toString();
            }
            return null;
        } catch (o unused) {
            return null;
        }
    }

    public static /* synthetic */ void handleError$facebook_core_release$default(AppEventsConversionsAPITransformerWebRequests appEventsConversionsAPITransformerWebRequests, Integer num, List list, int i5, int i6, Object obj) {
        if ((i6 & 4) != 0) {
            i5 = 5;
        }
        appEventsConversionsAPITransformerWebRequests.handleError$facebook_core_release(num, list, i5);
    }

    public static /* synthetic */ void makeHttpRequest$facebook_core_release$default(AppEventsConversionsAPITransformerWebRequests appEventsConversionsAPITransformerWebRequests, String str, String str2, String str3, Map map, int i5, p pVar, int i6, Object obj) {
        if ((i6 & 16) != 0) {
            i5 = TIMEOUT_INTERVAL;
        }
        appEventsConversionsAPITransformerWebRequests.makeHttpRequest$facebook_core_release(str, str2, str3, map, i5, pVar);
    }

    private final List<Map<String, Object>> transformAppEventRequestForCAPIG(F f6) {
        JSONObject jSONObject = f6.f1839c;
        if (jSONObject == null) {
            return null;
        }
        LinkedHashMap i5 = v.i(K.g(jSONObject));
        String str = f6.f1841e;
        l.d(str, "null cannot be cast to non-null type kotlin.Any");
        i5.put("custom_events", str);
        StringBuilder sb = new StringBuilder();
        for (String str2 : i5.keySet()) {
            sb.append(str2);
            sb.append(" : ");
            sb.append(i5.get(str2));
            sb.append(System.getProperty("line.separator"));
        }
        L3.a aVar = A.f2570c;
        L3.a.r(H1.K.f1863U, TAG, "\nGraph Request data: \n\n%s \n\n", sb);
        return AppEventsConversionsAPITransformer.INSTANCE.conversionsAPICompatibleEvent$facebook_core_release(i5);
    }

    public static final void transformGraphRequestAndSendToCAPIGEndPoint(F request) {
        l.f(request, "request");
        K.H(new b(2, request));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void transformGraphRequestAndSendToCAPIGEndPoint$lambda$0(F request) {
        l.f(request, "$request");
        String str = request.f1838b;
        List m6 = str != null ? a5.o.m(str, new String[]{"/"}, 0, 6) : null;
        H1.K k6 = H1.K.f1864V;
        if (m6 == null || m6.size() != 2) {
            L3.a aVar = A.f2570c;
            L3.a.r(k6, TAG, "\n GraphPathComponents Error when logging: \n%s", request);
            return;
        }
        try {
            AppEventsConversionsAPITransformerWebRequests appEventsConversionsAPITransformerWebRequests = INSTANCE;
            String str2 = appEventsConversionsAPITransformerWebRequests.getCredentials$facebook_core_release().getCloudBridgeURL() + "/capi/" + appEventsConversionsAPITransformerWebRequests.getCredentials$facebook_core_release().getDatasetID() + "/events";
            List<Map<String, Object>> transformAppEventRequestForCAPIG = appEventsConversionsAPITransformerWebRequests.transformAppEventRequestForCAPIG(request);
            if (transformAppEventRequestForCAPIG == null) {
                return;
            }
            appEventsConversionsAPITransformerWebRequests.appendEvents$facebook_core_release(transformAppEventRequestForCAPIG);
            int min = Math.min(appEventsConversionsAPITransformerWebRequests.getTransformedEvents$facebook_core_release().size(), 10);
            List<Map<String, Object>> transformedEvents$facebook_core_release = appEventsConversionsAPITransformerWebRequests.getTransformedEvents$facebook_core_release();
            c cVar = new c(0, min - 1, 1);
            l.f(transformedEvents$facebook_core_release, "<this>");
            List t3 = cVar.isEmpty() ? s.f1729S : k.t(transformedEvents$facebook_core_release.subList(0, cVar.f4043T + 1));
            appEventsConversionsAPITransformerWebRequests.getTransformedEvents$facebook_core_release().subList(0, min).clear();
            JSONArray jSONArray = new JSONArray((Collection) t3);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(Constants.ScionAnalytics.MessageType.DATA_MESSAGE, jSONArray);
            linkedHashMap.put("accessKey", appEventsConversionsAPITransformerWebRequests.getCredentials$facebook_core_release().getAccessKey());
            appEventsConversionsAPITransformerWebRequests.makeHttpRequest$facebook_core_release(str2, FirebasePerformance.HttpMethod.POST, new JSONObject(linkedHashMap).toString(), v.d(new h("Content-Type", "application/json")), TIMEOUT_INTERVAL, new AppEventsConversionsAPITransformerWebRequests$transformGraphRequestAndSendToCAPIGEndPoint$1$1(t3));
        } catch (o e6) {
            L3.a aVar2 = A.f2570c;
            L3.a.r(k6, TAG, "\n Credentials not initialized Error when logging: \n%s", e6);
        }
    }

    public final void appendEvents$facebook_core_release(List<? extends Map<String, ? extends Object>> list) {
        if (list != null) {
            getTransformedEvents$facebook_core_release().addAll(list);
        }
        int max = Math.max(0, getTransformedEvents$facebook_core_release().size() - 1000);
        if (max > 0) {
            List<Map<String, Object>> l6 = k.l(getTransformedEvents$facebook_core_release(), max);
            if (!(l6 instanceof S4.a) || (l6 instanceof S4.b)) {
                setTransformedEvents$facebook_core_release(l6);
            } else {
                y.d(l6, "kotlin.collections.MutableList");
                throw null;
            }
        }
    }

    public final CloudBridgeCredentials getCredentials$facebook_core_release() {
        CloudBridgeCredentials cloudBridgeCredentials = credentials;
        if (cloudBridgeCredentials != null) {
            return cloudBridgeCredentials;
        }
        l.k("credentials");
        throw null;
    }

    public final int getCurrentRetryCount$facebook_core_release() {
        return currentRetryCount;
    }

    public final List<Map<String, Object>> getTransformedEvents$facebook_core_release() {
        List<Map<String, Object>> list = transformedEvents;
        if (list != null) {
            return list;
        }
        l.k("transformedEvents");
        throw null;
    }

    public final void handleError$facebook_core_release(Integer num, List<? extends Map<String, ? extends Object>> processedEvents, int i5) {
        l.f(processedEvents, "processedEvents");
        if (k.k(RETRY_EVENTS_HTTP_RESPONSE, num)) {
            if (currentRetryCount >= i5) {
                getTransformedEvents$facebook_core_release().clear();
                currentRetryCount = 0;
            } else {
                getTransformedEvents$facebook_core_release().addAll(0, processedEvents);
                currentRetryCount++;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00a7 A[Catch: IOException -> 0x004b, UnknownHostException -> 0x004e, TRY_LEAVE, TryCatch #4 {UnknownHostException -> 0x004e, IOException -> 0x004b, blocks: (B:3:0x0010, B:5:0x002b, B:7:0x0031, B:8:0x0035, B:10:0x003b, B:12:0x0051, B:14:0x005d, B:18:0x006d, B:20:0x00a7, B:26:0x00c1, B:33:0x00c7, B:34:0x00ca, B:36:0x00cb, B:38:0x00e9), top: B:2:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e9 A[Catch: IOException -> 0x004b, UnknownHostException -> 0x004e, TRY_LEAVE, TryCatch #4 {UnknownHostException -> 0x004e, IOException -> 0x004b, blocks: (B:3:0x0010, B:5:0x002b, B:7:0x0031, B:8:0x0035, B:10:0x003b, B:12:0x0051, B:14:0x005d, B:18:0x006d, B:20:0x00a7, B:26:0x00c1, B:33:0x00c7, B:34:0x00ca, B:36:0x00cb, B:38:0x00e9), top: B:2:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void makeHttpRequest$facebook_core_release(java.lang.String r6, java.lang.String r7, java.lang.String r8, java.util.Map<java.lang.String, java.lang.String> r9, int r10, R4.p r11) {
        /*
            Method dump skipped, instructions count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.appevents.cloudbridge.AppEventsConversionsAPITransformerWebRequests.makeHttpRequest$facebook_core_release(java.lang.String, java.lang.String, java.lang.String, java.util.Map, int, R4.p):void");
    }

    public final void setCredentials$facebook_core_release(CloudBridgeCredentials cloudBridgeCredentials) {
        l.f(cloudBridgeCredentials, "<set-?>");
        credentials = cloudBridgeCredentials;
    }

    public final void setCurrentRetryCount$facebook_core_release(int i5) {
        currentRetryCount = i5;
    }

    public final void setTransformedEvents$facebook_core_release(List<Map<String, Object>> list) {
        l.f(list, "<set-?>");
        transformedEvents = list;
    }
}
