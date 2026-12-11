package com.facebook.appevents.integrity;

import H1.w;
import N1.C0178t;
import N1.K;
import S1.a;
import android.os.Build;
import android.os.Bundle;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import kotlin.jvm.internal.l;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class MACARuleMatchingManager {
    private static JSONArray MACARules;
    private static boolean enabled;
    public static final MACARuleMatchingManager INSTANCE = new MACARuleMatchingManager();
    private static String[] keys = {"event", "_locale", "_appVersion", "_deviceOS", "_platform", "_deviceModel", "_nativeAppID", "_nativeAppShortVersion", "_timezone", "_carrier", "_deviceOSTypeName", "_deviceOSVersion", "_remainingDiskGB"};

    private MACARuleMatchingManager() {
    }

    public static final void enable() {
        if (a.b(MACARuleMatchingManager.class)) {
            return;
        }
        try {
            INSTANCE.loadMACARules();
            if (MACARules != null) {
                enabled = true;
            }
        } catch (Throwable th) {
            a.a(MACARuleMatchingManager.class, th);
        }
    }

    public static final void generateInfo(Bundle params, String event) {
        if (a.b(MACARuleMatchingManager.class)) {
            return;
        }
        try {
            l.f(params, "params");
            l.f(event, "event");
            params.putString("event", event);
            StringBuilder sb = new StringBuilder();
            Locale locale = K.f2600i;
            String language = locale != null ? locale.getLanguage() : null;
            String str = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
            if (language == null) {
                language = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
            }
            sb.append(language);
            sb.append('_');
            Locale locale2 = K.f2600i;
            String country = locale2 != null ? locale2.getCountry() : null;
            if (country == null) {
                country = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
            }
            sb.append(country);
            params.putString("_locale", sb.toString());
            String str2 = K.f2599h;
            if (str2 == null) {
                str2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
            }
            params.putString("_appVersion", str2);
            params.putString("_deviceOS", "ANDROID");
            params.putString("_platform", "mobile");
            String str3 = Build.MODEL;
            if (str3 == null) {
                str3 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
            }
            params.putString("_deviceModel", str3);
            params.putString("_nativeAppID", w.b());
            String str4 = K.f2599h;
            if (str4 != null) {
                str = str4;
            }
            params.putString("_nativeAppShortVersion", str);
            params.putString("_timezone", K.f2597f);
            params.putString("_carrier", K.f2598g);
            params.putString("_deviceOSTypeName", "ANDROID");
            params.putString("_deviceOSVersion", Build.VERSION.RELEASE);
            params.putLong("_remainingDiskGB", K.f2595d);
        } catch (Throwable th) {
            a.a(MACARuleMatchingManager.class, th);
        }
    }

    public static final String getKey(JSONObject logic) {
        if (a.b(MACARuleMatchingManager.class)) {
            return null;
        }
        try {
            l.f(logic, "logic");
            Iterator<String> keys2 = logic.keys();
            if (keys2.hasNext()) {
                return keys2.next();
            }
            return null;
        } catch (Throwable th) {
            a.a(MACARuleMatchingManager.class, th);
            return null;
        }
    }

    public static final String getMatchPropertyIDs(Bundle bundle) {
        String optString;
        if (a.b(MACARuleMatchingManager.class)) {
            return null;
        }
        try {
            JSONArray jSONArray = MACARules;
            if (jSONArray == null) {
                return "[]";
            }
            if (jSONArray != null && jSONArray.length() == 0) {
                return "[]";
            }
            JSONArray jSONArray2 = MACARules;
            l.d(jSONArray2, "null cannot be cast to non-null type org.json.JSONArray");
            ArrayList arrayList = new ArrayList();
            int length = jSONArray2.length();
            for (int i5 = 0; i5 < length; i5++) {
                String optString2 = jSONArray2.optString(i5);
                if (optString2 != null) {
                    JSONObject jSONObject = new JSONObject(optString2);
                    long optLong = jSONObject.optLong(ViewHierarchyConstants.ID_KEY);
                    if (optLong != 0 && (optString = jSONObject.optString("rule")) != null && isMatchCCRule(optString, bundle)) {
                        arrayList.add(Long.valueOf(optLong));
                    }
                }
            }
            String jSONArray3 = new JSONArray((Collection) arrayList).toString();
            l.e(jSONArray3, "JSONArray(res).toString()");
            return jSONArray3;
        } catch (Throwable th) {
            a.a(MACARuleMatchingManager.class, th);
            return null;
        }
    }

    public static final ArrayList<String> getStringArrayList(JSONArray jSONArray) {
        if (a.b(MACARuleMatchingManager.class) || jSONArray == null) {
            return null;
        }
        try {
            ArrayList<String> arrayList = new ArrayList<>();
            int length = jSONArray.length();
            for (int i5 = 0; i5 < length; i5++) {
                arrayList.add(jSONArray.get(i5).toString());
            }
            return arrayList;
        } catch (Throwable th) {
            a.a(MACARuleMatchingManager.class, th);
            return null;
        }
    }

    public static final boolean isMatchCCRule(String str, Bundle bundle) {
        if (!a.b(MACARuleMatchingManager.class) && str != null && bundle != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String key = getKey(jSONObject);
                if (key == null) {
                    return false;
                }
                Object obj = jSONObject.get(key);
                int hashCode = key.hashCode();
                if (hashCode != 3555) {
                    if (hashCode != 96727) {
                        if (hashCode == 109267 && key.equals("not")) {
                            return !isMatchCCRule(obj.toString(), bundle);
                        }
                    } else if (key.equals("and")) {
                        JSONArray jSONArray = (JSONArray) obj;
                        if (jSONArray == null) {
                            return false;
                        }
                        int length = jSONArray.length();
                        for (int i5 = 0; i5 < length; i5++) {
                            if (!isMatchCCRule(jSONArray.get(i5).toString(), bundle)) {
                                return false;
                            }
                        }
                        return true;
                    }
                } else if (key.equals("or")) {
                    JSONArray jSONArray2 = (JSONArray) obj;
                    if (jSONArray2 == null) {
                        return false;
                    }
                    int length2 = jSONArray2.length();
                    for (int i6 = 0; i6 < length2; i6++) {
                        if (isMatchCCRule(jSONArray2.get(i6).toString(), bundle)) {
                            return true;
                        }
                    }
                    return false;
                }
                JSONObject jSONObject2 = (JSONObject) obj;
                if (jSONObject2 == null) {
                    return false;
                }
                return stringComparison(key, jSONObject2, bundle);
            } catch (Throwable th) {
                a.a(MACARuleMatchingManager.class, th);
            }
        }
        return false;
    }

    private final void loadMACARules() {
        if (a.b(this)) {
            return;
        }
        try {
            C0178t k6 = N1.w.k(w.b(), false);
            if (k6 == null) {
                return;
            }
            MACARules = k6.f2723n;
        } catch (Throwable th) {
            a.a(this, th);
        }
    }

    public static final void processParameters(Bundle bundle, String event) {
        if (a.b(MACARuleMatchingManager.class)) {
            return;
        }
        try {
            l.f(event, "event");
            if (!enabled || bundle == null) {
                return;
            }
            try {
                generateInfo(bundle, event);
                bundle.putString("_audiencePropertyIds", getMatchPropertyIDs(bundle));
                bundle.putString("cs_maca", AppEventsConstants.EVENT_PARAM_VALUE_YES);
                removeGeneratedInfo(bundle);
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            a.a(MACARuleMatchingManager.class, th);
        }
    }

    public static final void removeGeneratedInfo(Bundle params) {
        if (a.b(MACARuleMatchingManager.class)) {
            return;
        }
        try {
            l.f(params, "params");
            for (String str : keys) {
                params.remove(str);
            }
        } catch (Throwable th) {
            a.a(MACARuleMatchingManager.class, th);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0057, code lost:
    
        if (r5 == null) goto L20;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x032e A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:6:0x000b, B:9:0x001d, B:12:0x0037, B:17:0x004a, B:19:0x0067, B:20:0x006b, B:22:0x0070, B:25:0x007a, B:27:0x0093, B:30:0x009d, B:34:0x00a9, B:39:0x0218, B:43:0x0220, B:44:0x0224, B:46:0x022a, B:53:0x00b3, B:56:0x00bd, B:58:0x00d6, B:63:0x025a, B:66:0x0262, B:67:0x0266, B:69:0x026c, B:76:0x00e0, B:79:0x00ea, B:81:0x0103, B:84:0x01b3, B:88:0x010d, B:91:0x0197, B:95:0x0117, B:98:0x0171, B:102:0x0121, B:105:0x012b, B:108:0x01f8, B:112:0x0135, B:115:0x013f, B:120:0x032e, B:122:0x0149, B:125:0x01c9, B:129:0x0153, B:132:0x015d, B:135:0x01e5, B:137:0x0167, B:140:0x0183, B:143:0x018d, B:146:0x01a9, B:149:0x01bf, B:152:0x01db, B:155:0x01ee, B:158:0x020a, B:161:0x024c, B:164:0x028e, B:167:0x0298, B:171:0x02b4, B:174:0x02be, B:176:0x02c7, B:181:0x0319, B:183:0x02d1, B:186:0x02db, B:188:0x02fb, B:191:0x0304, B:193:0x030d, B:196:0x0322, B:199:0x0337, B:202:0x0340, B:206:0x005b), top: B:5:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0319 A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:6:0x000b, B:9:0x001d, B:12:0x0037, B:17:0x004a, B:19:0x0067, B:20:0x006b, B:22:0x0070, B:25:0x007a, B:27:0x0093, B:30:0x009d, B:34:0x00a9, B:39:0x0218, B:43:0x0220, B:44:0x0224, B:46:0x022a, B:53:0x00b3, B:56:0x00bd, B:58:0x00d6, B:63:0x025a, B:66:0x0262, B:67:0x0266, B:69:0x026c, B:76:0x00e0, B:79:0x00ea, B:81:0x0103, B:84:0x01b3, B:88:0x010d, B:91:0x0197, B:95:0x0117, B:98:0x0171, B:102:0x0121, B:105:0x012b, B:108:0x01f8, B:112:0x0135, B:115:0x013f, B:120:0x032e, B:122:0x0149, B:125:0x01c9, B:129:0x0153, B:132:0x015d, B:135:0x01e5, B:137:0x0167, B:140:0x0183, B:143:0x018d, B:146:0x01a9, B:149:0x01bf, B:152:0x01db, B:155:0x01ee, B:158:0x020a, B:161:0x024c, B:164:0x028e, B:167:0x0298, B:171:0x02b4, B:174:0x02be, B:176:0x02c7, B:181:0x0319, B:183:0x02d1, B:186:0x02db, B:188:0x02fb, B:191:0x0304, B:193:0x030d, B:196:0x0322, B:199:0x0337, B:202:0x0340, B:206:0x005b), top: B:5:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0218 A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:6:0x000b, B:9:0x001d, B:12:0x0037, B:17:0x004a, B:19:0x0067, B:20:0x006b, B:22:0x0070, B:25:0x007a, B:27:0x0093, B:30:0x009d, B:34:0x00a9, B:39:0x0218, B:43:0x0220, B:44:0x0224, B:46:0x022a, B:53:0x00b3, B:56:0x00bd, B:58:0x00d6, B:63:0x025a, B:66:0x0262, B:67:0x0266, B:69:0x026c, B:76:0x00e0, B:79:0x00ea, B:81:0x0103, B:84:0x01b3, B:88:0x010d, B:91:0x0197, B:95:0x0117, B:98:0x0171, B:102:0x0121, B:105:0x012b, B:108:0x01f8, B:112:0x0135, B:115:0x013f, B:120:0x032e, B:122:0x0149, B:125:0x01c9, B:129:0x0153, B:132:0x015d, B:135:0x01e5, B:137:0x0167, B:140:0x0183, B:143:0x018d, B:146:0x01a9, B:149:0x01bf, B:152:0x01db, B:155:0x01ee, B:158:0x020a, B:161:0x024c, B:164:0x028e, B:167:0x0298, B:171:0x02b4, B:174:0x02be, B:176:0x02c7, B:181:0x0319, B:183:0x02d1, B:186:0x02db, B:188:0x02fb, B:191:0x0304, B:193:0x030d, B:196:0x0322, B:199:0x0337, B:202:0x0340, B:206:0x005b), top: B:5:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x026c A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:6:0x000b, B:9:0x001d, B:12:0x0037, B:17:0x004a, B:19:0x0067, B:20:0x006b, B:22:0x0070, B:25:0x007a, B:27:0x0093, B:30:0x009d, B:34:0x00a9, B:39:0x0218, B:43:0x0220, B:44:0x0224, B:46:0x022a, B:53:0x00b3, B:56:0x00bd, B:58:0x00d6, B:63:0x025a, B:66:0x0262, B:67:0x0266, B:69:0x026c, B:76:0x00e0, B:79:0x00ea, B:81:0x0103, B:84:0x01b3, B:88:0x010d, B:91:0x0197, B:95:0x0117, B:98:0x0171, B:102:0x0121, B:105:0x012b, B:108:0x01f8, B:112:0x0135, B:115:0x013f, B:120:0x032e, B:122:0x0149, B:125:0x01c9, B:129:0x0153, B:132:0x015d, B:135:0x01e5, B:137:0x0167, B:140:0x0183, B:143:0x018d, B:146:0x01a9, B:149:0x01bf, B:152:0x01db, B:155:0x01ee, B:158:0x020a, B:161:0x024c, B:164:0x028e, B:167:0x0298, B:171:0x02b4, B:174:0x02be, B:176:0x02c7, B:181:0x0319, B:183:0x02d1, B:186:0x02db, B:188:0x02fb, B:191:0x0304, B:193:0x030d, B:196:0x0322, B:199:0x0337, B:202:0x0340, B:206:0x005b), top: B:5:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean stringComparison(java.lang.String r6, org.json.JSONObject r7, android.os.Bundle r8) {
        /*
            Method dump skipped, instructions count: 1000
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.appevents.integrity.MACARuleMatchingManager.stringComparison(java.lang.String, org.json.JSONObject, android.os.Bundle):boolean");
    }
}
