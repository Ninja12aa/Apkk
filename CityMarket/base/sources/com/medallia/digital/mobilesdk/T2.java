package com.medallia.digital.mobilesdk;

import android.text.TextUtils;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class T2 extends J<String> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final C2622w2 f24316g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final C2607t2 f24317h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final C2617v2 f24318i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f24319j;

    public class a implements C2538h3.a {
        public a() {
        }

        @Override // com.medallia.digital.mobilesdk.C2538h3.a
        public void a(C2502b3 c2502b3) {
            T2.this.b(c2502b3);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // com.medallia.digital.mobilesdk.C2538h3.a
        public void a(C2514d3 c2514d3) {
            J1.b("LivingLens ProcessMediaClient - success");
            T2.this.f23865d.onSuccess((T) c2514d3.b());
        }
    }

    public T2(C2538h3 c2538h3, K k10, C2622w2 c2622w2, C2607t2 c2607t2, C2617v2 c2617v2, InterfaceC2532g3<String> interfaceC2532g3) {
        super(c2538h3, k10, interfaceC2532g3);
        this.f24316g = c2622w2;
        this.f24317h = c2607t2;
        this.f24318i = c2617v2;
        a(false);
    }

    private JSONObject e() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("data", new JSONObject().put("id", "").put(S0.f24292a, "media-capture-upload").put("attributes", f()));
            J1.e("LivingLens Media Object: " + jSONObject);
            return jSONObject;
        } catch (JSONException e10) {
            J1.c("LivingLens Can not create Media Object To Process " + e10.getMessage());
            return null;
        }
    }

    private JSONObject f() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("clientId", this.f24317h.b()).put("apiKey", this.f24317h.a()).put("title", this.f24316g.c() + "-" + this.f24316g.getFormId() + " sent at: " + this.f24316g.h()).put("mediaType", B2.d(this.f24316g.f())).put("thirdPartySource", "Medallia").put("thirdPartyMediaId", this.f24318i.a()).put("languageCode", G1.e().f()).put("countryCode", G1.e().a()).put("description", "Android Digital SDK Media Capture").put("namedFilters", h());
            jSONObject.put("metadata", g());
            return jSONObject;
        } catch (Exception e10) {
            J1.c(android.support.v4.media.session.c.i(e10, new StringBuilder("LivingLens ")));
            return jSONObject;
        }
    }

    private JSONObject g() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("respondentId", this.f24316g.b()).put("questionId", "");
            return jSONObject;
        } catch (Exception e10) {
            J1.c(android.support.v4.media.session.c.i(e10, new StringBuilder("LivingLens Can not getMetaDataObject")));
            return jSONObject;
        }
    }

    private JSONArray h() {
        JSONArray jSONArray = new JSONArray();
        ArrayList<String> arrayListE = this.f24317h.e();
        if (arrayListE != null) {
            try {
                if (arrayListE.contains(C2621w1.f25386a)) {
                    jSONArray.put(new JSONObject().put("group", C2621w1.f25386a).put("filters", new JSONArray().put(!this.f24316g.getFormId().isEmpty() ? this.f24316g.getFormId() : "empty")));
                }
                if (arrayListE.contains(C2621w1.f25387b)) {
                    jSONArray.put(new JSONObject().put("group", C2621w1.f25387b).put("filters", new JSONArray().put(!this.f24316g.getFormId().isEmpty() ? this.f24316g.c() : "empty")));
                }
                if (arrayListE.contains(C2621w1.f25388c)) {
                    jSONArray.put(new JSONObject().put("group", C2621w1.f25388c).put("filters", new JSONArray().put(!this.f24316g.a().isEmpty() ? this.f24316g.a() : "empty")));
                }
                if (arrayListE.contains(C2621w1.f25389d)) {
                    jSONArray.put(new JSONObject().put("group", C2621w1.f25389d).put("filters", new JSONArray().put(!this.f24316g.d().isEmpty() ? this.f24316g.d() : "empty")));
                }
                if (arrayListE.contains(C2621w1.f25390e)) {
                    jSONArray.put(new JSONObject().put("group", C2621w1.f25390e).put("filters", new JSONArray().put(this.f24316g.b().isEmpty() ? "empty" : this.f24316g.b())));
                    return jSONArray;
                }
            } catch (Exception e10) {
                J1.c(android.support.v4.media.session.c.i(e10, new StringBuilder("LivingLens ")));
            }
        }
        return jSONArray;
    }

    @Override // com.medallia.digital.mobilesdk.J
    public R1 a(C2502b3 c2502b3) {
        return new C2620w0(R1.a.f24236T);
    }

    @Override // com.medallia.digital.mobilesdk.J
    public void b() {
        C2607t2 c2607t2 = this.f24317h;
        if (c2607t2 != null && c2607t2.b() != null && this.f24317h.d() != null && this.f24317h.a() != null && this.f24317h.c() != null && this.f24317h.h() != null) {
            this.f24319j = this.f24317h.d() + this.f24317h.c() + this.f24317h.b() + this.f24317h.h();
        }
        R1 r1D = d();
        if (r1D != null) {
            InterfaceC2532g3<T> interfaceC2532g3 = this.f23865d;
            if (interfaceC2532g3 != 0) {
                interfaceC2532g3.a(r1D);
                return;
            }
            return;
        }
        try {
            this.f23862a.b(this.f24319j, null, null, e(), C2555k2.f().i().f().a().intValue(), new a());
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    @Override // com.medallia.digital.mobilesdk.J
    public R1 d() {
        if (TextUtils.isEmpty(this.f24319j)) {
            R1.a aVar = R1.a.f24237U;
            J1.c(aVar.toString());
            return new C2620w0(aVar);
        }
        if (this.f24316g != null && this.f24317h != null && this.f24318i != null) {
            return null;
        }
        R1.a aVar2 = R1.a.f24238V;
        J1.c(aVar2.toString());
        return new C2620w0(aVar2);
    }
}
