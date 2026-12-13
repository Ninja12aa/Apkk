package t2;

import J2.B;
import J2.N;
import P7.o;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import q2.E;
import x7.C1496e;
import x7.C1502k;
import y7.s;

/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f16209a = s.F(new C1496e(a.ANON_ID, new e(1, 1)), new C1496e(a.APP_USER_ID, new e(1, 2)), new C1496e(a.ADVERTISER_ID, new e(1, 3)), new C1496e(a.PAGE_ID, new e(1, 4)), new C1496e(a.PAGE_SCOPED_USER_ID, new e(1, 5)), new C1496e(a.ADV_TE, new e(2, 7)), new C1496e(a.APP_TE, new e(2, 8)), new C1496e(a.CONSIDER_VIEWS, new e(2, 9)), new C1496e(a.DEVICE_TOKEN, new e(2, 10)), new C1496e(a.EXT_INFO, new e(2, 11)), new C1496e(a.INCLUDE_DWELL_DATA, new e(2, 12)), new C1496e(a.INCLUDE_VIDEO_DATA, new e(2, 13)), new C1496e(a.INSTALL_REFERRER, new e(2, 14)), new C1496e(a.INSTALLER_PACKAGE, new e(2, 15)), new C1496e(a.RECEIPT_DATA, new e(2, 16)), new C1496e(a.URL_SCHEMES, new e(2, 17)), new C1496e(a.USER_DATA, new e(1, 0)));

    /* renamed from: b, reason: collision with root package name */
    public static final Object f16210b = s.F(new C1496e(j.EVENT_TIME, new d(0, 2)), new C1496e(j.EVENT_NAME, new d(0, 3)), new C1496e(j.VALUE_TO_SUM, new d(3, 1)), new C1496e(j.CONTENT_IDS, new d(3, 4)), new C1496e(j.CONTENTS, new d(3, 5)), new C1496e(j.CONTENT_TYPE, new d(3, 6)), new C1496e(j.CURRENCY, new d(3, 17)), new C1496e(j.DESCRIPTION, new d(3, 7)), new C1496e(j.LEVEL, new d(3, 8)), new C1496e(j.MAX_RATING_VALUE, new d(3, 9)), new C1496e(j.NUM_ITEMS, new d(3, 10)), new C1496e(j.PAYMENT_INFO_AVAILABLE, new d(3, 11)), new C1496e(j.REGISTRATION_METHOD, new d(3, 12)), new C1496e(j.SEARCH_STRING, new d(3, 13)), new C1496e(j.SUCCESS, new d(3, 14)), new C1496e(j.ORDER_ID, new d(3, 15)), new C1496e(j.AD_TYPE, new d(3, 16)));

    /* renamed from: c, reason: collision with root package name */
    public static final Object f16211c = s.F(new C1496e("fb_mobile_achievement_unlocked", i.UNLOCKED_ACHIEVEMENT), new C1496e("fb_mobile_activate_app", i.ACTIVATED_APP), new C1496e("fb_mobile_add_payment_info", i.ADDED_PAYMENT_INFO), new C1496e("fb_mobile_add_to_cart", i.ADDED_TO_CART), new C1496e("fb_mobile_add_to_wishlist", i.ADDED_TO_WISHLIST), new C1496e("fb_mobile_complete_registration", i.COMPLETED_REGISTRATION), new C1496e("fb_mobile_content_view", i.VIEWED_CONTENT), new C1496e("fb_mobile_initiated_checkout", i.INITIATED_CHECKOUT), new C1496e("fb_mobile_level_achieved", i.ACHIEVED_LEVEL), new C1496e("fb_mobile_purchase", i.PURCHASED), new C1496e("fb_mobile_rate", i.RATED), new C1496e("fb_mobile_search", i.SEARCHED), new C1496e("fb_mobile_spent_credits", i.SPENT_CREDITS), new C1496e("fb_mobile_tutorial_completion", i.COMPLETED_TUTORIAL));

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.util.HashMap] */
    public static final Object a(Object obj, String str) {
        int i9 = (str.equals("extInfo") || str.equals("url_schemes") || str.equals("fb_content_id") || str.equals("fb_content") || str.equals("data_processing_options")) ? 1 : (str.equals("advertiser_tracking_enabled") || str.equals("application_tracking_enabled")) ? 2 : str.equals("_logTime") ? 3 : 0;
        String str2 = obj instanceof String ? (String) obj : null;
        if (i9 == 0 || str2 == null) {
            return obj;
        }
        int d4 = B.j.d(i9);
        if (d4 != 0) {
            if (d4 != 1) {
                if (d4 == 2) {
                    return o.z(obj.toString());
                }
                throw new B6.b();
            }
            Integer z8 = o.z(str2.toString());
            if (z8 != null) {
                return Boolean.valueOf(z8.intValue() != 0);
            }
            return null;
        }
        try {
            ArrayList g2 = N.g(new JSONArray(str2));
            ArrayList arrayList = new ArrayList();
            Iterator it = g2.iterator();
            while (it.hasNext()) {
                ?? r12 = (String) it.next();
                try {
                    try {
                        r12 = N.h(new JSONObject((String) r12));
                    } catch (JSONException unused) {
                    }
                } catch (JSONException unused2) {
                    r12 = N.g(new JSONArray((String) r12));
                }
                arrayList.add(r12);
            }
            return arrayList;
        } catch (JSONException e9) {
            i4.e eVar = B.f3472c;
            i4.e.m(E.f15452c, "AppEventsConversionsAPITransformer", "\n transformEvents JSONException: \n%s\n%s", obj, e9);
            return C1502k.f17666a;
        }
    }
}
