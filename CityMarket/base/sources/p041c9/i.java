package p041c9;

import S9.a;
import android.os.Bundle;
import com.medallia.digital.mobilesdk.W0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.collections.H;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.n;

/* JADX INFO: compiled from: JSONUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lc9/i;", "", "<init>", "()V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final i f16544a = new i();

    private i() {
    }

    @NotNull
    public static JSONObject a(@NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        JSONObject jSONObject = new JSONObject();
        for (String str : bundle.keySet()) {
            try {
                jSONObject.put(str, bundle.get(str));
            } catch (JSONException e10) {
                a.c("bundleAsJSONObject error for key: " + str, e10);
            }
        }
        return jSONObject;
    }

    @Nullable
    public static Object b(@Nullable Object obj) {
        if (obj == null) {
            return JSONObject.NULL;
        }
        boolean z10 = obj instanceof Map;
        i iVar = f16544a;
        if (!z10) {
            if (!(obj instanceof List)) {
                return obj;
            }
            JSONArray jSONArray = new JSONArray();
            for (Object obj2 : (Iterable) obj) {
                iVar.getClass();
                jSONArray.put(b(obj2));
            }
            return jSONArray;
        }
        Set setEntrySet = ((Map) obj).entrySet();
        ArrayList<Map.Entry> arrayList = new ArrayList();
        for (Object obj3 : setEntrySet) {
            if (((Map.Entry) obj3).getKey() instanceof String) {
                arrayList.add(obj3);
            }
        }
        int iC = H.c(q.m(arrayList, 10));
        if (iC < 16) {
            iC = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iC);
        for (Map.Entry entry : arrayList) {
            Object key = entry.getKey();
            Intrinsics.d(key, "null cannot be cast to non-null type kotlin.String");
            Object value = entry.getValue();
            iVar.getClass();
            Pair pair = new Pair((String) key, b(value));
            linkedHashMap.put(pair.f31174a, pair.f31175b);
        }
        return d(linkedHashMap);
    }

    public static boolean c(@Nullable Object obj) {
        boolean z10;
        boolean z11;
        if (obj == null ? true : obj instanceof Boolean ? true : obj instanceof Number ? true : obj instanceof String ? true : obj instanceof JSONObject ? true : obj instanceof JSONArray) {
            return true;
        }
        boolean z12 = obj instanceof Map;
        i iVar = f16544a;
        if (z12) {
            Map map = (Map) obj;
            Set setKeySet = map.keySet();
            if (setKeySet != null && setKeySet.isEmpty()) {
                z10 = true;
                break;
            }
            Iterator it = setKeySet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z10 = true;
                    break;
                }
                if (!(it.next() instanceof String)) {
                    z10 = false;
                    break;
                }
            }
            if (z10) {
                Collection collectionValues = map.values();
                if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                    Iterator it2 = collectionValues.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            z11 = true;
                            break;
                        }
                        Object next = it2.next();
                        iVar.getClass();
                        if (!c(next)) {
                            z11 = false;
                            break;
                        }
                    }
                } else {
                    z11 = true;
                    break;
                }
                if (z11) {
                    return true;
                }
            }
        } else if (obj instanceof List) {
            Iterable iterable = (Iterable) obj;
            if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
                return true;
            }
            for (Object obj2 : iterable) {
                iVar.getClass();
                if (!c(obj2)) {
                }
            }
            return true;
        }
        return false;
    }

    @NotNull
    public static JSONObject d(@NotNull Map map) throws JSONException {
        Intrinsics.checkNotNullParameter(map, "map");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : map.entrySet()) {
            jSONObject.put((String) entry.getKey(), b(entry.getValue()));
        }
        return jSONObject;
    }

    @NotNull
    public static LinkedHashSet e(@NotNull JSONArray jsonArray) throws JSONException {
        Intrinsics.checkNotNullParameter(jsonArray, "jsonArray");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int length = jsonArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            String string = jsonArray.getString(i10);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            linkedHashSet.add(string);
        }
        return linkedHashSet;
    }

    @Nullable
    public static Object f(@NotNull Object object) {
        Intrinsics.checkNotNullParameter(object, "object");
        Class<?> cls = object.getClass();
        if (cls.equals(Integer.TYPE)) {
            return Long.valueOf(((Integer) object).intValue());
        }
        return cls.equals(Float.TYPE) ? Double.valueOf(((Float) object).floatValue()) : object;
    }

    @NotNull
    public static String g(@NotNull JSONObject json) {
        String strGroup;
        Intrinsics.checkNotNullParameter(json, "json");
        String string = json.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (!json.has("external_user_id")) {
            return string;
        }
        Matcher matcher = Pattern.compile("(?<=\"external_user_id\":\").*?(?=\")").matcher(string);
        if (!matcher.find() || (strGroup = matcher.group(0)) == null) {
            return string;
        }
        String strReplaceAll = matcher.replaceAll(Matcher.quoteReplacement(n.o(strGroup, "\\/", W0.f24417c)));
        Intrinsics.checkNotNullExpressionValue(strReplaceAll, "replaceAll(...)");
        return strReplaceAll;
    }
}
