package I8;

import android.text.TextUtils;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: I8.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C0656y implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3098b;

    public C0656y(String str, String str2) {
        this.f3097a = str;
        this.f3098b = str2;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        H hA;
        String str;
        P pR = AbstractC0635c.r(this.f3097a, this.f3098b);
        String strReplace = "{url}/getPublicKey?keytype=4".replace("{url}", pR != null ? pR.f2989a : "");
        String strQ = AbstractC0635c.q();
        HashMap map = new HashMap();
        map.put("App-Id", strQ);
        try {
            hA = X.a(strReplace, new byte[0], map);
        } catch (Exception e10) {
            W.e("GetPublicKey", "get pubKey response Exception :" + e10.getMessage());
            hA = null;
        }
        if (hA == null) {
            str = "get pubKey response is null";
        } else {
            int i10 = hA.f2974a;
            if (i10 == 200) {
                String str2 = hA.f2975b;
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(str2);
                    String strOptString = jSONObject.optString("publicKey");
                    String strOptString2 = jSONObject.optString("publicKeyOM");
                    String strOptString3 = jSONObject.optString("pubkey_version");
                    String str3 = System.currentTimeMillis() + "";
                    String strOptString4 = jSONObject.optString("timeInterval");
                    C0642j.e(AbstractC0635c.s(), "Privacy_MY", "public_key_oper", R8.a.g("HiAnalytics_Sdk_Public_Sp_Key", strOptString));
                    C0642j.e(AbstractC0635c.s(), "Privacy_MY", "public_key_maint", R8.a.g("HiAnalytics_Sdk_Public_Sp_Key", strOptString2));
                    C0642j.e(AbstractC0635c.s(), "Privacy_MY", "public_key_time_interval", strOptString4);
                    C0642j.e(AbstractC0635c.s(), "Privacy_MY", "public_key_version", strOptString3);
                    C0642j.e(AbstractC0635c.s(), "Privacy_MY", "public_key_time_last", str3);
                    Q.a().f3002a.f3073h = strOptString;
                    Q.a().f3002a.f3074i = strOptString2;
                    Q.a().f3002a.f3077l = strOptString3;
                    Q.a().f3002a.f3076k = str3;
                    Q.a().f3002a.f3075j = strOptString4;
                    return;
                } catch (JSONException e11) {
                    W.e("GetPublicKey", "get pubKey parse json JSONException :" + e11.getMessage());
                    return;
                }
            }
            str = "get pubKey fail HttpCode :" + i10;
        }
        W.e("GetPublicKey", str);
    }
}
