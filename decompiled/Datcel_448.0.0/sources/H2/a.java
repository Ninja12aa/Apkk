package H2;

import A6.l;
import J2.N;
import P7.h;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import java.io.File;
import java.io.FileInputStream;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.jvm.internal.k;
import org.apache.tika.parser.external.ExternalParsersConfigReaderMetKeys;
import org.apache.tika.utils.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p7.C1073K;
import q2.z;
import r2.C1196j;
import v2.C1389e;
import x7.C1496e;
import y7.s;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f2816a = new a();

    /* renamed from: b, reason: collision with root package name */
    public static Object f2817b;

    /* renamed from: c, reason: collision with root package name */
    public static Object f2818c;

    /* renamed from: d, reason: collision with root package name */
    public static Object f2819d;

    /* renamed from: e, reason: collision with root package name */
    public static JSONObject f2820e;

    /* renamed from: f, reason: collision with root package name */
    public static boolean f2821f;

    public static final boolean a(String str, String str2) {
        HashSet hashSet = f.f2836e;
        b bVar = b.f2822a;
        String str3 = null;
        if (!O2.a.b(b.class)) {
            try {
                LinkedHashMap linkedHashMap = b.f2823b;
                if (linkedHashMap.containsKey(str)) {
                    str3 = (String) linkedHashMap.get(str);
                }
            } catch (Throwable th) {
                O2.a.a(th, b.class);
            }
        }
        if (str3 == null) {
            return false;
        }
        if (!str3.equals("other")) {
            N.L(new l(12, str3, str2));
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0080 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(View hostView, View view, String str) {
        HashSet hashSet;
        Field field;
        Field field2;
        Object obj;
        k.f(hostView, "hostView");
        int hashCode = hostView.hashCode();
        HashSet hashSet2 = f.f2836e;
        HashSet hashSet3 = null;
        if (!O2.a.b(f.class)) {
            try {
                hashSet = f.f2836e;
            } catch (Throwable th) {
                O2.a.a(th, f.class);
            }
            if (hashSet.contains(Integer.valueOf(hashCode))) {
                f fVar = new f(hostView, view, str);
                if (!O2.a.b(C1389e.class)) {
                    try {
                        try {
                            field = Class.forName("android.view.View").getDeclaredField("mListenerInfo");
                        } catch (ClassNotFoundException | NoSuchFieldException unused) {
                            field = null;
                        }
                        try {
                            field2 = Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnClickListener");
                        } catch (ClassNotFoundException | NoSuchFieldException unused2) {
                            field2 = null;
                            if (field != null) {
                            }
                            hostView.setOnClickListener(fVar);
                            if (!O2.a.b(f.class)) {
                            }
                            hashSet3.add(Integer.valueOf(hashCode));
                            return;
                        }
                        if (field != null || field2 == null) {
                            hostView.setOnClickListener(fVar);
                        } else {
                            field.setAccessible(true);
                            field2.setAccessible(true);
                            try {
                                field.setAccessible(true);
                                obj = field.get(hostView);
                            } catch (IllegalAccessException unused3) {
                                obj = null;
                            }
                            if (obj == null) {
                                hostView.setOnClickListener(fVar);
                            } else {
                                field2.set(obj, fVar);
                            }
                        }
                    } catch (Exception unused4) {
                    } catch (Throwable th2) {
                        O2.a.a(th2, C1389e.class);
                    }
                }
                if (!O2.a.b(f.class)) {
                    try {
                        hashSet3 = f.f2836e;
                    } catch (Throwable th3) {
                        O2.a.a(th3, f.class);
                    }
                }
                hashSet3.add(Integer.valueOf(hashCode));
                return;
            }
            return;
        }
        hashSet = null;
        if (hashSet.contains(Integer.valueOf(hashCode))) {
        }
    }

    public static final float[] c(String str, JSONObject jSONObject) {
        String lowerCase;
        JSONObject jSONObject2;
        String screenName;
        JSONArray jSONArray;
        a aVar;
        JSONObject d4;
        if (!O2.a.b(a.class)) {
            try {
                if (f2821f) {
                    float[] fArr = new float[30];
                    for (int i9 = 0; i9 < 30; i9++) {
                        fArr[i9] = 0.0f;
                    }
                    try {
                        lowerCase = str.toLowerCase();
                        k.e(lowerCase, "this as java.lang.String).toLowerCase()");
                        jSONObject2 = new JSONObject(jSONObject.optJSONObject("view").toString());
                        screenName = jSONObject.optString("screenname");
                        jSONArray = new JSONArray();
                        aVar = f2816a;
                        aVar.k(jSONObject2, jSONArray);
                        aVar.n(fArr, aVar.i(jSONObject2));
                        d4 = aVar.d(jSONObject2);
                    } catch (JSONException unused) {
                    }
                    if (d4 != null) {
                        k.e(screenName, "screenName");
                        String jSONObject3 = jSONObject2.toString();
                        k.e(jSONObject3, "viewTree.toString()");
                        aVar.n(fArr, aVar.h(d4, jSONArray, screenName, jSONObject3, lowerCase));
                        return fArr;
                    }
                }
            } catch (Throwable th) {
                O2.a.a(th, a.class);
                return null;
            }
        }
        return null;
    }

    public static final String e(String buttonText, String activityName, String str) {
        if (O2.a.b(a.class)) {
            return null;
        }
        try {
            k.f(buttonText, "buttonText");
            k.f(activityName, "activityName");
            String lowerCase = (str + " | " + activityName + ", " + buttonText).toLowerCase();
            k.e(lowerCase, "this as java.lang.String).toLowerCase()");
            return lowerCase;
        } catch (Throwable th) {
            O2.a.a(th, a.class);
            return null;
        }
    }

    public static final void f(File file) {
        if (O2.a.b(a.class)) {
            return;
        }
        try {
            try {
                f2820e = new JSONObject();
                FileInputStream fileInputStream = new FileInputStream(file);
                byte[] bArr = new byte[fileInputStream.available()];
                fileInputStream.read(bArr);
                fileInputStream.close();
                f2820e = new JSONObject(new String(bArr, P7.a.f5348a));
                f2817b = s.F(new C1496e("ENGLISH", "1"), new C1496e("GERMAN", "2"), new C1496e("SPANISH", "3"), new C1496e("JAPANESE", "4"));
                f2818c = s.F(new C1496e("VIEW_CONTENT", "0"), new C1496e("SEARCH", "1"), new C1496e("ADD_TO_CART", "2"), new C1496e("ADD_TO_WISHLIST", "3"), new C1496e("INITIATE_CHECKOUT", "4"), new C1496e("ADD_PAYMENT_INFO", "5"), new C1496e("PURCHASE", "6"), new C1496e("LEAD", "7"), new C1496e("COMPLETE_REGISTRATION", "8"));
                f2819d = s.F(new C1496e("BUTTON_TEXT", "1"), new C1496e("PAGE_TITLE", "2"), new C1496e("RESOLVED_DOCUMENT_LINK", "3"), new C1496e("BUTTON_ID", "4"));
                f2821f = true;
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            O2.a.a(th, a.class);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void j(String event, String str, float[] fArr) {
        boolean contains;
        boolean contains2;
        d dVar = d.f2828a;
        if (!O2.a.b(d.class)) {
            try {
                k.f(event, "event");
                contains = d.f2830c.contains(event);
            } catch (Throwable th) {
                O2.a.a(th, d.class);
            }
            if (!contains) {
                C1196j c1196j = new C1196j(q2.s.a(), (String) null);
                if (O2.a.b(c1196j)) {
                    return;
                }
                try {
                    Bundle bundle = new Bundle();
                    bundle.putString("_is_suggested_event", "1");
                    bundle.putString("_button_text", str);
                    c1196j.d(event, bundle);
                    return;
                } catch (Throwable th2) {
                    O2.a.a(th2, c1196j);
                    return;
                }
            }
            if (!O2.a.b(d.class)) {
                try {
                    k.f(event, "event");
                    contains2 = d.f2831d.contains(event);
                } catch (Throwable th3) {
                    O2.a.a(th3, d.class);
                }
                if (contains2) {
                    return;
                }
                Bundle bundle2 = new Bundle();
                try {
                    bundle2.putString("event_name", event);
                    JSONObject jSONObject = new JSONObject();
                    StringBuilder sb = new StringBuilder();
                    for (float f9 : fArr) {
                        sb.append(f9);
                        sb.append(",");
                    }
                    jSONObject.put("dense", sb.toString());
                    jSONObject.put("button_text", str);
                    bundle2.putString(ExternalParsersConfigReaderMetKeys.METADATA_TAG, jSONObject.toString());
                    String str2 = z.f15587j;
                    z v9 = C1073K.v(null, String.format(Locale.US, "%s/suggested_events", Arrays.copyOf(new Object[]{q2.s.b()}, 1)), null, null);
                    v9.f15592d = bundle2;
                    v9.c();
                    return;
                } catch (JSONException unused) {
                    return;
                }
            }
            contains2 = false;
            if (contains2) {
            }
        }
        contains = false;
        if (!contains) {
        }
    }

    public JSONObject d(JSONObject jSONObject) {
        if (!O2.a.b(this)) {
            try {
                if (jSONObject.optBoolean("is_interacted")) {
                    return jSONObject;
                }
                JSONArray optJSONArray = jSONObject.optJSONArray("childviews");
                if (optJSONArray != null) {
                    int length = optJSONArray.length();
                    for (int i9 = 0; i9 < length; i9++) {
                        JSONObject jSONObject2 = optJSONArray.getJSONObject(i9);
                        k.e(jSONObject2, "children.getJSONObject(i)");
                        JSONObject d4 = d(jSONObject2);
                        if (d4 != null) {
                            return d4;
                        }
                    }
                }
            } catch (JSONException unused) {
            } catch (Throwable th) {
                O2.a.a(th, this);
            }
        }
        return null;
    }

    public boolean g(String[] strArr, String[] strArr2) {
        if (!O2.a.b(this)) {
            try {
                for (String str : strArr) {
                    for (String str2 : strArr2) {
                        if (h.E(str2, str)) {
                            return true;
                        }
                    }
                }
            } catch (Throwable th) {
                O2.a.a(th, this);
                return false;
            }
        }
        return false;
    }

    public float[] h(JSONObject jSONObject, JSONArray jSONArray, String str, String str2, String str3) {
        float[] fArr;
        float[] fArr2 = null;
        if (O2.a.b(this)) {
            return null;
        }
        try {
            float[] fArr3 = new float[30];
            int i9 = 0;
            int i10 = 0;
            while (true) {
                if (i10 >= 30) {
                    break;
                }
                fArr3[i10] = 0.0f;
                i10++;
            }
            int length = jSONArray.length();
            fArr3[3] = length > 1 ? length - 1.0f : 0.0f;
            try {
                int length2 = jSONArray.length();
                while (i9 < length2) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i9);
                    fArr = fArr2;
                    try {
                        try {
                            k.e(jSONObject2, "siblings.getJSONObject(i)");
                            if (!O2.a.b(this)) {
                                try {
                                    if (((jSONObject2.optInt("classtypebitmask") & 1) << 5) > 0) {
                                        fArr3[9] = fArr3[9] + 1.0f;
                                    }
                                } catch (Throwable th) {
                                    O2.a.a(th, this);
                                }
                            }
                            i9++;
                            fArr2 = fArr;
                        } catch (JSONException unused) {
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        O2.a.a(th, this);
                        return fArr;
                    }
                }
            } catch (JSONException unused2) {
            }
            fArr = fArr2;
            fArr3[13] = -1.0f;
            fArr3[14] = -1.0f;
            String str4 = str + '|' + str3;
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            o(jSONObject, sb2, sb);
            String sb3 = sb.toString();
            k.e(sb3, "hintSB.toString()");
            String sb4 = sb2.toString();
            k.e(sb4, "textSB.toString()");
            fArr3[15] = m("COMPLETE_REGISTRATION", "BUTTON_TEXT", sb4) ? 1.0f : 0.0f;
            fArr3[16] = m("COMPLETE_REGISTRATION", "PAGE_TITLE", str4) ? 1.0f : 0.0f;
            fArr3[17] = m("COMPLETE_REGISTRATION", "BUTTON_ID", sb3) ? 1.0f : 0.0f;
            fArr3[18] = h.E(str2, "password") ? 1.0f : 0.0f;
            fArr3[19] = l("(?i)(confirm.*password)|(password.*(confirmation|confirm)|confirmation)", str2) ? 1.0f : 0.0f;
            fArr3[20] = l("(?i)(sign in)|login|signIn", str2) ? 1.0f : 0.0f;
            fArr3[21] = l("(?i)(sign.*(up|now)|registration|register|(create|apply).*(profile|account)|open.*account|account.*(open|creation|application)|enroll|join.*now)", str2) ? 1.0f : 0.0f;
            fArr3[22] = m("PURCHASE", "BUTTON_TEXT", sb4) ? 1.0f : 0.0f;
            fArr3[24] = m("PURCHASE", "PAGE_TITLE", str4) ? 1.0f : 0.0f;
            fArr3[25] = l("(?i)add to(\\s|\\Z)|update(\\s|\\Z)|cart", sb4) ? 1.0f : 0.0f;
            fArr3[27] = l("(?i)add to(\\s|\\Z)|update(\\s|\\Z)|cart|shop|buy", str4) ? 1.0f : 0.0f;
            fArr3[28] = m("LEAD", "BUTTON_TEXT", sb4) ? 1.0f : 0.0f;
            fArr3[29] = m("LEAD", "PAGE_TITLE", str4) ? 1.0f : 0.0f;
            return fArr3;
        } catch (Throwable th3) {
            th = th3;
            fArr = fArr2;
        }
    }

    public float[] i(JSONObject jSONObject) {
        if (O2.a.b(this)) {
            return null;
        }
        try {
            float[] fArr = new float[30];
            for (int i9 = 0; i9 < 30; i9++) {
                fArr[i9] = 0.0f;
            }
            String optString = jSONObject.optString("text");
            k.e(optString, "node.optString(TEXT_KEY)");
            String lowerCase = optString.toLowerCase();
            k.e(lowerCase, "this as java.lang.String).toLowerCase()");
            String optString2 = jSONObject.optString("hint");
            k.e(optString2, "node.optString(HINT_KEY)");
            String lowerCase2 = optString2.toLowerCase();
            k.e(lowerCase2, "this as java.lang.String).toLowerCase()");
            String optString3 = jSONObject.optString("classname");
            k.e(optString3, "node.optString(CLASS_NAME_KEY)");
            String lowerCase3 = optString3.toLowerCase();
            k.e(lowerCase3, "this as java.lang.String).toLowerCase()");
            int optInt = jSONObject.optInt("inputtype", -1);
            String[] strArr = {lowerCase, lowerCase2};
            if (g(new String[]{"$", "amount", "price", "total"}, strArr)) {
                fArr[0] = fArr[0] + 1.0f;
            }
            if (g(new String[]{"password", "pwd"}, strArr)) {
                fArr[1] = fArr[1] + 1.0f;
            }
            if (g(new String[]{"tel", "phone"}, strArr)) {
                fArr[2] = fArr[2] + 1.0f;
            }
            if (g(new String[]{"search"}, strArr)) {
                fArr[4] = fArr[4] + 1.0f;
            }
            if (optInt >= 0) {
                fArr[5] = fArr[5] + 1.0f;
            }
            if (optInt == 2 || optInt == 3) {
                fArr[6] = fArr[6] + 1.0f;
            }
            if (optInt == 32 || Patterns.EMAIL_ADDRESS.matcher(lowerCase).matches()) {
                fArr[7] = fArr[7] + 1.0f;
            }
            if (h.E(lowerCase3, "checkbox")) {
                fArr[8] = fArr[8] + 1.0f;
            }
            if (g(new String[]{"complete", "confirm", "done", "submit"}, new String[]{lowerCase})) {
                fArr[10] = fArr[10] + 1.0f;
            }
            if (h.E(lowerCase3, "radio") && h.E(lowerCase3, "button")) {
                fArr[12] = fArr[12] + 1.0f;
            }
            try {
                JSONArray optJSONArray = jSONObject.optJSONArray("childviews");
                int length = optJSONArray.length();
                for (int i10 = 0; i10 < length; i10++) {
                    JSONObject jSONObject2 = optJSONArray.getJSONObject(i10);
                    k.e(jSONObject2, "childViews.getJSONObject(i)");
                    n(fArr, i(jSONObject2));
                }
            } catch (JSONException unused) {
            }
            return fArr;
        } catch (Throwable th) {
            O2.a.a(th, this);
            return null;
        }
    }

    public boolean k(JSONObject jSONObject, JSONArray jSONArray) {
        boolean z8;
        if (!O2.a.b(this)) {
            try {
                if (jSONObject.optBoolean("is_interacted")) {
                    return true;
                }
                JSONArray optJSONArray = jSONObject.optJSONArray("childviews");
                int length = optJSONArray.length();
                int i9 = 0;
                while (true) {
                    if (i9 >= length) {
                        z8 = false;
                        break;
                    }
                    if (optJSONArray.getJSONObject(i9).optBoolean("is_interacted")) {
                        z8 = true;
                        break;
                    }
                    i9++;
                }
                boolean z9 = z8;
                JSONArray jSONArray2 = new JSONArray();
                if (z8) {
                    int length2 = optJSONArray.length();
                    for (int i10 = 0; i10 < length2; i10++) {
                        jSONArray.put(optJSONArray.getJSONObject(i10));
                    }
                    return z9;
                }
                int length3 = optJSONArray.length();
                for (int i11 = 0; i11 < length3; i11++) {
                    JSONObject child = optJSONArray.getJSONObject(i11);
                    k.e(child, "child");
                    if (k(child, jSONArray)) {
                        jSONArray2.put(child);
                        z9 = true;
                    }
                }
                jSONObject.put("childviews", jSONArray2);
                return z9;
            } catch (JSONException unused) {
            } catch (Throwable th) {
                O2.a.a(th, this);
            }
        }
        return false;
    }

    public boolean l(String str, String str2) {
        if (O2.a.b(this)) {
            return false;
        }
        try {
            return Pattern.compile(str).matcher(str2).find();
        } catch (Throwable th) {
            O2.a.a(th, this);
            return false;
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, java.util.Map] */
    public boolean m(String str, String str2, String str3) {
        JSONObject optJSONObject;
        JSONObject optJSONObject2;
        if (!O2.a.b(this)) {
            try {
                JSONObject jSONObject = f2820e;
                String str4 = null;
                if (jSONObject == null) {
                    k.k("rules");
                    throw null;
                }
                JSONObject optJSONObject3 = jSONObject.optJSONObject("rulesForLanguage");
                if (optJSONObject3 != null) {
                    ?? r42 = f2817b;
                    if (r42 == 0) {
                        k.k("languageInfo");
                        throw null;
                    }
                    JSONObject optJSONObject4 = optJSONObject3.optJSONObject((String) r42.get("ENGLISH"));
                    if (optJSONObject4 != null && (optJSONObject = optJSONObject4.optJSONObject("rulesForEvent")) != null) {
                        ?? r12 = f2818c;
                        if (r12 == 0) {
                            k.k("eventInfo");
                            throw null;
                        }
                        JSONObject optJSONObject5 = optJSONObject.optJSONObject((String) r12.get(str));
                        if (optJSONObject5 != null && (optJSONObject2 = optJSONObject5.optJSONObject("positiveRules")) != null) {
                            ?? r02 = f2819d;
                            if (r02 == 0) {
                                k.k("textTypeInfo");
                                throw null;
                            }
                            str4 = optJSONObject2.optString((String) r02.get(str2));
                        }
                    }
                }
                if (str4 != null) {
                    return l(str4, str3);
                }
            } catch (Throwable th) {
                O2.a.a(th, this);
                return false;
            }
        }
        return false;
    }

    public void n(float[] fArr, float[] fArr2) {
        if (O2.a.b(this)) {
            return;
        }
        try {
            int length = fArr.length;
            for (int i9 = 0; i9 < length; i9++) {
                fArr[i9] = fArr[i9] + fArr2[i9];
            }
        } catch (Throwable th) {
            O2.a.a(th, this);
        }
    }

    public void o(JSONObject jSONObject, StringBuilder sb, StringBuilder sb2) {
        if (O2.a.b(this)) {
            return;
        }
        try {
            String optString = jSONObject.optString("text", StringUtils.EMPTY);
            k.e(optString, "view.optString(TEXT_KEY, \"\")");
            String lowerCase = optString.toLowerCase();
            k.e(lowerCase, "this as java.lang.String).toLowerCase()");
            String optString2 = jSONObject.optString("hint", StringUtils.EMPTY);
            k.e(optString2, "view.optString(HINT_KEY, \"\")");
            String lowerCase2 = optString2.toLowerCase();
            k.e(lowerCase2, "this as java.lang.String).toLowerCase()");
            if (lowerCase.length() > 0) {
                sb.append(lowerCase);
                sb.append(StringUtils.SPACE);
            }
            if (lowerCase2.length() > 0) {
                sb2.append(lowerCase2);
                sb2.append(StringUtils.SPACE);
            }
            JSONArray optJSONArray = jSONObject.optJSONArray("childviews");
            if (optJSONArray == null) {
                return;
            }
            int length = optJSONArray.length();
            for (int i9 = 0; i9 < length; i9++) {
                try {
                    JSONObject currentChildView = optJSONArray.getJSONObject(i9);
                    k.e(currentChildView, "currentChildView");
                    o(currentChildView, sb, sb2);
                } catch (JSONException unused) {
                }
            }
        } catch (Throwable th) {
            O2.a.a(th, this);
        }
    }
}
