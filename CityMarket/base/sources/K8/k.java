package K8;

import android.text.TextUtils;
import com.huawei.hms.support.log.HMSLog;
import java.nio.charset.Charset;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: PushSelfShowMessage.java */
/* JADX INFO: loaded from: classes3.dex */
public class k {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public int f4246B;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public String f4248D;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4251b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f4252c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f4253d;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f4261l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f4262m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f4263n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f4264o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f4265p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final String f4267r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final String f4268s;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public String f4275z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f4250a = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f4254e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f4255f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f4256g = "";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f4257h = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f4258i = "";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f4259j = "";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f4260k = "";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f4266q = "";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f4269t = com.huawei.hms.push.k.STYLE_DEFAULT.ordinal();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f4270u = "";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f4271v = "";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final String f4272w = "";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f4273x = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f4274y = 0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public String f4245A = "";

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public String f4247C = "";

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public String f4249E = "";

    public k(byte[] bArr, byte[] bArr2) {
        Charset charset = i.f4243a;
        this.f4267r = new String(bArr, charset);
        this.f4268s = new String(bArr2, charset);
    }

    public final JSONObject a(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("msgContent", jSONObject);
        jSONObject2.put("group", this.f4250a);
        jSONObject2.put("tag", this.f4245A);
        jSONObject2.put("autoCancel", this.f4273x);
        jSONObject2.put("visibility", this.f4274y);
        jSONObject2.put("when", this.f4275z);
        return jSONObject2;
    }

    public final JSONObject b(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("dispPkgName", this.f4255f);
        jSONObject3.put("msgId", this.f4254e);
        jSONObject3.put("ap", this.f4253d);
        jSONObject3.put("notifyId", this.f4246B);
        jSONObject3.put("psContent", jSONObject);
        jSONObject3.put("notifyDetail", jSONObject2);
        jSONObject3.put("ticker", this.f4248D);
        jSONObject3.put("data", this.f4247C);
        return jSONObject3;
    }

    public final JSONObject c(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("cmd", this.f4256g);
        jSONObject2.put("content", this.f4257h);
        jSONObject2.put("notifyIcon", this.f4258i);
        jSONObject2.put("notifyTitle", this.f4259j);
        jSONObject2.put("notifySummary", this.f4260k);
        jSONObject2.put("param", jSONObject);
        return jSONObject2;
    }

    public final void d(JSONObject jSONObject) throws JSONException {
        if (jSONObject.has("ap")) {
            String string = jSONObject.getString("ap");
            StringBuilder sb2 = new StringBuilder();
            if (TextUtils.isEmpty(string) || string.length() >= 48) {
                this.f4253d = string.substring(0, 48);
                return;
            }
            int length = 48 - string.length();
            for (int i10 = 0; i10 < length; i10++) {
                sb2.append("0");
            }
            sb2.append(string);
            this.f4253d = sb2.toString();
        }
    }

    public final void e(JSONObject jSONObject) {
        if (jSONObject.has("acn")) {
            this.f4262m = jSONObject.getString("acn");
        }
        if (jSONObject.has("intentUri")) {
            this.f4252c = jSONObject.getString("intentUri");
        }
        if (jSONObject.has("appPackageName")) {
            this.f4261l = jSONObject.getString("appPackageName");
        } else {
            HMSLog.d("PushSelfShowLog", "appPackageName is null");
        }
    }

    public final boolean f(JSONObject jSONObject) throws JSONException {
        if (!jSONObject.has("msgId")) {
            HMSLog.i("PushSelfShowLog", "msgId == null");
            return false;
        }
        Object obj = jSONObject.get("msgId");
        if (obj instanceof String) {
            this.f4254e = (String) obj;
            return true;
        }
        if (!(obj instanceof Integer)) {
            return true;
        }
        this.f4254e = String.valueOf(((Integer) obj).intValue());
        return true;
    }

