package w1;

import M1.H;
import M1.T;
import java.util.ArrayList;
import java.util.Iterator;
import o4.C1501b;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import s5.C1677e;
import s5.C1678f;
import s5.C1686n;
import t1.F;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class n {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f13932a;

    /* renamed from: b, reason: collision with root package name */
    public static final Object f13933b;

    /* renamed from: c, reason: collision with root package name */
    public static final Object f13934c;

    static {
        d dVar = d.ANON_ID;
        t tVar = t.USER_DATA;
        C1678f c1678f = new C1678f(dVar, new j(tVar, u.ANON_ID));
        C1678f c1678f2 = new C1678f(d.APP_USER_ID, new j(tVar, u.FB_LOGIN_ID));
        C1678f c1678f3 = new C1678f(d.ADVERTISER_ID, new j(tVar, u.MAD_ID));
        C1678f c1678f4 = new C1678f(d.PAGE_ID, new j(tVar, u.PAGE_ID));
        C1678f c1678f5 = new C1678f(d.PAGE_SCOPED_USER_ID, new j(tVar, u.PAGE_SCOPED_USER_ID));
        d dVar2 = d.ADV_TE;
        t tVar2 = t.APP_DATA;
        f13932a = t5.s.e(c1678f, c1678f2, c1678f3, c1678f4, c1678f5, new C1678f(dVar2, new j(tVar2, u.ADV_TE)), new C1678f(d.APP_TE, new j(tVar2, u.APP_TE)), new C1678f(d.CONSIDER_VIEWS, new j(tVar2, u.CONSIDER_VIEWS)), new C1678f(d.DEVICE_TOKEN, new j(tVar2, u.DEVICE_TOKEN)), new C1678f(d.EXT_INFO, new j(tVar2, u.EXT_INFO)), new C1678f(d.INCLUDE_DWELL_DATA, new j(tVar2, u.INCLUDE_DWELL_DATA)), new C1678f(d.INCLUDE_VIDEO_DATA, new j(tVar2, u.INCLUDE_VIDEO_DATA)), new C1678f(d.INSTALL_REFERRER, new j(tVar2, u.INSTALL_REFERRER)), new C1678f(d.INSTALLER_PACKAGE, new j(tVar2, u.INSTALLER_PACKAGE)), new C1678f(d.RECEIPT_DATA, new j(tVar2, u.RECEIPT_DATA)), new C1678f(d.URL_SCHEMES, new j(tVar2, u.URL_SCHEMES)), new C1678f(d.USER_DATA, new j(tVar, null)));
        C1678f c1678f6 = new C1678f(w.EVENT_TIME, new i(null, r.EVENT_TIME));
        C1678f c1678f7 = new C1678f(w.EVENT_NAME, new i(null, r.EVENT_NAME));
        w wVar = w.VALUE_TO_SUM;
        t tVar3 = t.CUSTOM_DATA;
        f13933b = t5.s.e(c1678f6, c1678f7, new C1678f(wVar, new i(tVar3, r.VALUE_TO_SUM)), new C1678f(w.CONTENT_IDS, new i(tVar3, r.CONTENT_IDS)), new C1678f(w.CONTENTS, new i(tVar3, r.CONTENTS)), new C1678f(w.CONTENT_TYPE, new i(tVar3, r.CONTENT_TYPE)), new C1678f(w.CURRENCY, new i(tVar3, r.CURRENCY)), new C1678f(w.DESCRIPTION, new i(tVar3, r.DESCRIPTION)), new C1678f(w.LEVEL, new i(tVar3, r.LEVEL)), new C1678f(w.MAX_RATING_VALUE, new i(tVar3, r.MAX_RATING_VALUE)), new C1678f(w.NUM_ITEMS, new i(tVar3, r.NUM_ITEMS)), new C1678f(w.PAYMENT_INFO_AVAILABLE, new i(tVar3, r.PAYMENT_INFO_AVAILABLE)), new C1678f(w.REGISTRATION_METHOD, new i(tVar3, r.REGISTRATION_METHOD)), new C1678f(w.SEARCH_STRING, new i(tVar3, r.SEARCH_STRING)), new C1678f(w.SUCCESS, new i(tVar3, r.SUCCESS)), new C1678f(w.ORDER_ID, new i(tVar3, r.ORDER_ID)), new C1678f(w.AD_TYPE, new i(tVar3, r.AD_TYPE)));
        f13934c = t5.s.e(new C1678f("fb_mobile_achievement_unlocked", s.UNLOCKED_ACHIEVEMENT), new C1678f("fb_mobile_activate_app", s.ACTIVATED_APP), new C1678f("fb_mobile_add_payment_info", s.ADDED_PAYMENT_INFO), new C1678f("fb_mobile_add_to_cart", s.ADDED_TO_CART), new C1678f("fb_mobile_add_to_wishlist", s.ADDED_TO_WISHLIST), new C1678f("fb_mobile_complete_registration", s.COMPLETED_REGISTRATION), new C1678f("fb_mobile_content_view", s.VIEWED_CONTENT), new C1678f("fb_mobile_initiated_checkout", s.INITIATED_CHECKOUT), new C1678f("fb_mobile_level_achieved", s.ACHIEVED_LEVEL), new C1678f("fb_mobile_purchase", s.PURCHASED), new C1678f("fb_mobile_rate", s.RATED), new C1678f("fb_mobile_search", s.SEARCHED), new C1678f("fb_mobile_spent_credits", s.SPENT_CREDITS), new C1678f("fb_mobile_tutorial_completion", s.COMPLETED_TUTORIAL));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.util.HashMap] */
    public static final Object a(String str, Object obj) {
        l lVar;
        String str2;
        l.Companion.getClass();
        if (str.equals(d.EXT_INFO.a())) {
            lVar = l.ARRAY;
        } else if (str.equals(d.URL_SCHEMES.a())) {
            lVar = l.ARRAY;
        } else if (str.equals(w.CONTENT_IDS.a())) {
            lVar = l.ARRAY;
        } else if (str.equals(w.CONTENTS.a())) {
            lVar = l.ARRAY;
        } else if (str.equals(h.OPTIONS.a())) {
            lVar = l.ARRAY;
        } else if (str.equals(d.ADV_TE.a())) {
            lVar = l.BOOL;
        } else if (str.equals(d.APP_TE.a())) {
            lVar = l.BOOL;
        } else if (str.equals(w.EVENT_TIME.a())) {
            lVar = l.INT;
        } else {
            lVar = null;
        }
        if (obj instanceof String) {
            str2 = (String) obj;
        } else {
            str2 = null;
        }
        if (lVar != null && str2 != null) {
            int i6 = m.f13929a[lVar.ordinal()];
            boolean z3 = true;
            if (i6 != 1) {
                if (i6 != 2) {
                    if (i6 == 3) {
                        return O5.o.b(obj.toString());
                    }
                    throw new C1677e();
                }
                Integer b6 = O5.o.b(str2.toString());
                if (b6 == null) {
                    return null;
                }
                if (b6.intValue() == 0) {
                    z3 = false;
                }
                return Boolean.valueOf(z3);
            }
            try {
                ArrayList g6 = T.g(new JSONArray(str2));
                ArrayList arrayList = new ArrayList();
                Iterator it = g6.iterator();
                while (it.hasNext()) {
                    ?? r12 = (String) it.next();
                    try {
                        try {
                            r12 = T.h(new JSONObject((String) r12));
                        } catch (JSONException unused) {
                        }
                    } catch (JSONException unused2) {
                        r12 = T.g(new JSONArray((String) r12));
                    }
                    arrayList.add(r12);
                }
                return arrayList;
            } catch (JSONException e5) {
                C1501b c1501b = H.f1999d;
                C1501b.t(F.APP_EVENTS, "AppEventsConversionsAPITransformer", "\n transformEvents JSONException: \n%s\n%s", obj, e5);
                return C1686n.f12852a;
            }
        }
        return obj;
    }
}
