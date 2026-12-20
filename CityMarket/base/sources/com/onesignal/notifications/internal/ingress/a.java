package com.onesignal.notifications.internal.ingress;

import android.os.Bundle;
import com.medallia.digital.mobilesdk.S0;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotificationIngress.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/onesignal/notifications/internal/ingress/a;", "", "<init>", "()V", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f25926a = new a();

    private a() {
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @NotNull
    public static Bundle a(@NotNull String encoded) throws JSONException {
        Intrinsics.checkNotNullParameter(encoded, "encoded");
        JSONObject jSONObject = new JSONObject(encoded);
        Bundle bundle = new Bundle();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            JSONObject jSONObject2 = jSONObject.getJSONObject(next);
            String string = jSONObject2.getString(S0.f24292a);
            if (string != null) {
                switch (string.hashCode()) {
                    case -1325958191:
                        if (string.equals("double")) {
                            bundle.putDouble(next, jSONObject2.getDouble("value"));
                        }
                        break;
                    case 104431:
                        if (string.equals("int")) {
                            bundle.putInt(next, jSONObject2.getInt("value"));
                        }
                        break;
                    case 3327612:
                        if (string.equals("long")) {
                            bundle.putLong(next, jSONObject2.getLong("value"));
                        }
                        break;
                    case 64711720:
                        if (string.equals("boolean")) {
                            bundle.putBoolean(next, jSONObject2.getBoolean("value"));
                        }
                        break;
                    default:
                        break;
                }
            }
            bundle.putString(next, jSONObject2.isNull("value") ? null : jSONObject2.getString("value"));
        }
        return bundle;
    }

    @NotNull
    public static String b(@NotNull Bundle bundle) throws JSONException {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        JSONObject jSONObject = new JSONObject();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            JSONObject jSONObject2 = new JSONObject();
            if (obj instanceof Boolean) {
                jSONObject2.put(S0.f24292a, "boolean").put("value", ((Boolean) obj).booleanValue());
            } else if (obj instanceof Integer) {
                jSONObject2.put(S0.f24292a, "int").put("value", ((Number) obj).intValue());
            } else if (obj instanceof Long) {
                jSONObject2.put(S0.f24292a, "long").put("value", ((Number) obj).longValue());
            } else if (obj instanceof Double) {
                jSONObject2.put(S0.f24292a, "double").put("value", ((Number) obj).doubleValue());
            } else {
                jSONObject2.put(S0.f24292a, "string").put("value", obj != null ? obj.toString() : null);
            }
            jSONObject.put(str, jSONObject2);
        }
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
