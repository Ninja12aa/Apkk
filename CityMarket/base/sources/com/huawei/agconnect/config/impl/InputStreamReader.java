package com.huawei.agconnect.config.impl;

import android.util.Log;
import com.huawei.agconnect.config.ConfigReader;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.medallia.digital.mobilesdk.W0;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class InputStreamReader implements ConfigReader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JSONObject f22501a;

    public InputStreamReader(InputStream inputStream, String str) {
        String str2;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        if (inputStream != null) {
            try {
                jSONObject = new JSONObject(Utils.c(inputStream));
            } catch (IOException unused) {
                str2 = "IOException when reading the 'Config' from InputStream.";
                Log.e("InputStreamReader", str2);
                jSONObject = new JSONObject();
            } catch (JSONException unused2) {
                str2 = "JSONException when reading the 'Config' from InputStream.";
                Log.e("InputStreamReader", str2);
                jSONObject = new JSONObject();
            }
        } else {
            jSONObject = new JSONObject();
        }
        this.f22501a = jSONObject;
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("appInfos");
            int i10 = 0;
            while (true) {
                if (i10 >= jSONArray.length()) {
                    jSONObject2 = null;
                    break;
                }
                jSONObject2 = jSONArray.getJSONObject(i10);
                if (jSONObject2.getString("package_name").equals(str)) {
                    break;
                } else {
                    i10++;
                }
            }
            if (jSONObject2 == null) {
                return;
            }
            String string = getString("/configuration_version", "");
            BigDecimal bigDecimal = new BigDecimal("0.0");
            try {
                bigDecimal = BigDecimal.valueOf(Double.parseDouble(string));
            } catch (NumberFormatException unused3) {
                Log.d("InputStreamReader", "configuration_version to double error");
            }
            if (bigDecimal.compareTo(new BigDecimal("2.0")) == 0) {
                jSONObject.getJSONObject("client").put(HiAnalyticsConstant.BI_KEY_APP_ID, jSONObject2.getString(HiAnalyticsConstant.BI_KEY_APP_ID));
                return;
            }
            if (bigDecimal.compareTo(new BigDecimal("3.0")) >= 0) {
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (!"package_name".equals(next)) {
                        a(jSONObject2.get(next), next, jSONObject);
                    }
                }
            }
        } catch (JSONException unused4) {
            Log.d("InputStreamReader", "JSONException when reading the 'appInfos' from InputStream.");
        }
    }

    public static void a(Object obj, String str, JSONObject jSONObject) throws JSONException {
        if (str == null || obj == null || jSONObject == null) {
            return;
        }
        if (!(obj instanceof JSONObject)) {
            jSONObject.put(str, obj);
            return;
        }
        JSONObject jSONObject2 = (JSONObject) obj;
        Iterator<String> itKeys = jSONObject2.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            a(jSONObject2.get(next), next, jSONObject.getJSONObject(str));
        }
    }

    @Override // com.huawei.agconnect.config.ConfigReader
    public final String getString(String str, String str2) {
        if (str.endsWith(W0.f24417c)) {
            return str2;
        }
        String[] strArrSplit = str.split(W0.f24417c);
        try {
            JSONObject jSONObject = this.f22501a;
            for (int i10 = 1; i10 < strArrSplit.length; i10++) {
                if (i10 == strArrSplit.length - 1) {
                    str = jSONObject.get(strArrSplit[i10]).toString();
                    return str;
                }
                jSONObject = jSONObject.getJSONObject(strArrSplit[i10]);
            }
        } catch (JSONException unused) {
            Log.w("InputStreamReader", "JSONException when reading 'path': ".concat(str));
        }
        return str2;
    }

    public final String toString() {
        return "InputStreamReader{config=" + this.f22501a.toString().hashCode() + '}';
    }
}
