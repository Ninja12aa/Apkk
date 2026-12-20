package I8;

import android.text.TextUtils;
import com.medallia.digital.mobilesdk.S0;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: I8.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C0637e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f3040a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f3041b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f3042c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f3043d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f3044e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f3045f;

    public final JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(S0.f24292a, this.f3040a);
        jSONObject.put("eventtime", this.f3043d);
        jSONObject.put("event", this.f3041b);
        jSONObject.put("event_session_name", this.f3044e);
        jSONObject.put("first_session_event", this.f3045f);
        if (TextUtils.isEmpty(this.f3042c)) {
            return null;
        }
        jSONObject.put("properties", new JSONObject(this.f3042c));
        return jSONObject;
    }

    public final void b(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.f3041b = jSONObject.optString("event");
        this.f3042c = I.a(jSONObject.optString("properties"), K.c().a());
        this.f3040a = jSONObject.optString(S0.f24292a);
        this.f3043d = jSONObject.optString("eventtime");
        this.f3044e = jSONObject.optString("event_session_name");
        this.f3045f = jSONObject.optString("first_session_event");
    }

    public final JSONObject c() throws Throwable {
        byte[] bArr;
        JSONObject jSONObjectA = a();
        String strA = K.c().a();
        byte[] bytes = this.f3042c.getBytes(I.f2976a);
        byte[] bArrB = S8.c.b(strA);
        byte[] bArrB2 = S8.b.b(16);
        byte[] bArrD = P8.a.d(bytes, bArrB, bArrB2);
        if (Arrays.equals(bArrD, new byte[0])) {
            S8.e.a("CBC", "encrypt encryptContent is null");
            bArr = new byte[0];
        } else {
            byte[] bArr2 = new byte[bArrB2.length + bArrD.length];
            System.arraycopy(bArrB2, 0, bArr2, 0, bArrB2.length);
            System.arraycopy(bArrD, 0, bArr2, bArrB2.length, bArrD.length);
            bArr = bArr2;
        }
        jSONObjectA.put("properties", S8.c.a(bArr));
        return jSONObjectA;
    }
}
