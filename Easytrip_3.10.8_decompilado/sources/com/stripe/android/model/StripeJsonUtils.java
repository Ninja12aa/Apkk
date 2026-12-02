package com.stripe.android.model;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: StripeJsonUtils.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001f\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0000¢\u0006\u0002\b\tJ'\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0000¢\u0006\u0002\b\u000eJ%\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0000¢\u0006\u0002\b\u0010J\u0018\u0010\u0011\u001a\u0004\u0018\u00010\b2\f\u0010\u0012\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0006H\u0002J#\u0010\u0013\u001a\u0004\u0018\u00010\r2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0002\b\u0003\u0018\u00010\u000bH\u0000¢\u0006\u0002\b\u0015J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0002\b\u0018J\u001f\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\f\u001a\u00020\r2\b\b\u0001\u0010\u001b\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\u001cJ!\u0010\u001d\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\r2\b\b\u0001\u0010\u001b\u001a\u00020\u0004H\u0001¢\u0006\u0002\b\u001eJ!\u0010\u001f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\r2\b\b\u0001\u0010\u001b\u001a\u00020\u0004H\u0001¢\u0006\u0002\b J-\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\b\b\u0001\u0010\u001b\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\"J#\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010\f\u001a\u00020\r2\b\b\u0001\u0010\u001b\u001a\u00020\u0004H\u0000¢\u0006\u0004\b%\u0010&J#\u0010'\u001a\u0004\u0018\u00010(2\u0006\u0010\f\u001a\u00020\r2\b\b\u0001\u0010\u001b\u001a\u00020\u0004H\u0000¢\u0006\u0004\b)\u0010*J/\u0010+\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\b\b\u0001\u0010\u001b\u001a\u00020\u0004H\u0000¢\u0006\u0002\b,J\u001e\u0010-\u001a\u0004\u0018\u00010\u00042\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0001\u0010\u001b\u001a\u00020\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/stripe/android/model/StripeJsonUtils;", "", "()V", "NULL", "", "jsonArrayToList", "", "jsonArray", "Lorg/json/JSONArray;", "jsonArrayToList$payments_core_release", "jsonObjectToMap", "", "jsonObject", "Lorg/json/JSONObject;", "jsonObjectToMap$payments_core_release", "jsonObjectToStringMap", "jsonObjectToStringMap$payments_core_release", "listToJsonArray", "values", "mapToJsonObject", "mapObject", "mapToJsonObject$payments_core_release", "nullIfNullOrEmpty", "possibleNull", "nullIfNullOrEmpty$payments_core_release", "optBoolean", "", "fieldName", "optBoolean$payments_core_release", "optCountryCode", "optCountryCode$payments_core_release", "optCurrency", "optCurrency$payments_core_release", "optHash", "optHash$payments_core_release", "optInteger", "", "optInteger$payments_core_release", "(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/Integer;", "optLong", "", "optLong$payments_core_release", "(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/Long;", "optMap", "optMap$payments_core_release", "optString", "payments-core_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class StripeJsonUtils {
    public static final StripeJsonUtils INSTANCE = new StripeJsonUtils();
    private static final String NULL = "null";

    private StripeJsonUtils() {
    }

    public final /* synthetic */ boolean optBoolean$payments_core_release(JSONObject jsonObject, String fieldName) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Intrinsics.checkNotNullParameter(fieldName, "fieldName");
        return jsonObject.has(fieldName) && jsonObject.optBoolean(fieldName, false);
    }

    public final /* synthetic */ Integer optInteger$payments_core_release(JSONObject jsonObject, String fieldName) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Intrinsics.checkNotNullParameter(fieldName, "fieldName");
        if (!jsonObject.has(fieldName)) {
            return null;
        }
        return Integer.valueOf(jsonObject.optInt(fieldName));
    }

    public final /* synthetic */ Long optLong$payments_core_release(JSONObject jsonObject, String fieldName) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Intrinsics.checkNotNullParameter(fieldName, "fieldName");
        if (!jsonObject.has(fieldName)) {
            return null;
        }
        return Long.valueOf(jsonObject.optLong(fieldName));
    }

    @JvmStatic
    public static final String optString(JSONObject jsonObject, String fieldName) {
        Intrinsics.checkNotNullParameter(fieldName, "fieldName");
        return INSTANCE.nullIfNullOrEmpty$payments_core_release(jsonObject == null ? null : jsonObject.optString(fieldName));
    }

    public final /* synthetic */ String optCountryCode$payments_core_release(JSONObject jsonObject, String fieldName) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Intrinsics.checkNotNullParameter(fieldName, "fieldName");
        String nullIfNullOrEmpty$payments_core_release = nullIfNullOrEmpty$payments_core_release(jsonObject.optString(fieldName));
        if (nullIfNullOrEmpty$payments_core_release != null && nullIfNullOrEmpty$payments_core_release.length() == 2) {
            return nullIfNullOrEmpty$payments_core_release;
        }
        return null;
    }

    @JvmStatic
    public static final String optCurrency$payments_core_release(JSONObject jsonObject, String fieldName) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Intrinsics.checkNotNullParameter(fieldName, "fieldName");
        String nullIfNullOrEmpty$payments_core_release = INSTANCE.nullIfNullOrEmpty$payments_core_release(jsonObject.optString(fieldName));
        if (nullIfNullOrEmpty$payments_core_release != null && nullIfNullOrEmpty$payments_core_release.length() == 3) {
            return nullIfNullOrEmpty$payments_core_release;
        }
        return null;
    }

    public final /* synthetic */ Map optMap$payments_core_release(JSONObject jsonObject, String fieldName) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Intrinsics.checkNotNullParameter(fieldName, "fieldName");
        JSONObject optJSONObject = jsonObject.optJSONObject(fieldName);
        if (optJSONObject == null) {
            return null;
        }
        return INSTANCE.jsonObjectToMap$payments_core_release(optJSONObject);
    }

    public final /* synthetic */ Map optHash$payments_core_release(JSONObject jsonObject, String fieldName) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Intrinsics.checkNotNullParameter(fieldName, "fieldName");
        JSONObject optJSONObject = jsonObject.optJSONObject(fieldName);
        if (optJSONObject == null) {
            return null;
        }
        return INSTANCE.jsonObjectToStringMap$payments_core_release(optJSONObject);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0094 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ Map jsonObjectToMap$payments_core_release(JSONObject jsonObject) {
        Map mapOf;
        if (jsonObject == null) {
            return null;
        }
        JSONArray names = jsonObject.names();
        if (names == null) {
            names = new JSONArray();
        }
        IntRange until = RangesKt.until(0, names.length());
        ArrayList<String> arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(until, 10));
        Iterator<Integer> it = until.iterator();
        while (it.hasNext()) {
            arrayList.add(names.getString(((IntIterator) it).nextInt()));
        }
        ArrayList arrayList2 = new ArrayList();
        for (String str : arrayList) {
            Object opt = jsonObject.opt(str);
            if (opt != null) {
                if (!Intrinsics.areEqual(opt, "null")) {
                    if (opt instanceof JSONObject) {
                        opt = INSTANCE.jsonObjectToMap$payments_core_release((JSONObject) opt);
                    } else if (opt instanceof JSONArray) {
                        opt = INSTANCE.jsonArrayToList$payments_core_release((JSONArray) opt);
                    }
                    mapOf = MapsKt.mapOf(TuplesKt.to(str, opt));
                    if (mapOf == null) {
                        arrayList2.add(mapOf);
                    }
                }
            }
            mapOf = null;
            if (mapOf == null) {
            }
        }
        Map emptyMap = MapsKt.emptyMap();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            emptyMap = MapsKt.plus(emptyMap, (Map) it2.next());
        }
        return emptyMap;
    }

    public final /* synthetic */ Map jsonObjectToStringMap$payments_core_release(JSONObject jsonObject) {
        Map map;
        if (jsonObject == null) {
            return null;
        }
        JSONArray names = jsonObject.names();
        if (names == null) {
            names = new JSONArray();
        }
        IntRange until = RangesKt.until(0, names.length());
        ArrayList<String> arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(until, 10));
        Iterator<Integer> it = until.iterator();
        while (it.hasNext()) {
            arrayList.add(names.getString(((IntIterator) it).nextInt()));
        }
        ArrayList arrayList2 = new ArrayList();
        for (String str : arrayList) {
            Object opt = jsonObject.opt(str);
            if (opt != null && !Intrinsics.areEqual(opt, "null")) {
                map = MapsKt.mapOf(TuplesKt.to(str, opt.toString()));
            } else {
                map = null;
            }
            if (map != null) {
                arrayList2.add(map);
            }
        }
        Map emptyMap = MapsKt.emptyMap();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            emptyMap = MapsKt.plus(emptyMap, (Map) it2.next());
        }
        return emptyMap;
    }

    public final /* synthetic */ List jsonArrayToList$payments_core_release(JSONArray jsonArray) {
        if (jsonArray == null) {
            return null;
        }
        IntRange until = RangesKt.until(0, jsonArray.length());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(until, 10));
        Iterator<Integer> it = until.iterator();
        while (it.hasNext()) {
            arrayList.add(jsonArray.get(((IntIterator) it).nextInt()));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (obj instanceof JSONArray) {
                obj = INSTANCE.jsonArrayToList$payments_core_release((JSONArray) obj);
            } else if (obj instanceof JSONObject) {
                obj = INSTANCE.jsonObjectToMap$payments_core_release((JSONObject) obj);
            } else if (Intrinsics.areEqual(obj, "null")) {
                obj = null;
            }
            if (obj != null) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final JSONObject mapToJsonObject$payments_core_release(Map<String, ?> mapObject) {
        if (mapObject == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        for (String str : mapObject.keySet()) {
            Object obj = mapObject.get(str);
            if (obj != null) {
                try {
                    if (obj instanceof Map) {
                        jSONObject.put(str, mapToJsonObject$payments_core_release((Map) obj));
                    } else if (obj instanceof List) {
                        jSONObject.put(str, listToJsonArray((List) obj));
                    } else {
                        if (!(obj instanceof Number) && !(obj instanceof Boolean)) {
                            jSONObject.put(str, obj.toString());
                        }
                        jSONObject.put(str, obj);
                    }
                } catch (ClassCastException | JSONException unused) {
                }
            }
            while (r1.hasNext()) {
            }
        }
        return jSONObject;
    }

    private final JSONArray listToJsonArray(List<?> values) {
        if (values == null) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        for (Object obj : values) {
            if (obj instanceof Map) {
                obj = INSTANCE.mapToJsonObject$payments_core_release((Map) obj);
            } else if (obj instanceof List) {
                obj = INSTANCE.listToJsonArray((List) obj);
            } else if (!(obj instanceof Number) && !(obj instanceof Boolean)) {
                obj = String.valueOf(obj);
            }
            jSONArray.put(obj);
        }
        return jSONArray;
    }

    public final /* synthetic */ String nullIfNullOrEmpty$payments_core_release(String possibleNull) {
        if (possibleNull == null) {
            return null;
        }
        if (Intrinsics.areEqual("null", possibleNull) || possibleNull.length() == 0) {
            possibleNull = null;
        }
        return possibleNull;
    }
}
