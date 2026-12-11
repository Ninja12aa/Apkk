package X2;

import H1.C0144a;
import H1.C0155l;
import H1.EnumC0154k;
import a5.AbstractC0617a;
import android.os.Bundle;
import android.util.Base64;
import java.io.UnsupportedEncodingException;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X2.j3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0268j3 {
    public static C0144a a(Bundle bundle, String applicationId) {
        String string;
        EnumC0154k enumC0154k = EnumC0154k.f1933U;
        kotlin.jvm.internal.l.f(bundle, "bundle");
        kotlin.jvm.internal.l.f(applicationId, "applicationId");
        Date m6 = N1.K.m(bundle, "com.facebook.platform.extra.EXPIRES_SECONDS_SINCE_EPOCH", new Date(0L));
        ArrayList<String> stringArrayList = bundle.getStringArrayList("com.facebook.platform.extra.PERMISSIONS");
        String string2 = bundle.getString("com.facebook.platform.extra.ACCESS_TOKEN");
        Date m7 = N1.K.m(bundle, "com.facebook.platform.extra.EXTRA_DATA_ACCESS_EXPIRATION_TIME", new Date(0L));
        if (string2 == null || string2.length() == 0 || (string = bundle.getString("com.facebook.platform.extra.USER_ID")) == null || string.length() == 0) {
            return null;
        }
        return new C0144a(string2, applicationId, string, stringArrayList, null, null, enumC0154k, m6, new Date(), m7, bundle.getString("graph_domain"));
    }

    public static C0144a b(HashSet hashSet, Bundle bundle, EnumC0154k enumC0154k, String applicationId) {
        ArrayList arrayList;
        ArrayList arrayList2;
        kotlin.jvm.internal.l.f(bundle, "bundle");
        kotlin.jvm.internal.l.f(applicationId, "applicationId");
        Date m6 = N1.K.m(bundle, "expires_in", new Date());
        String string = bundle.getString("access_token");
        if (string != null) {
            Date m7 = N1.K.m(bundle, "data_access_expiration_time", new Date(0L));
            String string2 = bundle.getString("granted_scopes");
            AbstractCollection abstractCollection = hashSet;
            if (string2 != null) {
                abstractCollection = hashSet;
                if (string2.length() > 0) {
                    String[] strArr = (String[]) a5.o.m(string2, new String[]{","}, 0, 6).toArray(new String[0]);
                    abstractCollection = G4.l.a(Arrays.copyOf(strArr, strArr.length));
                }
            }
            String string3 = bundle.getString("denied_scopes");
            if (string3 == null || string3.length() <= 0) {
                arrayList = null;
            } else {
                String[] strArr2 = (String[]) a5.o.m(string3, new String[]{","}, 0, 6).toArray(new String[0]);
                arrayList = G4.l.a(Arrays.copyOf(strArr2, strArr2.length));
            }
            String string4 = bundle.getString("expired_scopes");
            if (string4 == null || string4.length() <= 0) {
                arrayList2 = null;
            } else {
                String[] strArr3 = (String[]) a5.o.m(string4, new String[]{","}, 0, 6).toArray(new String[0]);
                arrayList2 = G4.l.a(Arrays.copyOf(strArr3, strArr3.length));
            }
            if (!N1.K.y(string)) {
                String string5 = bundle.getString("graph_domain");
                String string6 = bundle.getString("signed_request");
                if (string6 == null || string6.length() == 0) {
                    throw new H1.q("Authorization response does not contain the signed_request");
                }
                try {
                    String[] strArr4 = (String[]) a5.o.m(string6, new String[]{"."}, 0, 6).toArray(new String[0]);
                    if (strArr4.length == 2) {
                        byte[] data = Base64.decode(strArr4[1], 0);
                        kotlin.jvm.internal.l.e(data, "data");
                        String string7 = new JSONObject(new String(data, AbstractC0617a.f5265a)).getString("user_id");
                        kotlin.jvm.internal.l.e(string7, "jsonObject.getString(\"user_id\")");
                        return new C0144a(string, applicationId, string7, abstractCollection, arrayList, arrayList2, enumC0154k, m6, new Date(), m7, string5);
                    }
                } catch (UnsupportedEncodingException | JSONException unused) {
                }
                throw new H1.q("Failed to retrieve user_id from signed_request");
            }
        }
        return null;
    }

    public static C0155l c(Bundle bundle, String str) {
        kotlin.jvm.internal.l.f(bundle, "bundle");
        String string = bundle.getString("id_token");
        if (string == null || string.length() == 0 || str == null || str.length() == 0) {
            return null;
        }
        try {
            return new C0155l(string, str);
        } catch (Exception e6) {
            throw new H1.q(e6.getMessage(), e6);
        }
    }
}
