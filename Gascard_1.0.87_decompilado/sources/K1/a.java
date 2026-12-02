package K1;

import B.RunnableC0004c;
import G5.i;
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
import o4.C1501b;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import s5.C1678f;
import t1.C1693A;
import t1.s;
import u1.C1776k;
import y1.h;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f1626a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static Object f1627b;

    /* renamed from: c, reason: collision with root package name */
    public static Object f1628c;

    /* renamed from: d, reason: collision with root package name */
    public static Object f1629d;

    /* renamed from: e, reason: collision with root package name */
    public static JSONObject f1630e;

    /* renamed from: f, reason: collision with root package name */
    public static boolean f1631f;

    public static final boolean a(String str, String str2) {
        HashSet hashSet = f.f1646X;
        b bVar = b.f1632a;
        String str3 = null;
        if (!R1.a.b(b.class)) {
            try {
                LinkedHashMap linkedHashMap = b.f1633b;
                if (linkedHashMap.containsKey(str)) {
                    str3 = (String) linkedHashMap.get(str);
                }
            } catch (Throwable th) {
                R1.a.a(th, b.class);
            }
        }
        if (str3 == null) {
            return false;
        }
        if (!str3.equals("other")) {
            try {
                s.c().execute(new RunnableC0004c(str3, 11, str2));
            } catch (Exception unused) {
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0080 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(View view, View view2, String str) {
        HashSet hashSet;
        Field field;
        Field field2;
        Object obj;
        i.f("hostView", view);
        int hashCode = view.hashCode();
        HashSet hashSet2 = f.f1646X;
        HashSet hashSet3 = null;
        if (!R1.a.b(f.class)) {
            try {
                hashSet = f.f1646X;
            } catch (Throwable th) {
                R1.a.a(th, f.class);
            }
            if (hashSet.contains(Integer.valueOf(hashCode))) {
                f fVar = new f(view, view2, str);
                if (!R1.a.b(h.class)) {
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
                            if (field == null) {
                            }
                            view.setOnClickListener(fVar);
                            if (!R1.a.b(f.class)) {
                            }
                            hashSet3.add(Integer.valueOf(hashCode));
                            return;
                        }
                        if (field == null && field2 != null) {
                            field.setAccessible(true);
                            field2.setAccessible(true);
                            try {
                                field.setAccessible(true);
                                obj = field.get(view);
                            } catch (IllegalAccessException unused3) {
                                obj = null;
                            }
                            if (obj == null) {
                                view.setOnClickListener(fVar);
                            } else {
                                field2.set(obj, fVar);
                            }
                        } else {
                            view.setOnClickListener(fVar);
                        }
                    } catch (Exception unused4) {
                    } catch (Throwable th2) {
                        R1.a.a(th2, h.class);
                    }
                }
                if (!R1.a.b(f.class)) {
                    try {
                        hashSet3 = f.f1646X;
                    } catch (Throwable th3) {
                        R1.a.a(th3, f.class);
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
        String optString;
        JSONArray jSONArray;
        a aVar;
        JSONObject d6;
        if (!R1.a.b(a.class)) {
            try {
                if (f1631f) {
                    float[] fArr = new float[30];
                    for (int i6 = 0; i6 < 30; i6++) {
                        fArr[i6] = 0.0f;
                    }
                    try {
                        lowerCase = str.toLowerCase();
                        i.e("this as java.lang.String).toLowerCase()", lowerCase);
                        jSONObject2 = new JSONObject(jSONObject.optJSONObject("view").toString());
                        optString = jSONObject.optString("screenname");
                        jSONArray = new JSONArray();
                        aVar = f1626a;
                        aVar.k(jSONObject2, jSONArray);
                        aVar.n(fArr, aVar.i(jSONObject2));
                        d6 = aVar.d(jSONObject2);
                    } catch (JSONException unused) {
                    }
                    if (d6 != null) {
                        i.e("screenName", optString);
                        String jSONObject3 = jSONObject2.toString();
                        i.e("viewTree.toString()", jSONObject3);
                        aVar.n(fArr, aVar.h(d6, jSONArray, optString, jSONObject3, lowerCase));
                        return fArr;
                    }
                }
            } catch (Throwable th) {
                R1.a.a(th, a.class);
                return null;
            }
        }
        return null;
    }

    public static final String e(String str, String str2, String str3) {
        if (R1.a.b(a.class)) {
            return null;
        }
        try {
            i.f("buttonText", str);
            i.f("activityName", str2);
            String lowerCase = (str3 + " | " + str2 + ", " + str).toLowerCase();
            i.e("this as java.lang.String).toLowerCase()", lowerCase);
            return lowerCase;
        } catch (Throwable th) {
            R1.a.a(th, a.class);
            return null;
        }
    }

    public static final void f(File file) {
        if (!R1.a.b(a.class)) {
            try {
                try {
                    f1630e = new JSONObject();
                    FileInputStream fileInputStream = new FileInputStream(file);
                    byte[] bArr = new byte[fileInputStream.available()];
                    fileInputStream.read(bArr);
                    fileInputStream.close();
                    f1630e = new JSONObject(new String(bArr, O5.a.f3301a));
                    f1627b = t5.s.e(new C1678f("ENGLISH", "1"), new C1678f("GERMAN", "2"), new C1678f("SPANISH", "3"), new C1678f("JAPANESE", "4"));
                    f1628c = t5.s.e(new C1678f("VIEW_CONTENT", "0"), new C1678f("SEARCH", "1"), new C1678f("ADD_TO_CART", "2"), new C1678f("ADD_TO_WISHLIST", "3"), new C1678f("INITIATE_CHECKOUT", "4"), new C1678f("ADD_PAYMENT_INFO", "5"), new C1678f("PURCHASE", "6"), new C1678f("LEAD", "7"), new C1678f("COMPLETE_REGISTRATION", "8"));
                    f1629d = t5.s.e(new C1678f("BUTTON_TEXT", "1"), new C1678f("PAGE_TITLE", "2"), new C1678f("RESOLVED_DOCUMENT_LINK", "3"), new C1678f("BUTTON_ID", "4"));
                    f1631f = true;
                } catch (Exception unused) {
                }
            } catch (Throwable th) {
                R1.a.a(th, a.class);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void j(String str, String str2, float[] fArr) {
        boolean contains;
        boolean contains2;
        d dVar = d.f1638a;
        if (!R1.a.b(d.class)) {
            try {
                i.f("event", str);
                contains = d.f1640c.contains(str);
            } catch (Throwable th) {
                R1.a.a(th, d.class);
            }
            if (!contains) {
                C1776k c1776k = new C1776k(s.a(), (String) null);
                if (!R1.a.b(c1776k)) {
                    try {
                        Bundle bundle = new Bundle();
                        bundle.putString("_is_suggested_event", "1");
                        bundle.putString("_button_text", str2);
                        c1776k.d(str, bundle);
                        return;
                    } catch (Throwable th2) {
                        R1.a.a(th2, c1776k);
                        return;
                    }
                }
                return;
            }
            if (!R1.a.b(d.class)) {
                try {
                    i.f("event", str);
                    contains2 = d.f1641d.contains(str);
                } catch (Throwable th3) {
                    R1.a.a(th3, d.class);
                }
                if (!contains2) {
                    Bundle bundle2 = new Bundle();
                    try {
                        bundle2.putString("event_name", str);
                        JSONObject jSONObject = new JSONObject();
                        StringBuilder sb = new StringBuilder();
                        for (float f2 : fArr) {
                            sb.append(f2);
                            sb.append(",");
                        }
                        jSONObject.put("dense", sb.toString());
                        jSONObject.put("button_text", str2);
                        bundle2.putString("metadata", jSONObject.toString());
                        String str3 = C1693A.j;
                        C1693A w6 = C1501b.w(null, String.format(Locale.US, "%s/suggested_events", Arrays.copyOf(new Object[]{s.b()}, 1)), null, null);
                        w6.f12879d = bundle2;
                        w6.c();
                        return;
                    } catch (JSONException unused) {
                        return;
                    }
                }
                return;
            }
            contains2 = false;
            if (!contains2) {
            }
        }
        contains = false;
        if (!contains) {
        }
    }

    public JSONObject d(JSONObject jSONObject) {
        if (!R1.a.b(this)) {
            try {
                if (jSONObject.optBoolean("is_interacted")) {
                    return jSONObject;
                }
                JSONArray optJSONArray = jSONObject.optJSONArray("childviews");
                if (optJSONArray != null) {
                    int length = optJSONArray.length();
                    for (int i6 = 0; i6 < length; i6++) {
                        JSONObject jSONObject2 = optJSONArray.getJSONObject(i6);
                        i.e("children.getJSONObject(i)", jSONObject2);
                        JSONObject d6 = d(jSONObject2);
                        if (d6 != null) {
                            return d6;
                        }
                    }
                }
            } catch (JSONException unused) {
            } catch (Throwable th) {
                R1.a.a(th, this);
            }
        }
        return null;
    }

    public boolean g(String[] strArr, String[] strArr2) {
        if (!R1.a.b(this)) {
            try {
                for (String str : strArr) {
                    for (String str2 : strArr2) {
                        if (O5.h.h(str2, str, false)) {
                            return true;
                        }
                    }
                }
            } catch (Throwable th) {
                R1.a.a(th, this);
                return false;
            }
        }
        return false;
    }

    public float[] h(JSONObject jSONObject, JSONArray jSONArray, String str, String str2, String str3) {
        float[] fArr;
        float f2;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        float[] fArr2 = null;
        if (R1.a.b(this)) {
            return null;
        }
        try {
            float[] fArr3 = new float[30];
            int i6 = 0;
            while (true) {
                f2 = 0.0f;
                if (i6 >= 30) {
                    break;
                }
                fArr3[i6] = 0.0f;
                i6++;
            }
            int length = jSONArray.length();
            boolean z3 = true;
            if (length > 1) {
                f6 = length - 1.0f;
            } else {
                f6 = 0.0f;
            }
            fArr3[3] = f6;
            try {
                int length2 = jSONArray.length();
                int i7 = 0;
                while (i7 < length2) {
                    fArr = fArr2;
                    try {
                        try {
                            JSONObject jSONObject2 = jSONArray.getJSONObject(i7);
                            boolean z4 = z3;
                            i.e("siblings.getJSONObject(i)", jSONObject2);
                            if (!R1.a.b(this)) {
                                try {
                                    if (((jSONObject2.optInt("classtypebitmask") & 1) << 5) > 0) {
                                        fArr3[9] = fArr3[9] + 1.0f;
                                    }
                                } catch (Throwable th) {
                                    R1.a.a(th, this);
                                }
                            }
                            i7++;
                            fArr2 = fArr;
                            z3 = z4;
                        } catch (JSONException unused) {
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        R1.a.a(th, this);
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
            i.e("hintSB.toString()", sb3);
            String sb4 = sb2.toString();
            i.e("textSB.toString()", sb4);
            if (m("COMPLETE_REGISTRATION", "BUTTON_TEXT", sb4)) {
                f7 = 1.0f;
            } else {
                f7 = 0.0f;
            }
            fArr3[15] = f7;
            if (m("COMPLETE_REGISTRATION", "PAGE_TITLE", str4)) {
                f8 = 1.0f;
            } else {
                f8 = 0.0f;
            }
            fArr3[16] = f8;
            if (m("COMPLETE_REGISTRATION", "BUTTON_ID", sb3)) {
                f9 = 1.0f;
            } else {
                f9 = 0.0f;
            }
            fArr3[17] = f9;
            if (O5.h.h(str2, "password", false)) {
                f10 = 1.0f;
            } else {
                f10 = 0.0f;
            }
            fArr3[18] = f10;
            if (l("(?i)(confirm.*password)|(password.*(confirmation|confirm)|confirmation)", str2)) {
                f11 = 1.0f;
            } else {
                f11 = 0.0f;
            }
            fArr3[19] = f11;
            if (l("(?i)(sign in)|login|signIn", str2)) {
                f12 = 1.0f;
            } else {
                f12 = 0.0f;
            }
            fArr3[20] = f12;
            if (l("(?i)(sign.*(up|now)|registration|register|(create|apply).*(profile|account)|open.*account|account.*(open|creation|application)|enroll|join.*now)", str2)) {
                f13 = 1.0f;
            } else {
                f13 = 0.0f;
            }
            fArr3[21] = f13;
            if (m("PURCHASE", "BUTTON_TEXT", sb4)) {
                f14 = 1.0f;
            } else {
                f14 = 0.0f;
            }
            fArr3[22] = f14;
            if (m("PURCHASE", "PAGE_TITLE", str4)) {
                f15 = 1.0f;
            } else {
                f15 = 0.0f;
            }
            fArr3[24] = f15;
            if (l("(?i)add to(\\s|\\Z)|update(\\s|\\Z)|cart", sb4)) {
                f16 = 1.0f;
            } else {
                f16 = 0.0f;
            }
            fArr3[25] = f16;
            if (l("(?i)add to(\\s|\\Z)|update(\\s|\\Z)|cart|shop|buy", str4)) {
                f17 = 1.0f;
            } else {
                f17 = 0.0f;
            }
            fArr3[27] = f17;
            if (m("LEAD", "BUTTON_TEXT", sb4)) {
                f18 = 1.0f;
            } else {
                f18 = 0.0f;
            }
            fArr3[28] = f18;
            if (m("LEAD", "PAGE_TITLE", str4)) {
                f2 = 1.0f;
            }
            fArr3[29] = f2;
            return fArr3;
        } catch (Throwable th3) {
            th = th3;
            fArr = null;
        }
    }

    public float[] i(JSONObject jSONObject) {
        if (R1.a.b(this)) {
            return null;
        }
        try {
            float[] fArr = new float[30];
            for (int i6 = 0; i6 < 30; i6++) {
                fArr[i6] = 0.0f;
            }
            String optString = jSONObject.optString("text");
            i.e("node.optString(TEXT_KEY)", optString);
            String lowerCase = optString.toLowerCase();
            i.e("this as java.lang.String).toLowerCase()", lowerCase);
            String optString2 = jSONObject.optString("hint");
            i.e("node.optString(HINT_KEY)", optString2);
            String lowerCase2 = optString2.toLowerCase();
            i.e("this as java.lang.String).toLowerCase()", lowerCase2);
            String optString3 = jSONObject.optString("classname");
            i.e("node.optString(CLASS_NAME_KEY)", optString3);
            String lowerCase3 = optString3.toLowerCase();
            i.e("this as java.lang.String).toLowerCase()", lowerCase3);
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
            if (O5.h.h(lowerCase3, "checkbox", false)) {
                fArr[8] = fArr[8] + 1.0f;
            }
            if (g(new String[]{"complete", "confirm", "done", "submit"}, new String[]{lowerCase})) {
                fArr[10] = fArr[10] + 1.0f;
            }
            if (O5.h.h(lowerCase3, "radio", false) && O5.h.h(lowerCase3, "button", false)) {
                fArr[12] = fArr[12] + 1.0f;
            }
            try {
                JSONArray optJSONArray = jSONObject.optJSONArray("childviews");
                int length = optJSONArray.length();
                for (int i7 = 0; i7 < length; i7++) {
                    JSONObject jSONObject2 = optJSONArray.getJSONObject(i7);
                    i.e("childViews.getJSONObject(i)", jSONObject2);
                    n(fArr, i(jSONObject2));
                }
            } catch (JSONException unused) {
            }
            return fArr;
        } catch (Throwable th) {
            R1.a.a(th, this);
            return null;
        }
    }

    public boolean k(JSONObject jSONObject, JSONArray jSONArray) {
        boolean z3;
        if (!R1.a.b(this)) {
            try {
                if (jSONObject.optBoolean("is_interacted")) {
                    return true;
                }
                JSONArray optJSONArray = jSONObject.optJSONArray("childviews");
                int length = optJSONArray.length();
                int i6 = 0;
                while (true) {
                    if (i6 < length) {
                        if (optJSONArray.getJSONObject(i6).optBoolean("is_interacted")) {
                            z3 = true;
                            break;
                        }
                        i6++;
                    } else {
                        z3 = false;
                        break;
                    }
                }
                boolean z4 = z3;
                JSONArray jSONArray2 = new JSONArray();
                if (z3) {
                    int length2 = optJSONArray.length();
                    for (int i7 = 0; i7 < length2; i7++) {
                        jSONArray.put(optJSONArray.getJSONObject(i7));
                    }
                    return z4;
                }
                int length3 = optJSONArray.length();
                for (int i8 = 0; i8 < length3; i8++) {
                    JSONObject jSONObject2 = optJSONArray.getJSONObject(i8);
                    i.e("child", jSONObject2);
                    if (k(jSONObject2, jSONArray)) {
                        jSONArray2.put(jSONObject2);
                        z4 = true;
                    }
                }
                jSONObject.put("childviews", jSONArray2);
                return z4;
            } catch (JSONException unused) {
            } catch (Throwable th) {
                R1.a.a(th, this);
            }
        }
        return false;
    }

    public boolean l(String str, String str2) {
        if (R1.a.b(this)) {
            return false;
        }
        try {
            return Pattern.compile(str).matcher(str2).find();
        } catch (Throwable th) {
            R1.a.a(th, this);
            return false;
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.Map, java.lang.Object] */
    public boolean m(String str, String str2, String str3) {
        JSONObject optJSONObject;
        JSONObject optJSONObject2;
        if (!R1.a.b(this)) {
            try {
                JSONObject jSONObject = f1630e;
                String str4 = null;
                if (jSONObject != null) {
                    JSONObject optJSONObject3 = jSONObject.optJSONObject("rulesForLanguage");
                    if (optJSONObject3 != null) {
                        ?? r42 = f1627b;
                        if (r42 != 0) {
                            JSONObject optJSONObject4 = optJSONObject3.optJSONObject((String) r42.get("ENGLISH"));
                            if (optJSONObject4 != null && (optJSONObject = optJSONObject4.optJSONObject("rulesForEvent")) != null) {
                                ?? r12 = f1628c;
                                if (r12 != 0) {
                                    JSONObject optJSONObject5 = optJSONObject.optJSONObject((String) r12.get(str));
                                    if (optJSONObject5 != null && (optJSONObject2 = optJSONObject5.optJSONObject("positiveRules")) != null) {
                                        ?? r02 = f1629d;
                                        if (r02 != 0) {
                                            str4 = optJSONObject2.optString((String) r02.get(str2));
                                        } else {
                                            i.i("textTypeInfo");
                                            throw null;
                                        }
                                    }
                                } else {
                                    i.i("eventInfo");
                                    throw null;
                                }
                            }
                        } else {
                            i.i("languageInfo");
                            throw null;
                        }
                    }
                    if (str4 != null) {
                        return l(str4, str3);
                    }
                } else {
                    i.i("rules");
                    throw null;
                }
            } catch (Throwable th) {
                R1.a.a(th, this);
                return false;
            }
        }
        return false;
    }

    public void n(float[] fArr, float[] fArr2) {
        if (!R1.a.b(this)) {
            try {
                int length = fArr.length;
                for (int i6 = 0; i6 < length; i6++) {
                    fArr[i6] = fArr[i6] + fArr2[i6];
                }
            } catch (Throwable th) {
                R1.a.a(th, this);
            }
        }
    }

    public void o(JSONObject jSONObject, StringBuilder sb, StringBuilder sb2) {
        if (!R1.a.b(this)) {
            try {
                String optString = jSONObject.optString("text", "");
                i.e("view.optString(TEXT_KEY, \"\")", optString);
                String lowerCase = optString.toLowerCase();
                i.e("this as java.lang.String).toLowerCase()", lowerCase);
                String optString2 = jSONObject.optString("hint", "");
                i.e("view.optString(HINT_KEY, \"\")", optString2);
                String lowerCase2 = optString2.toLowerCase();
                i.e("this as java.lang.String).toLowerCase()", lowerCase2);
                if (lowerCase.length() > 0) {
                    sb.append(lowerCase);
                    sb.append(" ");
                }
                if (lowerCase2.length() > 0) {
                    sb2.append(lowerCase2);
                    sb2.append(" ");
                }
                JSONArray optJSONArray = jSONObject.optJSONArray("childviews");
                if (optJSONArray != null) {
                    int length = optJSONArray.length();
                    for (int i6 = 0; i6 < length; i6++) {
                        try {
                            JSONObject jSONObject2 = optJSONArray.getJSONObject(i6);
                            i.e("currentChildView", jSONObject2);
                            o(jSONObject2, sb, sb2);
                        } catch (JSONException unused) {
                        }
                    }
                }
            } catch (Throwable th) {
                R1.a.a(th, this);
            }
        }
    }
}
