package com.onesignal;

import com.onesignal.m4;
import com.onesignal.w3;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
abstract class i5 extends j5 {
    i5(m4.c cVar) {
        super(cVar);
    }

    @Override // com.onesignal.j5
    protected abstract String A();

    @Override // com.onesignal.j5
    protected w3.w B() {
        return w3.w.INFO;
    }

    @Override // com.onesignal.j5
    protected void O(JSONObject jSONObject) {
        if (jSONObject.has("identifier")) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put(h0(), jSONObject.get("identifier"));
                if (jSONObject.has(g0())) {
                    jSONObject2.put(g0(), jSONObject.get(g0()));
                }
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
            f0(jSONObject2);
        }
    }

    @Override // com.onesignal.j5
    protected void T() {
        if ((A() == null && D() == null) || w3.C0() == null) {
            return;
        }
        C(0).c();
    }

    abstract void e0();

    abstract void f0(JSONObject jSONObject);

    protected abstract String g0();

    protected abstract String h0();

    protected abstract int i0();

    void j0() {
        T();
    }

    @Override // com.onesignal.j5
    protected void n(JSONObject jSONObject) {
        try {
            jSONObject.put("device_type", i0());
            jSONObject.putOpt("device_player_id", w3.C0());
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    @Override // com.onesignal.j5
    protected void w(JSONObject jSONObject) {
        if (jSONObject.has("identifier")) {
            e0();
        }
    }
}
