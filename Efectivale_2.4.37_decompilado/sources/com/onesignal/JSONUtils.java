package com.onesignal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.internal.url._UrlKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
class JSONUtils {
    JSONUtils() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x003b, code lost:
    
        r2 = r2 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean compareJSONArrays(JSONArray jSONArray, JSONArray jSONArray2) {
        if (jSONArray == null && jSONArray2 == null) {
            return true;
        }
        if (jSONArray == null || jSONArray2 == null || jSONArray.length() != jSONArray2.length()) {
            return false;
        }
        int i6 = 0;
        while (i6 < jSONArray.length()) {
            try {
                for (int i7 = 0; i7 < jSONArray2.length(); i7++) {
                    if (normalizeType(jSONArray.get(i6)).equals(normalizeType(jSONArray2.get(i7)))) {
                        break;
                    }
                }
                return false;
            } catch (JSONException e6) {
                e6.printStackTrace();
                return false;
            }
        }
        return true;
    }

    @NonNull
    private static Object convertNestedJSONType(@NonNull Object obj) {
        if (obj instanceof JSONObject) {
            return jsonObjectToMapNonNull((JSONObject) obj);
        }
        if (obj instanceof JSONArray) {
            return jsonArrayToListNonNull((JSONArray) obj);
        }
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static JSONObject generateJsonDiff(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, Set<String> set) {
        JSONObject jSONObject4;
        JSONObject jSONObject5;
        if (jSONObject == null) {
            return null;
        }
        if (jSONObject2 == null) {
            return jSONObject3;
        }
        Iterator<String> keys = jSONObject2.keys();
        if (jSONObject3 != null) {
            jSONObject4 = jSONObject3;
        } else {
            jSONObject4 = new JSONObject();
        }
        while (keys.hasNext()) {
            try {
                String next = keys.next();
                Object obj = jSONObject2.get(next);
                if (jSONObject.has(next)) {
                    if (obj instanceof JSONObject) {
                        JSONObject jSONObject6 = jSONObject.getJSONObject(next);
                        if (jSONObject3 != null && jSONObject3.has(next)) {
                            jSONObject5 = jSONObject3.getJSONObject(next);
                        } else {
                            jSONObject5 = null;
                        }
                        String jSONObject7 = generateJsonDiff(jSONObject6, (JSONObject) obj, jSONObject5, set).toString();
                        if (!jSONObject7.equals("{}")) {
                            jSONObject4.put(next, new JSONObject(jSONObject7));
                        }
                    } else if (obj instanceof JSONArray) {
                        handleJsonArray(next, (JSONArray) obj, jSONObject.getJSONArray(next), jSONObject4);
                    } else if (set != null && set.contains(next)) {
                        jSONObject4.put(next, obj);
                    } else {
                        Object obj2 = jSONObject.get(next);
                        if (!obj.equals(obj2)) {
                            if ((obj2 instanceof Number) && (obj instanceof Number)) {
                                if (((Number) obj2).doubleValue() != ((Number) obj).doubleValue()) {
                                    jSONObject4.put(next, obj);
                                }
                            } else {
                                jSONObject4.put(next, obj);
                            }
                        }
                    }
                } else if (obj instanceof JSONObject) {
                    jSONObject4.put(next, new JSONObject(obj.toString()));
                } else if (obj instanceof JSONArray) {
                    handleJsonArray(next, (JSONArray) obj, null, jSONObject4);
                } else {
                    jSONObject4.put(next, obj);
                }
            } catch (JSONException e6) {
                e6.printStackTrace();
            }
        }
        return jSONObject4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static JSONObject getJSONObjectWithoutBlankValues(ImmutableJSONObject immutableJSONObject, String str) {
        if (!immutableJSONObject.has(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject optJSONObject = immutableJSONObject.optJSONObject(str);
        Iterator<String> keys = optJSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            try {
                Object obj = optJSONObject.get(next);
                if (!"".equals(obj)) {
                    jSONObject.put(next, obj);
                }
            } catch (JSONException unused) {
            }
        }
        return jSONObject;
    }

    private static void handleJsonArray(String str, JSONArray jSONArray, JSONArray jSONArray2, JSONObject jSONObject) {
        String stringNE;
        if (!str.endsWith("_a") && !str.endsWith("_d")) {
            String stringNE2 = toStringNE(jSONArray);
            JSONArray jSONArray3 = new JSONArray();
            JSONArray jSONArray4 = new JSONArray();
            if (jSONArray2 == null) {
                stringNE = null;
            } else {
                stringNE = toStringNE(jSONArray2);
            }
            for (int i6 = 0; i6 < jSONArray.length(); i6++) {
                String str2 = (String) jSONArray.get(i6);
                if (jSONArray2 == null || !stringNE.contains(str2)) {
                    jSONArray3.put(str2);
                }
            }
            if (jSONArray2 != null) {
                for (int i7 = 0; i7 < jSONArray2.length(); i7++) {
                    String string = jSONArray2.getString(i7);
                    if (!stringNE2.contains(string)) {
                        jSONArray4.put(string);
                    }
                }
            }
            if (!jSONArray3.toString().equals(_UrlKt.PATH_SEGMENT_ENCODE_SET_URI)) {
                jSONObject.put(str + "_a", jSONArray3);
            }
            if (!jSONArray4.toString().equals(_UrlKt.PATH_SEGMENT_ENCODE_SET_URI)) {
                jSONObject.put(str + "_d", jSONArray4);
                return;
            }
            return;
        }
        jSONObject.put(str, jSONArray);
    }

    @Nullable
    static List<Object> jsonArrayToList(@Nullable JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        return jsonArrayToListNonNull(jSONArray);
    }

    @NonNull
    private static List<Object> jsonArrayToListNonNull(@NonNull JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < jSONArray.length(); i6++) {
            arrayList.add(convertNestedJSONType(jSONArray.get(i6)));
        }
        return arrayList;
    }

    @Nullable
    static Map<String, Object> jsonObjectToMap(@Nullable JSONObject jSONObject) {
        if (jSONObject != null && jSONObject != JSONObject.NULL) {
            return jsonObjectToMapNonNull(jSONObject);
        }
        return null;
    }

    @NonNull
    private static Map<String, Object> jsonObjectToMapNonNull(@NonNull JSONObject jSONObject) {
        HashMap hashMap = new HashMap();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            hashMap.put(next, convertNestedJSONType(jSONObject.get(next)));
        }
        return hashMap;
    }

    public static Object normalizeType(Object obj) {
        Class<?> cls = obj.getClass();
        if (cls.equals(Integer.class)) {
            return Long.valueOf(((Integer) obj).intValue());
        }
        if (cls.equals(Float.class)) {
            return Double.valueOf(((Float) obj).floatValue());
        }
        return obj;
    }

    static String toStringNE(JSONArray jSONArray) {
        String str = "[";
        for (int i6 = 0; i6 < jSONArray.length(); i6++) {
            try {
                str = str + "\"" + jSONArray.getString(i6) + "\"";
            } catch (JSONException unused) {
            }
        }
        return str + "]";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String toUnescapedEUIDString(JSONObject jSONObject) {
        String group;
        String jSONObject2 = jSONObject.toString();
        if (jSONObject.has("external_user_id")) {
            Matcher matcher = Pattern.compile("(?<=\"external_user_id\":\").*?(?=\")").matcher(jSONObject2);
            if (matcher.find() && (group = matcher.group(0)) != null) {
                return matcher.replaceAll(Matcher.quoteReplacement(group.replace("\\/", "/")));
            }
        }
        return jSONObject2;
    }
}
