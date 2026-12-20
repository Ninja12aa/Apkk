package com.onesignal;

import com.google.android.gms.common.Scopes;
import com.onesignal.m4;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class d5 extends i5 {
    d5() {
        super(m4.c.EMAIL);
    }

    @Override // com.onesignal.i5, com.onesignal.j5
    protected String A() {
        return w3.a0();
    }

    @Override // com.onesignal.j5
    protected b5 N(String str, boolean z10) {
        return new c5(str, z10);
    }

    @Override // com.onesignal.j5
    void c0(String str) {
        w3.U1(str);
    }

    @Override // com.onesignal.i5
    void e0() {
        w3.I();
    }

    @Override // com.onesignal.i5
    void f0(JSONObject jSONObject) {
        w3.J();
    }

    @Override // com.onesignal.i5
    protected String g0() {
        return "email_auth_hash";
    }

    @Override // com.onesignal.i5
    protected String h0() {
        return Scopes.EMAIL;
    }

    @Override // com.onesignal.i5
    protected int i0() {
        return 11;
    }

    void k0(String str) {
        w3.w1(str);
    }
}