    public final void g(JSONObject jSONObject) {
        this.f4250a = jSONObject.optString("group");
        HMSLog.d("PushSelfShowLog", "NOTIFY_GROUP:" + this.f4250a);
        this.f4273x = jSONObject.optInt("autoCancel", 1);
        HMSLog.d("PushSelfShowLog", "autoCancel: " + this.f4273x);
        this.f4274y = jSONObject.optInt("visibility", 0);
        this.f4275z = jSONObject.optString("when");
        this.f4245A = jSONObject.optString("tag");
    }

    public final boolean h(JSONObject jSONObject) throws JSONException {
        if (!jSONObject.has("psContent")) {
            return false;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("psContent");
        this.f4256g = jSONObject2.getString("cmd");
        this.f4257h = jSONObject2.optString("content");
        this.f4258i = jSONObject2.optString("notifyIcon");
        this.f4259j = jSONObject2.optString("notifyTitle");
        this.f4260k = jSONObject2.optString("notifySummary");
        this.f4248D = jSONObject2.optString("ticker");
        if (jSONObject2.has("notifyDetail")) {
            HMSLog.d("PushSelfShowLog", "enter parseNotifyParam");
            try {
                JSONObject jSONObject3 = jSONObject2.getJSONObject("notifyDetail");
                if (jSONObject3.has("style")) {
                    this.f4269t = jSONObject3.getInt("style");
                }
                this.f4270u = jSONObject3.optString("bigTitle");
                this.f4271v = jSONObject3.optString("bigContent");
                this.f4249E = jSONObject3.optString("icon");
            } catch (JSONException e10) {
                HMSLog.i("PushSelfShowLog", e10.toString());
                return false;
            }
        }
        if (!jSONObject2.has("param")) {
            return false;
        }
        try {
            JSONObject jSONObject4 = jSONObject2.getJSONObject("param");
            if (jSONObject4.has("autoClear")) {
                this.f4251b = jSONObject4.getInt("autoClear");
            } else {
                this.f4251b = 0;
            }
            if ("app".equals(this.f4256g) || "cosa".equals(this.f4256g)) {
                e(jSONObject4);
            } else if ("url".equals(this.f4256g)) {
                j(jSONObject4);
            } else if ("rp".equals(this.f4256g)) {
                i(jSONObject4);
            }
            return true;
        } catch (Exception e11) {
            HMSLog.e("PushSelfShowLog", "ParseParam error ", e11);
            return false;
        }
    }

    public final void i(JSONObject jSONObject) {
        if (jSONObject.has("appPackageName")) {
            this.f4261l = jSONObject.getString("appPackageName");
        }
        if (!jSONObject.has("rpt") || !jSONObject.has("rpl")) {
            HMSLog.d("PushSelfShowLog", "rpl or rpt is null");
            return;
        }
        this.f4264o = jSONObject.getString("rpl");
        this.f4265p = jSONObject.getString("rpt");
        if (jSONObject.has("rpct")) {
            this.f4266q = jSONObject.getString("rpct");
        }
    }

    public final void j(JSONObject jSONObject) {
        if (!jSONObject.has("url")) {
            HMSLog.d("PushSelfShowLog", "url is null");
            return;
        }
        this.f4263n = jSONObject.getString("url");
        if (jSONObject.has("appPackageName")) {
            this.f4261l = jSONObject.getString("appPackageName");
        }
        if (jSONObject.has("rpt") && jSONObject.has("rpl")) {
            this.f4264o = jSONObject.getString("rpl");
            this.f4265p = jSONObject.getString("rpt");
            if (jSONObject.has("rpct")) {
                this.f4266q = jSONObject.getString("rpct");
            }
        }
    }

    public final String k() {
        HMSLog.d("PushSelfShowLog", "msgId =" + this.f4254e);
        return this.f4254e;
    }

    public final JSONObject l() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("autoClear", this.f4251b);
        jSONObject.put("url", this.f4263n);
        jSONObject.put("rpl", this.f4264o);
        jSONObject.put("rpt", this.f4265p);
        jSONObject.put("rpct", this.f4266q);
        jSONObject.put("appPackageName", this.f4261l);
        jSONObject.put("acn", this.f4262m);
        jSONObject.put("intentUri", this.f4252c);
        return jSONObject;
    }
}
