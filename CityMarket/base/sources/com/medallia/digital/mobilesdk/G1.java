package com.medallia.digital.mobilesdk;

import android.util.Pair;
import com.huawei.hms.framework.common.BundleUtil;
import java.util.ArrayList;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class G1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected static final String f23551c = "Language not available. Language fallback logic applied";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected static final String f23552d = "PreInit";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f23553e = "^[a-zA-Z]{2,3}";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f23554f = "^[a-zA-Z]{2,3}_[a-zA-Z]{2,3}";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f23555g = "^[a-zA-Z]{2,3}-[a-zA-Z]{2,3}";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static G1 f23556h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f23557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Pair<Boolean, String> f23558b = new Pair<>(Boolean.FALSE, null);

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


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f23573a;

        a(String str) {
            this.f23573a = str;
        }

        public String b() {
            return this.f23573a;
        }
    }

    public enum b {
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


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f23783a;

        c(String str) {
            this.f23783a = str;
        }

        public String b() {
            return this.f23783a;
        }
    }

    private String a(c cVar, a aVar, JSONObject jSONObject, String str) {
        try {
            if (!jSONObject.has(str)) {
                return null;
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject(str);
            String string = aVar != null ? jSONObject2.getString(aVar.b()) : jSONObject2.getString(cVar.b());
            if (string != null) {
                return string;
            }
            return null;
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return null;
        }
    }

    private String c(String str) {
        return (str == null || !str.contains("_#")) ? str : str.split("_#")[0].replace(BundleUtil.UNDERLINE_TAG, "-").toLowerCase();
    }

    private String d(String str) {
        if (!str.contains("-")) {
            return str;
        }
        String[] strArrSplit = str.split("-");
        return strArrSplit.length > 0 ? strArrSplit[0] : str;
    }

    public static G1 e() {
        if (f23556h == null) {
            f23556h = new G1();
        }
        return f23556h;
    }

    public String a() {
        String country = Locale.getDefault().getCountry();
        return country != null ? country : "";
    }

    public String a(String str, String str2, c cVar, a aVar) {
        if (str == null || str2 == null) {
            return "";
        }
        try {
            String strE = L0.e(L0.d(str));
            if (strE == null) {
                J1.b("staticFieldsString loaded from file is null");
                return "";
            }
            JSONObject jSONObject = new JSONObject(strE);
            String strA = a(cVar, aVar, jSONObject, str2);
            if (strA != null) {
                return strA;
            }
            String strA2 = a(cVar, aVar, jSONObject, d(str2));
            if (strA2 != null) {
                return strA2;
            }
            String strB = b();
            String strA3 = a(cVar, aVar, jSONObject, strB);
            if (strA3 != null) {
                return strA3;
            }
            String strA4 = a(cVar, aVar, jSONObject, d(strB));
            if (strA4 != null) {
                return strA4;
            }
            return aVar != null ? "" : "Feedback Submitted Successfully";
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public String a(String str, ArrayList<String> arrayList) {
        if (str == null || arrayList == null) {
            return null;
        }
        String strReplaceAll = str.toLowerCase().replaceAll(BundleUtil.UNDERLINE_TAG, "-");
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (i11 < size) {
            String str2 = arrayList.get(i11);
            i11++;
            String str3 = str2;
            if (str3.equals(strReplaceAll)) {
                return str3;
            }
        }
        if (strReplaceAll.contains("-")) {
            String[] strArrSplit = strReplaceAll.split("-");
            if (strArrSplit.length > 0) {
                strReplaceAll = strArrSplit[0];
            }
        }
        if (strReplaceAll.contains(BundleUtil.UNDERLINE_TAG)) {
            String[] strArrSplit2 = strReplaceAll.split(BundleUtil.UNDERLINE_TAG);
            if (strArrSplit2.length > 0) {
                strReplaceAll = strArrSplit2[0];
            }
        }
        int size2 = arrayList.size();
        while (i10 < size2) {
            String str4 = arrayList.get(i10);
            i10++;
            String str5 = str4;
            if (str5.equals(strReplaceAll)) {
                return str5;
            }
        }
        return null;
    }

    public void a(Locale locale) {
        if (locale == null) {
            return;
        }
        C2638z3.b().b(C2638z3.a.OS_LOCALE, Locale.getDefault().toString());
    }

    public void a(boolean z10) {
        this.f23557a = z10;
    }

    public boolean a(String str) {
        String strC = c();
        if (str == null && strC == null) {
            return false;
        }
        return str == null || !str.equals(strC);
    }

    public String b() {
        String strC = c();
        return strC != null ? strC : c(h());
    }

    public boolean b(String str) {
        if (str == null) {
            return false;
        }
        String upperCase = str.toUpperCase();
        if (str.contains("-")) {
            upperCase = upperCase.replace("-", BundleUtil.UNDERLINE_TAG);
        }
        for (b bVar : b.values()) {
            if (bVar.toString().equals(upperCase)) {
                return true;
            }
        }
        return false;
    }

    public String c() {
        return (this.f23557a || !((Boolean) this.f23558b.first).booleanValue()) ? C2638z3.b().a(C2638z3.a.CUSTOM_LOCALE, (String) null) : (String) this.f23558b.second;
    }

    public String d() {
        String string = Locale.getDefault().toString();
        return (string == null || !string.contains("_#")) ? string : c(string);
    }

    public MDExternalError e(String str) {
        if (str == null) {
            C2638z3.b().b(C2638z3.a.CUSTOM_LOCALE, (String) null);
            return null;
        }
        if (str.matches(f23553e)) {
            if (this.f23557a) {
                C2638z3.b().b(C2638z3.a.CUSTOM_LOCALE, str);
            } else {
                this.f23558b = new Pair<>(Boolean.TRUE, str);
            }
            return null;
        }
        if (str.matches(f23554f)) {
            str = str.replace(BundleUtil.UNDERLINE_TAG, "-");
        }
        if (!str.matches(f23555g)) {
            if (this.f23557a) {
                C2638z3.b().b(C2638z3.a.CUSTOM_LOCALE, (String) null);
            } else {
                this.f23558b = new Pair<>(Boolean.TRUE, null);
            }
            return new MDExternalError(MDExternalError.ExternalError.TRANSLATION_INVALID_FORMAT);
        }
        C2638z3 c2638z3B = C2638z3.b();
        C2638z3.a aVar = C2638z3.a.CUSTOM_LOCALE;
        c2638z3B.b(aVar, str);
        if (this.f23557a) {
            C2638z3.b().b(aVar, str);
        } else {
            this.f23558b = new Pair<>(Boolean.TRUE, str);
        }
        return null;
    }

    public String f() {
        String upperCase = b() != null ? b().toUpperCase() : null;
        return upperCase != null ? upperCase : "";
    }

    public String g() {
        return (String) this.f23558b.second;
    }

    public String h() {
        return C2638z3.b().a(C2638z3.a.OS_LOCALE, (String) null);
    }

    public boolean i() {
        String strH = h();
        return strH == null || !strH.equals(Locale.getDefault().toString());
    }

    public boolean j() {
        return ((Boolean) this.f23558b.first).booleanValue();
    }
}
