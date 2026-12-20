package b4;

import android.util.Pair;
import com.google.common.net.HttpHeaders;
import com.google.firebase.messaging.Constants;
import i2.w;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import u3.g0;
import va.b0;
import va.d0;

/* loaded from: classes.dex */
public abstract class g {
    private static Pair a(b0 b0Var, d0 d0Var) {
        if (d0Var.e() == 403) {
            return new Pair(4, b0Var != null ? String.format(g0.f34473r.q(w.f29202v), b0Var.h(), b0Var != null ? b0Var.j().toString() : null) : String.format(g0.f34473r.q(w.f29202v), "", ""));
        }
        return new Pair(3, d0Var.n());
    }

    private static Pair b(JSONObject jSONObject) {
        String optString = jSONObject.optString("code");
        if (!g0.f34473r.i(optString)) {
            optString = jSONObject.optString("Code");
        }
        String optString2 = jSONObject.optString("message");
        if (!g0.f34473r.i(optString2)) {
            optString2 = jSONObject.optString("Message");
        }
        return new Pair(Integer.valueOf(f(optString)), optString2);
    }

    public static Pair c(b0 b0Var, d0 d0Var) {
        Pair pair;
        int e10 = d0Var.e();
        if (e10 != 401 && e10 != 403 && e10 != 202) {
            return new Pair(2, d0Var.n());
        }
        try {
            pair = d(d0Var.a().f());
        } catch (IOException e11) {
            g0.f34465j.e(e11.getMessage(), e11);
            pair = null;
        }
        if (pair == null) {
            pair = e(d0Var);
        }
        return pair == null ? a(b0Var, d0Var) : pair;
    }

    private static Pair d(String str) {
        if (!g0.f34473r.i(str)) {
            return null;
        }
        try {
            try {
                return b(new JSONObject(str).getJSONObject(Constants.IPC_BUNDLE_KEY_SEND_ERROR));
            } catch (JSONException e10) {
                e10.printStackTrace();
                return null;
            }
        } catch (JSONException unused) {
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() > 0) {
                return b((JSONObject) jSONArray.get(0));
            }
            return null;
        }
    }

    private static Pair e(d0 d0Var) {
        int i10;
        String h10 = d0Var.h(HttpHeaders.WWW_AUTHENTICATE);
        String str = "";
        if (h10 != null) {
            String str2 = "" + h10;
            int indexOf = str2.indexOf("error_description=\"");
            int lastIndexOf = str2.lastIndexOf("\"");
            if (indexOf > 0 && lastIndexOf > (i10 = indexOf + 19)) {
                str2 = str2.substring(i10, lastIndexOf) + " ";
            }
            str = str2;
            if (str.startsWith("Encoded:")) {
                try {
                    str = URLDecoder.decode(str.substring(8), "UTF-8");
                } catch (UnsupportedEncodingException e10) {
                    g0.f34465j.a("Invalid Parsing for error_description WWW-Authenticate header: " + str, e10);
                }
            }
        }
        if (str.length() != 0) {
            return new Pair(3, str);
        }
        return null;
    }

    private static int f(String str) {
        int parseInt;
        try {
            parseInt = Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            g0.f34465j.d("Non-numeric server code? This should never happen.");
        }
        if (parseInt == 23 || parseInt == 24) {
            return 5;
        }
        if (parseInt == 103) {
            return 3;
        }
        if (parseInt == 139) {
            return 4;
        }
        if (parseInt == 410) {
            return 9;
        }
        if (parseInt == 400) {
            return 7;
        }
        if (parseInt == 401) {
            return 8;
        }
        g0.f34465j.d(String.format("Unknown error code: %s", str));
        return 3;
    }
}
