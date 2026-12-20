package Kb;

import com.appsflyer.AdRevenueScheme;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.medallia.digital.mobilesdk.S0;
import com.onesignal.user.internal.backend.SubscriptionObjectType;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p174kotlin.Metadata;
import p174kotlin.collections.H;
import p174kotlin.collections.I;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: JSONConverter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LKb/d;", "", "<init>", "()V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final d f4367a = new d();

    /* JADX INFO: compiled from: JSONConverter.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lorg/json/JSONObject;", "it", "LJb/h;", "invoke", "(Lorg/json/JSONObject;)LJb/h;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<JSONObject, Jb.h> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f4368a = new a();

        public a() {
            super(1);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x003a  */
        /* JADX WARN: Code duplicated, block: B:15:? A[RETURN, SYNTHETIC] */
        @Override // p174kotlin.jvm.functions.Function1
        public final Jb.h invoke(JSONObject jSONObject) throws JSONException {
            SubscriptionObjectType subscriptionObjectType;
            JSONObject it = jSONObject;
            Intrinsics.checkNotNullParameter(it, "it");
            SubscriptionObjectType.Companion companion = SubscriptionObjectType.INSTANCE;
            String type = it.getString(S0.f24292a);
            Intrinsics.checkNotNullExpressionValue(type, "getString(...)");
            companion.getClass();
            Intrinsics.checkNotNullParameter(type, "type");
            for (SubscriptionObjectType subscriptionObjectType2 : SubscriptionObjectType.values()) {
                if (p174kotlin.text.n.j(subscriptionObjectType2.getValue(), type, true)) {
                    subscriptionObjectType = subscriptionObjectType2;
                    if (subscriptionObjectType != null) {
                        return new Jb.h(it.getString("id"), subscriptionObjectType, p041c9.h.i("token", it), p041c9.h.d("enabled", it), p041c9.h.f("notification_types", it), p041c9.h.i("sdk", it), p041c9.h.i("device_model", it), p041c9.h.i("device_os", it), p041c9.h.d("rooted", it), p041c9.h.f(HiAnalyticsConstant.BI_KEY_NET_TYPE, it), p041c9.h.i("carrier", it), p041c9.h.i("app_version", it));
                    }
                    return null;
                }
            }
            subscriptionObjectType = null;
            if (subscriptionObjectType != null) {
                return new Jb.h(it.getString("id"), subscriptionObjectType, p041c9.h.i("token", it), p041c9.h.d("enabled", it), p041c9.h.f("notification_types", it), p041c9.h.i("sdk", it), p041c9.h.i("device_model", it), p041c9.h.i("device_os", it), p041c9.h.d("rooted", it), p041c9.h.f(HiAnalyticsConstant.BI_KEY_NET_TYPE, it), p041c9.h.i("carrier", it), p041c9.h.i("app_version", it));
            }
            return null;
        }
    }

    private d() {
    }

    @NotNull
    public static Jb.a a(@NotNull JSONObject jsonObject) throws JSONException {
        Map mapF;
        LinkedHashMap linkedHashMap;
        JSONObject jSONObjectG;
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        JSONObject jSONObjectG2 = p041c9.h.g("identity", jsonObject);
        if (jSONObjectG2 != null) {
            HashMap mapK = p041c9.h.k(jSONObjectG2);
            mapF = new LinkedHashMap(H.c(mapK.size()));
            for (Map.Entry entry : mapK.entrySet()) {
                mapF.put(entry.getKey(), String.valueOf(entry.getValue()));
            }
        } else {
            mapF = I.f();
        }
        JSONObject jSONObjectG3 = p041c9.h.g("properties", jsonObject);
        if (jSONObjectG3 == null || (jSONObjectG = p041c9.h.g("tags", jSONObjectG3)) == null) {
            linkedHashMap = null;
        } else {
            HashMap mapK2 = p041c9.h.k(jSONObjectG);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(H.c(mapK2.size()));
            for (Map.Entry entry2 : mapK2.entrySet()) {
                linkedHashMap2.put(entry2.getKey(), String.valueOf(entry2.getValue()));
            }
            linkedHashMap = linkedHashMap2;
        }
        Jb.f fVar = new Jb.f(linkedHashMap, jSONObjectG3 != null ? p041c9.h.i("language", jSONObjectG3) : null, jSONObjectG3 != null ? p041c9.h.i("timezone_id", jSONObjectG3) : null, jSONObjectG3 != null ? p041c9.h.i(AdRevenueScheme.COUNTRY, jSONObjectG3) : null, jSONObjectG3 != null ? p041c9.h.e("lat", jSONObjectG3) : null, jSONObjectG3 != null ? p041c9.h.e("long", jSONObjectG3) : null);
        a into = a.f4368a;
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        Intrinsics.checkNotNullParameter("subscriptions", Constants.NAME);
        Intrinsics.checkNotNullParameter(into, "into");
        ArrayList arrayList = new ArrayList();
        if (jsonObject.has("subscriptions")) {
            JSONArray jSONArray = jsonObject.getJSONArray("subscriptions");
            int length = jSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i10);
                Intrinsics.c(jSONObject);
                Object objInvoke = into.invoke(jSONObject);
                if (objInvoke != null) {
                    arrayList.add(objInvoke);
                }
            }
        }
        String strI = p041c9.h.i("ryw_token", jsonObject);
        return new Jb.a(mapF, fVar, arrayList, strI != null ? new p057d9.b(strI, p041c9.h.h("ryw_delay", jsonObject)) : null);
    }

    @NotNull
    public static JSONObject b(@NotNull Jb.f properties) throws JSONException {
        Intrinsics.checkNotNullParameter(properties, "properties");
        JSONObject jSONObject = new JSONObject();
        Map<String, String> map = properties.f3864a;
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter("tags", Constants.NAME);
        if (map != null) {
            p041c9.g expand = new p041c9.g(map);
            Intrinsics.checkNotNullParameter(jSONObject, "<this>");
            Intrinsics.checkNotNullParameter("tags", Constants.NAME);
            Intrinsics.checkNotNullParameter(expand, "expand");
            JSONObject jSONObject2 = new JSONObject();
            expand.invoke(jSONObject2);
            jSONObject.put("tags", jSONObject2);
        }
        p041c9.h.c(properties.f3865b, "language", jSONObject);
        p041c9.h.c(properties.f3866c, "timezone_id", jSONObject);
        p041c9.h.c(properties.f3868e, "lat", jSONObject);
        p041c9.h.c(properties.f3869f, "long", jSONObject);
        p041c9.h.c(properties.f3867d, AdRevenueScheme.COUNTRY, jSONObject);
        return jSONObject;
    }

    @NotNull
    public static JSONObject c(@NotNull Jb.h subscription) throws JSONException {
        Intrinsics.checkNotNullParameter(subscription, "subscription");
        JSONObject jSONObject = new JSONObject();
        p041c9.h.c(subscription.f3873a, "id", jSONObject);
        SubscriptionObjectType subscriptionObjectType = subscription.f3874b;
        p041c9.h.c(subscriptionObjectType != null ? subscriptionObjectType.getValue() : null, S0.f24292a, jSONObject);
        p041c9.h.c(subscription.f3875c, "token", jSONObject);
        p041c9.h.c(subscription.f3876d, "enabled", jSONObject);
        p041c9.h.c(subscription.f3877e, "notification_types", jSONObject);
        p041c9.h.c(subscription.f3878f, "sdk", jSONObject);
        p041c9.h.c(subscription.f3879g, "device_model", jSONObject);
        p041c9.h.c(subscription.f3880h, "device_os", jSONObject);
        p041c9.h.c(subscription.f3881i, "rooted", jSONObject);
        p041c9.h.c(subscription.f3882j, HiAnalyticsConstant.BI_KEY_NET_TYPE, jSONObject);
        p041c9.h.c(subscription.f3883k, "carrier", jSONObject);
        p041c9.h.c(subscription.f3884l, "app_version", jSONObject);
        return jSONObject;
    }
}
