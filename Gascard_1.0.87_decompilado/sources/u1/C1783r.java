package u1;

import O2.AbstractC0203e8;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import s5.C1678f;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u1.r, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1783r {

    /* renamed from: b, reason: collision with root package name */
    public static final Map f13464b = t5.s.d(new C1678f(EnumC1784s.IAPParameters, new C1678f(t5.v.c("fb_iap_package_name", "fb_iap_subs_auto_renewing", "fb_free_trial_period", "fb_intro_price_amount_micros", "fb_intro_price_cycles", "fb_iap_base_plan", "is_implicit_purchase_logging_enabled", "fb_iap_sdk_supported_library_versions", "is_autolog_app_events_enabled", "fb_iap_client_library_version", "fb_iap_subs_period", "fb_iap_purchase_token", "fb_iap_non_deduped_event_time", "fb_iap_actual_dedup_result", "fb_iap_actual_dedup_key_used", "fb_iap_test_dedup_result", "fb_iap_test_dedup_key_used"), t5.v.c("fb_iap_product_id", "fb_iap_product_type", "fb_iap_purchase_time"))));

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f13465a = new LinkedHashMap();

    public final void a(EnumC1784s enumC1784s, String str, Object obj) {
        LinkedHashMap linkedHashMap = this.f13465a;
        G5.i.f("type", enumC1784s);
        G5.i.f("key", str);
        G5.i.f("value", obj);
        try {
            HashSet hashSet = C1770e.f13442Y;
            AbstractC0203e8.a(str);
            if (!(obj instanceof String) && !(obj instanceof Number)) {
                throw new t1.n(String.format("Parameter value '%s' for key '%s' should be a string or a numeric type.", Arrays.copyOf(new Object[]{obj, str}, 2)));
            }
            if (!linkedHashMap.containsKey(enumC1784s)) {
                linkedHashMap.put(enumC1784s, new LinkedHashMap());
            }
            Map map = (Map) linkedHashMap.get(enumC1784s);
            if (map != null) {
                map.put(str, obj);
            }
        } catch (Exception unused) {
        }
    }
}
