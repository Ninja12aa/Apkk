package F1;

import M1.T;
import O5.p;
import android.os.Build;
import android.os.Bundle;
import io.sentry.protocol.User;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;
import t1.s;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: b, reason: collision with root package name */
    public static boolean f953b;

    /* renamed from: c, reason: collision with root package name */
    public static JSONArray f954c;

    /* renamed from: a, reason: collision with root package name */
    public static final d f952a = new Object();

    /* renamed from: d, reason: collision with root package name */
    public static final String[] f955d = {"event", "_locale", "_appVersion", "_deviceOS", "_platform", "_deviceModel", "_nativeAppID", "_nativeAppShortVersion", "_timezone", "_carrier", "_deviceOSTypeName", "_deviceOSVersion", "_remainingDiskGB"};

    public static final void a(String str, Bundle bundle) {
        String str2;
        if (R1.a.b(d.class)) {
            return;
        }
        try {
            G5.i.f("params", bundle);
            G5.i.f("event", str);
            bundle.putString("event", str);
            StringBuilder sb = new StringBuilder();
            Locale locale = T.f2031i;
            String str3 = null;
            if (locale != null) {
                str2 = locale.getLanguage();
            } else {
                str2 = null;
            }
            String str4 = "";
            if (str2 == null) {
                str2 = "";
            }
            sb.append(str2);
            sb.append('_');
            Locale locale2 = T.f2031i;
            if (locale2 != null) {
                str3 = locale2.getCountry();
            }
            if (str3 == null) {
                str3 = "";
            }
            sb.append(str3);
            bundle.putString("_locale", sb.toString());
            String str5 = T.f2030h;
            if (str5 == null) {
                str5 = "";
            }
            bundle.putString("_appVersion", str5);
            bundle.putString("_deviceOS", "ANDROID");
            bundle.putString("_platform", "mobile");
            String str6 = Build.MODEL;
            if (str6 == null) {
                str6 = "";
            }
            bundle.putString("_deviceModel", str6);
            bundle.putString("_nativeAppID", s.b());
            String str7 = T.f2030h;
            if (str7 != null) {
                str4 = str7;
            }
            bundle.putString("_nativeAppShortVersion", str4);
            bundle.putString("_timezone", T.f2028f);
            bundle.putString("_carrier", T.f2029g);
            bundle.putString("_deviceOSTypeName", "ANDROID");
            bundle.putString("_deviceOSVersion", Build.VERSION.RELEASE);
            bundle.putLong("_remainingDiskGB", T.f2026d);
        } catch (Throwable th) {
            R1.a.a(th, d.class);
        }
    }

    public static final String b(JSONObject jSONObject) {
        if (!R1.a.b(d.class)) {
            try {
                Iterator<String> keys = jSONObject.keys();
                if (keys.hasNext()) {
                    return keys.next();
                }
            } catch (Throwable th) {
                R1.a.a(th, d.class);
                return null;
            }
        }
        return null;
    }

    public static final String c(Bundle bundle) {
        String optString;
        if (R1.a.b(d.class)) {
            return null;
        }
        try {
            JSONArray jSONArray = f954c;
            if (jSONArray != null) {
                if (jSONArray == null || jSONArray.length() != 0) {
                    JSONArray jSONArray2 = f954c;
                    G5.i.d("null cannot be cast to non-null type org.json.JSONArray", jSONArray2);
                    ArrayList arrayList = new ArrayList();
                    int length = jSONArray2.length();
                    for (int i6 = 0; i6 < length; i6++) {
                        String optString2 = jSONArray2.optString(i6);
                        if (optString2 != null) {
                            JSONObject jSONObject = new JSONObject(optString2);
                            long optLong = jSONObject.optLong(User.JsonKeys.ID);
                            if (optLong != 0 && (optString = jSONObject.optString("rule")) != null && d(optString, bundle)) {
                                arrayList.add(Long.valueOf(optLong));
                            }
                        }
                    }
                    String jSONArray3 = new JSONArray((Collection) arrayList).toString();
                    G5.i.e("JSONArray(res).toString()", jSONArray3);
                    return jSONArray3;
                }
                return "[]";
            }
            return "[]";
        } catch (Throwable th) {
            R1.a.a(th, d.class);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x007e A[Catch: all -> 0x0049, TryCatch #0 {all -> 0x0049, blocks: (B:6:0x0011, B:9:0x001e, B:16:0x0079, B:19:0x007e, B:22:0x0036, B:25:0x003f, B:27:0x004b, B:29:0x0053, B:32:0x0058, B:34:0x005f, B:36:0x006e, B:41:0x0071, B:43:0x0083, B:46:0x0088, B:48:0x008f), top: B:5:0x0011 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean d(String str, Bundle bundle) {
        JSONObject jSONObject;
        if (!R1.a.b(d.class) && str != null && bundle != null) {
            try {
                JSONObject jSONObject2 = new JSONObject(str);
                String b6 = b(jSONObject2);
                if (b6 != null) {
                    Object obj = jSONObject2.get(b6);
                    int hashCode = b6.hashCode();
                    if (hashCode != 3555) {
                        if (hashCode != 96727) {
                            if (hashCode == 109267 && b6.equals("not")) {
                                return !d(obj.toString(), bundle);
                            }
                        } else if (b6.equals("and")) {
                            JSONArray jSONArray = (JSONArray) obj;
                            if (jSONArray != null) {
                                int length = jSONArray.length();
                                for (int i6 = 0; i6 < length; i6++) {
                                    if (d(jSONArray.get(i6).toString(), bundle)) {
                                    }
                                }
                                return true;
                            }
                        }
                        jSONObject = (JSONObject) obj;
                        if (jSONObject == null) {
                            return g(b6, jSONObject, bundle);
                        }
                    } else {
                        if (b6.equals("or")) {
                            JSONArray jSONArray2 = (JSONArray) obj;
                            if (jSONArray2 != null) {
                                int length2 = jSONArray2.length();
                                for (int i7 = 0; i7 < length2; i7++) {
                                    if (d(jSONArray2.get(i7).toString(), bundle)) {
                                        return true;
                                    }
                                }
                            }
                        }
                        jSONObject = (JSONObject) obj;
                        if (jSONObject == null) {
                        }
                    }
                }
            } catch (Throwable th) {
                R1.a.a(th, d.class);
            }
        }
        return false;
    }

    public static final void e(String str, Bundle bundle) {
        if (!R1.a.b(d.class)) {
            try {
                G5.i.f("event", str);
                if (f953b && bundle != null) {
                    try {
                        a(str, bundle);
                        bundle.putString("_audiencePropertyIds", c(bundle));
                        bundle.putString("cs_maca", "1");
                        f(bundle);
                    } catch (Exception unused) {
                    }
                }
            } catch (Throwable th) {
                R1.a.a(th, d.class);
            }
        }
    }

    public static final void f(Bundle bundle) {
        if (!R1.a.b(d.class)) {
            try {
                G5.i.f("params", bundle);
                String[] strArr = f955d;
                for (int i6 = 0; i6 < 13; i6++) {
                    bundle.remove(strArr[i6]);
                }
            } catch (Throwable th) {
                R1.a.a(th, d.class);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0076, code lost:
    
        if (r7 == null) goto L33;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:27:0x0087. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0350 A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:6:0x000b, B:9:0x0013, B:13:0x004a, B:16:0x0055, B:24:0x0069, B:26:0x0083, B:27:0x0087, B:30:0x008c, B:34:0x0096, B:36:0x00b0, B:40:0x00ba, B:45:0x00c7, B:51:0x0239, B:54:0x0241, B:55:0x0245, B:57:0x024b, B:64:0x00d1, B:68:0x00db, B:70:0x00f5, B:76:0x027b, B:80:0x0283, B:81:0x0287, B:83:0x028d, B:90:0x00ff, B:94:0x0109, B:96:0x0123, B:100:0x01d3, B:104:0x012d, B:108:0x01b7, B:112:0x0137, B:116:0x0191, B:120:0x0141, B:124:0x014b, B:128:0x0219, B:132:0x0155, B:136:0x015f, B:141:0x0350, B:143:0x0169, B:147:0x01e9, B:151:0x0173, B:155:0x017d, B:159:0x0205, B:161:0x0187, B:165:0x01a3, B:169:0x01ad, B:173:0x01c9, B:177:0x01df, B:181:0x01fb, B:185:0x020f, B:189:0x022b, B:193:0x026d, B:197:0x02af, B:201:0x02b9, B:205:0x02d5, B:209:0x02df, B:211:0x02e9, B:217:0x033b, B:219:0x02f3, B:223:0x02fd, B:225:0x031d, B:229:0x0326, B:231:0x032f, B:235:0x0344, B:239:0x0359, B:243:0x0362, B:247:0x007a, B:260:0x0046, B:253:0x002b, B:255:0x0037), top: B:5:0x000b, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:150:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x033b A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:6:0x000b, B:9:0x0013, B:13:0x004a, B:16:0x0055, B:24:0x0069, B:26:0x0083, B:27:0x0087, B:30:0x008c, B:34:0x0096, B:36:0x00b0, B:40:0x00ba, B:45:0x00c7, B:51:0x0239, B:54:0x0241, B:55:0x0245, B:57:0x024b, B:64:0x00d1, B:68:0x00db, B:70:0x00f5, B:76:0x027b, B:80:0x0283, B:81:0x0287, B:83:0x028d, B:90:0x00ff, B:94:0x0109, B:96:0x0123, B:100:0x01d3, B:104:0x012d, B:108:0x01b7, B:112:0x0137, B:116:0x0191, B:120:0x0141, B:124:0x014b, B:128:0x0219, B:132:0x0155, B:136:0x015f, B:141:0x0350, B:143:0x0169, B:147:0x01e9, B:151:0x0173, B:155:0x017d, B:159:0x0205, B:161:0x0187, B:165:0x01a3, B:169:0x01ad, B:173:0x01c9, B:177:0x01df, B:181:0x01fb, B:185:0x020f, B:189:0x022b, B:193:0x026d, B:197:0x02af, B:201:0x02b9, B:205:0x02d5, B:209:0x02df, B:211:0x02e9, B:217:0x033b, B:219:0x02f3, B:223:0x02fd, B:225:0x031d, B:229:0x0326, B:231:0x032f, B:235:0x0344, B:239:0x0359, B:243:0x0362, B:247:0x007a, B:260:0x0046, B:253:0x002b, B:255:0x0037), top: B:5:0x000b, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0239 A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:6:0x000b, B:9:0x0013, B:13:0x004a, B:16:0x0055, B:24:0x0069, B:26:0x0083, B:27:0x0087, B:30:0x008c, B:34:0x0096, B:36:0x00b0, B:40:0x00ba, B:45:0x00c7, B:51:0x0239, B:54:0x0241, B:55:0x0245, B:57:0x024b, B:64:0x00d1, B:68:0x00db, B:70:0x00f5, B:76:0x027b, B:80:0x0283, B:81:0x0287, B:83:0x028d, B:90:0x00ff, B:94:0x0109, B:96:0x0123, B:100:0x01d3, B:104:0x012d, B:108:0x01b7, B:112:0x0137, B:116:0x0191, B:120:0x0141, B:124:0x014b, B:128:0x0219, B:132:0x0155, B:136:0x015f, B:141:0x0350, B:143:0x0169, B:147:0x01e9, B:151:0x0173, B:155:0x017d, B:159:0x0205, B:161:0x0187, B:165:0x01a3, B:169:0x01ad, B:173:0x01c9, B:177:0x01df, B:181:0x01fb, B:185:0x020f, B:189:0x022b, B:193:0x026d, B:197:0x02af, B:201:0x02b9, B:205:0x02d5, B:209:0x02df, B:211:0x02e9, B:217:0x033b, B:219:0x02f3, B:223:0x02fd, B:225:0x031d, B:229:0x0326, B:231:0x032f, B:235:0x0344, B:239:0x0359, B:243:0x0362, B:247:0x007a, B:260:0x0046, B:253:0x002b, B:255:0x0037), top: B:5:0x000b, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x028d A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:6:0x000b, B:9:0x0013, B:13:0x004a, B:16:0x0055, B:24:0x0069, B:26:0x0083, B:27:0x0087, B:30:0x008c, B:34:0x0096, B:36:0x00b0, B:40:0x00ba, B:45:0x00c7, B:51:0x0239, B:54:0x0241, B:55:0x0245, B:57:0x024b, B:64:0x00d1, B:68:0x00db, B:70:0x00f5, B:76:0x027b, B:80:0x0283, B:81:0x0287, B:83:0x028d, B:90:0x00ff, B:94:0x0109, B:96:0x0123, B:100:0x01d3, B:104:0x012d, B:108:0x01b7, B:112:0x0137, B:116:0x0191, B:120:0x0141, B:124:0x014b, B:128:0x0219, B:132:0x0155, B:136:0x015f, B:141:0x0350, B:143:0x0169, B:147:0x01e9, B:151:0x0173, B:155:0x017d, B:159:0x0205, B:161:0x0187, B:165:0x01a3, B:169:0x01ad, B:173:0x01c9, B:177:0x01df, B:181:0x01fb, B:185:0x020f, B:189:0x022b, B:193:0x026d, B:197:0x02af, B:201:0x02b9, B:205:0x02d5, B:209:0x02df, B:211:0x02e9, B:217:0x033b, B:219:0x02f3, B:223:0x02fd, B:225:0x031d, B:229:0x0326, B:231:0x032f, B:235:0x0344, B:239:0x0359, B:243:0x0362, B:247:0x007a, B:260:0x0046, B:253:0x002b, B:255:0x0037), top: B:5:0x000b, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean g(String str, JSONObject jSONObject, Bundle bundle) {
        ArrayList<String> arrayList;
        Object obj;
        if (!R1.a.b(d.class)) {
            try {
                String b6 = b(jSONObject);
                if (b6 != null) {
                    String obj2 = jSONObject.get(b6).toString();
                    JSONArray optJSONArray = jSONObject.optJSONArray(b6);
                    Object obj3 = null;
                    if (!R1.a.b(d.class) && optJSONArray != null) {
                        try {
                            arrayList = new ArrayList();
                            int length = optJSONArray.length();
                            for (int i6 = 0; i6 < length; i6++) {
                                arrayList.add(optJSONArray.get(i6).toString());
                            }
                        } catch (Throwable th) {
                            R1.a.a(th, d.class);
                        }
                        if (!b6.equals("exists")) {
                            if (bundle == null || bundle.containsKey(str) != Boolean.parseBoolean(obj2)) {
                                return false;
                            }
                            return true;
                        }
                        if (bundle != null) {
                            String lowerCase = str.toLowerCase(Locale.ROOT);
                            G5.i.e("this as java.lang.String).toLowerCase(Locale.ROOT)", lowerCase);
                            obj = bundle.get(lowerCase);
                        }
                        if (bundle != null) {
                            obj3 = bundle.get(str);
                        }
                        if (obj3 != null) {
                            obj = obj3;
                            switch (b6.hashCode()) {
                                case -1729128927:
                                    if (!b6.equals("i_not_contains")) {
                                        return false;
                                    }
                                    String obj4 = obj.toString();
                                    Locale locale = Locale.ROOT;
                                    String lowerCase2 = obj4.toLowerCase(locale);
                                    G5.i.e("this as java.lang.String).toLowerCase(Locale.ROOT)", lowerCase2);
                                    String lowerCase3 = obj2.toLowerCase(locale);
                                    G5.i.e("this as java.lang.String).toLowerCase(Locale.ROOT)", lowerCase3);
                                    if (O5.h.h(lowerCase2, lowerCase3, false)) {
                                        return false;
                                    }
                                    return true;
                                case -1179774633:
                                    if (!b6.equals("is_any")) {
                                        return false;
                                    }
                                    if (arrayList != null) {
                                        return arrayList.contains(obj.toString());
                                    }
                                    break;
                                case -1039699439:
                                    if (!b6.equals("not_in")) {
                                        return false;
                                    }
                                    if (arrayList == null) {
                                        return arrayList.contains(obj.toString());
                                    }
                                    break;
                                case -969266188:
                                    if (!b6.equals("starts_with")) {
                                        return false;
                                    }
                                    return p.g(obj.toString(), obj2);
                                case -966353971:
                                    if (!b6.equals("regex_match")) {
                                        return false;
                                    }
                                    G5.i.f("pattern", obj2);
                                    Pattern compile = Pattern.compile(obj2);
                                    G5.i.e("compile(...)", compile);
                                    String obj5 = obj.toString();
                                    G5.i.f("input", obj5);
                                    return compile.matcher(obj5).matches();
                                case -665609109:
                                    if (!b6.equals("is_not_any")) {
                                        return false;
                                    }
                                    if (arrayList == null) {
                                    }
                                    break;
                                case -567445985:
                                    if (!b6.equals("contains")) {
                                        return false;
                                    }
                                    return O5.h.h(obj.toString(), obj2, false);
                                case -327990090:
                                    if (!b6.equals("i_str_neq")) {
                                        return false;
                                    }
                                    String obj6 = obj.toString();
                                    Locale locale2 = Locale.ROOT;
                                    String lowerCase4 = obj6.toLowerCase(locale2);
                                    G5.i.e("this as java.lang.String).toLowerCase(Locale.ROOT)", lowerCase4);
                                    String lowerCase5 = obj2.toLowerCase(locale2);
                                    G5.i.e("this as java.lang.String).toLowerCase(Locale.ROOT)", lowerCase5);
                                    if (lowerCase4.equals(lowerCase5)) {
                                        return false;
                                    }
                                    return true;
                                case -159812115:
                                    if (!b6.equals("i_is_any")) {
                                        return false;
                                    }
                                    if (arrayList != null && !arrayList.isEmpty()) {
                                        for (String str2 : arrayList) {
                                            Locale locale3 = Locale.ROOT;
                                            String lowerCase6 = str2.toLowerCase(locale3);
                                            G5.i.e("this as java.lang.String).toLowerCase(Locale.ROOT)", lowerCase6);
                                            String lowerCase7 = obj.toString().toLowerCase(locale3);
                                            G5.i.e("this as java.lang.String).toLowerCase(Locale.ROOT)", lowerCase7);
                                            if (lowerCase6.equals(lowerCase7)) {
                                                return true;
                                            }
                                        }
                                        return false;
                                    }
                                    return false;
                                case -92753547:
                                    if (!b6.equals("i_str_not_in")) {
                                        return false;
                                    }
                                    if (arrayList == null) {
                                        if (!arrayList.isEmpty()) {
                                            for (String str3 : arrayList) {
                                                Locale locale4 = Locale.ROOT;
                                                String lowerCase8 = str3.toLowerCase(locale4);
                                                G5.i.e("this as java.lang.String).toLowerCase(Locale.ROOT)", lowerCase8);
                                                String lowerCase9 = obj.toString().toLowerCase(locale4);
                                                G5.i.e("this as java.lang.String).toLowerCase(Locale.ROOT)", lowerCase9);
                                                if (lowerCase8.equals(lowerCase9)) {
                                                    return false;
                                                }
                                            }
                                        }
                                        return true;
                                    }
                                    break;
                                case 60:
                                    if (!b6.equals("<")) {
                                        return false;
                                    }
                                    if (Double.parseDouble(obj.toString()) < Double.parseDouble(obj2)) {
                                        return false;
                                    }
                                    return true;
                                case 61:
                                    if (!b6.equals("=")) {
                                        return false;
                                    }
                                    return G5.i.a(obj.toString(), obj2);
                                case 62:
                                    if (!b6.equals(">")) {
                                        return false;
                                    }
                                    if (Double.parseDouble(obj.toString()) > Double.parseDouble(obj2)) {
                                        return false;
                                    }
                                    return true;
                                case 1084:
                                    if (!b6.equals("!=")) {
                                        return false;
                                    }
                                    if (G5.i.a(obj.toString(), obj2)) {
                                        return false;
                                    }
                                    return true;
                                case 1921:
                                    if (!b6.equals("<=")) {
                                        return false;
                                    }
                                    if (Double.parseDouble(obj.toString()) > Double.parseDouble(obj2)) {
                                        return false;
                                    }
                                    return true;
                                case 1952:
                                    if (!b6.equals("==")) {
                                        return false;
                                    }
                                    return G5.i.a(obj.toString(), obj2);
                                case 1983:
                                    if (!b6.equals(">=")) {
                                        return false;
                                    }
                                    if (Double.parseDouble(obj.toString()) < Double.parseDouble(obj2)) {
                                        return false;
                                    }
                                    return true;
                                case 3244:
                                    if (!b6.equals("eq")) {
                                        return false;
                                    }
                                    return G5.i.a(obj.toString(), obj2);
                                case 3294:
                                    if (!b6.equals("ge")) {
                                        return false;
                                    }
                                    if (Double.parseDouble(obj.toString()) < Double.parseDouble(obj2)) {
                                    }
                                    break;
                                case 3309:
                                    if (!b6.equals("gt")) {
                                        return false;
                                    }
                                    if (Double.parseDouble(obj.toString()) > Double.parseDouble(obj2)) {
                                    }
                                    break;
                                case 3365:
                                    if (!b6.equals("in")) {
                                        return false;
                                    }
                                    if (arrayList != null) {
                                    }
                                    break;
                                case 3449:
                                    if (!b6.equals("le")) {
                                        return false;
                                    }
                                    if (Double.parseDouble(obj.toString()) > Double.parseDouble(obj2)) {
                                    }
                                    break;
                                case 3464:
                                    if (!b6.equals("lt")) {
                                        return false;
                                    }
                                    if (Double.parseDouble(obj.toString()) < Double.parseDouble(obj2)) {
                                    }
                                    break;
                                case 3511:
                                    if (!b6.equals("ne")) {
                                        return false;
                                    }
                                    if (G5.i.a(obj.toString(), obj2)) {
                                    }
                                    break;
                                case 102680:
                                    if (!b6.equals("gte")) {
                                        return false;
                                    }
                                    if (Double.parseDouble(obj.toString()) < Double.parseDouble(obj2)) {
                                    }
                                    break;
                                case 107485:
                                    if (!b6.equals("lte")) {
                                        return false;
                                    }
                                    if (Double.parseDouble(obj.toString()) > Double.parseDouble(obj2)) {
                                    }
                                    break;
                                case 108954:
                                    if (!b6.equals("neq")) {
                                        return false;
                                    }
                                    if (G5.i.a(obj.toString(), obj2)) {
                                    }
                                    break;
                                case 127966736:
                                    if (!b6.equals("i_str_eq")) {
                                        return false;
                                    }
                                    String obj7 = obj.toString();
                                    Locale locale5 = Locale.ROOT;
                                    String lowerCase10 = obj7.toLowerCase(locale5);
                                    G5.i.e("this as java.lang.String).toLowerCase(Locale.ROOT)", lowerCase10);
                                    String lowerCase11 = obj2.toLowerCase(locale5);
                                    G5.i.e("this as java.lang.String).toLowerCase(Locale.ROOT)", lowerCase11);
                                    return lowerCase10.equals(lowerCase11);
                                case 127966857:
                                    if (!b6.equals("i_str_in")) {
                                        return false;
                                    }
                                    if (arrayList != null) {
                                        while (r9.hasNext()) {
                                        }
                                        return false;
                                    }
                                case 363990325:
                                    if (!b6.equals("i_contains")) {
                                        return false;
                                    }
                                    String obj8 = obj.toString();
                                    Locale locale6 = Locale.ROOT;
                                    String lowerCase12 = obj8.toLowerCase(locale6);
                                    G5.i.e("this as java.lang.String).toLowerCase(Locale.ROOT)", lowerCase12);
                                    String lowerCase13 = obj2.toLowerCase(locale6);
                                    G5.i.e("this as java.lang.String).toLowerCase(Locale.ROOT)", lowerCase13);
                                    return O5.h.h(lowerCase12, lowerCase13, false);
                                case 1091487233:
                                    if (!b6.equals("i_is_not_any")) {
                                        return false;
                                    }
                                    if (arrayList == null) {
                                    }
                                    break;
                                case 1918401035:
                                    if (!b6.equals("not_contains") || O5.h.h(obj.toString(), obj2, false)) {
                                        return false;
                                    }
                                    return true;
                                case 1961112862:
                                    if (!b6.equals("i_starts_with")) {
                                        return false;
                                    }
                                    String obj9 = obj.toString();
                                    Locale locale7 = Locale.ROOT;
                                    String lowerCase14 = obj9.toLowerCase(locale7);
                                    G5.i.e("this as java.lang.String).toLowerCase(Locale.ROOT)", lowerCase14);
                                    String lowerCase15 = obj2.toLowerCase(locale7);
                                    G5.i.e("this as java.lang.String).toLowerCase(Locale.ROOT)", lowerCase15);
                                    return p.g(lowerCase14, lowerCase15);
                                default:
                                    return false;
                            }
                        }
                    }
                    arrayList = null;
                    if (!b6.equals("exists")) {
                    }
                }
            } catch (Throwable th2) {
                R1.a.a(th2, d.class);
                return false;
            }
        }
        return false;
    }
}
