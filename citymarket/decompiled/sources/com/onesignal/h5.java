package com.onesignal;

import com.onesignal.m4;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class h5 extends i5 {
    h5() {
        super(m4.c.SMS);
    }

    @Override // com.onesignal.i5, com.onesignal.j5
    protected String A() {
        return w3.p0();
    }

    @Override // com.onesignal.j5
    protected b5 N(String str, boolean z10) {
        return new g5(str, z10);
    }

    @Override // com.onesignal.j5
    void c0(String str) {
        w3.V1(str);
    }

    @Override // com.onesignal.i5
    void e0() {
        w3.M();
    }

    @Override // com.onesignal.i5
    void f0(JSONObject jSONObject) {
        w3.N(jSONObject);
    }

    @Override // com.onesignal.i5
    protected String g0() {
        return "sms_auth_hash";
    }

    @Override // com.onesignal.i5
    protected String h0() {
        return "sms_number";
    }

    @Override // com.onesignal.i5
    protected int i0() {
        return 14;
    }

    void k0(String str) {
        w3.x1(str);
    }
}
