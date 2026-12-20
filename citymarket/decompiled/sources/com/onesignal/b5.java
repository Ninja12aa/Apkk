package com.onesignal;

import com.onesignal.f0;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
abstract class b5 {

    /* renamed from: d, reason: collision with root package name */
    private static final Object f25015d = new Object();

    /* renamed from: e, reason: collision with root package name */
    private static final String[] f25016e;

    /* renamed from: f, reason: collision with root package name */
    private static final Set f25017f;

    /* renamed from: a, reason: collision with root package name */
    private String f25018a;

    /* renamed from: b, reason: collision with root package name */
    private JSONObject f25019b;

    /* renamed from: c, reason: collision with root package name */
    private JSONObject f25020c;

    static {
        String[] strArr = {"lat", "long", "loc_acc", "loc_type", "loc_bg", "loc_time_stamp"};
        f25016e = strArr;
        f25017f = new HashSet(Arrays.asList(strArr));
    }

    b5(String str, boolean z10) {
        this.f25018a = str;
        if (z10) {
            n();
        } else {
            this.f25019b = new JSONObject();
            this.f25020c = new JSONObject();
        }
    }

    private static JSONObject e(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, Set set) {
        JSONObject b10;
        synchronized (f25015d) {
            b10 = d0.b(jSONObject, jSONObject2, jSONObject3, set);
        }
        return b10;
    }

    private Set k(b5 b5Var) {
        try {
            if (this.f25019b.optLong("loc_time_stamp") == b5Var.f25019b.getLong("loc_time_stamp")) {
                return null;
            }
            HashMap hashMap = new HashMap();
            hashMap.put("loc_bg", b5Var.f25019b.opt("loc_bg"));
            hashMap.put("loc_time_stamp", b5Var.f25019b.opt("loc_time_stamp"));
            u(b5Var.f25020c, hashMap);
            return f25017f;
        } catch (Throwable unused) {
            return null;
        }
    }

