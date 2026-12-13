package Y4;

import android.text.TextUtils;
import com.google.android.gms.common.api.Status;
import java.util.HashMap;
import org.apache.tika.metadata.TikaCoreProperties;
import org.json.JSONException;
import org.json.JSONObject;
import r2.AbstractC1195i;

/* loaded from: classes.dex */
public abstract class G {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f7908a;

    static {
        HashMap hashMap = new HashMap();
        f7908a = hashMap;
        hashMap.put("auth/invalid-provider-id", "INVALID_PROVIDER_ID");
        hashMap.put("auth/invalid-cert-hash", "INVALID_CERT_HASH");
        hashMap.put("auth/network-request-failed", "WEB_NETWORK_REQUEST_FAILED");
        hashMap.put("auth/web-storage-unsupported", "WEB_STORAGE_UNSUPPORTED");
        hashMap.put("auth/operation-not-allowed", "OPERATION_NOT_ALLOWED");
    }

    public static Status a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("code");
            String string2 = jSONObject.getString("message");
            if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2)) {
                HashMap hashMap = f7908a;
                if (hashMap.containsKey(string)) {
                    return AbstractC1195i.w(((String) hashMap.get(string)) + TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER + string2);
                }
            }
            return AbstractC1195i.w("WEB_INTERNAL_ERROR:" + str);
        } catch (JSONException e9) {
            return AbstractC1195i.w("WEB_INTERNAL_ERROR:" + str + "[ " + e9.getLocalizedMessage() + " ]");
        }
    }
}
