package com.medallia.digital.mobilesdk;

import android.util.Pair;
import com.medallia.digital.mobilesdk.MDExternalError;
import com.medallia.digital.mobilesdk.c7;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class w3 {

    /* renamed from: c, reason: collision with root package name */
    protected static final String f24581c = "Language not available. Language fallback logic applied";

    /* renamed from: d, reason: collision with root package name */
    protected static final String f24582d = "PreInit";

    /* renamed from: e, reason: collision with root package name */
    private static final String f24583e = "^[a-zA-Z]{2,3}";

    /* renamed from: f, reason: collision with root package name */
    private static final String f24584f = "^[a-zA-Z]{2,3}_[a-zA-Z]{2,3}";

    /* renamed from: g, reason: collision with root package name */
    private static final String f24585g = "^[a-zA-Z]{2,3}-[a-zA-Z]{2,3}";

    /* renamed from: h, reason: collision with root package name */
    private static w3 f24586h;

    /* renamed from: a, reason: collision with root package name */
    private boolean f24587a;

    /* renamed from: b, reason: collision with root package name */
    private Pair<Boolean, String> f24588b = new Pair<>(Boolean.FALSE, null);

    public enum a {
        CANCEL("cancel"),
        ALERT_TITLE_DELETE_MEDIA_CAPTURE("alertTitleDeleteMediaCapture"),
        DELETE("delete"),
        ALERT_TITLE_REPLACE_MEDIA_CAPTURE("alertTitleReplaceMediaCapture"),
        ALERT_BODY_REPLACE_MEDIA_CAPTURE("alertBodyReplaceMediaCapture"),
        REPLACE("replace"),
        WIFI_ALERT_TITLE("wifiAlertTitle"),
        WIFI_ALERT_BODY("wifiAlertBody"),
        GOT_IT("gotIt"),
        VIDEO_LIMITATION_ALERT_TITLE("videoLimitationAlertTitle"),
        VIDEO_LIMITATION_ALERT_BODY("videoLimitationAlertBody"),
        PERMISSION_DENY_TITLE("permissionDenyTitle"),
        PERMISSION_DENY_BODY("permissionDenyBody");


        /* renamed from: a, reason: collision with root package name */
        private final String f24603a;

        a(String str) {
            this.f24603a = str;
        }

        public String a() {
            return this.f24603a;
        }
    }

    protected enum b {
        SQ,
        AR,
        AR_DZ,
        AR_BH,
        AR_EG,
        AR_IQ,
        AR_JO,
        AR_KW,
        AR_LB,
        AR_LY,
        AR_MA,
        AR_OM,
        AR_QA,
        AR_SA,
        AR_SY,
        AR_TN,
        AR_AE,
        AR_YE,
        HY,
        AS,
        AST,
        AZ,
        EU,
        BG,
        BE,
        BN,
        BS,
        BR,
        MY,
        CA,
        CH,
        CE,
        ZH,
        ZH_HK,
        ZH_CN,
        ZH_SG,
        ZH_TW,
        CV,
        CO,
        CR,
        HR,
        CS,
        DA,
        NL,
        NL_BE,
        EN,
        EN_AU,
        EN_BZ,
        EN_CA,
        EN_IE,
        EN_JM,
        EN_NZ,
        EN_PH,
        EN_ZA,
        EN_TT,
        EN_GB,
        EN_US,
        EN_ZW,
        EN_IN,
        EN_SG,
        EN_HK,
        EN_MY,
        EO,
        ET,
        FO,
        FA,
        FJ,
        FI,
        FR,
        FR_BE,
        FR_CA,
        FR_FR,
        FR_LU,
        FR_MC,
        FR_CH,
        FY,
        FUR,
        GD,
        GD_IE,
        GL,
        KA,
        DE,
        DE_AT,
        DE_DE,
        DE_LI,
        DE_LU,
        DE_CH,
        EL,
        GU,
        HT,
        HE,
        HI,
        HU,
        IS,
        ID,
        IU,
        GA,
        IT,
        IT_CH,
        JA,
        KN,
        KS,
        KK,
        KM,
        KY,
        TLH,
        KO,
        KO_KP,
        KO_KR,
        LA,
        LV,
        LT,
        LB,
        MK,
        MS,
        ML,
        MT,
        MI,
        MR,
        MO,
        NV,
        NG,
        NE,
        NO,
        NB,
        NN,
        OC,
        OR,
        OM,
        FA_IR,
        PL,
        PT,
        PT_BR,
        PA,
        PA_IN,
        PA_PK,
        QU,
        RM,
        RO,
        RO_MO,
        RU,
        RU_MO,
        RU_UA,
        SZ,
        SG,
        SA,
        SC,
        SD,
        SI,
        SR,
        SK,
        SL,
        SO,
        SB,
        ES,
        ES_AR,
        ES_BO,
        ES_CL,
        ES_CO,
        ES_CR,
        ES_DO,
        ES_EC,
        ES_SV,
        ES_GT,
        ES_HN,
        ES_MX,
        ES_NI,
        ES_PA,
        ES_PY,
        ES_PE,
        ES_PR,
        ES_ES,
        ES_UY,
        ES_VE,
        SX,
        SW,
        SV,
        SV_FI,
        SV_SV,
        TA,
        TT,
        TE,
        TH,
        TIG,
        TS,
        TN,
        TR,
        TK,
        UK,
        UZ,
        HSB,
        UR,
        VE,
        VI,
        VO,
        WA,
        CY,
        XH,
        JI,
        ZU
    }

    public enum c {
        SUBMIT("feedbackSubmitted"),
        CLOSE("close"),
        RATE_APP("rateApp"),
        PROVIDE_FEEDBACK("provideFeedback"),
        MAYBE_LATER("noThanks"),
        NO_THANKS("maybeLater"),
        BACK("back"),
        ALERT("alert");


        /* renamed from: a, reason: collision with root package name */
        private final String f24717a;

        c(String str) {
            this.f24717a = str;
        }

        public String a() {
            return this.f24717a;
        }
    }

    protected w3() {
    }

    protected String a() {
        String country = Locale.getDefault().getCountry();
        return country != null ? country : "";
    }

    protected String b() {
        String c10 = c();
        return c10 != null ? c10 : g();
    }

    protected String c() {
        return (this.f24587a || !((Boolean) this.f24588b.first).booleanValue()) ? c7.b().a(c7.a.CUSTOM_LOCALE, (String) null) : (String) this.f24588b.second;
    }

    protected MDExternalError d(String str) {
        if (str == null) {
            c7.b().b(c7.a.CUSTOM_LOCALE, (String) null);
            return null;
        }
        if (str.matches(f24583e)) {
            if (this.f24587a) {
                c7.b().b(c7.a.CUSTOM_LOCALE, str);
            } else {
                this.f24588b = new Pair<>(Boolean.TRUE, str);
            }
            return null;
        }
        if (str.matches(f24584f)) {
            str = str.replace("_", "-");
        }
        if (!str.matches(f24585g)) {
            if (this.f24587a) {
                c7.b().b(c7.a.CUSTOM_LOCALE, (String) null);
            } else {
                this.f24588b = new Pair<>(Boolean.TRUE, null);
            }
            return new MDExternalError(MDExternalError.ExternalError.TRANSLATION_INVALID_FORMAT);
        }
        c7 b10 = c7.b();
        c7.a aVar = c7.a.CUSTOM_LOCALE;
        b10.b(aVar, str);
        if (this.f24587a) {
            c7.b().b(aVar, str);
        } else {
            this.f24588b = new Pair<>(Boolean.TRUE, str);
        }
        return null;
    }

    protected String e() {
        String upperCase = b() != null ? b().toUpperCase() : null;
        return upperCase != null ? upperCase : "";
    }

    protected String f() {
        return (String) this.f24588b.second;
    }

    protected String g() {
        return c7.b().a(c7.a.OS_LOCALE, (String) null);
    }

    protected boolean h() {
        String g10 = g();
        return g10 == null || !g10.equals(Locale.getDefault().toString());
    }

    protected boolean i() {
        return ((Boolean) this.f24588b.first).booleanValue();
    }

    private String a(c cVar, a aVar, JSONObject jSONObject, String str) {
        try {
            if (!jSONObject.has(str)) {
                return null;
            }
            String string = jSONObject.getJSONObject(str).getString(aVar != null ? aVar.a() : cVar.a());
            if (string != null) {
                return string;
            }
            return null;
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return null;
        }
    }

    private String c(String str) {
        if (!str.contains("-")) {
            return str;
        }
        String[] split = str.split("-");
        return split.length > 0 ? split[0] : str;
    }

    public static w3 d() {
        if (f24586h == null) {
            f24586h = new w3();
        }
        return f24586h;
    }

    protected boolean b(String str) {
        if (str == null) {
            return false;
        }
        String upperCase = str.toUpperCase();
        if (str.contains("-")) {
            upperCase = upperCase.replace("-", "_");
        }
        for (b bVar : b.values()) {
            if (bVar.toString().equals(upperCase)) {
                return true;
            }
        }
        return false;
    }

    protected String a(String str, String str2, c cVar, a aVar) {
        String e10;
        if (str == null || str2 == null) {
            return "";
        }
        try {
            e10 = e2.e(e2.d(str));
        } catch (Exception e11) {
            z3.c(e11.getMessage());
        }
        if (e10 == null) {
            z3.b("staticFieldsString loaded from file is null");
            return "";
        }
        JSONObject jSONObject = new JSONObject(e10);
        String a10 = a(cVar, aVar, jSONObject, str2);
        if (a10 != null) {
            return a10;
        }
        String a11 = a(cVar, aVar, jSONObject, c(str2));
        if (a11 != null) {
            return a11;
        }
        String b10 = b();
        String a12 = a(cVar, aVar, jSONObject, b10);
        if (a12 != null) {
            return a12;
        }
        String a13 = a(cVar, aVar, jSONObject, c(b10));
        if (a13 != null) {
            return a13;
        }
        return aVar != null ? "" : "Feedback Submitted Successfully";
    }

    protected String a(String str, ArrayList<String> arrayList) {
        if (str != null && arrayList != null) {
            String replaceAll = str.toLowerCase().replaceAll("_", "-");
            Iterator<String> it = arrayList.iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next.equals(replaceAll)) {
                    return next;
                }
            }
            if (replaceAll.contains("-")) {
                String[] split = replaceAll.split("-");
                if (split.length > 0) {
                    replaceAll = split[0];
                }
            }
            if (replaceAll.contains("_")) {
                String[] split2 = replaceAll.split("_");
                if (split2.length > 0) {
                    replaceAll = split2[0];
                }
            }
            Iterator<String> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                String next2 = it2.next();
                if (next2.equals(replaceAll)) {
                    return next2;
                }
            }
            return null;
        }
        return null;
    }

    protected void a(Locale locale) {
        if (locale == null) {
            return;
        }
        c7.b().b(c7.a.OS_LOCALE, Locale.getDefault().toString());
    }

    protected void a(boolean z10) {
        this.f24587a = z10;
    }

    protected boolean a(String str) {
        String c10 = c();
        if (str == null && c10 == null) {
            return false;
        }
        return str == null || !str.equals(c10);
    }
}
