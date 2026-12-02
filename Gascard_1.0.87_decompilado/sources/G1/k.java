package G1;

import E1.q;
import E1.t;
import E1.v;
import E1.w;
import M1.A;
import M1.AbstractC0152y;
import M1.C0150w;
import M1.D;
import M1.EnumC0147t;
import O2.AbstractC0233h8;
import O2.U7;
import android.os.Bundle;
import android.util.Log;
import io.flutter.plugins.googlemaps.r;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Currency;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import o4.C1501b;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import s5.C1678f;
import t1.J;
import t1.s;
import t5.AbstractC1730i;
import t5.AbstractC1731j;
import u1.AbstractC1773h;
import u1.C1776k;
import u1.C1783r;
import u1.EnumC1775j;
import u1.EnumC1780o;
import u1.EnumC1784s;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    public static final r f1075a = new r(s.a(), 16);

    public static j a(String str, Bundle bundle, C1783r c1783r, JSONObject jSONObject, JSONObject jSONObject2) {
        if (str.equals(w.SUBS.a())) {
            Map map = C1783r.f13464b;
            EnumC1784s enumC1784s = EnumC1784s.IAPParameters;
            String bool = Boolean.toString(jSONObject.optBoolean("autoRenewing", false));
            G5.i.e("toString(\n              …      )\n                )", bool);
            AbstractC0233h8.a(enumC1784s, "fb_iap_subs_auto_renewing", bool, bundle, c1783r);
            String optString = jSONObject2.optString("subscriptionPeriod");
            G5.i.e("skuDetailsJSON.optString…_IAP_SUBSCRIPTION_PERIOD)", optString);
            AbstractC0233h8.a(enumC1784s, "fb_iap_subs_period", optString, bundle, c1783r);
            String optString2 = jSONObject2.optString("freeTrialPeriod");
            G5.i.e("skuDetailsJSON.optString…GP_IAP_FREE_TRIAL_PERIOD)", optString2);
            AbstractC0233h8.a(enumC1784s, "fb_free_trial_period", optString2, bundle, c1783r);
            String optString3 = jSONObject2.optString("introductoryPriceCycles");
            G5.i.e("introductoryPriceCycles", optString3);
            if (optString3.length() > 0) {
                AbstractC0233h8.a(enumC1784s, "fb_intro_price_cycles", optString3, bundle, c1783r);
            }
            String optString4 = jSONObject2.optString("introductoryPricePeriod");
            G5.i.e("introductoryPricePeriod", optString4);
            if (optString4.length() > 0) {
                AbstractC0233h8.a(enumC1784s, "fb_intro_period", optString4, bundle, c1783r);
            }
            String optString5 = jSONObject2.optString("introductoryPriceAmountMicros");
            G5.i.e("introductoryPriceAmountMicros", optString5);
            if (optString5.length() > 0) {
                AbstractC0233h8.a(enumC1784s, "fb_intro_price_amount_micros", optString5, bundle, c1783r);
            }
        }
        BigDecimal bigDecimal = new BigDecimal(jSONObject2.getLong("price_amount_micros") / 1000000.0d);
        Currency currency = Currency.getInstance(jSONObject2.getString("price_currency_code"));
        G5.i.e("getInstance(skuDetailsJS…RICE_CURRENCY_CODE_V2V4))", currency);
        return new j(bigDecimal, currency, bundle, c1783r);
    }

    public static ArrayList b(String str, Bundle bundle, C1783r c1783r, JSONObject jSONObject) {
        if (str.equals(w.SUBS.a())) {
            ArrayList arrayList = new ArrayList();
            String str2 = "subscriptionOfferDetails";
            JSONArray jSONArray = jSONObject.getJSONArray("subscriptionOfferDetails");
            if (jSONArray != null) {
                int length = jSONArray.length();
                int i6 = 0;
                while (i6 < length) {
                    JSONObject jSONObject2 = jSONObject.getJSONArray(str2).getJSONObject(i6);
                    if (jSONObject2 != null) {
                        Bundle bundle2 = new Bundle(bundle);
                        C1783r c1783r2 = new C1783r();
                        LinkedHashMap linkedHashMap = c1783r.f13465a;
                        for (EnumC1784s enumC1784s : linkedHashMap.keySet()) {
                            Map map = (Map) linkedHashMap.get(enumC1784s);
                            if (map != null) {
                                for (String str3 : map.keySet()) {
                                    String str4 = str2;
                                    int i7 = length;
                                    Object obj = map.get(str3);
                                    if (obj != null) {
                                        c1783r2.a(enumC1784s, str3, obj);
                                    }
                                    str2 = str4;
                                    length = i7;
                                }
                            }
                        }
                        String str5 = str2;
                        int i8 = length;
                        String string = jSONObject2.getString("basePlanId");
                        Map map2 = C1783r.f13464b;
                        EnumC1784s enumC1784s2 = EnumC1784s.IAPParameters;
                        G5.i.e("basePlanId", string);
                        AbstractC0233h8.a(enumC1784s2, "fb_iap_base_plan", string, bundle2, c1783r2);
                        JSONObject jSONObject3 = jSONObject2.getJSONArray("pricingPhases").getJSONObject(r5.length() - 1);
                        if (jSONObject3 != null) {
                            String optString = jSONObject3.optString("billingPeriod");
                            G5.i.e("subscriptionJSON.optStri…IOD\n                    )", optString);
                            AbstractC0233h8.a(enumC1784s2, "fb_iap_subs_period", optString, bundle2, c1783r2);
                            if (jSONObject3.has("recurrenceMode") && jSONObject3.getInt("recurrenceMode") != 3) {
                                AbstractC0233h8.a(enumC1784s2, "fb_iap_subs_auto_renewing", "true", bundle2, c1783r2);
                            } else {
                                AbstractC0233h8.a(enumC1784s2, "fb_iap_subs_auto_renewing", "false", bundle2, c1783r2);
                            }
                            BigDecimal bigDecimal = new BigDecimal(jSONObject3.getLong("priceAmountMicros") / 1000000.0d);
                            Currency currency = Currency.getInstance(jSONObject3.getString("priceCurrencyCode"));
                            G5.i.e("getInstance(subscription…RICE_CURRENCY_CODE_V5V7))", currency);
                            arrayList.add(new j(bigDecimal, currency, bundle2, c1783r2));
                            i6++;
                            str2 = str5;
                            length = i8;
                        } else {
                            return null;
                        }
                    } else {
                        return null;
                    }
                }
                return arrayList;
            }
            return null;
        }
        JSONObject jSONObject4 = jSONObject.getJSONObject("oneTimePurchaseOfferDetails");
        if (jSONObject4 == null) {
            return null;
        }
        BigDecimal bigDecimal2 = new BigDecimal(jSONObject4.getLong("priceAmountMicros") / 1000000.0d);
        Currency currency2 = Currency.getInstance(jSONObject4.getString("priceCurrencyCode"));
        G5.i.e("getInstance(oneTimePurch…RICE_CURRENCY_CODE_V5V7))", currency2);
        return AbstractC1730i.e(new j(bigDecimal2, currency2, bundle, c1783r));
    }

    public static final boolean c() {
        A b6 = D.b(s.b());
        if (b6 != null && J.c() && b6.f1970f) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x020f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:124:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0126 A[Catch: Exception -> 0x0047, JSONException -> 0x004a, TryCatch #10 {JSONException -> 0x004a, Exception -> 0x0047, blocks: (B:5:0x0025, B:7:0x003b, B:8:0x004d, B:12:0x00e0, B:13:0x00e9, B:14:0x00f1, B:16:0x00f7, B:18:0x0111, B:20:0x0119, B:125:0x0126, B:127:0x012e, B:131:0x0139, B:136:0x00da), top: B:4:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00e0 A[Catch: Exception -> 0x0047, JSONException -> 0x004a, TryCatch #10 {JSONException -> 0x004a, Exception -> 0x0047, blocks: (B:5:0x0025, B:7:0x003b, B:8:0x004d, B:12:0x00e0, B:13:0x00e9, B:14:0x00f1, B:16:0x00f7, B:18:0x0111, B:20:0x0119, B:125:0x0126, B:127:0x012e, B:131:0x0139, B:136:0x00da), top: B:4:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00f7 A[Catch: Exception -> 0x0047, JSONException -> 0x004a, LOOP:0: B:14:0x00f1->B:16:0x00f7, LOOP_END, TryCatch #10 {JSONException -> 0x004a, Exception -> 0x0047, blocks: (B:5:0x0025, B:7:0x003b, B:8:0x004d, B:12:0x00e0, B:13:0x00e9, B:14:0x00f1, B:16:0x00f7, B:18:0x0111, B:20:0x0119, B:125:0x0126, B:127:0x012e, B:131:0x0139, B:136:0x00da), top: B:4:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0119 A[Catch: Exception -> 0x0047, JSONException -> 0x004a, TryCatch #10 {JSONException -> 0x004a, Exception -> 0x0047, blocks: (B:5:0x0025, B:7:0x003b, B:8:0x004d, B:12:0x00e0, B:13:0x00e9, B:14:0x00f1, B:16:0x00f7, B:18:0x0111, B:20:0x0119, B:125:0x0126, B:127:0x012e, B:131:0x0139, B:136:0x00da), top: B:4:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x02bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(String str, String str2, boolean z3, v vVar, boolean z4) {
        ArrayList<j> arrayList;
        String str3;
        String str4;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        Bundle bundle;
        C1783r c1783r;
        String optString;
        String str5;
        ArrayList b6;
        G5.i.f("purchase", str);
        G5.i.f("skuDetails", str2);
        if (c()) {
            HashMap hashMap = new HashMap();
            Bundle bundle2 = null;
            try {
                jSONObject = new JSONObject(str);
                jSONObject2 = new JSONObject(str2);
                bundle = new Bundle(1);
                c1783r = new C1783r();
                if (vVar != null) {
                    AbstractC0233h8.a(EnumC1784s.IAPParameters, "fb_iap_sdk_supported_library_versions", vVar.a(), bundle, c1783r);
                }
                EnumC1784s enumC1784s = EnumC1784s.IAPParameters;
                String string = jSONObject.getString("productId");
                G5.i.e("purchaseJSON.getString(C…stants.GP_IAP_PRODUCT_ID)", string);
                AbstractC0233h8.a(enumC1784s, "fb_iap_product_id", string, bundle, c1783r);
                String string2 = jSONObject.getString("productId");
                G5.i.e("purchaseJSON.getString(C…stants.GP_IAP_PRODUCT_ID)", string2);
                AbstractC0233h8.a(enumC1784s, "fb_content_id", string2, bundle, c1783r);
                AbstractC0233h8.a(enumC1784s, "android_dynamic_ads_content_id", "client_implicit", bundle, c1783r);
                String string3 = jSONObject.getString("purchaseTime");
                G5.i.e("purchaseJSON.getString(C…nts.GP_IAP_PURCHASE_TIME)", string3);
                AbstractC0233h8.a(enumC1784s, "fb_iap_purchase_time", string3, bundle, c1783r);
                String string4 = jSONObject.getString("purchaseToken");
                G5.i.e("purchaseJSON.getString(C…ts.GP_IAP_PURCHASE_TOKEN)", string4);
                AbstractC0233h8.a(enumC1784s, "fb_iap_purchase_token", string4, bundle, c1783r);
                String optString2 = jSONObject.optString("packageName");
                G5.i.e("purchaseJSON.optString(C…ants.GP_IAP_PACKAGE_NAME)", optString2);
                AbstractC0233h8.a(enumC1784s, "fb_iap_package_name", optString2, bundle, c1783r);
                String optString3 = jSONObject2.optString("title");
                G5.i.e("skuDetailsJSON.optString(Constants.GP_IAP_TITLE)", optString3);
                AbstractC0233h8.a(enumC1784s, "fb_iap_product_title", optString3, bundle, c1783r);
                String optString4 = jSONObject2.optString("description");
                G5.i.e("skuDetailsJSON.optString…tants.GP_IAP_DESCRIPTION)", optString4);
                AbstractC0233h8.a(enumC1784s, "fb_iap_product_description", optString4, bundle, c1783r);
                optString = jSONObject2.optString("type");
                G5.i.e("type", optString);
                AbstractC0233h8.a(enumC1784s, "fb_iap_product_type", optString, bundle, c1783r);
                t tVar = t.f882a;
            } catch (JSONException e5) {
                Log.e("G1.k", "Error parsing in-app purchase/subscription data.", e5);
                arrayList = null;
                if (arrayList != null) {
                }
            } catch (Exception e6) {
                Log.e("G1.k", "Failed to get purchase logging parameters,", e6);
                arrayList = null;
                if (arrayList != null) {
                }
            }
            if (!R1.a.b(t.class)) {
                try {
                    str5 = t.f885d;
                } catch (Throwable th) {
                    R1.a.a(th, t.class);
                }
                if (str5 != null) {
                    Map map = C1783r.f13464b;
                    AbstractC0233h8.a(EnumC1784s.IAPParameters, "fb_iap_client_library_version", str5, bundle, c1783r);
                }
                for (Map.Entry entry : hashMap.entrySet()) {
                    String str6 = (String) entry.getKey();
                    String str7 = (String) entry.getValue();
                    Map map2 = C1783r.f13464b;
                    AbstractC0233h8.a(EnumC1784s.IAPParameters, str6, str7, bundle, c1783r);
                }
                if (!jSONObject2.has("price_amount_micros")) {
                    b6 = AbstractC1730i.e(a(optString, bundle, c1783r, jSONObject, jSONObject2));
                } else {
                    if (!jSONObject2.has("subscriptionOfferDetails") && !jSONObject2.has("oneTimePurchaseOfferDetails")) {
                        b6 = null;
                    }
                    b6 = b(optString, bundle, c1783r, jSONObject2);
                }
                arrayList = b6;
                if (arrayList != null && !arrayList.isEmpty()) {
                    if (!z3 && AbstractC0152y.b("app_events_if_auto_log_subs", s.b(), false)) {
                        if (z4) {
                            str3 = "SubscriptionRestore";
                        } else {
                            q qVar = q.f874a;
                            if (!R1.a.b(qVar)) {
                                try {
                                    String optString5 = new JSONObject(str2).optString("freeTrialPeriod");
                                    if (optString5 != null) {
                                        if (optString5.length() > 0) {
                                            str3 = "StartTrial";
                                        }
                                    }
                                } catch (JSONException unused) {
                                } catch (Throwable th2) {
                                    R1.a.a(th2, qVar);
                                }
                            }
                            str3 = "Subscribe";
                        }
                    } else if (!z4) {
                        str3 = "fb_mobile_purchase_restored";
                    } else {
                        str3 = "fb_mobile_purchase";
                    }
                    str4 = str3;
                    if (!z3 && C0150w.b(EnumC0147t.AndroidManualImplicitSubsDedupe)) {
                        synchronized (k.class) {
                            try {
                                ArrayList arrayList2 = new ArrayList();
                                for (j jVar : arrayList) {
                                    arrayList2.add(new E1.a(str4, jVar.f1071a.doubleValue(), jVar.f1072b));
                                }
                                long currentTimeMillis = System.currentTimeMillis();
                                ArrayList arrayList3 = new ArrayList(AbstractC1731j.f(arrayList));
                                for (j jVar2 : arrayList) {
                                    arrayList3.add(new C1678f(jVar2.f1073c, jVar2.f1074d));
                                }
                                bundle2 = t.c(arrayList2, currentTimeMillis, true, arrayList3);
                            } finally {
                            }
                        }
                    } else if (!z3 && C0150w.b(EnumC0147t.AndroidManualImplicitPurchaseDedupe)) {
                        synchronized (k.class) {
                            j jVar3 = (j) arrayList.get(0);
                            bundle2 = t.c(U7.a(new E1.a("fb_mobile_purchase", jVar3.f1071a.doubleValue(), jVar3.f1072b)), System.currentTimeMillis(), true, U7.a(new C1678f(jVar3.f1073c, jVar3.f1074d)));
                        }
                    }
                    List list = E1.p.f870a;
                    E1.p.a(bundle2, ((j) arrayList.get(0)).f1073c, ((j) arrayList.get(0)).f1074d);
                    if (str4.equals("fb_mobile_purchase")) {
                        r rVar = f1075a;
                        BigDecimal bigDecimal = ((j) arrayList.get(0)).f1071a;
                        Currency currency = ((j) arrayList.get(0)).f1072b;
                        Bundle bundle3 = ((j) arrayList.get(0)).f1073c;
                        C1783r c1783r2 = ((j) arrayList.get(0)).f1074d;
                        rVar.getClass();
                        s sVar = s.f12996a;
                        if (J.c()) {
                            C1776k c1776k = (C1776k) rVar.f8262H;
                            c1776k.getClass();
                            if (!R1.a.b(c1776k)) {
                                try {
                                    bundle3.putString("fb_currency", currency.getCurrencyCode());
                                    c1776k.e(str4, Double.valueOf(bigDecimal.doubleValue()), bundle3, true, d.b(), c1783r2);
                                    return;
                                } catch (Throwable th3) {
                                    R1.a.a(th3, c1776k);
                                    return;
                                }
                            }
                            return;
                        }
                        return;
                    }
                    r rVar2 = f1075a;
                    BigDecimal bigDecimal2 = ((j) arrayList.get(0)).f1071a;
                    Currency currency2 = ((j) arrayList.get(0)).f1072b;
                    Bundle bundle4 = ((j) arrayList.get(0)).f1073c;
                    C1783r c1783r3 = ((j) arrayList.get(0)).f1074d;
                    rVar2.getClass();
                    s sVar2 = s.f12996a;
                    if (J.c()) {
                        C1776k c1776k2 = (C1776k) rVar2.f8262H;
                        c1776k2.getClass();
                        if (!R1.a.b(c1776k2)) {
                            try {
                                if (!R1.a.b(c1776k2)) {
                                    try {
                                        bundle4.putString("fb_currency", currency2.getCurrencyCode());
                                        c1776k2.e("fb_mobile_purchase", Double.valueOf(bigDecimal2.doubleValue()), bundle4, true, d.b(), c1783r3);
                                        if (C1501b.l() != EnumC1775j.EXPLICIT_ONLY) {
                                            AbstractC1773h.c(EnumC1780o.EAGER_FLUSHING_EVENT);
                                            return;
                                        }
                                        return;
                                    } catch (Throwable th4) {
                                        R1.a.a(th4, c1776k2);
                                        return;
                                    }
                                }
                                return;
                            } catch (Throwable th5) {
                                R1.a.a(th5, c1776k2);
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            str5 = null;
            if (str5 != null) {
            }
            while (r0.hasNext()) {
            }
            if (!jSONObject2.has("price_amount_micros")) {
            }
            arrayList = b6;
            if (arrayList != null) {
                if (!z3) {
                }
                if (!z4) {
                }
                str4 = str3;
                if (!z3) {
                }
                if (!z3) {
                    synchronized (k.class) {
                    }
                }
                List list2 = E1.p.f870a;
                E1.p.a(bundle2, ((j) arrayList.get(0)).f1073c, ((j) arrayList.get(0)).f1074d);
                if (str4.equals("fb_mobile_purchase")) {
                }
            }
        }
    }
}
