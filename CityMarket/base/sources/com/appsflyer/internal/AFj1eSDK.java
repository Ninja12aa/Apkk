package com.appsflyer.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p174kotlin.collections.IntIterator;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.ranges.IntRange;
import p252pe.p;

/* JADX INFO: loaded from: classes.dex */
public final class AFj1eSDK {
    private static final Object getMediationNetwork(Object obj) {
        if (obj instanceof JSONArray) {
            return getRevenue((JSONArray) obj);
        }
        if (obj instanceof JSONObject) {
            return getRevenue((JSONObject) obj);
        }
        if (Intrinsics.a(obj, JSONObject.NULL)) {
            return null;
        }
        return obj;
    }

    private static final List<Object> getRevenue(JSONArray jSONArray) throws JSONException {
        IntRange intRangeF = p174kotlin.ranges.b.f(0, jSONArray.length());
        ArrayList arrayList = new ArrayList(q.m(intRangeF, 10));
        Iterator<Integer> it = intRangeF.iterator();
        while (it.hasNext()) {
            Object obj = jSONArray.get(((IntIterator) it).b());
            Intrinsics.checkNotNullExpressionValue(obj, "");
            arrayList.add(getMediationNetwork(obj));
        }
        return arrayList;
    }

    @NotNull
    public static final Map<String, Object> getRevenue(@NotNull JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "");
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "");
        p252pe.a aVarA = p.a(itKeys);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : aVarA) {
            Object obj2 = jSONObject.get((String) obj);
            Intrinsics.checkNotNullExpressionValue(obj2, "");
            linkedHashMap.put(obj, getMediationNetwork(obj2));
        }
        return linkedHashMap;
    }
}
