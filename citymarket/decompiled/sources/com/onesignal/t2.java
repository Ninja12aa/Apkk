package com.onesignal;

import org.json.JSONObject;

/* loaded from: classes3.dex */
public class t2 implements Cloneable {

    /* renamed from: a, reason: collision with root package name */
    private q2 f25598a = new q2("changed", false);

    /* renamed from: b, reason: collision with root package name */
    private boolean f25599b;

    t2(boolean z10) {
        if (z10) {
            this.f25599b = h4.b(h4.f25168a, "ONESIGNAL_ACCEPTED_NOTIFICATION_LAST", false);
        } else {
            d();
        }
    }

    private void e(boolean z10) {
        boolean z11 = this.f25599b != z10;
        this.f25599b = z10;
        if (z11) {
            this.f25598a.c(this);
        }
    }

    public boolean a() {
        return this.f25599b;
    }

    public q2 b() {
        return this.f25598a;
    }

    void c() {
        h4.j(h4.f25168a, "ONESIGNAL_ACCEPTED_NOTIFICATION_LAST", this.f25599b);
    }

    protected Object clone() {
        try {
            return super.clone();
        } catch (Throwable unused) {
            return null;
        }
    }

    void d() {
        e(OSUtils.a(w3.f25638b));
    }

    public JSONObject f() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("areNotificationsEnabled", this.f25599b);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return jSONObject;
    }

    public String toString() {
        return f().toString();
    }
}
