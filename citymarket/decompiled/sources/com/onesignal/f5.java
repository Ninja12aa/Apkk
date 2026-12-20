package com.onesignal;

import com.google.android.gms.common.Scopes;
import com.onesignal.j4;
import com.onesignal.j5;
import com.onesignal.m4;
import com.onesignal.w3;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class f5 extends j5 {

    /* renamed from: m, reason: collision with root package name */
    private static boolean f25131m;

    class a extends j4.g {
        a() {
        }

        @Override // com.onesignal.j4.g
        void b(String str) {
            boolean unused = f5.f25131m = true;
            if (str == null || str.isEmpty()) {
                str = "{}";
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("tags")) {
                    synchronized (f5.this.f25267a) {
                        f5 f5Var = f5.this;
                        JSONObject y10 = f5Var.y(f5Var.z().l().e("tags"), f5.this.F().l().e("tags"), null, null);
                        f5.this.z().t("tags", jSONObject.optJSONObject("tags"));
                        f5.this.z().q();
                        f5.this.F().o(jSONObject, y10);
                        f5.this.F().q();
                    }
                }
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
        }
    }

    f5() {
        super(m4.c.PUSH);
    }

    @Override // com.onesignal.j5
    protected String A() {
        return w3.C0();
    }

    @Override // com.onesignal.j5
    protected w3.w B() {
        return w3.w.ERROR;
    }

    @Override // com.onesignal.j5
    protected b5 N(String str, boolean z10) {
        return new e5(str, z10);
    }

    @Override // com.onesignal.j5
    protected void O(JSONObject jSONObject) {
    }

    @Override // com.onesignal.j5
    protected void T() {
        C(0).c();
    }

    @Override // com.onesignal.j5
    void c0(String str) {
        w3.W1(str);
    }

    public String f0() {
        return F().i().g("language", null);
    }

    j5.e g0(boolean z10) {
        j5.e eVar;
        if (z10) {
            j4.f("players/" + w3.C0() + "?app_id=" + w3.r0(), new a(), "CACHE_KEY_GET_TAGS");
        }
        synchronized (this.f25267a) {
            eVar = new j5.e(f25131m, d0.c(F().l(), "tags"));
        }
        return eVar;
    }

    public boolean h0() {
        return F().i().c("userSubscribePref", true);
    }

    void i0(String str) {
        w3.y1(str);
    }

    public void j0(boolean z10) {
        try {
            G().s("androidPermission", Boolean.valueOf(z10));
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    void k0(JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.putOpt("identifier", jSONObject.optString("identifier", null));
            if (jSONObject.has("device_type")) {
                jSONObject2.put("device_type", jSONObject.optInt("device_type"));
            }
            jSONObject2.putOpt("parent_player_id", jSONObject.optString("parent_player_id", null));
            G().h(jSONObject2, null);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        try {
            JSONObject jSONObject3 = new JSONObject();
            if (jSONObject.has("subscribableStatus")) {
                jSONObject3.put("subscribableStatus", jSONObject.optInt("subscribableStatus"));
            }
            if (jSONObject.has("androidPermission")) {
                jSONObject3.put("androidPermission", jSONObject.optBoolean("androidPermission"));
            }
            G().g(jSONObject3, null);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.onesignal.j5
    protected void n(JSONObject jSONObject) {
    }

    @Override // com.onesignal.j5
    protected void w(JSONObject jSONObject) {
        if (jSONObject.has(Scopes.EMAIL)) {
            w3.I();
        }
        if (jSONObject.has("sms_number")) {
            w3.M();
        }
    }
}
