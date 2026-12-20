package o5;

import org.json.JSONException;
import org.json.JSONObject;
import u3.g0;
import x3.v;

/* loaded from: classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private final u3.a f32127a;

    /* renamed from: b, reason: collision with root package name */
    private d f32128b = null;

    public c(u3.a aVar) {
        this.f32127a = aVar;
    }

    public void a(String str, boolean z10) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("GUID", str);
            jSONObject.put("Name", "Unknown");
            jSONObject.put("IsAutoRegisteredUser", z10);
            b(jSONObject);
        } catch (JSONException e10) {
            g0.f34465j.e("GAMHelper Error", e10);
        }
    }

    public void b(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.f32127a.e("gam_user_information", jSONObject.toString());
            this.f32128b = new d(jSONObject);
        }
    }

    public void c() {
        this.f32128b = null;
        this.f32127a.a("gam_user_information");
    }

    public d d() {
        return this.f32128b;
    }

    public void e() {
        String d10 = this.f32127a.d("gam_user_information", null);
        if (v.d(d10)) {
            try {
                this.f32128b = new d(new JSONObject(d10));
            } catch (JSONException e10) {
                g0.f34465j.e("GAMHelper Error", e10);
            }
        }
    }
}
