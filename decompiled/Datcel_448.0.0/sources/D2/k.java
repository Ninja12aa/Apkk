package D2;

import B2.q;
import B2.r;
import B2.t;
import J2.AbstractC0093u;
import J2.C0091s;
import J2.C0094v;
import J2.C0097y;
import J2.EnumC0090q;
import android.os.Bundle;
import android.util.Log;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Currency;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p7.C1073K;
import q2.I;
import q2.s;
import r2.AbstractC1194h;
import r2.AbstractC1198l;
import r2.C1196j;
import r2.C1200n;
import r2.EnumC1201o;
import x7.C1496e;
import y7.C1548d;

/* loaded from: classes.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    public static final Y6.f f1410a = new Y6.f(s.a());

    public static j a(String str, Bundle bundle, C1200n c1200n, JSONObject jSONObject, JSONObject jSONObject2) {
        if (str.equals("subs")) {
            Map map = C1200n.f15702b;
            String bool = Boolean.toString(jSONObject.optBoolean("autoRenewing", false));
            kotlin.jvm.internal.k.e(bool, "toString(\n              …      )\n                )");
            u2.i.b("fb_iap_subs_auto_renewing", bool, bundle, c1200n);
            String optString = jSONObject2.optString("subscriptionPeriod");
            kotlin.jvm.internal.k.e(optString, "skuDetailsJSON.optString…_IAP_SUBSCRIPTION_PERIOD)");
            u2.i.b("fb_iap_subs_period", optString, bundle, c1200n);
            String optString2 = jSONObject2.optString("freeTrialPeriod");
            kotlin.jvm.internal.k.e(optString2, "skuDetailsJSON.optString…GP_IAP_FREE_TRIAL_PERIOD)");
            u2.i.b("fb_free_trial_period", optString2, bundle, c1200n);
            String introductoryPriceCycles = jSONObject2.optString("introductoryPriceCycles");
            kotlin.jvm.internal.k.e(introductoryPriceCycles, "introductoryPriceCycles");
            if (introductoryPriceCycles.length() > 0) {
                u2.i.b("fb_intro_price_cycles", introductoryPriceCycles, bundle, c1200n);
            }
            String introductoryPricePeriod = jSONObject2.optString("introductoryPricePeriod");
            kotlin.jvm.internal.k.e(introductoryPricePeriod, "introductoryPricePeriod");
            if (introductoryPricePeriod.length() > 0) {
                u2.i.b("fb_intro_period", introductoryPricePeriod, bundle, c1200n);
            }
            String introductoryPriceAmountMicros = jSONObject2.optString("introductoryPriceAmountMicros");
            kotlin.jvm.internal.k.e(introductoryPriceAmountMicros, "introductoryPriceAmountMicros");
            if (introductoryPriceAmountMicros.length() > 0) {
                u2.i.b("fb_intro_price_amount_micros", introductoryPriceAmountMicros, bundle, c1200n);
            }
        }
        BigDecimal bigDecimal = new BigDecimal(jSONObject2.getLong("price_amount_micros") / 1000000.0d);
        Currency currency = Currency.getInstance(jSONObject2.getString("price_currency_code"));
        kotlin.jvm.internal.k.e(currency, "getInstance(skuDetailsJS…RICE_CURRENCY_CODE_V2V4))");
        return new j(bigDecimal, currency, bundle, c1200n);
    }

    public static ArrayList b(String str, Bundle bundle, C1200n c1200n, JSONObject jSONObject) {
        if (!str.equals("subs")) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("oneTimePurchaseOfferDetails");
            if (jSONObject2 == null) {
                return null;
            }
            BigDecimal bigDecimal = new BigDecimal(jSONObject2.getLong("priceAmountMicros") / 1000000.0d);
            Currency currency = Currency.getInstance(jSONObject2.getString("priceCurrencyCode"));
            kotlin.jvm.internal.k.e(currency, "getInstance(oneTimePurch…RICE_CURRENCY_CODE_V5V7))");
            return new ArrayList(new C1548d(new j[]{new j(bigDecimal, currency, bundle, c1200n)}, true));
        }
        ArrayList arrayList = new ArrayList();
        String str2 = "subscriptionOfferDetails";
        JSONArray jSONArray = jSONObject.getJSONArray("subscriptionOfferDetails");
        if (jSONArray == null) {
            return null;
        }
        int i9 = 0;
        for (int length = jSONArray.length(); i9 < length; length = length) {
            JSONObject jSONObject3 = jSONObject.getJSONArray(str2).getJSONObject(i9);
            if (jSONObject3 == null) {
                return null;
            }
            Bundle bundle2 = new Bundle(bundle);
            C1200n c1200n2 = new C1200n();
            LinkedHashMap linkedHashMap = c1200n.f15703a;
            for (EnumC1201o enumC1201o : linkedHashMap.keySet()) {
                Map map = (Map) linkedHashMap.get(enumC1201o);
                if (map != null) {
                    for (String str3 : map.keySet()) {
                        String str4 = str2;
                        Object obj = map.get(str3);
                        if (obj != null) {
                            c1200n2.a(enumC1201o, str3, obj);
                        }
                        str2 = str4;
                    }
                }
            }
            String str5 = str2;
            String basePlanId = jSONObject3.getString("basePlanId");
            Map map2 = C1200n.f15702b;
            kotlin.jvm.internal.k.e(basePlanId, "basePlanId");
            u2.i.b("fb_iap_base_plan", basePlanId, bundle2, c1200n2);
            JSONObject jSONObject4 = jSONObject3.getJSONArray("pricingPhases").getJSONObject(r3.length() - 1);
            if (jSONObject4 == null) {
                return null;
            }
            String optString = jSONObject4.optString("billingPeriod");
            kotlin.jvm.internal.k.e(optString, "subscriptionJSON.optStri…IOD\n                    )");
            u2.i.b("fb_iap_subs_period", optString, bundle2, c1200n2);
            if (!jSONObject4.has("recurrenceMode") || jSONObject4.getInt("recurrenceMode") == 3) {
                u2.i.b("fb_iap_subs_auto_renewing", "false", bundle2, c1200n2);
            } else {
                u2.i.b("fb_iap_subs_auto_renewing", "true", bundle2, c1200n2);
            }
            BigDecimal bigDecimal2 = new BigDecimal(jSONObject4.getLong("priceAmountMicros") / 1000000.0d);
            Currency currency2 = Currency.getInstance(jSONObject4.getString("priceCurrencyCode"));
            kotlin.jvm.internal.k.e(currency2, "getInstance(subscription…RICE_CURRENCY_CODE_V5V7))");
            arrayList.add(new j(bigDecimal2, currency2, bundle2, c1200n2));
            i9++;
            str2 = str5;
        }
        return arrayList;
    }

    public static final boolean c() {
        C0094v b9 = C0097y.b(s.b());
        return b9 != null && I.c() && b9.f3631f;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x021e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0139 A[Catch: Exception -> 0x005a, JSONException -> 0x005d, TryCatch #10 {JSONException -> 0x005d, Exception -> 0x005a, blocks: (B:5:0x0028, B:15:0x0056, B:16:0x004d, B:21:0x0060, B:25:0x00f1, B:26:0x00f8, B:27:0x0100, B:29:0x0106, B:31:0x011e, B:33:0x0126, B:136:0x0139, B:138:0x0141, B:141:0x0149, B:146:0x00eb, B:143:0x00e7), top: B:4:0x0028, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00f1 A[Catch: Exception -> 0x005a, JSONException -> 0x005d, TryCatch #10 {JSONException -> 0x005d, Exception -> 0x005a, blocks: (B:5:0x0028, B:15:0x0056, B:16:0x004d, B:21:0x0060, B:25:0x00f1, B:26:0x00f8, B:27:0x0100, B:29:0x0106, B:31:0x011e, B:33:0x0126, B:136:0x0139, B:138:0x0141, B:141:0x0149, B:146:0x00eb, B:143:0x00e7), top: B:4:0x0028, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0106 A[Catch: Exception -> 0x005a, JSONException -> 0x005d, LOOP:0: B:27:0x0100->B:29:0x0106, LOOP_END, TryCatch #10 {JSONException -> 0x005d, Exception -> 0x005a, blocks: (B:5:0x0028, B:15:0x0056, B:16:0x004d, B:21:0x0060, B:25:0x00f1, B:26:0x00f8, B:27:0x0100, B:29:0x0106, B:31:0x011e, B:33:0x0126, B:136:0x0139, B:138:0x0141, B:141:0x0149, B:146:0x00eb, B:143:0x00e7), top: B:4:0x0028, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0126 A[Catch: Exception -> 0x005a, JSONException -> 0x005d, TryCatch #10 {JSONException -> 0x005d, Exception -> 0x005a, blocks: (B:5:0x0028, B:15:0x0056, B:16:0x004d, B:21:0x0060, B:25:0x00f1, B:26:0x00f8, B:27:0x0100, B:29:0x0106, B:31:0x011e, B:33:0x0126, B:136:0x0139, B:138:0x0141, B:141:0x0149, B:146:0x00eb, B:143:0x00e7), top: B:4:0x0028, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(String purchase, String skuDetails, boolean z8, int i9, boolean z9) {
        ArrayList<j> arrayList;
        String str;
        String str2;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        Bundle bundle;
        C1200n c1200n;
        String type;
        String str3;
        String str4;
        Bundle bundle2 = null;
        kotlin.jvm.internal.k.f(purchase, "purchase");
        kotlin.jvm.internal.k.f(skuDetails, "skuDetails");
        if (!c()) {
            return;
        }
        HashMap hashMap = new HashMap();
        try {
            jSONObject = new JSONObject(purchase);
            jSONObject2 = new JSONObject(skuDetails);
            bundle = new Bundle(1);
            c1200n = new C1200n();
            if (i9 != 0) {
                if (i9 == 1) {
                    str4 = "none";
                } else if (i9 == 2) {
                    str4 = "Android-GPBL-V1";
                } else if (i9 == 3) {
                    str4 = "Android-GPBL-V2-V4";
                } else {
                    if (i9 != 4) {
                        throw null;
                    }
                    str4 = "Android-GPBL-V5-V7";
                }
                u2.i.b("fb_iap_sdk_supported_library_versions", str4, bundle, c1200n);
            }
            String string = jSONObject.getString("productId");
            kotlin.jvm.internal.k.e(string, "purchaseJSON.getString(C…stants.GP_IAP_PRODUCT_ID)");
            u2.i.b("fb_iap_product_id", string, bundle, c1200n);
            String string2 = jSONObject.getString("productId");
            kotlin.jvm.internal.k.e(string2, "purchaseJSON.getString(C…stants.GP_IAP_PRODUCT_ID)");
            u2.i.b("fb_content_id", string2, bundle, c1200n);
            u2.i.b("android_dynamic_ads_content_id", "client_implicit", bundle, c1200n);
            String string3 = jSONObject.getString("purchaseTime");
            kotlin.jvm.internal.k.e(string3, "purchaseJSON.getString(C…nts.GP_IAP_PURCHASE_TIME)");
            u2.i.b("fb_iap_purchase_time", string3, bundle, c1200n);
            String string4 = jSONObject.getString("purchaseToken");
            kotlin.jvm.internal.k.e(string4, "purchaseJSON.getString(C…ts.GP_IAP_PURCHASE_TOKEN)");
            u2.i.b("fb_iap_purchase_token", string4, bundle, c1200n);
            String optString = jSONObject.optString("packageName");
            kotlin.jvm.internal.k.e(optString, "purchaseJSON.optString(C…ants.GP_IAP_PACKAGE_NAME)");
            u2.i.b("fb_iap_package_name", optString, bundle, c1200n);
            String optString2 = jSONObject2.optString("title");
            kotlin.jvm.internal.k.e(optString2, "skuDetailsJSON.optString(Constants.GP_IAP_TITLE)");
            u2.i.b("fb_iap_product_title", optString2, bundle, c1200n);
            String optString3 = jSONObject2.optString("description");
            kotlin.jvm.internal.k.e(optString3, "skuDetailsJSON.optString…tants.GP_IAP_DESCRIPTION)");
            u2.i.b("fb_iap_product_description", optString3, bundle, c1200n);
            type = jSONObject2.optString("type");
            kotlin.jvm.internal.k.e(type, "type");
            u2.i.b("fb_iap_product_type", type, bundle, c1200n);
            t tVar = t.f405a;
        } catch (JSONException e9) {
            Log.e("D2.k", "Error parsing in-app purchase/subscription data.", e9);
        } catch (Exception e10) {
            Log.e("D2.k", "Failed to get purchase logging parameters,", e10);
        }
        if (!O2.a.b(t.class)) {
            try {
                str3 = t.f408d;
            } catch (Throwable th) {
                O2.a.a(th, t.class);
            }
            if (str3 != null) {
                Map map = C1200n.f15702b;
                u2.i.b("fb_iap_client_library_version", str3, bundle, c1200n);
            }
            for (Map.Entry entry : hashMap.entrySet()) {
                String str5 = (String) entry.getKey();
                String str6 = (String) entry.getValue();
                Map map2 = C1200n.f15702b;
                u2.i.b(str5, str6, bundle, c1200n);
            }
            if (jSONObject2.has("price_amount_micros")) {
                if (jSONObject2.has("subscriptionOfferDetails") || jSONObject2.has("oneTimePurchaseOfferDetails")) {
                    arrayList = b(type, bundle, c1200n, jSONObject2);
                }
                arrayList = null;
            } else {
                arrayList = new ArrayList(new C1548d(new j[]{a(type, bundle, c1200n, jSONObject, jSONObject2)}, true));
            }
            if (arrayList == null && !arrayList.isEmpty()) {
                if (z8 || !AbstractC0093u.b("app_events_if_auto_log_subs", s.b(), false)) {
                    str = !z9 ? "fb_mobile_purchase_restored" : "fb_mobile_purchase";
                } else if (z9) {
                    str = "SubscriptionRestore";
                } else {
                    r rVar = r.f398a;
                    if (!O2.a.b(rVar)) {
                        try {
                            String optString4 = new JSONObject(skuDetails).optString("freeTrialPeriod");
                            if (optString4 != null) {
                                if (optString4.length() > 0) {
                                    str = "StartTrial";
                                }
                            }
                        } catch (JSONException unused) {
                        } catch (Throwable th2) {
                            O2.a.a(th2, rVar);
                        }
                    }
                    str = "Subscribe";
                }
                str2 = str;
                if (!z8 && C0091s.b(EnumC0090q.AndroidManualImplicitSubsDedupe)) {
                    synchronized (k.class) {
                        try {
                            ArrayList arrayList2 = new ArrayList();
                            for (j jVar : arrayList) {
                                arrayList2.add(new B2.a(str2, jVar.f1406a.doubleValue(), jVar.f1407b));
                            }
                            long currentTimeMillis = System.currentTimeMillis();
                            ArrayList arrayList3 = new ArrayList(y7.i.L(arrayList));
                            for (j jVar2 : arrayList) {
                                arrayList3.add(new C1496e(jVar2.f1408c, jVar2.f1409d));
                            }
                            bundle2 = t.c(arrayList2, currentTimeMillis, true, arrayList3);
                        } finally {
                        }
                    }
                } else if (!z8 && C0091s.b(EnumC0090q.AndroidManualImplicitPurchaseDedupe)) {
                    synchronized (k.class) {
                        j jVar3 = (j) arrayList.get(0);
                        bundle2 = t.c(AbstractC1198l.m(new B2.a("fb_mobile_purchase", jVar3.f1406a.doubleValue(), jVar3.f1407b)), System.currentTimeMillis(), true, AbstractC1198l.m(new C1496e(jVar3.f1408c, jVar3.f1409d)));
                    }
                }
                List list = q.f394a;
                q.a(bundle2, ((j) arrayList.get(0)).f1408c, ((j) arrayList.get(0)).f1409d);
                if (str2.equals("fb_mobile_purchase")) {
                    Y6.f fVar = f1410a;
                    BigDecimal bigDecimal = ((j) arrayList.get(0)).f1406a;
                    Currency currency = ((j) arrayList.get(0)).f1407b;
                    Bundle bundle3 = ((j) arrayList.get(0)).f1408c;
                    C1200n c1200n2 = ((j) arrayList.get(0)).f1409d;
                    fVar.getClass();
                    s sVar = s.f15565a;
                    if (I.c()) {
                        C1196j c1196j = (C1196j) fVar.f8065b;
                        c1196j.getClass();
                        if (O2.a.b(c1196j)) {
                            return;
                        }
                        try {
                            bundle3.putString("fb_currency", currency.getCurrencyCode());
                            c1196j.e(str2, Double.valueOf(bigDecimal.doubleValue()), bundle3, true, d.b(), c1200n2);
                            return;
                        } catch (Throwable th3) {
                            O2.a.a(th3, c1196j);
                            return;
                        }
                    }
                    return;
                }
                Y6.f fVar2 = f1410a;
                BigDecimal bigDecimal2 = ((j) arrayList.get(0)).f1406a;
                Currency currency2 = ((j) arrayList.get(0)).f1407b;
                Bundle bundle4 = ((j) arrayList.get(0)).f1408c;
                C1200n c1200n3 = ((j) arrayList.get(0)).f1409d;
                fVar2.getClass();
                s sVar2 = s.f15565a;
                if (I.c()) {
                    C1196j c1196j2 = (C1196j) fVar2.f8065b;
                    c1196j2.getClass();
                    if (O2.a.b(c1196j2)) {
                        return;
                    }
                    try {
                        if (O2.a.b(c1196j2)) {
                            return;
                        }
                        try {
                            bundle4.putString("fb_currency", currency2.getCurrencyCode());
                            c1196j2.e("fb_mobile_purchase", Double.valueOf(bigDecimal2.doubleValue()), bundle4, true, d.b(), c1200n3);
                            if (C1073K.o() != 2) {
                                AbstractC1194h.c(6);
                                return;
                            }
                            return;
                        } catch (Throwable th4) {
                            O2.a.a(th4, c1196j2);
                            return;
                        }
                    } catch (Throwable th5) {
                        O2.a.a(th5, c1196j2);
                        return;
                    }
                }
                return;
            }
            return;
        }
        str3 = null;
        if (str3 != null) {
        }
        while (r0.hasNext()) {
        }
        if (jSONObject2.has("price_amount_micros")) {
        }
        if (arrayList == null) {
            return;
        }
        if (z8) {
        }
        if (!z9) {
        }
        str2 = str;
        if (!z8) {
        }
        if (!z8) {
            synchronized (k.class) {
            }
        }
        List list2 = q.f394a;
        q.a(bundle2, ((j) arrayList.get(0)).f1408c, ((j) arrayList.get(0)).f1409d);
        if (str2.equals("fb_mobile_purchase")) {
        }
    }
}
