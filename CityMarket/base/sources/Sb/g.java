package Sb;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
import p174kotlin.collections.I;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.StringsKt;

/* JADX INFO: compiled from: LoginUserOperation.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class g {
    public static final Map a(String str) {
        if (str == null || str.length() == 0) {
            return I.f();
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Intrinsics.c(next);
                String strOptString = jSONObject.optString(next);
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                linkedHashMap.put(next, strOptString);
            }
            return linkedHashMap;
        } catch (JSONException e10) {
            S9.a.i("LoginUserOperation: ignoring malformed profile map", e10);
            return I.f();
        }
    }

    public static final boolean b(@NotNull String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        return StringsKt.G(label) || Intrinsics.a(label, "onesignal_id") || Intrinsics.a(label, "external_id");
    }
}
