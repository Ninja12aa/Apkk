package com.freshchat.consumer.sdk.b.a;

import android.util.Log;
import com.freshchat.consumer.sdk.j.ad;
import com.freshchat.consumer.sdk.j.ai;
import com.freshchat.consumer.sdk.j.aw;
import java.io.IOException;
import java.io.InputStream;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class a {
    private static String dY = "JsonResponse";
    private JSONObject dW;
    private JSONArray dX;

    public a() {
    }

    public a(InputStream inputStream) {
        a(inputStream);
    }

    public a(String str) {
        Q(str);
    }

    private void Q(String str) {
        reset();
        if (str != null) {
            try {
                Object obj = new JSONObject("{ \"" + dY + "\":\t " + str + "}").get(dY);
                if (obj instanceof JSONObject) {
                    this.dW = (JSONObject) obj;
                } else if (obj instanceof JSONArray) {
                    this.dX = (JSONArray) obj;
                } else {
                    Log.d("FRESHCHAT", "Not an Valid one" + obj.getClass());
                }
            } catch (JSONException e) {
                ai.e("FRESHCHAT", "Exception occured", e);
            }
        }
    }

    private void a(InputStream inputStream) {
        reset();
        if (!aw.eS()) {
            try {
                Q(ad.a(inputStream, com.freshchat.consumer.sdk.b.b.da));
                return;
            } catch (IOException e) {
                ai.e("FRESHCHAT", "Exception occured", e);
                return;
            }
        }
        Object co = new b(inputStream).co();
        if (co instanceof JSONObject) {
            this.dW = (JSONObject) co;
        } else {
            if (co instanceof JSONArray) {
                this.dX = (JSONArray) co;
                return;
            }
            Log.d("FRESHCHAT", "Not an Valid one" + co);
        }
    }

    private void reset() {
        this.dW = null;
        this.dX = null;
    }

    public JSONObject cm() {
        if (cn()) {
            return this.dW;
        }
        return null;
    }

    public boolean cn() {
        return this.dW != null;
    }

    public boolean db() {
        return cn() && !this.dW.optBoolean("success") && this.dW.optInt("errorCode") == 19;
    }

    public boolean fJ() {
        return cn() && !this.dW.optBoolean("success") && this.dW.optInt("errorCode") == 20;
    }

    public boolean isArray() {
        return this.dX != null;
    }

    public boolean isValid() {
        return (this.dW == null && this.dX == null) ? false : true;
    }

    public String toString() {
        StringBuilder sb;
        String jSONArray;
        if (cn()) {
            sb = new StringBuilder("Object : ");
            jSONArray = this.dW.toString();
        } else {
            if (!isArray()) {
                return null;
            }
            sb = new StringBuilder("Array : ");
            jSONArray = this.dX.toString();
        }
        sb.append(jSONArray);
        return sb.toString();
    }
}
