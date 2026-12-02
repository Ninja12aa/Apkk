package com.google.firebase.messaging;

import android.content.res.Resources;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import java.util.Arrays;
import java.util.MissingFormatArgumentException;
import org.json.JSONArray;
import org.json.JSONException;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class i0 {

    /* renamed from: a, reason: collision with root package name */
    private final Bundle f11071a;

    public i0(Bundle bundle) {
        if (bundle != null) {
            this.f11071a = new Bundle(bundle);
            return;
        }
        throw new NullPointerException("data");
    }

    private static int d(String str) {
        int parseColor = Color.parseColor(str);
        if (parseColor != -16777216) {
            return parseColor;
        }
        throw new IllegalArgumentException("Transparent color is invalid");
    }

    private static boolean s(String str) {
        if (!str.startsWith("google.c.a.") && !str.equals("from")) {
            return false;
        }
        return true;
    }

    public static boolean t(Bundle bundle) {
        if (!"1".equals(bundle.getString("gcm.n.e")) && !"1".equals(bundle.getString(v("gcm.n.e")))) {
            return false;
        }
        return true;
    }

    private static boolean u(String str) {
        if (!str.startsWith("google.c.") && !str.startsWith("gcm.n.") && !str.startsWith("gcm.notification.")) {
            return false;
        }
        return true;
    }

    private static String v(String str) {
        if (!str.startsWith("gcm.n.")) {
            return str;
        }
        return str.replace("gcm.n.", "gcm.notification.");
    }

    private String w(String str) {
        if (!this.f11071a.containsKey(str) && str.startsWith("gcm.n.")) {
            String v6 = v(str);
            if (this.f11071a.containsKey(v6)) {
                return v6;
            }
        }
        return str;
    }

    private static String z(String str) {
        if (str.startsWith("gcm.n.")) {
            return str.substring(6);
        }
        return str;
    }

    public boolean a(String str) {
        String p6 = p(str);
        if (!"1".equals(p6) && !Boolean.parseBoolean(p6)) {
            return false;
        }
        return true;
    }

    public Integer b(String str) {
        String p6 = p(str);
        if (!TextUtils.isEmpty(p6)) {
            try {
                return Integer.valueOf(Integer.parseInt(p6));
            } catch (NumberFormatException unused) {
                String z6 = z(str);
                StringBuilder sb = new StringBuilder(String.valueOf(z6).length() + 38 + String.valueOf(p6).length());
                sb.append("Couldn't parse value of ");
                sb.append(z6);
                sb.append("(");
                sb.append(p6);
                sb.append(") into an int");
                Log.w("NotificationParams", sb.toString());
                return null;
            }
        }
        return null;
    }

    public JSONArray c(String str) {
        String p6 = p(str);
        if (!TextUtils.isEmpty(p6)) {
            try {
                return new JSONArray(p6);
            } catch (JSONException unused) {
                String z6 = z(str);
                StringBuilder sb = new StringBuilder(String.valueOf(z6).length() + 50 + String.valueOf(p6).length());
                sb.append("Malformed JSON for key ");
                sb.append(z6);
                sb.append(": ");
                sb.append(p6);
                sb.append(", falling back to default");
                Log.w("NotificationParams", sb.toString());
                return null;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int[] e() {
        JSONArray c7 = c("gcm.n.light_settings");
        if (c7 == null) {
            return null;
        }
        int[] iArr = new int[3];
        try {
            if (c7.length() == 3) {
                iArr[0] = d(c7.optString(0));
                iArr[1] = c7.optInt(1);
                iArr[2] = c7.optInt(2);
                return iArr;
            }
            throw new JSONException("lightSettings don't have all three fields");
        } catch (IllegalArgumentException e6) {
            String obj = c7.toString();
            String message = e6.getMessage();
            StringBuilder sb = new StringBuilder(obj.length() + 60 + String.valueOf(message).length());
            sb.append("LightSettings is invalid: ");
            sb.append(obj);
            sb.append(". ");
            sb.append(message);
            sb.append(". Skipping setting LightSettings");
            Log.w("NotificationParams", sb.toString());
            return null;
        } catch (JSONException unused) {
            String obj2 = c7.toString();
            StringBuilder sb2 = new StringBuilder(obj2.length() + 58);
            sb2.append("LightSettings is invalid: ");
            sb2.append(obj2);
            sb2.append(". Skipping setting LightSettings");
            Log.w("NotificationParams", sb2.toString());
            return null;
        }
    }

    public Uri f() {
        String p6 = p("gcm.n.link_android");
        if (TextUtils.isEmpty(p6)) {
            p6 = p("gcm.n.link");
        }
        if (!TextUtils.isEmpty(p6)) {
            return Uri.parse(p6);
        }
        return null;
    }

    public Object[] g(String str) {
        JSONArray c7 = c(String.valueOf(str).concat("_loc_args"));
        if (c7 == null) {
            return null;
        }
        int length = c7.length();
        String[] strArr = new String[length];
        for (int i6 = 0; i6 < length; i6++) {
            strArr[i6] = c7.optString(i6);
        }
        return strArr;
    }

    public String h(String str) {
        return p(String.valueOf(str).concat("_loc_key"));
    }

    public String i(Resources resources, String str, String str2) {
        String h6 = h(str2);
        if (TextUtils.isEmpty(h6)) {
            return null;
        }
        int identifier = resources.getIdentifier(h6, "string", str);
        if (identifier == 0) {
            String z6 = z(String.valueOf(str2).concat("_loc_key"));
            StringBuilder sb = new StringBuilder(String.valueOf(z6).length() + 49 + String.valueOf(str2).length());
            sb.append(z6);
            sb.append(" resource not found: ");
            sb.append(str2);
            sb.append(" Default value will be used.");
            Log.w("NotificationParams", sb.toString());
            return null;
        }
        Object[] g6 = g(str2);
        if (g6 == null) {
            return resources.getString(identifier);
        }
        try {
            return resources.getString(identifier, g6);
        } catch (MissingFormatArgumentException e6) {
            String z7 = z(str2);
            String arrays = Arrays.toString(g6);
            StringBuilder sb2 = new StringBuilder(String.valueOf(z7).length() + 58 + String.valueOf(arrays).length());
            sb2.append("Missing format argument for ");
            sb2.append(z7);
            sb2.append(": ");
            sb2.append(arrays);
            sb2.append(" Default value will be used.");
            Log.w("NotificationParams", sb2.toString(), e6);
            return null;
        }
    }

    public Long j(String str) {
        String p6 = p(str);
        if (!TextUtils.isEmpty(p6)) {
            try {
                return Long.valueOf(Long.parseLong(p6));
            } catch (NumberFormatException unused) {
                String z6 = z(str);
                StringBuilder sb = new StringBuilder(String.valueOf(z6).length() + 38 + String.valueOf(p6).length());
                sb.append("Couldn't parse value of ");
                sb.append(z6);
                sb.append("(");
                sb.append(p6);
                sb.append(") into a long");
                Log.w("NotificationParams", sb.toString());
                return null;
            }
        }
        return null;
    }

    public String k() {
        return p("gcm.n.android_channel_id");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Integer l() {
        Integer b7 = b("gcm.n.notification_count");
        if (b7 == null) {
            return null;
        }
        if (b7.intValue() < 0) {
            String obj = b7.toString();
            StringBuilder sb = new StringBuilder(obj.length() + 67);
            sb.append("notificationCount is invalid: ");
            sb.append(obj);
            sb.append(". Skipping setting notificationCount.");
            Log.w("FirebaseMessaging", sb.toString());
            return null;
        }
        return b7;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Integer m() {
        Integer b7 = b("gcm.n.notification_priority");
        if (b7 == null) {
            return null;
        }
        if (b7.intValue() >= -2 && b7.intValue() <= 2) {
            return b7;
        }
        String obj = b7.toString();
        StringBuilder sb = new StringBuilder(obj.length() + 72);
        sb.append("notificationPriority is invalid ");
        sb.append(obj);
        sb.append(". Skipping setting notificationPriority.");
        Log.w("FirebaseMessaging", sb.toString());
        return null;
    }

    public String n(Resources resources, String str, String str2) {
        String p6 = p(str2);
        if (!TextUtils.isEmpty(p6)) {
            return p6;
        }
        return i(resources, str, str2);
    }

    public String o() {
        String p6 = p("gcm.n.sound2");
        if (TextUtils.isEmpty(p6)) {
            return p("gcm.n.sound");
        }
        return p6;
    }

    public String p(String str) {
        return this.f11071a.getString(w(str));
    }

    public long[] q() {
        JSONArray c7 = c("gcm.n.vibrate_timings");
        if (c7 == null) {
            return null;
        }
        try {
            if (c7.length() > 1) {
                int length = c7.length();
                long[] jArr = new long[length];
                for (int i6 = 0; i6 < length; i6++) {
                    jArr[i6] = c7.optLong(i6);
                }
                return jArr;
            }
            throw new JSONException("vibrateTimings have invalid length");
        } catch (NumberFormatException | JSONException unused) {
            String obj = c7.toString();
            StringBuilder sb = new StringBuilder(obj.length() + 74);
            sb.append("User defined vibrateTimings is invalid: ");
            sb.append(obj);
            sb.append(". Skipping setting vibrateTimings.");
            Log.w("NotificationParams", sb.toString());
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Integer r() {
        Integer b7 = b("gcm.n.visibility");
        if (b7 == null) {
            return null;
        }
        if (b7.intValue() >= -1 && b7.intValue() <= 1) {
            return b7;
        }
        String obj = b7.toString();
        StringBuilder sb = new StringBuilder(obj.length() + 53);
        sb.append("visibility is invalid: ");
        sb.append(obj);
        sb.append(". Skipping setting visibility.");
        Log.w("NotificationParams", sb.toString());
        return null;
    }

    public Bundle x() {
        Bundle bundle = new Bundle(this.f11071a);
        for (String str : this.f11071a.keySet()) {
            if (!s(str)) {
                bundle.remove(str);
            }
        }
        return bundle;
    }

    public Bundle y() {
        Bundle bundle = new Bundle(this.f11071a);
        for (String str : this.f11071a.keySet()) {
            if (u(str)) {
                bundle.remove(str);
            }
        }
        return bundle;
    }
}
