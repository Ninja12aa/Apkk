package O2;

import android.os.Bundle;
import android.util.Base64;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import org.json.JSONException;
import org.json.JSONObject;
import t1.C1696b;
import t1.C1701g;
import t1.EnumC1700f;
import t5.AbstractC1730i;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class G5 {
    public static C1696b a(Bundle bundle, EnumC1700f enumC1700f, String str) {
        String string;
        G5.i.f("bundle", bundle);
        G5.i.f("applicationId", str);
        Date n6 = M1.T.n(bundle, "com.facebook.platform.extra.EXPIRES_SECONDS_SINCE_EPOCH", new Date(0L));
        ArrayList<String> stringArrayList = bundle.getStringArrayList("com.facebook.platform.extra.PERMISSIONS");
        String string2 = bundle.getString("com.facebook.platform.extra.ACCESS_TOKEN");
        Date n7 = M1.T.n(bundle, "com.facebook.platform.extra.EXTRA_DATA_ACCESS_EXPIRATION_TIME", new Date(0L));
        if (string2 != null && string2.length() != 0 && (string = bundle.getString("com.facebook.platform.extra.USER_ID")) != null && string.length() != 0) {
            return new C1696b(string2, str, string, stringArrayList, null, null, enumC1700f, n6, new Date(), n7, bundle.getString("graph_domain"));
        }
        return null;
    }

    public static C1696b b(Collection collection, Bundle bundle, EnumC1700f enumC1700f, String str) {
        ArrayList arrayList;
        ArrayList arrayList2;
        G5.i.f("bundle", bundle);
        G5.i.f("applicationId", str);
        Date n6 = M1.T.n(bundle, "expires_in", new Date());
        String string = bundle.getString("access_token");
        if (string != null) {
            Date n7 = M1.T.n(bundle, "data_access_expiration_time", new Date(0L));
            String string2 = bundle.getString("granted_scopes");
            if (string2 != null && string2.length() > 0) {
                String[] strArr = (String[]) O5.h.q(string2, new String[]{","}, 0, 6).toArray(new String[0]);
                collection = AbstractC1730i.b(Arrays.copyOf(strArr, strArr.length));
            }
            String string3 = bundle.getString("denied_scopes");
            if (string3 != null && string3.length() > 0) {
                String[] strArr2 = (String[]) O5.h.q(string3, new String[]{","}, 0, 6).toArray(new String[0]);
                arrayList = AbstractC1730i.b(Arrays.copyOf(strArr2, strArr2.length));
            } else {
                arrayList = null;
            }
            String string4 = bundle.getString("expired_scopes");
            if (string4 != null && string4.length() > 0) {
                String[] strArr3 = (String[]) O5.h.q(string4, new String[]{","}, 0, 6).toArray(new String[0]);
                arrayList2 = AbstractC1730i.b(Arrays.copyOf(strArr3, strArr3.length));
            } else {
                arrayList2 = null;
            }
            if (!M1.T.y(string)) {
                return new C1696b(string, str, d(bundle.getString("signed_request")), collection, arrayList, arrayList2, enumC1700f, n6, new Date(), n7, bundle.getString("graph_domain"));
            }
        }
        return null;
    }

    public static C1701g c(String str, Bundle bundle) {
        G5.i.f("bundle", bundle);
        String string = bundle.getString("id_token");
        if (string != null && string.length() != 0 && str != null && str.length() != 0) {
            try {
                return new C1701g(string, str);
            } catch (Exception e5) {
                throw new RuntimeException(e5.getMessage(), e5);
            }
        }
        return null;
    }

    public static String d(String str) {
        if (str != null && str.length() != 0) {
            try {
                String[] strArr = (String[]) O5.h.q(str, new String[]{"."}, 0, 6).toArray(new String[0]);
                if (strArr.length == 2) {
                    byte[] decode = Base64.decode(strArr[1], 0);
                    G5.i.e("data", decode);
                    String string = new JSONObject(new String(decode, O5.a.f3301a)).getString("user_id");
                    G5.i.e("jsonObject.getString(\"user_id\")", string);
                    return string;
                }
            } catch (UnsupportedEncodingException | JSONException unused) {
            }
            throw new t1.n("Failed to retrieve user_id from signed_request");
        }
        throw new t1.n("Authorization response does not contain the signed_request");
    }
}