    private void n() {
        boolean z10;
        String str = h4.f25168a;
        String f10 = h4.f(str, "ONESIGNAL_USERSTATE_DEPENDVALYES_" + this.f25018a, null);
        if (f10 == null) {
            x(new JSONObject());
            try {
                int i10 = 1;
                int c10 = h4.c(str, this.f25018a.equals("CURRENT_STATE") ? "ONESIGNAL_SUBSCRIPTION" : "ONESIGNAL_SYNCED_SUBSCRIPTION", 1);
                if (c10 == -2) {
                    z10 = false;
                } else {
                    i10 = c10;
                    z10 = true;
                }
                HashMap hashMap = new HashMap();
                hashMap.put("subscribableStatus", Integer.valueOf(i10));
                hashMap.put("userSubscribePref", Boolean.valueOf(z10));
                u(this.f25019b, hashMap);
            } catch (JSONException unused) {
            }
        } else {
            try {
                x(new JSONObject(f10));
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
        }
        String str2 = h4.f25168a;
        String f11 = h4.f(str2, "ONESIGNAL_USERSTATE_SYNCVALYES_" + this.f25018a, null);
        JSONObject jSONObject = new JSONObject();
        try {
            if (f11 == null) {
                jSONObject.put("identifier", h4.f(str2, "GT_REGISTRATION_ID", null));
            } else {
                jSONObject = new JSONObject(f11);
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        z(jSONObject);
    }

    private void u(JSONObject jSONObject, HashMap hashMap) {
        synchronized (f25015d) {
            try {
                for (Map.Entry entry : hashMap.entrySet()) {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected abstract void a();

    void b() {
        try {
            HashMap hashMap = new HashMap();
            hashMap.put("lat", null);
            hashMap.put("long", null);
            hashMap.put("loc_acc", null);
            hashMap.put("loc_type", null);
            hashMap.put("loc_bg", null);
            hashMap.put("loc_time_stamp", null);
            u(this.f25020c, hashMap);
            HashMap hashMap2 = new HashMap();
            hashMap2.put("loc_bg", null);
            hashMap2.put("loc_time_stamp", null);
            u(this.f25019b, hashMap2);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    b5 c(String str) {
        b5 p10 = p(str);
        try {
            p10.f25019b = j();
            p10.f25020c = m();
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        return p10;
    }

    JSONObject d(b5 b5Var, boolean z10) {
        a();
        b5Var.a();
        JSONObject e10 = e(this.f25020c, b5Var.f25020c, null, k(b5Var));
        if (!z10 && e10.toString().equals("{}")) {
            return null;
        }
        try {
            if (!e10.has("app_id")) {
                e10.put("app_id", this.f25020c.optString("app_id"));
            }
            if (this.f25020c.has("email_auth_hash")) {
                e10.put("email_auth_hash", this.f25020c.optString("email_auth_hash"));
            }
            if (this.f25020c.has("sms_auth_hash")) {
                e10.put("sms_auth_hash", this.f25020c.optString("sms_auth_hash"));
            }
            if (this.f25020c.has("external_user_id_auth_hash") && !e10.has("external_user_id_auth_hash")) {
                e10.put("external_user_id_auth_hash", this.f25020c.optString("external_user_id_auth_hash"));
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return e10;
    }

    JSONObject f(b5 b5Var, Set set) {
        JSONObject b10;
        synchronized (f25015d) {
            b10 = d0.b(this.f25019b, b5Var.f25019b, null, set);
        }
        return b10;
    }

    JSONObject g(JSONObject jSONObject, Set set) {
        JSONObject b10;
        synchronized (f25015d) {
            JSONObject jSONObject2 = this.f25019b;
            b10 = d0.b(jSONObject2, jSONObject, jSONObject2, set);
        }
        return b10;
    }

    JSONObject h(JSONObject jSONObject, Set set) {
        JSONObject b10;
        synchronized (f25015d) {
            JSONObject jSONObject2 = this.f25020c;
            b10 = d0.b(jSONObject2, jSONObject, jSONObject2, set);
        }
        return b10;
    }

    public a0 i() {
        try {
            return new a0(j());
        } catch (JSONException e10) {
            e10.printStackTrace();
            return new a0();
        }
    }

    JSONObject j() {
        JSONObject jSONObject;
        synchronized (f25015d) {
            jSONObject = new JSONObject(this.f25019b.toString());
        }
        return jSONObject;
    }

    public a0 l() {
        try {
            return new a0(m());
        } catch (JSONException e10) {
            e10.printStackTrace();
            return new a0();
        }
    }

    public JSONObject m() {
        JSONObject jSONObject;
        synchronized (f25015d) {
            jSONObject = new JSONObject(this.f25020c.toString());
        }
        return jSONObject;
    }

    void o(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject jSONObject3;
        if (jSONObject.has("tags")) {
            try {
                JSONObject m10 = m();
                if (m10.has("tags")) {
                    try {
                        jSONObject3 = new JSONObject(m10.optString("tags"));
                    } catch (JSONException unused) {
                        jSONObject3 = new JSONObject();
                    }
                } else {
                    jSONObject3 = new JSONObject();
                }
                JSONObject optJSONObject = jSONObject.optJSONObject("tags");
                Iterator<String> keys = optJSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    if ("".equals(optJSONObject.optString(next))) {
                        jSONObject3.remove(next);
                    } else if (jSONObject2 == null || !jSONObject2.has(next)) {
                        jSONObject3.put(next, optJSONObject.optString(next));
                    }
                }
                synchronized (f25015d) {
                    try {
                        if (jSONObject3.toString().equals("{}")) {
                            this.f25020c.remove("tags");
                        } else {
                            this.f25020c.put("tags", jSONObject3);
                        }
                    } finally {
                    }
                }
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
        }
    }

    abstract b5 p(String str);

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
    
        if (r4.f25020c.has("external_user_id") == false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void q() {
        synchronized (f25015d) {
            try {
                try {
                    if (this.f25020c.has("external_user_id_auth_hash")) {
                        if (this.f25020c.has("external_user_id")) {
                            if (this.f25020c.get("external_user_id").toString() != "") {
                            }
                            this.f25020c.remove("external_user_id_auth_hash");
                        }
                    }
                } catch (JSONException e10) {
                    e10.printStackTrace();
                }
                String str = h4.f25168a;
                h4.m(str, "ONESIGNAL_USERSTATE_SYNCVALYES_" + this.f25018a, this.f25020c.toString());
                h4.m(str, "ONESIGNAL_USERSTATE_DEPENDVALYES_" + this.f25018a, this.f25019b.toString());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void r(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject != null) {
            JSONObject jSONObject3 = this.f25019b;
            e(jSONObject3, jSONObject, jSONObject3, null);
        }
        if (jSONObject2 != null) {
            JSONObject jSONObject4 = this.f25020c;
            e(jSONObject4, jSONObject2, jSONObject4, null);
            o(jSONObject2, null);
        }
        if (jSONObject == null && jSONObject2 == null) {
            return;
        }
        q();
    }

    void s(String str, Object obj) {
        synchronized (f25015d) {
            this.f25019b.put(str, obj);
        }
    }

    void t(String str, Object obj) {
        synchronized (f25015d) {
            this.f25020c.put(str, obj);
        }
    }

    public String toString() {
        return "UserState{persistKey='" + this.f25018a + "', dependValues=" + this.f25019b + ", syncValues=" + this.f25020c + '}';
    }

    void v(String str) {
        synchronized (f25015d) {
            this.f25019b.remove(str);
        }
    }

    void w(String str) {
        synchronized (f25015d) {
            this.f25020c.remove(str);
        }
    }

    public void x(JSONObject jSONObject) {
        synchronized (f25015d) {
            this.f25019b = jSONObject;
        }
    }

    void y(f0.d dVar) {
        try {
            HashMap hashMap = new HashMap();
            hashMap.put("lat", dVar.f25059a);
            hashMap.put("long", dVar.f25060b);
            hashMap.put("loc_acc", dVar.f25061c);
            hashMap.put("loc_type", dVar.f25062d);
            u(this.f25020c, hashMap);
            HashMap hashMap2 = new HashMap();
            hashMap2.put("loc_bg", dVar.f25063e);
            hashMap2.put("loc_time_stamp", dVar.f25064f);
            u(this.f25019b, hashMap2);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    public void z(JSONObject jSONObject) {
        synchronized (f25015d) {
            this.f25020c = jSONObject;
        }
    }
}
