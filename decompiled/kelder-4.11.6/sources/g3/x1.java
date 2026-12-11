package g3;

import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.appevents.AppEventsConstants;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes.dex */
public final class x1 {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f9806a;

    public x1(Map map) {
        HashMap hashMap = new HashMap();
        this.f9806a = hashMap;
        hashMap.putAll(map);
    }

    public final String a() {
        StringBuilder sb = new StringBuilder();
        n3.w wVar = z1.f9832a;
        int i5 = wVar.f11382V;
        for (int i6 = 0; i6 < i5; i6++) {
            String str = (String) wVar.get(i6);
            HashMap hashMap = this.f9806a;
            if (hashMap.containsKey(str)) {
                if (sb.length() > 0) {
                    sb.append(";");
                }
                sb.append(str);
                sb.append("=");
                sb.append((String) hashMap.get(str));
            }
        }
        return sb.toString();
    }

    public final Bundle b() {
        HashMap hashMap = this.f9806a;
        if (AppEventsConstants.EVENT_PARAM_VALUE_YES.equals(hashMap.get("gdprApplies")) && AppEventsConstants.EVENT_PARAM_VALUE_YES.equals(hashMap.get("EnableAdvertiserConsentMode"))) {
            String str = "denied";
            if (hashMap.get("Version") == null) {
                if (!AppEventsConstants.EVENT_PARAM_VALUE_YES.equals(hashMap.get("GoogleConsent"))) {
                    return Bundle.EMPTY;
                }
                int c6 = c();
                if (c6 < 0) {
                    return Bundle.EMPTY;
                }
                String str2 = (String) hashMap.get("PurposeConsents");
                if (TextUtils.isEmpty(str2)) {
                    return Bundle.EMPTY;
                }
                Bundle bundle = new Bundle();
                if (str2.length() > 0) {
                    bundle.putString("ad_storage", str2.charAt(0) == '1' ? "granted" : "denied");
                }
                if (str2.length() > 3) {
                    bundle.putString("ad_personalization", (str2.charAt(2) == '1' && str2.charAt(3) == '1') ? "granted" : "denied");
                }
                if (str2.length() > 6 && c6 >= 4) {
                    if (str2.charAt(0) == '1' && str2.charAt(6) == '1') {
                        str = "granted";
                    }
                    bundle.putString("ad_user_data", str);
                }
                return bundle;
            }
            if (c() >= 0) {
                Bundle bundle2 = new Bundle();
                bundle2.putString("ad_storage", true != Objects.equals(hashMap.get("AuthorizePurpose1"), AppEventsConstants.EVENT_PARAM_VALUE_YES) ? "denied" : "granted");
                bundle2.putString("ad_personalization", (Objects.equals(hashMap.get("AuthorizePurpose3"), AppEventsConstants.EVENT_PARAM_VALUE_YES) && Objects.equals(hashMap.get("AuthorizePurpose4"), AppEventsConstants.EVENT_PARAM_VALUE_YES)) ? "granted" : "denied");
                if (c() >= 4) {
                    if (Objects.equals(hashMap.get("AuthorizePurpose1"), AppEventsConstants.EVENT_PARAM_VALUE_YES) && Objects.equals(hashMap.get("AuthorizePurpose7"), AppEventsConstants.EVENT_PARAM_VALUE_YES)) {
                        str = "granted";
                    }
                    bundle2.putString("ad_user_data", str);
                }
                return bundle2;
            }
        }
        return Bundle.EMPTY;
    }

    public final int c() {
        try {
            String str = (String) this.f9806a.get("PolicyVersion");
            if (TextUtils.isEmpty(str)) {
                return -1;
            }
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof x1) {
            return a().equalsIgnoreCase(((x1) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return a().hashCode();
    }

    public final String toString() {
        return a();
    }
}
