package C2;

import J2.N;
import android.os.Build;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.jvm.internal.k;
import org.apache.tika.pipes.PipesConfigBase;
import org.apache.tika.utils.StringUtils;
import org.json.JSONArray;
import org.json.JSONObject;
import q2.s;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: b, reason: collision with root package name */
    public static boolean f1061b;

    /* renamed from: c, reason: collision with root package name */
    public static JSONArray f1062c;

    /* renamed from: a, reason: collision with root package name */
    public static final d f1060a = new d();

    /* renamed from: d, reason: collision with root package name */
    public static final String[] f1063d = {"event", "_locale", "_appVersion", "_deviceOS", "_platform", "_deviceModel", "_nativeAppID", "_nativeAppShortVersion", "_timezone", "_carrier", "_deviceOSTypeName", "_deviceOSVersion", "_remainingDiskGB"};

    public static final void a(String event, Bundle params) {
        if (O2.a.b(d.class)) {
            return;
        }
        try {
            k.f(params, "params");
            k.f(event, "event");
            params.putString("event", event);
            StringBuilder sb = new StringBuilder();
            Locale locale = N.f3512i;
            String language = locale != null ? locale.getLanguage() : null;
            String str = StringUtils.EMPTY;
            if (language == null) {
                language = StringUtils.EMPTY;
            }
            sb.append(language);
            sb.append('_');
            Locale locale2 = N.f3512i;
            String country = locale2 != null ? locale2.getCountry() : null;
            if (country == null) {
                country = StringUtils.EMPTY;
            }
            sb.append(country);
            params.putString("_locale", sb.toString());
            String str2 = N.f3511h;
            if (str2 == null) {
                str2 = StringUtils.EMPTY;
            }
            params.putString("_appVersion", str2);
            params.putString("_deviceOS", "ANDROID");
            params.putString("_platform", "mobile");
            String str3 = Build.MODEL;
            if (str3 == null) {
                str3 = StringUtils.EMPTY;
            }
            params.putString("_deviceModel", str3);
            params.putString("_nativeAppID", s.b());
            String str4 = N.f3511h;
            if (str4 != null) {
                str = str4;
            }
            params.putString("_nativeAppShortVersion", str);
            params.putString("_timezone", N.f3509f);
            params.putString("_carrier", N.f3510g);
            params.putString("_deviceOSTypeName", "ANDROID");
            params.putString("_deviceOSVersion", Build.VERSION.RELEASE);
            params.putLong("_remainingDiskGB", N.f3507d);
        } catch (Throwable th) {
            O2.a.a(th, d.class);
        }
    }

    public static final String b(JSONObject jSONObject) {
        if (!O2.a.b(d.class)) {
            try {
                Iterator<String> keys = jSONObject.keys();
                if (keys.hasNext()) {
                    return keys.next();
                }
            } catch (Throwable th) {
                O2.a.a(th, d.class);
                return null;
            }
        }
        return null;
    }

    public static final String c(Bundle bundle) {
        String optString;
        if (O2.a.b(d.class)) {
            return null;
        }
        try {
            JSONArray jSONArray = f1062c;
            if (jSONArray == null) {
                return "[]";
            }
            if (jSONArray != null && jSONArray.length() == 0) {
                return "[]";
            }
            JSONArray jSONArray2 = f1062c;
            k.d(jSONArray2, "null cannot be cast to non-null type org.json.JSONArray");
            ArrayList arrayList = new ArrayList();
            int length = jSONArray2.length();
            for (int i9 = 0; i9 < length; i9++) {
                String optString2 = jSONArray2.optString(i9);
                if (optString2 != null) {
                    JSONObject jSONObject = new JSONObject(optString2);
                    long optLong = jSONObject.optLong("id");
                    if (optLong != 0 && (optString = jSONObject.optString("rule")) != null && d(optString, bundle)) {
                        arrayList.add(Long.valueOf(optLong));
                    }
                }
            }
            String jSONArray3 = new JSONArray((Collection) arrayList).toString();
            k.e(jSONArray3, "JSONArray(res).toString()");
            return jSONArray3;
        } catch (Throwable th) {
            O2.a.a(th, d.class);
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
        if (!O2.a.b(d.class) && str != null && bundle != null) {
            try {
                JSONObject jSONObject2 = new JSONObject(str);
                String b9 = b(jSONObject2);
                if (b9 != null) {
                    Object obj = jSONObject2.get(b9);
                    int hashCode = b9.hashCode();
                    if (hashCode != 3555) {
                        if (hashCode != 96727) {
                            if (hashCode == 109267 && b9.equals("not")) {
                                return !d(obj.toString(), bundle);
                            }
                        } else if (b9.equals("and")) {
                            JSONArray jSONArray = (JSONArray) obj;
                            if (jSONArray != null) {
                                int length = jSONArray.length();
                                for (int i9 = 0; i9 < length; i9++) {
                                    if (d(jSONArray.get(i9).toString(), bundle)) {
                                    }
                                }
                                return true;
                            }
                        }
                        jSONObject = (JSONObject) obj;
                        if (jSONObject == null) {
                            return g(b9, jSONObject, bundle);
                        }
                    } else {
                        if (b9.equals("or")) {
                            JSONArray jSONArray2 = (JSONArray) obj;
                            if (jSONArray2 != null) {
                                int length2 = jSONArray2.length();
                                for (int i10 = 0; i10 < length2; i10++) {
                                    if (d(jSONArray2.get(i10).toString(), bundle)) {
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
                O2.a.a(th, d.class);
            }
        }
        return false;
    }

    public static final void e(String event, Bundle bundle) {
        if (O2.a.b(d.class)) {
            return;
        }
        try {
            k.f(event, "event");
            if (!f1061b || bundle == null) {
                return;
            }
            try {
                a(event, bundle);
                bundle.putString("_audiencePropertyIds", c(bundle));
                bundle.putString("cs_maca", "1");
                f(bundle);
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            O2.a.a(th, d.class);
        }
    }

    public static final void f(Bundle params) {
        if (O2.a.b(d.class)) {
            return;
        }
        try {
            k.f(params, "params");
            String[] strArr = f1063d;
            for (int i9 = 0; i9 < 13; i9++) {
                params.remove(strArr[i9]);
            }
        } catch (Throwable th) {
            O2.a.a(th, d.class);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0076, code lost:
    
        if (r7 == null) goto L33;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0350 A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:6:0x000b, B:9:0x0013, B:13:0x004a, B:16:0x0055, B:24:0x0069, B:26:0x0083, B:27:0x0087, B:30:0x008c, B:34:0x0096, B:36:0x00b0, B:40:0x00ba, B:45:0x00c7, B:51:0x0239, B:54:0x0241, B:55:0x0245, B:57:0x024b, B:64:0x00d1, B:68:0x00db, B:70:0x00f5, B:76:0x027b, B:80:0x0283, B:81:0x0287, B:83:0x028d, B:90:0x00ff, B:94:0x0109, B:96:0x0123, B:100:0x01d3, B:104:0x012d, B:108:0x01b7, B:112:0x0137, B:116:0x0191, B:120:0x0141, B:124:0x014b, B:128:0x0219, B:132:0x0155, B:136:0x015f, B:141:0x0350, B:143:0x0169, B:147:0x01e9, B:151:0x0173, B:155:0x017d, B:159:0x0205, B:161:0x0187, B:165:0x01a3, B:169:0x01ad, B:173:0x01c9, B:177:0x01df, B:181:0x01fb, B:185:0x020f, B:189:0x022b, B:193:0x026d, B:197:0x02af, B:201:0x02b9, B:205:0x02d5, B:209:0x02df, B:211:0x02e9, B:217:0x033b, B:219:0x02f3, B:223:0x02fd, B:225:0x031d, B:229:0x0326, B:231:0x032f, B:235:0x0344, B:239:0x0359, B:243:0x0362, B:247:0x007a, B:260:0x0046, B:253:0x002b, B:255:0x0037), top: B:5:0x000b, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01f9  */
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
        if (!O2.a.b(d.class)) {
            try {
                String b9 = b(jSONObject);
                if (b9 != null) {
                    String pattern = jSONObject.get(b9).toString();
                    JSONArray optJSONArray = jSONObject.optJSONArray(b9);
                    if (!O2.a.b(d.class) && optJSONArray != null) {
                        try {
                            arrayList = new ArrayList();
                            int length = optJSONArray.length();
                            for (int i9 = 0; i9 < length; i9++) {
                                arrayList.add(optJSONArray.get(i9).toString());
                            }
                        } catch (Throwable th) {
                            O2.a.a(th, d.class);
                        }
                        if (!b9.equals("exists")) {
                            return bundle != null && bundle.containsKey(str) == Boolean.parseBoolean(pattern);
                        }
                        if (bundle != null) {
                            String lowerCase = str.toLowerCase(Locale.ROOT);
                            k.e(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                            obj = bundle.get(lowerCase);
                        }
                        Object obj2 = bundle != null ? bundle.get(str) : null;
                        if (obj2 != null) {
                            obj = obj2;
                            switch (b9.hashCode()) {
                                case -1729128927:
                                    if (b9.equals("i_not_contains")) {
                                        String obj3 = obj.toString();
                                        Locale locale = Locale.ROOT;
                                        String lowerCase2 = obj3.toLowerCase(locale);
                                        k.e(lowerCase2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                                        String lowerCase3 = pattern.toLowerCase(locale);
                                        k.e(lowerCase3, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                                        if (P7.h.E(lowerCase2, lowerCase3)) {
                                        }
                                        break;
                                    } else {
                                        break;
                                    }
                                case -1179774633:
                                    if (!b9.equals("is_any")) {
                                        break;
                                    }
                                    if (arrayList != null) {
                                        break;
                                    }
                                    break;
                                case -1039699439:
                                    if (!b9.equals("not_in")) {
                                        break;
                                    }
                                    if (arrayList != null) {
                                        break;
                                    } else {
                                        break;
                                    }
                                case -969266188:
                                    if (b9.equals("starts_with")) {
                                        break;
                                    } else {
                                        break;
                                    }
                                case -966353971:
                                    if (b9.equals("regex_match")) {
                                        k.f(pattern, "pattern");
                                        Pattern compile = Pattern.compile(pattern);
                                        k.e(compile, "compile(...)");
                                        String input = obj.toString();
                                        k.f(input, "input");
                                        break;
                                    } else {
                                        break;
                                    }
                                case -665609109:
                                    if (!b9.equals("is_not_any")) {
                                        break;
                                    }
                                    if (arrayList != null) {
                                    }
                                    break;
                                case -567445985:
                                    if (b9.equals("contains")) {
                                        break;
                                    } else {
                                        break;
                                    }
                                case -327990090:
                                    if (b9.equals("i_str_neq")) {
                                        String obj4 = obj.toString();
                                        Locale locale2 = Locale.ROOT;
                                        String lowerCase4 = obj4.toLowerCase(locale2);
                                        k.e(lowerCase4, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                                        String lowerCase5 = pattern.toLowerCase(locale2);
                                        k.e(lowerCase5, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                                        if (!lowerCase4.equals(lowerCase5)) {
                                            break;
                                        }
                                    } else {
                                        break;
                                    }
                                    break;
                                case -159812115:
                                    if (!b9.equals("i_is_any")) {
                                        break;
                                    }
                                    if (arrayList != null && !arrayList.isEmpty()) {
                                        for (String str2 : arrayList) {
                                            Locale locale3 = Locale.ROOT;
                                            String lowerCase6 = str2.toLowerCase(locale3);
                                            k.e(lowerCase6, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                                            String lowerCase7 = obj.toString().toLowerCase(locale3);
                                            k.e(lowerCase7, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                                            if (lowerCase6.equals(lowerCase7)) {
                                                break;
                                            }
                                        }
                                        break;
                                    }
                                    break;
                                case -92753547:
                                    if (!b9.equals("i_str_not_in")) {
                                        break;
                                    }
                                    if (arrayList != null) {
                                        break;
                                    } else {
                                        if (!arrayList.isEmpty()) {
                                            for (String str3 : arrayList) {
                                                Locale locale4 = Locale.ROOT;
                                                String lowerCase8 = str3.toLowerCase(locale4);
                                                k.e(lowerCase8, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                                                String lowerCase9 = obj.toString().toLowerCase(locale4);
                                                k.e(lowerCase9, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                                                if (lowerCase8.equals(lowerCase9)) {
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    }
                                case PipesConfigBase.DEFAULT_STALE_FETCHER_DELAY_SECONDS /* 60 */:
                                    if (!b9.equals("<")) {
                                        break;
                                    }
                                    if (Double.parseDouble(obj.toString()) >= Double.parseDouble(pattern)) {
                                        break;
                                    }
                                    break;
                                case 61:
                                    if (!b9.equals("=")) {
                                        break;
                                    }
                                    break;
                                case 62:
                                    if (!b9.equals(">")) {
                                        break;
                                    }
                                    if (Double.parseDouble(obj.toString()) <= Double.parseDouble(pattern)) {
                                        break;
                                    }
                                    break;
                                case 1084:
                                    if (!b9.equals("!=")) {
                                        break;
                                    }
                                    if (!k.a(obj.toString(), pattern)) {
                                        break;
                                    }
                                    break;
                                case 1921:
                                    if (!b9.equals("<=")) {
                                        break;
                                    }
                                    if (Double.parseDouble(obj.toString()) <= Double.parseDouble(pattern)) {
                                        break;
                                    }
                                    break;
                                case 1952:
                                    if (!b9.equals("==")) {
                                        break;
                                    }
                                    break;
                                case 1983:
                                    if (!b9.equals(">=")) {
                                        break;
                                    }
                                    if (Double.parseDouble(obj.toString()) >= Double.parseDouble(pattern)) {
                                        break;
                                    }
                                    break;
                                case 3244:
                                    if (!b9.equals("eq")) {
                                        break;
                                    }
                                    break;
                                case 3294:
                                    if (!b9.equals("ge")) {
                                        break;
                                    }
                                    if (Double.parseDouble(obj.toString()) >= Double.parseDouble(pattern)) {
                                    }
                                    break;
                                case 3309:
                                    if (!b9.equals("gt")) {
                                        break;
                                    }
                                    if (Double.parseDouble(obj.toString()) <= Double.parseDouble(pattern)) {
                                    }
                                    break;
                                case 3365:
                                    if (!b9.equals("in")) {
                                        break;
                                    }
                                    if (arrayList != null) {
                                    }
                                    break;
                                case 3449:
                                    if (!b9.equals("le")) {
                                        break;
                                    }
                                    if (Double.parseDouble(obj.toString()) <= Double.parseDouble(pattern)) {
                                    }
                                    break;
                                case 3464:
                                    if (!b9.equals("lt")) {
                                        break;
                                    }
                                    if (Double.parseDouble(obj.toString()) >= Double.parseDouble(pattern)) {
                                    }
                                    break;
                                case 3511:
                                    if (!b9.equals("ne")) {
                                        break;
                                    }
                                    if (!k.a(obj.toString(), pattern)) {
                                    }
                                    break;
                                case 102680:
                                    if (!b9.equals("gte")) {
                                        break;
                                    }
                                    if (Double.parseDouble(obj.toString()) >= Double.parseDouble(pattern)) {
                                    }
                                    break;
                                case 107485:
                                    if (!b9.equals("lte")) {
                                        break;
                                    }
                                    if (Double.parseDouble(obj.toString()) <= Double.parseDouble(pattern)) {
                                    }
                                    break;
                                case 108954:
                                    if (!b9.equals("neq")) {
                                        break;
                                    }
                                    if (!k.a(obj.toString(), pattern)) {
                                    }
                                    break;
                                case 127966736:
                                    if (b9.equals("i_str_eq")) {
                                        String obj5 = obj.toString();
                                        Locale locale5 = Locale.ROOT;
                                        String lowerCase10 = obj5.toLowerCase(locale5);
                                        k.e(lowerCase10, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                                        String lowerCase11 = pattern.toLowerCase(locale5);
                                        k.e(lowerCase11, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                                        break;
                                    } else {
                                        break;
                                    }
                                case 127966857:
                                    if (!b9.equals("i_str_in")) {
                                        break;
                                    }
                                    if (arrayList != null) {
                                        while (r9.hasNext()) {
                                        }
                                        break;
                                    }
                                case 363990325:
                                    if (b9.equals("i_contains")) {
                                        String obj6 = obj.toString();
                                        Locale locale6 = Locale.ROOT;
                                        String lowerCase12 = obj6.toLowerCase(locale6);
                                        k.e(lowerCase12, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                                        String lowerCase13 = pattern.toLowerCase(locale6);
                                        k.e(lowerCase13, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                                        break;
                                    } else {
                                        break;
                                    }
                                case 1091487233:
                                    if (!b9.equals("i_is_not_any")) {
                                        break;
                                    }
                                    if (arrayList != null) {
                                    }
                                    break;
                                case 1918401035:
                                    if (!b9.equals("not_contains") || P7.h.E(obj.toString(), pattern)) {
                                    }
                                    break;
                                case 1961112862:
                                    if (b9.equals("i_starts_with")) {
                                        String obj7 = obj.toString();
                                        Locale locale7 = Locale.ROOT;
                                        String lowerCase14 = obj7.toLowerCase(locale7);
                                        k.e(lowerCase14, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                                        String lowerCase15 = pattern.toLowerCase(locale7);
                                        k.e(lowerCase15, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                                        break;
                                    } else {
                                        break;
                                    }
                            }
                        }
                    }
                    arrayList = null;
                    if (!b9.equals("exists")) {
                    }
                }
            } catch (Throwable th2) {
                O2.a.a(th2, d.class);
                return false;
            }
        }
        return false;
    }
}
