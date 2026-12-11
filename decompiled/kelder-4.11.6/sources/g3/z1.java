package g3;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.facebook.appevents.AppEventsConstants;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import n3.C1645B;
import n3.C1648E;
import n3.C1653d;

/* loaded from: classes.dex */
public abstract class z1 {

    /* renamed from: a, reason: collision with root package name */
    public static final n3.w f9832a;

    static {
        C1653d c1653d = n3.h.f11355T;
        Object[] objArr = new Object[24];
        objArr[0] = "Version";
        objArr[1] = "GoogleConsent";
        objArr[2] = "VendorConsent";
        objArr[3] = "VendorLegitimateInterest";
        objArr[4] = "gdprApplies";
        objArr[5] = "EnableAdvertiserConsentMode";
        objArr[6] = "PolicyVersion";
        objArr[7] = "PurposeConsents";
        objArr[8] = "PurposeOneTreatment";
        objArr[9] = "Purpose1";
        objArr[10] = "Purpose3";
        objArr[11] = "Purpose4";
        System.arraycopy(new String[]{"Purpose7", "CmpSdkID", "PublisherCC", "PublisherRestrictions1", "PublisherRestrictions3", "PublisherRestrictions4", "PublisherRestrictions7", "AuthorizePurpose1", "AuthorizePurpose3", "AuthorizePurpose4", "AuthorizePurpose7", "PurposeDiagnostics"}, 0, objArr, 12, 12);
        Y2.W.a(24, objArr);
        f9832a = n3.h.o(24, objArr);
    }

    public static String a(SharedPreferences sharedPreferences, String str) {
        try {
            return sharedPreferences.getString(str, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
        } catch (ClassCastException unused) {
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        }
    }

    public static final boolean b(com.google.android.gms.internal.measurement.H h6, C1645B c1645b, C1645B c1645b2, C1648E c1648e, char[] cArr, int i5, int i6, int i7, String str, String str2, String str3, boolean z2, boolean z6) {
        y1 y1Var;
        char c6;
        int c7 = c(h6);
        if (c7 > 0 && (i6 != 1 || i5 != 1)) {
            cArr[c7] = '2';
        }
        if (g(h6, c1645b2) == com.google.android.gms.internal.measurement.I.PURPOSE_RESTRICTION_NOT_ALLOWED) {
            c6 = '3';
        } else {
            if (h6 == com.google.android.gms.internal.measurement.H.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE && i7 == 1 && c1648e.f11342V.equals(str)) {
                if (c7 > 0 && cArr[c7] != '2') {
                    cArr[c7] = '1';
                }
                return true;
            }
            if (c1645b.containsKey(h6) && (y1Var = (y1) c1645b.get(h6)) != null) {
                int ordinal = y1Var.ordinal();
                com.google.android.gms.internal.measurement.I i8 = com.google.android.gms.internal.measurement.I.PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST;
                if (ordinal != 0) {
                    com.google.android.gms.internal.measurement.I i9 = com.google.android.gms.internal.measurement.I.PURPOSE_RESTRICTION_REQUIRE_CONSENT;
                    if (ordinal != 1) {
                        if (ordinal == 2) {
                            return g(h6, c1645b2) == i8 ? f(h6, cArr, str3, z6) : e(h6, cArr, str2, z2);
                        }
                        if (ordinal == 3) {
                            return g(h6, c1645b2) == i9 ? e(h6, cArr, str2, z2) : f(h6, cArr, str3, z6);
                        }
                    } else if (g(h6, c1645b2) != i9) {
                        return f(h6, cArr, str3, z6);
                    }
                } else if (g(h6, c1645b2) != i8) {
                    return e(h6, cArr, str2, z2);
                }
                c6 = '8';
            }
            c6 = '0';
        }
        if (c7 <= 0 || cArr[c7] == '2') {
            return false;
        }
        cArr[c7] = c6;
        return false;
    }

    public static final int c(com.google.android.gms.internal.measurement.H h6) {
        if (h6 == com.google.android.gms.internal.measurement.H.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE) {
            return 1;
        }
        if (h6 == com.google.android.gms.internal.measurement.H.IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_ADS_PROFILE) {
            return 2;
        }
        if (h6 == com.google.android.gms.internal.measurement.H.IAB_TCF_PURPOSE_SELECT_PERSONALISED_ADS) {
            return 3;
        }
        return h6 == com.google.android.gms.internal.measurement.H.IAB_TCF_PURPOSE_MEASURE_AD_PERFORMANCE ? 4 : -1;
    }

    public static final String d(com.google.android.gms.internal.measurement.H h6, String str, String str2) {
        boolean isEmpty = TextUtils.isEmpty(str);
        String str3 = AppEventsConstants.EVENT_PARAM_VALUE_NO;
        String valueOf = (isEmpty || str.length() < h6.zza()) ? AppEventsConstants.EVENT_PARAM_VALUE_NO : String.valueOf(str.charAt(h6.zza() - 1));
        if (!TextUtils.isEmpty(str2) && str2.length() >= h6.zza()) {
            str3 = String.valueOf(str2.charAt(h6.zza() - 1));
        }
        return String.valueOf(valueOf).concat(String.valueOf(str3));
    }

    public static final boolean e(com.google.android.gms.internal.measurement.H h6, char[] cArr, String str, boolean z2) {
        char c6;
        int c7 = c(h6);
        if (!z2) {
            c6 = '4';
        } else {
            if (str.length() >= h6.zza()) {
                char charAt = str.charAt(h6.zza() - 1);
                boolean z6 = charAt == '1';
                if (c7 > 0 && cArr[c7] != '2') {
                    cArr[c7] = charAt != '1' ? '6' : '1';
                }
                return z6;
            }
            c6 = '0';
        }
        if (c7 > 0 && cArr[c7] != '2') {
            cArr[c7] = c6;
        }
        return false;
    }

    public static final boolean f(com.google.android.gms.internal.measurement.H h6, char[] cArr, String str, boolean z2) {
        char c6;
        int c7 = c(h6);
        if (!z2) {
            c6 = '5';
        } else {
            if (str.length() >= h6.zza()) {
                char charAt = str.charAt(h6.zza() - 1);
                boolean z6 = charAt == '1';
                if (c7 > 0 && cArr[c7] != '2') {
                    cArr[c7] = charAt != '1' ? '7' : '1';
                }
                return z6;
            }
            c6 = '0';
        }
        if (c7 > 0 && cArr[c7] != '2') {
            cArr[c7] = c6;
        }
        return false;
    }

    public static final com.google.android.gms.internal.measurement.I g(com.google.android.gms.internal.measurement.H h6, C1645B c1645b) {
        Object obj = com.google.android.gms.internal.measurement.I.PURPOSE_RESTRICTION_UNDEFINED;
        Object obj2 = c1645b.get(h6);
        if (obj2 != null) {
            obj = obj2;
        }
        return (com.google.android.gms.internal.measurement.I) obj;
    }
}
