package com.medallia.digital.mobilesdk;

import android.text.TextUtils;
import com.medallia.digital.mobilesdk.f4;
import com.medallia.digital.mobilesdk.n6;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class z5 extends k0<String> {

    /* renamed from: g, reason: collision with root package name */
    private final c5 f24831g;

    /* renamed from: h, reason: collision with root package name */
    private final z4 f24832h;

    /* renamed from: i, reason: collision with root package name */
    private final b5 f24833i;

    /* renamed from: j, reason: collision with root package name */
    private String f24834j;

    class a implements n6.a {
        a() {
        }

        @Override // com.medallia.digital.mobilesdk.n6.a
        public void a(h6 h6Var) {
            z5.this.b(h6Var);
        }

        @Override // com.medallia.digital.mobilesdk.n6.a
        public void a(j6 j6Var) {
            z3.b("LivingLens ProcessMediaClient - success");
            z5.this.f23754d.a((m6<T>) j6Var.b());
        }
    }

    z5(n6 n6Var, l0 l0Var, c5 c5Var, z4 z4Var, b5 b5Var, m6<String> m6Var) {
        super(n6Var, l0Var, m6Var);
        this.f24831g = c5Var;
        this.f24832h = z4Var;
        this.f24833i = b5Var;
        a(false);
    }

    private JSONObject e() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("data", new JSONObject().put("id", "").put("type", "media-capture-upload").put("attributes", f()));
            z3.e("LivingLens Media Object: " + jSONObject);
            return jSONObject;
        } catch (JSONException e10) {
            z3.c("LivingLens Can not create Media Object To Process " + e10.getMessage());
            return null;
        }
    }

    private JSONObject f() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("clientId", this.f24832h.b()).put("apiKey", this.f24832h.a()).put("title", this.f24831g.c() + "-" + this.f24831g.getFormId() + " sent at: " + this.f24831g.h()).put("mediaType", h5.d(this.f24831g.f())).put("thirdPartySource", "Medallia").put("thirdPartyMediaId", this.f24833i.a()).put("languageCode", w3.d().e()).put("countryCode", w3.d().a()).put("description", "Android Digital SDK Media Capture").put("namedFilters", h());
            jSONObject.put("metadata", g());
        } catch (Exception e10) {
            z3.c("LivingLens " + e10.getMessage());
        }
        return jSONObject;
    }

    private JSONObject g() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("respondentId", this.f24831g.b()).put("questionId", "");
        } catch (Exception e10) {
            z3.c("LivingLens Can not getMetaDataObject" + e10.getMessage());
        }
        return jSONObject;
    }

    private JSONArray h() {
        JSONArray jSONArray = new JSONArray();
        ArrayList<String> e10 = this.f24832h.e();
        if (e10 != null) {
            try {
                if (e10.contains(m3.f23891a)) {
                    jSONArray.put(new JSONObject().put("group", m3.f23891a).put("filters", new JSONArray().put(!this.f24831g.getFormId().isEmpty() ? this.f24831g.getFormId() : "empty")));
                }
                if (e10.contains(m3.f23892b)) {
                    jSONArray.put(new JSONObject().put("group", m3.f23892b).put("filters", new JSONArray().put(!this.f24831g.getFormId().isEmpty() ? this.f24831g.c() : "empty")));
                }
                if (e10.contains(m3.f23893c)) {
                    jSONArray.put(new JSONObject().put("group", m3.f23893c).put("filters", new JSONArray().put(!this.f24831g.a().isEmpty() ? this.f24831g.a() : "empty")));
                }
                if (e10.contains(m3.f23894d)) {
                    jSONArray.put(new JSONObject().put("group", m3.f23894d).put("filters", new JSONArray().put(!this.f24831g.d().isEmpty() ? this.f24831g.d() : "empty")));
                }
                if (e10.contains(m3.f23895e)) {
                    jSONArray.put(new JSONObject().put("group", m3.f23895e).put("filters", new JSONArray().put(this.f24831g.b().isEmpty() ? "empty" : this.f24831g.b())));
                }
            } catch (Exception e11) {
                z3.c("LivingLens " + e11.getMessage());
            }
        }
        return jSONArray;
    }

    @Override // com.medallia.digital.mobilesdk.k0
    protected f4 a(h6 h6Var) {
        return new q1(f4.a.U);
    }

    @Override // com.medallia.digital.mobilesdk.k0
    protected void b() {
        z4 z4Var = this.f24832h;
        if (z4Var != null && z4Var.b() != null && this.f24832h.d() != null && this.f24832h.a() != null && this.f24832h.c() != null && this.f24832h.h() != null) {
            this.f24834j = this.f24832h.d() + this.f24832h.c() + this.f24832h.b() + this.f24832h.h();
        }
        f4 d10 = d();
        if (d10 != null) {
            m6<T> m6Var = this.f23754d;
            if (m6Var != 0) {
                m6Var.a(d10);
                return;
            }
            return;
        }
        try {
            this.f23751a.b(this.f24834j, null, null, e(), q4.h().k().e().a().intValue(), new a());
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    @Override // com.medallia.digital.mobilesdk.k0
    protected f4 d() {
        if (TextUtils.isEmpty(this.f24834j)) {
            f4.a aVar = f4.a.V;
            z3.c(aVar.toString());
            return new q1(aVar);
        }
        if (this.f24831g != null && this.f24832h != null && this.f24833i != null) {
            return null;
        }
        f4.a aVar2 = f4.a.W;
        z3.c(aVar2.toString());
        return new q1(aVar2);
    }
}
