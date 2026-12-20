package p051d3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.collections.I;
import p174kotlin.jvm.internal.Intrinsics;
import p252pe.a;
import p252pe.p;

/* JADX INFO: compiled from: JsonUtils.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005*\u00020\u0007J\u001c\u0010\b\u001a\u00020\u00062\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\nH\u0007J\u0018\u0010\f\u001a\u00020\u00072\u000e\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000eH\u0007J%\u0010\u000f\u001a\u00020\u00062\u0016\u0010\u0010\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00060\u0011\"\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0002\u0010\u0012J\u001c\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0014\u001a\u00020\u0006H\u0007J\u001c\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\n2\u0006\u0010\u0014\u001a\u00020\u0006H\u0007J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u000e2\u0006\u0010\u0017\u001a\u00020\u0007H\u0007J\u001e\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n2\u0006\u0010\u0014\u001a\u00020\u0006H\u0007J\u001d\u0010\u0019\u001a\u00020\u001a2\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0011H\u0002¢\u0006\u0002\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/emarsys/core/util/JsonUtils;", "", "<init>", "()V", "toMutableList", "", "Lorg/json/JSONObject;", "Lorg/json/JSONArray;", "fromMap", "map", "", "", "fromList", "list", "", "merge", "jsonObjects", "", "([Lorg/json/JSONObject;)Lorg/json/JSONObject;", "toFlatMap", "jsonObject", "toMap", "toList", "jsonArray", "toFlatMapIncludingNulls", "validateArgument", "", "([Lorg/json/JSONObject;)V", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final g f26445a = new g();

    private g() {
    }

    @NotNull
    public static final JSONArray a(@NotNull List<? extends Object> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        JSONArray jSONArray = new JSONArray();
        for (Object obj : list) {
            if (obj instanceof List) {
                jSONArray.put(a((List) obj));
            } else if (obj instanceof Map) {
                if (!(obj instanceof Map)) {
                    obj = null;
                }
                Map map = (Map) obj;
                if (map != null) {
                    jSONArray.put(b(map));
                }
            } else {
                jSONArray.put(obj);
            }
        }
        return jSONArray;
    }

    @NotNull
    public static final JSONObject b(@NotNull Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value instanceof Map) {
                    Intrinsics.d(value, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                    jSONObject.put(key, b((Map) value));
                } else if (value instanceof List) {
                    Intrinsics.d(value, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                    jSONObject.put(key, a((List) value));
                } else {
                    jSONObject.put(key, value);
                }
            }
            return jSONObject;
        } catch (JSONException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    @NotNull
    public static final JSONObject c(@NotNull JSONObject... jsonObjects) {
        Iterator<String> itKeys;
        Intrinsics.checkNotNullParameter(jsonObjects, "jsonObjects");
        JSONObject[] jSONObjectArr = (JSONObject[]) Arrays.copyOf(jsonObjects, jsonObjects.length);
        f26445a.getClass();
        if (jSONObjectArr.length == 0) {
            throw new IllegalArgumentException("Argument must not be empty array!");
        }
        int i10 = 0;
        for (JSONObject jSONObject : jSONObjectArr) {
            if (jSONObject == null) {
                i10++;
            }
        }
        if (i10 == jSONObjectArr.length) {
            throw new IllegalArgumentException("Argument must contain at least one not null element!");
        }
        JSONObject jSONObject2 = new JSONObject();
        for (JSONObject jSONObject3 : jsonObjects) {
            if (jSONObject3 != null && (itKeys = jSONObject3.keys()) != null) {
                for (String str : p.a(itKeys)) {
                    try {
                        jSONObject2.put(str, jSONObject3.get(str));
                    } catch (JSONException e10) {
                        e10.printStackTrace();
                    }
                }
            }
        }
        return jSONObject2;
    }

    @NotNull
    public static final Map<String, String> d(@NotNull JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Iterator<String> itKeys = jsonObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        a aVarA = p.a(itKeys);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = aVarA.iterator();
        while (true) {
            String str = null;
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            try {
                String string = jsonObject.getString(str2);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                if (!Intrinsics.a(string, "null")) {
                    str = string;
                }
            } catch (JSONException unused) {
            }
            linkedHashMap.put(str2, str);
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str3 = (String) entry.getValue();
            Pair pair = str3 != null ? new Pair(entry.getKey(), str3) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        return I.n(arrayList);
    }

    @NotNull
    public static final LinkedHashMap e(@NotNull JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Iterator<String> itKeys = jsonObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        a<String> aVarA = p.a(itKeys);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : aVarA) {
            Intrinsics.c(str);
            String str2 = null;
            try {
                String string = jsonObject.getString(str);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                if (!Intrinsics.a(string, "null")) {
                    str2 = string;
                }
            } catch (JSONException unused) {
            }
            linkedHashMap.put(str, str2);
        }
        return linkedHashMap;
    }

    @NotNull
    public static final ArrayList f(@NotNull JSONArray jsonArray) throws JSONException {
        Intrinsics.checkNotNullParameter(jsonArray, "jsonArray");
        ArrayList arrayList = new ArrayList();
        int length = jsonArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            Object obj = jsonArray.get(i10);
            if (obj instanceof JSONObject) {
                arrayList.add(g((JSONObject) obj));
            } else if (obj instanceof JSONArray) {
                arrayList.add(f((JSONArray) obj));
            } else {
                Intrinsics.c(obj);
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @NotNull
    public static final LinkedHashMap g(@NotNull JSONObject jsonObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = jsonObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        for (String str : p.a(itKeys)) {
            Object obj = jsonObject.get(str);
            if (obj instanceof JSONObject) {
                linkedHashMap.put(str, g((JSONObject) obj));
            } else if (obj instanceof JSONArray) {
                linkedHashMap.put(str, f((JSONArray) obj));
            } else {
                linkedHashMap.put(str, obj);
            }
        }
        return linkedHashMap;
    }
}
